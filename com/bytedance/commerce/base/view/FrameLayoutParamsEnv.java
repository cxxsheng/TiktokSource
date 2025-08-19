package com.bytedance.commerce.base.view;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes36.dex */
public final class FrameLayoutParamsEnv extends MarginLayoutParamsEnv {
    public final FrameLayout.LayoutParams tTarget;

    public final int getGravity() {
        return this.tTarget.gravity;
    }

    public FrameLayoutParamsEnv(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.tTarget = (FrameLayout.LayoutParams) layoutParams;
    }

    public final void setGravity(int i) {
        this.tTarget.gravity = i;
    }
}
