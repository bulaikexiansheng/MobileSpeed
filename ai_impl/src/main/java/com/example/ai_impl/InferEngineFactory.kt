package com.example.ai_impl

object InferEngineFactory {

    /**
     * 引擎类型
     */
    enum class EngineType{CHAQUOPY, TORCH_MOBILE}

    /**
     * 创建推理引擎
     */
    fun createInferEngine(
        engineType: EngineType,
        inferEngineStateListener: InferEngineStateListener,
    ): InferEngine?{
        return when(engineType){
            EngineType.CHAQUOPY -> ChaquoPyInferEngine(inferEngineStateListener)
            else -> null
        }
    }
}