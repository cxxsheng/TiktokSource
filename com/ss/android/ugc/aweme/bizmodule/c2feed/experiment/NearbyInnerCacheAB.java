package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_inner_cache_settings")
/* loaded from: classes17.dex */
public final class NearbyInnerCacheAB {

    @Group(isDefault = true, value = "线上，没有缓存")
    public static final NearbyInnerCacheConfig LIZ = new NearbyInnerCacheConfig(0, 2, 1, 1200000);
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(311));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(312));
    }
}
