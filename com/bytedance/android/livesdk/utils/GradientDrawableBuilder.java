package com.bytedance.android.livesdk.utils;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GradientDrawableBuilder {
    public final GradientDrawable LIZ;

    public GradientDrawableBuilder() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        this.LIZ = gradientDrawable;
    }

    public final void apply(View view) {
        if (view == null) {
            return;
        }
        view.setBackground(this.LIZ);
    }

    public final GradientDrawableBuilder setColors(int[] colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LIZ.setColors(colors);
        return this;
    }

    public final GradientDrawableBuilder setOrientation(GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LIZ.setOrientation(orientation);
        return this;
    }

    public final GradientDrawableBuilder setCornerRadii(float f, float f2, float f3, float f4) {
        this.LIZ.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        return this;
    }
}
