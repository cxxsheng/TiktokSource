package com.unicom.online.account.kernel;

import android.content.Context;
import android.util.DisplayMetrics;

/* loaded from: classes45.dex */
public final class a {
    public static float a;
    public static DisplayMetrics b;
    public static float c;

    public static void a(Context context) {
        b = new DisplayMetrics();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        b = displayMetrics;
        float f = displayMetrics.densityDpi;
        a = f;
        c = f / 160.0f;
    }

    public final String toString() {
        return " dmDensityDpi:" + a;
    }
}
