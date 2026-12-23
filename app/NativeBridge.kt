package com.donix.chessmate

import java.nio.ByteBuffer

object NativeBridge {
    init { System.loadLibrary("chessmate") }
    external fun onFrame(buf: ByteBuffer, w: Int, h: Int, stride: Int)
    external fun bestMove(): String
}
