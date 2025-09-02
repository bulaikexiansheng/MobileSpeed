package com.example.ai_impl

import android.content.Context

/**
 * 推理引擎抽象类
 */
abstract class InferEngine {
    protected var initialized = false
    abstract fun initEnvironment(context: Context)
    abstract fun infer()
    abstract fun inferBatch()
}