package com.ss.android.ugc.aweme.video.qos;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class QOSTokenConfig {
    public static final Lazy LIZ;
    public static String LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(276));
        LIZ = lazy;
        LIZIZ = "";
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String string = ((Keva) value).getString("qosServiceCredential", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZIZ = string;
    }
}
