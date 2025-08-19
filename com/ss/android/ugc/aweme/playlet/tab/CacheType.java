package com.ss.android.ugc.aweme.playlet.tab;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class CacheType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheType[] $VALUES;
    public static final CacheType CROSS_TAB_CACHE;
    public static final CacheType NONE;
    public static final CacheType OFFLINE;
    public static final CacheType PRELOAD;
    public final String value;

    public static EnumEntries<CacheType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CacheType[] values() {
        return (CacheType[]) $VALUES.clone();
    }

    static {
        CacheType cacheType = new CacheType("NONE", 0, "");
        NONE = cacheType;
        CacheType cacheType2 = new CacheType("PRELOAD", 1, "preload");
        PRELOAD = cacheType2;
        CacheType cacheType3 = new CacheType("OFFLINE", 2, BuiltinFetcher.BUILTIN_DIR);
        OFFLINE = cacheType3;
        CacheType cacheType4 = new CacheType("CROSS_TAB_CACHE", 3, "cross_tab_cache");
        CROSS_TAB_CACHE = cacheType4;
        CacheType[] cacheTypeArr = {cacheType, cacheType2, cacheType3, cacheType4};
        $VALUES = cacheTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheTypeArr);
    }

    public static CacheType valueOf(String str) {
        return (CacheType) Enum.valueOf(CacheType.class, str);
    }

    public CacheType(String str, int i, String str2) {
        this.value = str2;
    }
}
