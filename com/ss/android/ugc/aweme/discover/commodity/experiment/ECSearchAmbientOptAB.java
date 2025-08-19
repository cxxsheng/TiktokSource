package com.ss.android.ugc.aweme.discover.commodity.experiment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class ECSearchAmbientOptAB {
    public static final ECSearchAmbientOptAB LIZ = new ECSearchAmbientOptAB();
    public static boolean LIZIZ;

    public static boolean LJFF(int i) {
        return i == 2 || i == 4 || i == 10;
    }

    public final boolean isSourceScroll(int i) {
        return i == 4;
    }

    public static float LIZ(String str) {
        int i;
        int iRoundToInt;
        if (SearchNewDesignEraAB.INSTANCE.enable()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            if (Intrinsics.areEqual("search_order_center_ecom_brand_channel", str)) {
                i = 2;
            } else {
                i = 10;
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return iRoundToInt;
    }

    public static Drawable LIZIZ(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (SearchNewDesignEraAB.INSTANCE.LIZ(str)) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
            return gradientDrawable;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14161823"));
        return gradientDrawable;
    }

    public final void setECSearch(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ = z;
    }

    public static int LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 1) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601ae);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060760);
    }

    public static Drawable LIZLLL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 1) {
            return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0855ba);
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0855b9);
    }

    public static Drawable LJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 1) {
            return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0855c4);
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0855c3);
    }

    public final Drawable getNormalSearchBoxBg(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        LIZ.getClass();
        gradientDrawable.setCornerRadius(LIZ(str));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14161823"));
        return gradientDrawable;
    }

    public final Drawable getSearchBoxBg(int i, String str, String str2) {
        if (i == 1) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            LIZ.getClass();
            gradientDrawable.setCornerRadius(LIZ(str));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        LIZ.getClass();
        gradientDrawable2.setCornerRadius(LIZ(str));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3DFFFFFF"));
        return gradientDrawable2;
    }
}
