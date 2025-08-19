package com.ss.android.ugc.playerkit.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ExCacheDir {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExCacheDir[] $VALUES;
    public static final ExCacheDir ColdStartCache;
    public static final ExCacheDir FeedColdCache;
    public static final ExCacheDir FixedListCache;
    public static final ExCacheDir GHouse;
    public static final ExCacheDir Normal;
    public static final ExCacheDir OfflineActiveMode;
    public static final ExCacheDir OfflineMode;
    public final String cacheDir;
    public final long sizeMB;

    public static EnumEntries<ExCacheDir> getEntries() {
        return $ENTRIES;
    }

    public final String getCacheDir() {
        return this.cacheDir;
    }

    public final long getSizeMB() {
        return this.sizeMB;
    }

    public static ExCacheDir[] values() {
        return (ExCacheDir[]) $VALUES.clone();
    }

    static {
        ExCacheDir exCacheDir = new ExCacheDir("FixedListCache", 0, "fixed-list-cache", 50L);
        FixedListCache = exCacheDir;
        ExCacheDir exCacheDir2 = new ExCacheDir("Normal", 1, null, -1L);
        Normal = exCacheDir2;
        ExCacheDir exCacheDir3 = new ExCacheDir("GHouse", 2, "g-house", 100L);
        GHouse = exCacheDir3;
        ExCacheDir exCacheDir4 = new ExCacheDir("OfflineMode", 3, "offline-mode", 2000L);
        OfflineMode = exCacheDir4;
        ExCacheDir exCacheDir5 = new ExCacheDir("OfflineActiveMode", 4, "offline-active-mode", 50000L);
        OfflineActiveMode = exCacheDir5;
        ExCacheDir exCacheDir6 = new ExCacheDir("FeedColdCache", 5, "feed-cold-cache", 30L);
        FeedColdCache = exCacheDir6;
        ExCacheDir exCacheDir7 = new ExCacheDir("ColdStartCache", 6, "cold-start-cache", 100L);
        ColdStartCache = exCacheDir7;
        ExCacheDir[] exCacheDirArr = {exCacheDir, exCacheDir2, exCacheDir3, exCacheDir4, exCacheDir5, exCacheDir6, exCacheDir7};
        $VALUES = exCacheDirArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exCacheDirArr);
    }

    public static ExCacheDir valueOf(String str) {
        return (ExCacheDir) Enum.valueOf(ExCacheDir.class, str);
    }

    public ExCacheDir(String str, int i, String str2, long j) {
        this.cacheDir = str2;
        this.sizeMB = j;
    }
}
