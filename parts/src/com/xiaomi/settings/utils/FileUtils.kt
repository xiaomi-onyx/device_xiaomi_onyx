/*
 * Copyright (C) 2022-2024 Paranoid Android
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.xiaomi.settings.utils

import android.util.Log
import java.io.File
import java.io.IOException

object FileUtils {

    private const val TAG = "XiaomiPartsFileUtils"

    fun readLine(path: String): String? {
        return try {
            File(path).readLines().firstOrNull()
        } catch (e: IOException) {
            Log.e(TAG, "readLine: Could not read $path", e)
            null
        } catch (e: Exception) {
            Log.e(TAG, "readLine: Unexpected error reading $path", e)
            null
        }
    }

    fun readOneLine(path: String): String? = readLine(path)

    fun readLineInt(path: String): Int {
        val line = readLine(path) ?: run {
            Log.e(TAG, "readLineInt: Null line for $path")
            return 0
        }

        return try {
            line.replace("0x", "").toInt()
        } catch (e: NumberFormatException) {
            Log.e(TAG, "readLineInt: Failed parsing '$line' from $path", e)
            0
        }
    }

    fun writeLine(path: String, value: String): Boolean {
        return try {
            File(path).writeText(value)
            true
        } catch (e: IOException) {
            Log.e(TAG, "writeLine: Could not write '$value' to $path", e)
            false
        } catch (e: Exception) {
            Log.e(TAG, "writeLine: Unexpected error writing to $path", e)
            false
        }
    }

    fun writeLine(path: String, value: Int): Boolean =
        writeLine(path, value.toString())

    fun fileExists(path: String): Boolean =
        File(path).exists()

    fun isFileReadable(path: String): Boolean =
        File(path).let { it.exists() && it.canRead() }

    fun isFileWritable(path: String): Boolean =
        File(path).let { it.exists() && it.canWrite() }

    fun delete(path: String): Boolean {
        return try {
            File(path).delete()
        } catch (e: SecurityException) {
            Log.e(TAG, "delete: SecurityException deleting $path", e)
            false
        }
    }

    fun rename(src: String, dst: String): Boolean {
        return try {
            File(src).renameTo(File(dst))
        } catch (e: SecurityException) {
            Log.e(TAG, "rename: SecurityException renaming $src → $dst", e)
            false
        } catch (e: Exception) {
            Log.e(TAG, "rename: Unexpected error renaming $src → $dst", e)
            false
        }
    }
}
