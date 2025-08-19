package com.bytedance.android.shopping.feed.repository.api;

import X.C0D2W;
import X.C0D2Y;
import X.C0DCA;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RequestCacheStorage {
    public static final long LIZ = C0DCA.LJI();
    public static final ConcurrentHashMap<String, CacheHolder<?, ?>> LIZIZ = new ConcurrentHashMap<>();

    public static final class CacheHolder<REQUEST, RESPONSE> {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((CacheHolder) this, 572));
        public final ConcurrentHashMap<String, C0D2W<RESPONSE>> LIZIZ = new ConcurrentHashMap<>();
        public SoftReference<C0D2Y<REQUEST>> LIZJ;
    }

    public static CacheHolder LIZ(Class reqClazz, Class responseClazz) {
        Intrinsics.checkNotNullParameter(reqClazz, "reqClazz");
        Intrinsics.checkNotNullParameter(responseClazz, "responseClazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(reqClazz.getCanonicalName());
        sb.append('_');
        sb.append(responseClazz.getCanonicalName());
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, CacheHolder<?, ?>> concurrentHashMap = LIZIZ;
        CacheHolder<?, ?> cacheHolder = concurrentHashMap.get(strRelease);
        if (cacheHolder == null) {
            CacheHolder<?, ?> cacheHolder2 = new CacheHolder<>();
            concurrentHashMap.put(strRelease, cacheHolder2);
            return cacheHolder2;
        }
        return cacheHolder;
    }
}
