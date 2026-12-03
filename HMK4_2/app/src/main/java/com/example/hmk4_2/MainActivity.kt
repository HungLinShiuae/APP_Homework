package com.example.hmk4_2

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    //接收廣播的回傳值，用來改變標題的文字
    private val receiver=object : BroadcastReceiver(){
        override fun onReceive(context: Context?, intent: Intent){
            intent.extras?.let {
                val tv_title=findViewById<TextView>(R.id.tv_title)
                tv_title.text="${it.getString("ttl")}"
            }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.bt_983).setOnClickListener {
            register("983")
        }

        findViewById<Button>(R.id.bt_1049).setOnClickListener {
            register("1049")
        }

        findViewById<Button>(R.id.bt_999).setOnClickListener {
            register("999")
        }
    }
    override fun onDestroy() {
        super.onDestroy()
        // 解除註冊廣播接收器
        unregisterReceiver(receiver)
    }
    private fun register(channel: String) {
        //建立IntentFilter物件來指定接收的頻道
        val intentFilter = IntentFilter(channel)
        //註冊廣播接收器
        //如果是 Android 12 以上的版本，則需要加上RECEIVER_EXPORTED
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(receiver, intentFilter, RECEIVER_EXPORTED)
        }
        else {
            registerReceiver(receiver, intentFilter)
        }
        // 建立Intent物件，使其夾帶頻道資料，並啟動廣播接收服務
        val i = Intent(this, RadioService::class.java)
        //將上方選擇頻道後的頻率碼塞入Intent並給Service做判斷
        startService(i.putExtra("channel", channel))
    }
}