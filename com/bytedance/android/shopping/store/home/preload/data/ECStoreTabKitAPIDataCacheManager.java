package com.bytedance.android.shopping.store.home.preload.data;

import X.C337620D5h;
import X.C599570NWu;
import android.util.LruCache;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeInfoResponse;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECStoreTabKitAPIDataCacheManager {
    public static final Lazy<ECStoreTabKitAPIDataCacheManager> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS311S0000000_14.get$arr$(399));
    public final C599570NWu LIZ = new C599570NWu();
    public final LruCache<String, Triple<ECStoreHomeInfoResponse, Long, ShopAPIPreloadConfig>> LIZIZ = new LruCache<>(10);
    public final LruCache<String, Triple<ECShopHeadInfoBlock, Long, ShopAPIPreloadConfig>> LIZJ = new LruCache<>(10);
    public final LruCache<String, Triple<ECStoreHomeTabResponseTabkit, Long, ShopAPIPreloadConfig>> LIZLLL = new LruCache<>(10);

    public static boolean LIZ(long j, ShopAPIPreloadConfig shopAPIPreloadConfig) {
        if (j + (C337620D5h.LJFF(0, shopAPIPreloadConfig.getValidDur()) * 1000) >= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }
}
