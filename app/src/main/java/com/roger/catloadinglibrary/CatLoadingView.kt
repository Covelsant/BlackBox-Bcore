package com.roger.catloadinglibrary

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ProgressBar
import androidx.fragment.app.DialogFragment

class CatLoadingView : DialogFragment() {

    private var clickCancelAble = true
    private var backgroundColor = Color.TRANSPARENT

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isCancelable = clickCancelAble
        setStyle(STYLE_NO_TITLE, android.R.style.Theme_Translucent_NoTitleBar)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val ctx = requireContext()
        val root = FrameLayout(ctx)
        root.setBackgroundColor(backgroundColor)
        val lp = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT,
            android.view.Gravity.CENTER
        )
        root.addView(ProgressBar(ctx), lp)
        return root
    }

    fun setClickCancelAble(able: Boolean) {
        clickCancelAble = able
        isCancelable = able
    }

    fun setBackgroundColor(color: Int) {
        backgroundColor = color
    }
}
