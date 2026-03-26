package com.devcoze.rum.common.log

/**
 * RUM SDK Log
 */
object RumSDKLog {

    var logger: Logger = DefaultLogger()
    var enable: Boolean = true

    fun d(tag: String, msg: String) {
        if (enable) logger.d(tag, msg)
    }

    fun e(tag: String, msg: String, tr: Throwable? = null) {
        if (enable) logger.e(tag, msg, tr)
    }

}