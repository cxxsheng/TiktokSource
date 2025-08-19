package com.bytedance.commerce.base.view;

import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes36.dex */
public final class LinearLayoutParamsEnv extends MarginLayoutParamsEnv {
    public final LinearLayout.LayoutParams tTarget;

    public final int getGravity() {
        return this.tTarget.gravity;
    }

    public final float getWeight() {
        return this.tTarget.weight;
    }

    public LinearLayoutParamsEnv(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.tTarget = (LinearLayout.LayoutParams) layoutParams;
    }

    public final void setGravity(int i) {
        this.tTarget.gravity = i;
    }

    public final void setWeight(float f) {
        this.tTarget.weight = f;
    }
}
