package com.ss.android.ugc.playerkit.cache;

import X.C13QJ;
import X.C13QM;
import X.InterfaceC20045313Om;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.util.DebugUtils;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DebugWrapper implements ICacheManager {
    public final ICacheManager LIZIZ;

    public DebugWrapper() {
        CacheManagerV2 delegate = CacheManagerV2.LIZIZ;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZIZ = delegate;
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final void LJ(InterfaceC20045313Om<String, C13QM> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        this.LIZIZ.LJ(func);
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final void LIZJ(SimVideoUrlModel simVideoUrlModel) {
        DebugUtils.INSTANCE.exec("CacheManagerV2", "removeCacheInfo", new ALambdaS565S0200000_40(this, simVideoUrlModel, 54));
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final C13QJ LIZIZ(String str) {
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheInfoFromMemoryForVideo: ");
        sb.append(str);
        return (C13QJ) debugUtils.exec("CacheManagerV2", StringBuilderCache.release(sb), new ALambdaS216S1100000_40(this, str, 23));
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final C13QJ LJFF(String str) {
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheInfoFromMemoryByCacheKey: ");
        sb.append(str);
        return (C13QJ) debugUtils.exec("CacheManagerV2", StringBuilderCache.release(sb), new ALambdaS216S1100000_40(this, str, 22));
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final C13QJ LIZLLL(SimVideoUrlModel simVideoUrlModel, ICacheManager.CacheMode cacheMode) {
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        return (C13QJ) DebugUtils.INSTANCE.exec("CacheManagerV2", "getCacheInfo", new ALambdaS314S0300000_40(this, simVideoUrlModel, cacheMode, 13));
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final void LIZ(String str, long j, long j2, ICacheManager.CacheFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZIZ.LIZ(str, j, j2, from);
    }
}
