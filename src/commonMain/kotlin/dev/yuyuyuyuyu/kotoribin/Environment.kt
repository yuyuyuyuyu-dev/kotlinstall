package dev.yuyuyuyuyu.kotoribin

import okio.Path

expect fun environment(name: String): String?

expect fun userHome(): Path
