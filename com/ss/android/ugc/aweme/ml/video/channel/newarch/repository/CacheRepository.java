package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C21331418Td;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class CacheRepository {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(373));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(374));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(375));

    public static BaseCacheRepository LIZ() {
        return (BaseCacheRepository) LIZ.getValue();
    }

    public static void LIZIZ(CacheReadFromTypeV2 cacheReadFromTypeV2) {
        Intrinsics.checkNotNullParameter(cacheReadFromTypeV2, "cacheReadFromTypeV2");
        BaseCacheRepository baseCacheRepositoryLIZ = LIZ();
        baseCacheRepositoryLIZ.getClass();
        if (baseCacheRepositoryLIZ.LJ != null) {
            C21331418Td.LIZIZ("getLastResponseTask is not null");
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new BaseCacheRepository$getLastResponsePreload$1(baseCacheRepositoryLIZ, cacheReadFromTypeV2, null), 3, null);
        }
    }
}
