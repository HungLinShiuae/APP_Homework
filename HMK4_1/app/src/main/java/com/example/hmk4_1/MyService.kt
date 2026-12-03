package com.example.hmk4_1

import android.app.Service
import android.content.Intent
import android.os.IBinder
import kotlinx.coroutines.delay
import kotlinx.coroutines.*

class MyService : Service() {
    override fun onCreate() {
        super.onCreate()
        //Thread的Sleep可以延遲時間後啟動
        Thread {
            try {
                Thread.sleep(3000) // 延遲三秒
                //宣告Intent容器(用來換頁)，在MyService啟動SecActivity的頁面
                val intent = Intent(this, SecActivity::class.java)
                //加入Flag表示要產生一個新的Activity任務
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                //用intent容器啟動
                startActivity(intent)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }.start()
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        //返回START_NOT_STICKY表示Service不會重啟
        return START_NOT_STICKY
    }
    // 綁定 Service 時調用，用於與 Activity 進行溝通
    // 這裡不需要，所以返回 null
    override fun onBind(intent: Intent): IBinder? = null
}