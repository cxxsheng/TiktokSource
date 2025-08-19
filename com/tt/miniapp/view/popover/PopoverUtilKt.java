package com.tt.miniapp.view.popover;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class PopoverUtilKt {
    public static final float dp2px(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static final int getColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
    }

    public static final /* synthetic */ <T extends Number> int getPx(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return t2.intValue();
    }

    public static final int dp2px(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final /* synthetic */ <T extends Number> int getDp(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final /* synthetic */ <T extends Number> float getDpFloat(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return TypedValue.applyDimension(1, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final int getScreenHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static final int getScreenWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            return displayMetrics.widthPixels;
        }
        return 0;
    }

    public static final /* synthetic */ <T extends Number> int getSp(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final int px2dp(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return MathKt__MathJVMKt.roundToInt(f / context.getResources().getDisplayMetrics().density);
    }

    public static final String endEllipsize(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i < 0) {
            return "";
        }
        if (str.length() > i) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, i - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append((char) 8230);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
