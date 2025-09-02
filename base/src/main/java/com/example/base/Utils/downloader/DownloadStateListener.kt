package com.example.base.Utils.downloader

interface DownloadStateListener {
    /**
     * 下载成功的回调
     */
    fun onDownloadSuccess()

    /**
     * 下载暂停的回调
     */
    fun onDownloadPause()

    /**
     * 下载恢复的回调
     */
    fun onDownloadRestore()

    /**
     * 下载失败的回调
     */
    fun onDownloadFailed()
}