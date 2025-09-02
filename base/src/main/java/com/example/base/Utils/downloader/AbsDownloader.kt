package com.example.base.Utils.downloader

abstract class AbsDownloader {
    /**
     * @param url 资源的url
     * @param useResume 使用断点续传
     * @param callback 下载成功回调
     */
    abstract fun download(url: String, useResume: Boolean, callback: DownloadStateListener)

}