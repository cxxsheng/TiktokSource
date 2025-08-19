package com.ss.android.ugc.aweme.commercialize.ab;

import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("enable_loki_region_cache")
/* loaded from: classes2.dex */
public final class EnableLokiRegionCacheAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(175));
    public static String LIZIZ;

    @JvmStatic
    public static final String LIZ(Function0<String> fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (((Number) LIZ.getValue()).intValue() == 1) {
            if (TextUtils.isEmpty(LIZIZ)) {
                LIZIZ = fallback.invoke();
            }
            String str = LIZIZ;
            if (str == null) {
                return fallback.invoke();
            }
            return str;
        }
        return fallback.invoke();
    }
}
