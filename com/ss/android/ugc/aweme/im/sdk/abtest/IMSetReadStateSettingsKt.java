package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.common.cache.CacheBuilder;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class IMSetReadStateSettingsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(232));
    public static final ConcurrentMap<Long, List<Long>> LIZIZ;

    static {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(IMSetReadStateSettings.LIZ().LJFF());
        LIZIZ = cacheBuilderNewBuilder.build().asMap();
    }
}
