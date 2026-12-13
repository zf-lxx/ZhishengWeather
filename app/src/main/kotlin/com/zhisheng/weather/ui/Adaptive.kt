package com.zhisheng.weather.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 平板 / 大屏适配辅助。
 * 使用 screenWidthDp 判断，避免额外依赖 window-size-class。
 */
@Composable
fun isTablet(): Boolean = LocalConfiguration.current.screenWidthDp >= 600

@Composable
fun isLargeScreen(): Boolean = LocalConfiguration.current.screenWidthDp >= 840

@Composable
fun adaptiveMaxWidth(): Dp? = when {
    isLargeScreen() -> 960.dp
    isTablet() -> 720.dp
    else -> null
}

/**
 * 在平板上把内容限制在合理最大宽度并居中，避免单列布局被过度拉伸。
 * 手机保持原样。
 */
@Composable
fun AdaptiveContent(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val maxW = adaptiveMaxWidth()
    if (maxW != null) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Box(Modifier.widthIn(max = maxW).fillMaxSize()) {
                content()
            }
        }
    } else {
        Box(modifier.fillMaxSize()) {
            content()
        }
    }
}
