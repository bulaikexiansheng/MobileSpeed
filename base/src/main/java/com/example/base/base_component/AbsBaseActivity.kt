package com.example.base.base_component

import android.os.Bundle
import android.util.Log
import android.view.View.OnClickListener
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding

abstract class AbsBaseActivity<VB: ViewBinding> : AppCompatActivity(), OnClickListener {

    companion object{
        val TAG = "AbsBaseActivity"
    }

    protected lateinit var viewBinding: VB

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = createViewBinding()
        setContentView(viewBinding.root)
        initViews()
        Log.d(TAG, "onCreate: ${this.javaClass.simpleName}")
    }

    /**
     * 创建viewbinding
     */
    protected abstract fun createViewBinding(): VB

    /**
     * 初始化视图和事件
     */
    protected abstract fun initViews()

}