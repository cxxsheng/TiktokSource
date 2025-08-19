package com.facebook.cache.disk;

import X.C1352580lC1;
import X.InterfaceC1891090zCa;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.cache.common.CacheKey;
import java.util.Map;

/* loaded from: classes32.dex */
public interface FileCache {
    void clearAll();

    void clearByPercentage(Double d);

    void clearByTimestamp(long j);

    long clearOldEntries(long j);

    long getCount();

    C1352580lC1 getDumpInfo();

    BinaryResource getResource(CacheKey cacheKey);

    Map<String, String> getResourceConfig(CacheKey cacheKey);

    long getSize();

    boolean hasKey(CacheKey cacheKey);

    boolean hasKeySync(CacheKey cacheKey);

    BinaryResource insert(CacheKey cacheKey, InterfaceC1891090zCa interfaceC1891090zCa);

    boolean isEnabled();

    boolean probe(CacheKey cacheKey);

    void remove(CacheKey cacheKey);

    /* synthetic */ void trimToMinimum();

    /* synthetic */ void trimToNothing();
}
