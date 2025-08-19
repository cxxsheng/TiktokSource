package com.bytedance.android.shopping.store.mall.follows.apidata;

import X.C0NKG;
import X.C0NKH;
import X.C0NL9;
import X.C337620D5h;
import Y.AFunctionS447S0100000_14;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.internal.observers.FutureObserver;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS42S0100100_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FollowStoreApiDataManager {
    public final C0NL9 LIZ;
    public final FollowStoreApiDataCacheKey LIZIZ;
    public FutureObserver<FollowStoreResponse> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECUserService.INSTANCE.getCurrentUserId());
        sb.append('_');
        sb.append(this.LIZIZ.getNativeData());
        return StringBuilderCache.release(sb);
    }

    public FollowStoreApiDataManager(C0NL9 c0nl9, FollowStoreApiDataCacheKey cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.LIZ = c0nl9;
        this.LIZIZ = cacheKey;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(418));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 474));
    }

    public final Observable<FollowStoreResponse> LIZIZ(long j, HashMap<String, Object> map) {
        Observable<FollowStoreResponse> followTabFeed;
        FollowStoreApi.LIZ.getClass();
        FollowStoreApi followStoreApi = C0NKG.LIZIZ;
        if (followStoreApi != null && (followTabFeed = followStoreApi.getFollowTabFeed(Long.valueOf(j), map)) != null) {
            return followTabFeed.map(new AFunctionS447S0100000_14(new ALambdaS42S0100100_14(j, this, 4), 7));
        }
        return null;
    }

    public final boolean LIZ(C0NKH c0nkh, Long l) {
        long jLJIJJLI;
        Long l2;
        if (l != null) {
            jLJIJJLI = l.longValue();
        } else {
            String key = this.LIZIZ.getNativeTime();
            Intrinsics.checkNotNullParameter(key, "key");
            jLJIJJLI = C337620D5h.LJIJJLI(0L, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("follow_store", 1).getString(key, null));
        }
        if (c0nkh != null) {
            if (c0nkh.LIZJ() != null && jLJIJJLI < c0nkh.LIZJ().longValue()) {
                return false;
            }
            long jLJIJJLI2 = C337620D5h.LJIJJLI(0L, ECAppInfoService.INSTANCE.getAppVersion());
            if (c0nkh.LIZ() != null && jLJIJJLI2 < c0nkh.LIZ().intValue()) {
                return false;
            }
            if (c0nkh.LIZIZ() != null && (l2 = (Long) this.LJ.getValue()) != null && l2.longValue() < c0nkh.LIZIZ().intValue()) {
                return false;
            }
        }
        return true;
    }
}
