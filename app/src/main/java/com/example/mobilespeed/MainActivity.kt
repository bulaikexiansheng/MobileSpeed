package com.example.mobilespeed

import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.view.View
import com.example.ai_impl.InferEngine
import com.example.ai_impl.InferEngineFactory
import com.example.ai_impl.InferEngineStateListener
import com.example.base.Utils.downloader.AbsDownloader
import com.example.base.Utils.downloader.ModelDownloader
import com.example.base.base_component.AbsBaseActivity
import com.example.mobilespeed.databinding.ActivityMainBinding

class MainActivity : AbsBaseActivity<ActivityMainBinding>() {

    companion object{
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initViews()
    }

    override fun createViewBinding(): ActivityMainBinding {
        return ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onClick(v: View?) {
        v?.id?.let { id ->
            when(id){
                R.id.download_model_btn -> handleDownloadClick()
                R.id.chat_with_model_btn -> handleChatClick()
                else -> Log.d(TAG, "onClick: 暂未支持该id控件 $id")
            }
        }
    }

    private fun handleDownloadClick(){
        Log.d(TAG, "handleDownloadClick: ")
    }
    
    private fun handleChatClick(){
        val inferEngine = InferEngineFactory.createInferEngine(InferEngineFactory.EngineType.CHAQUOPY,
            object : InferEngineStateListener{
                override fun onInferEngineEnvironmentCreated() {
                    Log.d(TAG, "onInferEngineEnvironmentCreated: ")
                }

                override fun onInferFinished(bitmap: Bitmap) {
                    viewBinding.pythonImage.setImageBitmap(bitmap)
                }
            }
        )
        inferEngine?.initEnvironment(this)
        inferEngine?.infer()
    }
    
    override fun initViews() {
        viewBinding.apply {
            chatWithModelBtn.setOnClickListener(this@MainActivity)
            downloadModelBtn.setOnClickListener(this@MainActivity)
        }
    }

}
