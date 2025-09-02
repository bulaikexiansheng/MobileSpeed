package com.example.ai_impl

import android.content.Context
import android.graphics.BitmapFactory
import android.util.Log
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform

class ChaquoPyInferEngine(val inferEngineStateListener: InferEngineStateListener): InferEngine() {

    companion object{
        private const val TAG = "ChaquoPyInferEngine"
    }

    override fun initEnvironment(context: Context) {
        if (!Python.isStarted()){
            Python.start(AndroidPlatform(context))
        }
        initialized = true
    }

    override fun infer() {
        val py = Python.getInstance()
        val module = py.getModule("plot")
        val bytes = module.callAttr("plot").toJava(ByteArray::class.java)
        val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        inferEngineStateListener.onInferFinished(bitmap)
        Log.d(TAG, "infer: ${bytes.size}")
    }

    override fun inferBatch() {
        TODO("Not yet implemented")
    }


}