package com.facebook.drawee.view;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes32.dex */
public class AspectRatioMeasure {

    public static class Spec {
        public int height;
        public int width;
    }

    public static void updateMeasureSpec(Spec spec, float f, ViewGroup.LayoutParams layoutParams, int i, int i2) {
        boolean z;
        if (f > 0.0f && layoutParams != null) {
            int i3 = layoutParams.height;
            if (i3 != 0 && i3 != -2) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                spec.height = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(spec.width) - i) / f) + i2), spec.height), 1073741824);
                return;
            }
            int i4 = layoutParams.width;
            if (i4 != 0 && i4 != -2) {
                return;
            }
            spec.width = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(spec.height) - i2) * f) + i), spec.width), 1073741824);
        }
    }
}
