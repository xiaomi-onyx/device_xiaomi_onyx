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

    fun readLineInt(path: String): Int {
        val line = readLine(path)
        if (line == null) {
            Log.e(TAG, "readLineInt: line is null for $path")
            return 0
        }

        return try {
            line.replace("0x", "").toInt()
        } catch (e: NumberFormatException) {
            Log.e(TAG, "readLineInt: Failed parsing '$line' from $path", e)
            0
        }
    }

    fun writeLine(path: String, value: String) {
        try {
            File(path).writeText(value)
        } catch (e: IOException) {
            Log.e(TAG, "writeLine: Could not write '$value' to $path", e)
        } catch (e: Exception) {
            Log.e(TAG, "writeLine: Unexpected error writing to $path", e)
        }
    }

    fun writeLine(path: String, value: Int) = writeLine(path, value.toString())
}
