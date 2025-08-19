package com.bytedance.bdp.bdpbase.util;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DuxUnitExtensionKt {
    public static final /* synthetic */ <T extends Number> int getDp(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final /* synthetic */ <T extends Number> float getDpFloat(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return TypedValue.applyDimension(1, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final /* synthetic */ <T extends Number> int getSp(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final /* synthetic */ <T extends Number> float getSpFloat(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return TypedValue.applyDimension(2, t2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }
}
