package com.yuyan.imemodule.utils

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.RippleDrawable
import android.graphics.drawable.StateListDrawable
import androidx.annotation.ColorInt
import com.yuyan.imemodule.data.theme.ThemeManager

fun rippleDrawable(@ColorInt color: Int): Drawable {
    if (ThemeManager.isEInkMode()) {
        return StateListDrawable().apply {
            addState(intArrayOf(android.R.attr.state_pressed), ColorDrawable(color))
            addState(intArrayOf(), ColorDrawable(Color.TRANSPARENT))
        }
    }
    return RippleDrawable(ColorStateList.valueOf(color), null, ColorDrawable(Color.WHITE))
}
