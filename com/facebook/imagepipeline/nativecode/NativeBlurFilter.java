package com.facebook.imagepipeline.nativecode;

import X.C1776700wE5;
import android.graphics.Bitmap;
import com.facebook.common.internal.Preconditions;

/* loaded from: classes30.dex */
public class NativeBlurFilter {
    public static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);

    static {
        C1776700wE5.load();
    }

    public static void iterativeBoxBlur(Bitmap bitmap, int i, int i2) {
        boolean z;
        Preconditions.checkNotNull(bitmap);
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        if (i2 <= 0) {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        nativeIterativeBoxBlur(bitmap, i, i2);
    }
}
