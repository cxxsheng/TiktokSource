package com.im.infra.utils;

import X.C1740710vI2;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DuxUnitExtensionKt {
    public static final float LIZ(float f) {
        return (f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f;
    }

    public static final float LIZLLL(float f) {
        return TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final float LJ(int i) {
        return TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final float LJFF(float f) {
        return UIUtils.dip2Px(C1740710vI2.LIZJ(), f);
    }

    public static final float LJI(int i) {
        return UIUtils.dip2Px(C1740710vI2.LIZJ(), i);
    }

    public static final int LJII(float f) {
        return (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), f);
    }

    public static final int LJIIIIZZ(int i) {
        return (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), i);
    }

    public static final int dp2px(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final float LIZIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static final int LIZJ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
