package com.ss.android.ugc.aweme.ml.video.channel.repository.cache;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CacheReadFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheReadFromType[] $VALUES;
    public static final CacheReadFromType CACHE_FOR_SHOW;
    public static final CacheReadFromType PRELOAD_TASK;

    public static EnumEntries<CacheReadFromType> getEntries() {
        return $ENTRIES;
    }

    public static CacheReadFromType[] values() {
        return (CacheReadFromType[]) $VALUES.clone();
    }

    static {
        CacheReadFromType cacheReadFromType = new CacheReadFromType("PRELOAD_TASK", 0);
        PRELOAD_TASK = cacheReadFromType;
        CacheReadFromType cacheReadFromType2 = new CacheReadFromType("CACHE_FOR_SHOW", 1);
        CACHE_FOR_SHOW = cacheReadFromType2;
        CacheReadFromType[] cacheReadFromTypeArr = {cacheReadFromType, cacheReadFromType2};
        $VALUES = cacheReadFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheReadFromTypeArr);
    }

    public static CacheReadFromType valueOf(String str) {
        return (CacheReadFromType) Enum.valueOf(CacheReadFromType.class, str);
    }

    public CacheReadFromType(String str, int i) {
    }
}
