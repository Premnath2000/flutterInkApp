package com.example.sampledraw

import android.content.Context
import android.view.View
import androidx.compose.ui.platform.ComposeView
import io.flutter.plugin.platform.PlatformView
import io.flutter.plugin.platform.PlatformViewFactory
import io.flutter.plugin.common.StandardMessageCodec

class ComposePlatformViewFactory : PlatformViewFactory(StandardMessageCodec.INSTANCE) {
    override fun create(context: Context?, viewId: Int, args: Any?): PlatformView {
        return SimpleComposeView(context!!)
    }
}

class SimpleComposeView(context: Context) : PlatformView {
    private val composeView = ComposeView(context).apply {
        setContent {
            DrawingComposableScreen()
        }
    }

    override fun getView(): View = composeView
    override fun dispose() {}
}


