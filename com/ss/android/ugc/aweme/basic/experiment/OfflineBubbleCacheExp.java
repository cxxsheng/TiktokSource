package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_offline_bubble_cache_enable")
/* loaded from: classes17.dex */
public final class OfflineBubbleCacheExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(191));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
