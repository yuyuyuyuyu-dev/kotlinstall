package dev.yuyuyuyuyu.kotoribin

import com.github.ajalt.clikt.core.Context
import com.github.ajalt.clikt.core.CoreCliktCommand
import com.github.ajalt.clikt.core.context
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands

class Kotoribin : CoreCliktCommand(name = "kotoribin") {
    override fun help(context: Context) = "Install Kotlin/Native programs from Git repositories"

    override fun run() = Unit
}

fun main(args: Array<String>) {
    Kotoribin()
        .subcommands(InstallCommand(), UpdateCommand(), UninstallCommand(), ListCommand())
        .context {
            exitProcess = { status -> kotlin.system.exitProcess(status) }
            echoMessage = { _, message, trailingNewline, error -> echo(message, trailingNewline, error) }
        }.main(args)
}
