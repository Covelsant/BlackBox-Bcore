package com.imuxuan.floatingview

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout

class FloatingView private constructor() {

    private var customView: View? = null

    fun customView(view: View) {
        customView = view
    }

    val view: FloatingMagnetView?
        get() = customView as? FloatingMagnetView

    fun attach(activity: Activity) {
        val v = customView ?: return
        val parent = v.parent as? ViewGroup
        parent?.removeView(v)
        val root = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        root.addView(
            v,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            )
        )
    }

    fun detach(activity: Activity) {
        val v = customView ?: return
        val parent = v.parent as? ViewGroup
        parent?.removeView(v)
    }

    companion object {
        private val instance = FloatingView()

        @JvmStatic
        fun get(): FloatingView = instance
    }
}
