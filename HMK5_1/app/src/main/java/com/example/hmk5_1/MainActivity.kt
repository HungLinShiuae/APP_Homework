package com.example.hmk5_1

import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var items: ArrayList<String> = ArrayList()
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var db: SQLiteDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        db = MyDataBase(this).writableDatabase
        // 宣告Adapter並連結ListView
        adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1, items)
        findViewById<ListView>(R.id.lv_showBook).adapter = adapter
        // 設定監聽器
        setListener()

    }
    private fun setListener() {
        val et_bookName = findViewById<EditText>(R.id.et_bookName)
        val et_bookPrice = findViewById<EditText>(R.id.et_bookPrice)
        //新增書本
        findViewById<Button>(R.id.bt_newBook).setOnClickListener {
            //判斷是否有填入書名或價格
            if (et_bookName.length() < 1 || et_bookPrice.length() < 1)
                showToast("欄位請勿留空")
            else
                try {//使用嘗試函式可以找出錯誤問題而不使程式崩潰
                    //新增一筆書籍紀錄於myTable資料表
                    db.execSQL(//將格式(bookname,bookprice)加入到自訂myTable的SQL庫
                        "INSERT INTO myTable(bookname, bookprice) VALUES(?,?)",
                        arrayOf(et_bookName.text.toString(),
                            et_bookPrice.text.toString())//VALUES的格式值
                    )
                    showToast("新增:${et_bookName.text},價格:${et_bookPrice.text}")
                    cleanEditText()
                } catch (e: Exception) {
                    showToast("新增失敗:$e")
                }
        }
        //修改書本報價
        findViewById<Button>(R.id.bt_reBook).setOnClickListener {
            //判斷是否有填入書名或價格
            if (et_bookName.length() < 1 || et_bookPrice.length() < 1)
                showToast("欄位請勿留空")
            else
                try {
                    //更新myTable設定新價錢(價錢來源)在書本名稱(書名來源)
                    db.execSQL("UPDATE myTable SET bookprice = ${et_bookPrice.text} WHERE bookname LIKE '${et_bookName.text}'")
                    showToast("更新:${et_bookName.text},價格:${et_bookPrice.text}")
                    cleanEditText()
                } catch (e: Exception) {
                    showToast("更新失敗:$e")
                }
        }
        //刪除書本
        findViewById<Button>(R.id.bt_delBook).setOnClickListener {
            // 判斷是否有填入書名
            if (et_bookName.length() < 1)
                showToast("書名請勿留空")
            else
                try {
                    //刪除myTable在書本名稱(書名來源)
                    db.execSQL("DELETE FROM myTable WHERE bookname LIKE '${et_bookName.text}'")
                    showToast("刪除:${et_bookName.text}")
                    cleanEditText()
                } catch (e: Exception) {
                    showToast("刪除失敗:$e")
                }
        }
        //巡找書本
        findViewById<Button>(R.id.bt_serBook).setOnClickListener {
            //資料值為:如果書名小於1(空白)選擇myTable全部
            val queryString = if (et_bookName.length() < 1)
                "SELECT * FROM myTable"
            else//否則選擇myTable全部在書本名稱(書名來源)
                "SELECT * FROM myTable WHERE bookname LIKE '${et_bookName.text}'"

            val c = db.rawQuery(queryString, null)
            c.moveToFirst() //從第一筆開始輸出
            items.clear() //清空舊資料
            val outString = if (et_bookName.length() < 1)"總計${c.count}筆資料"
                else "共找到${c.count}筆資料"
            showToast(outString)
            for (i in 0 until c.count) {
                // 加入新資料
                items.add("書名:${c.getString(0)}\t\t\t\t價格:${c.getInt(1)}")
                c.moveToNext() // 移動到下一筆
            }
            adapter.notifyDataSetChanged() // 更新列表資料
            c.close() // 關閉Cursor
        }
    }
    //顯示Toast通用函式
    private fun showToast(text: String) =
        Toast.makeText(this,text, Toast.LENGTH_SHORT).show()
    //清除輸入欄位通用函式
    private fun cleanEditText() {
        findViewById<EditText>(R.id.et_bookName).setText("")
        findViewById<EditText>(R.id.et_bookPrice).setText("")
    }
}