package com.ss.android.ugc.aweme.feed.preload.refactor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CacheVideoMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheVideoMethod[] $VALUES;
    public static final CacheVideoMethod DOWNLOAD_VIDEO_URL;
    public static final CacheVideoMethod FROM_VIDEO_CACHE;

    public static EnumEntries<CacheVideoMethod> getEntries() {
        return $ENTRIES;
    }

    public static CacheVideoMethod[] values() {
        return (CacheVideoMethod[]) $VALUES.clone();
    }

    static {
        CacheVideoMethod cacheVideoMethod = new CacheVideoMethod("FROM_VIDEO_CACHE", 0);
        FROM_VIDEO_CACHE = cacheVideoMethod;
        CacheVideoMethod cacheVideoMethod2 = new CacheVideoMethod("DOWNLOAD_VIDEO_URL", 1);
        DOWNLOAD_VIDEO_URL = cacheVideoMethod2;
        CacheVideoMethod[] cacheVideoMethodArr = {cacheVideoMethod, cacheVideoMethod2};
        $VALUES = cacheVideoMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheVideoMethodArr);
    }

    public static CacheVideoMethod valueOf(String str) {
        return (CacheVideoMethod) Enum.valueOf(CacheVideoMethod.class, str);
    }

    public CacheVideoMethod(String str, int i) {
    }
}
