package com.example.hmk4_2

import android.app.Service
import android.content.Intent
import android.os.IBinder

class RadioService : Service() {
    private var channel =""
    private lateinit var thread: Thread
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        //當channel值改變後，立即切換頻道並發送廣播回傳給接收器
        intent?.extras?.let{
            channel=it.getString("channel","")
        }
        //依照頻率碼回傳標題字串
        sendBroadcast(when(channel) {
                "983" -> "正在跳轉-好事聯播網\nFM98.3"
                "1049" -> "正在跳轉-警察廣播電臺\nFM104.9"
                "999" -> "正在跳轉-KISS Radio\nFM99.9"
                else -> "頻道錯誤"
        })
        //先檢查Thread是不是已經開了，避免重複開啟Thread
        if(::thread.isInitialized && thread.isAlive){
            thread.interrupt()
        }
        thread= Thread{
            try {
                Thread.sleep(3000) // 延遲三秒
                sendBroadcast(when(channel) {
                    "983" -> "~一起聽音樂的好朋友~\n~港都電台~"
                    "1049" -> "~無論您在何方~\n~警廣永遠在您身旁~"
                    "999" -> "~擋不住的魅力~\n~就是KISS最音樂~"
                    else -> "頻道錯誤"
                })
                Thread.sleep(3000) // 延遲三秒
                sendBroadcast(when(channel) {
                    "983" -> "正在播放:我的貓會後空翻\n陳華"
                    "1049" -> "正在收聽:警廣路況新聞\n全國連線中"
                    "999" -> "正在播放:KKBOX每周熱門歌曲\n無廣告連播"
                    else -> "頻道錯誤"
                })
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }
        thread.start()//啟動執行緒
        return START_STICKY
    }
    override fun onBind(intent: Intent): IBinder?=null
    //回傳廣播
    private fun sendBroadcast(msg: String) =
        sendBroadcast(Intent(channel).putExtra("ttl", msg))
}