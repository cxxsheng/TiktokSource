package com.ss.android.ugc.aweme.juggle.cache;

import X.InterfaceC2304251F1g;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseResultCacheService<Result> implements InterfaceC2304251F1g<Result> {
    public final BaseResultCacheService$resultCache$1 LIZ = new BaseResultCacheService$resultCache$1(this);

    @Override // X.InterfaceC2304251F1g
    public final Result LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (Result) this.LIZ.get((Object) key);
    }

    @Override // X.InterfaceC2304251F1g
    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, obj);
    }
}
