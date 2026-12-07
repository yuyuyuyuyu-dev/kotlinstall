package dev.yuyuyuyuyu.kotoribin

import okio.Path

data class Command(
    val name: String,
    val file: Path,
)
