package com.bytedance.android.monitorV2;

import X.C2338481GYx;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RegexMatcher {
    public static final RegexMatcher INSTANCE = new RegexMatcher();
    public static final LruCache<String, String> lruCache;
    public static final int maxMemory;

    public final void clearCache() {
        lruCache.evictAll();
    }

    static {
        int iMaxMemory = ((int) Runtime.getRuntime().maxMemory()) / 1024;
        maxMemory = iMaxMemory;
        final int i = iMaxMemory / 8;
        lruCache = new LruCache<String, String>(i) { // from class: X.14UJ
            @Override // android.util.LruCache
            public final int sizeOf(String str, String str2) {
                String str3 = str;
                String str4 = str2;
                int length = 0;
                if (str3 == null) {
                    return 0;
                }
                int length2 = str3.length();
                if (str4 != null) {
                    length = str4.length();
                }
                return length + length2;
            }
        };
    }

    public final C2338481GYx matchBidInner(String url, List<? extends C2338481GYx> regexList) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(regexList, "regexList");
        for (C2338481GYx c2338481GYx : regexList) {
            if (c2338481GYx.LIZJ().containsMatchIn(url)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2338481GYx.LIZJ());
                sb.append(" match ");
                sb.append(c2338481GYx.a);
                System.out.print((Object) StringBuilderCache.release(sb));
                return c2338481GYx;
            }
        }
        return null;
    }

    private final void reportRegexCost(boolean z, String str, long j) {
        InternalWatcher.LIZ(null, "regex_perf", MapsKt__MapsKt.mapOf(TuplesKt.to("url", str), TuplesKt.to("hit_cache", String.valueOf(z))), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("regex_match_time", Long.valueOf(System.currentTimeMillis() - j))));
    }

    public final String matchBid(String url, List<? extends C2338481GYx> list, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(url, "url");
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str = "";
        if (z2) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LruCache<String, String> lruCache2 = lruCache;
        String str2 = lruCache2.get(url);
        if (str2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit cache: ");
            sb.append(str2);
            System.out.println((Object) StringBuilderCache.release(sb));
            reportRegexCost(true, url, jCurrentTimeMillis);
            return str2;
        }
        if (!z) {
            return "";
        }
        C2338481GYx c2338481GYxMatchBidInner = matchBidInner(url, list);
        if (c2338481GYxMatchBidInner != null) {
            str = c2338481GYxMatchBidInner.a;
        }
        lruCache2.put(url, str);
        reportRegexCost(false, url, jCurrentTimeMillis);
        return str;
    }
}
