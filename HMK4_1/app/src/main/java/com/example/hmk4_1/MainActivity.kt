package com.example.hmk4_1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.bt_start).setOnClickListener {
            //啟動服務(啟動MyService)
            startService(Intent(this,MyService::class.java))
            //吐司通知正在啟動
            Toast.makeText(this, "啟動服務中，請稍後"
                , Toast.LENGTH_SHORT).show()
            //關閉主程式，等待服務跳出
            finish()
        }
    }
}