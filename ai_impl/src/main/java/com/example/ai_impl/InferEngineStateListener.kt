package com.example.ai_impl

import android.graphics.Bitmap

interface InferEngineStateListener {
    fun onInferEngineEnvironmentCreated()
    fun onInferFinished(bitmap: Bitmap)
}