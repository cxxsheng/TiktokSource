package com.bytedance.im.core.model.cache;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CacheUseDatas<K> {
    public final ConcurrentHashMap<K, CacheUseData> LIZ = new ConcurrentHashMap<>();

    public final Map<String, String> LIZIZ() {
        int size = this.LIZ.size();
        Set<Map.Entry<K, CacheUseData>> setEntrySet = this.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        int i = UserPublishActiveness.INVALID_VALUE;
        long j = Long.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        long j2 = 0;
        long j3 = 0;
        int i8 = UserPublishActiveness.INVALID_VALUE;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((CacheUseData) entry.getValue()).LIZLLL > 0) {
                i3++;
            }
            i4 += ((CacheUseData) entry.getValue()).LIZLLL;
            if (((CacheUseData) entry.getValue()).LIZLLL > i5) {
                i5 = ((CacheUseData) entry.getValue()).LIZLLL;
            }
            if (((CacheUseData) entry.getValue()).LIZLLL < i) {
                i = ((CacheUseData) entry.getValue()).LIZLLL;
            }
            j3 += ((CacheUseData) entry.getValue()).LJ;
            if (((CacheUseData) entry.getValue()).LJ > j2) {
                j2 = ((CacheUseData) entry.getValue()).LJ;
            }
            if (((CacheUseData) entry.getValue()).LJ < j) {
                j = ((CacheUseData) entry.getValue()).LJ;
            }
            if (((CacheUseData) entry.getValue()).LIZIZ > 0) {
                i6++;
            }
            i7 += ((CacheUseData) entry.getValue()).LIZIZ;
            if (((CacheUseData) entry.getValue()).LIZIZ > i2) {
                i2 = ((CacheUseData) entry.getValue()).LIZIZ;
            }
            if (((CacheUseData) entry.getValue()).LIZIZ < i8) {
                i8 = ((CacheUseData) entry.getValue()).LIZIZ;
            }
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("size", String.valueOf(size)), TuplesKt.to("user_size", String.valueOf(i3)), TuplesKt.to("access_size", String.valueOf(i4)), TuplesKt.to("max_access_size", String.valueOf(i5)), TuplesKt.to("min_access_size", String.valueOf(i)), TuplesKt.to("access_time_total", String.valueOf(j3)), TuplesKt.to("max_access_time", String.valueOf(j2)), TuplesKt.to("min_access_time", String.valueOf(j)), TuplesKt.to("user_update_size", String.valueOf(i6)), TuplesKt.to("update_size", String.valueOf(i7)), TuplesKt.to("max_update_size", String.valueOf(i2)), TuplesKt.to("min_update_size", String.valueOf(i8)));
    }

    public final void LIZ(K k) {
        if (k == null) {
            return;
        }
        CacheUseData cacheUseData = this.LIZ.get(k);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cacheUseData != null) {
            if (cacheUseData.LIZJ == -1) {
                cacheUseData.LJ = jCurrentTimeMillis - cacheUseData.LIZ;
            }
            cacheUseData.LIZJ = jCurrentTimeMillis;
            cacheUseData.LIZLLL++;
        }
    }

    public final void LIZJ(K k) {
        if (k == null) {
            return;
        }
        if (this.LIZ.containsKey(k)) {
            CacheUseData cacheUseData = this.LIZ.get(k);
            if (cacheUseData != null) {
                System.currentTimeMillis();
                cacheUseData.LIZIZ++;
                return;
            }
            return;
        }
        this.LIZ.put(k, new CacheUseData());
    }
}
