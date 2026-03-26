package com.devcoze.rum.common.log

/**
 * Logger
 */
interface Logger {

    fun d(tag: String, message: String)

    fun i(tag: String, message: String)

    fun w(tag: String, message: String)

    fun e(tag: String, message: String, tr: Throwable? = null)

}