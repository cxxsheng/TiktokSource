package com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.data;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadAutoPlayKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(385));

    public static boolean LIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Keva) value).getBoolean(key, z);
    }

    public static void LIZIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeBoolean(key, z);
    }
}
