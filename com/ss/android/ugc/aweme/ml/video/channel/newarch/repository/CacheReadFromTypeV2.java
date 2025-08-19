package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CacheReadFromTypeV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheReadFromTypeV2[] $VALUES;
    public static final CacheReadFromTypeV2 CACHE_FOR_SHOW;
    public static final CacheReadFromTypeV2 PRELOAD_TASK;

    public static EnumEntries<CacheReadFromTypeV2> getEntries() {
        return $ENTRIES;
    }

    public static CacheReadFromTypeV2[] values() {
        return (CacheReadFromTypeV2[]) $VALUES.clone();
    }

    static {
        CacheReadFromTypeV2 cacheReadFromTypeV2 = new CacheReadFromTypeV2("PRELOAD_TASK", 0);
        PRELOAD_TASK = cacheReadFromTypeV2;
        CacheReadFromTypeV2 cacheReadFromTypeV22 = new CacheReadFromTypeV2("CACHE_FOR_SHOW", 1);
        CACHE_FOR_SHOW = cacheReadFromTypeV22;
        CacheReadFromTypeV2[] cacheReadFromTypeV2Arr = {cacheReadFromTypeV2, cacheReadFromTypeV22};
        $VALUES = cacheReadFromTypeV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheReadFromTypeV2Arr);
    }

    public static CacheReadFromTypeV2 valueOf(String str) {
        return (CacheReadFromTypeV2) Enum.valueOf(CacheReadFromTypeV2.class, str);
    }

    public CacheReadFromTypeV2(String str, int i) {
    }
}
