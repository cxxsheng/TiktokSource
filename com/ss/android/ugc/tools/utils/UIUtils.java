package com.ss.android.ugc.tools.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class UIUtils {
    public static final UIUtils INSTANCE = new UIUtils();

    @JvmStatic
    public static final float dip2Px(float f) {
        return (f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f;
    }

    @JvmStatic
    public static final boolean isRTL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (ViewCompat.getLayoutDirection(view) == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final float sp2px(float f) {
        return (f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity) + 0.5f;
    }

    @JvmStatic
    public static final int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    @JvmStatic
    public static final int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    @JvmStatic
    public static final boolean isRTL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final float dip2Px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @JvmStatic
    public static final int px2dip(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int dp2px(Context context, double d) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
