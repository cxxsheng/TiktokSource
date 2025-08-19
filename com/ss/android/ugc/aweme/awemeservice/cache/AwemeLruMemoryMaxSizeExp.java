package com.ss.android.ugc.aweme.awemeservice.cache;

import X.C0G0D;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("aweme_memory_cache_max_size")
/* loaded from: classes.dex */
public final class AwemeLruMemoryMaxSizeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AwemeLruMemoryMaxSizeExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.awemeservice.cache.AwemeLruMemoryMaxSizeExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(C0G0D.LJI(Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_memory_cache_max_size", 31744, 100))), 10));
        }
    });
}
