package com.ss.android.ugc.aweme.bizmodule.diamond.cache.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CacheStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheStrategy[] $VALUES;
    public static final CacheStrategy NORMAL;
    public static final CacheStrategy STRICT;

    public static EnumEntries<CacheStrategy> getEntries() {
        return $ENTRIES;
    }

    public static CacheStrategy[] values() {
        return (CacheStrategy[]) $VALUES.clone();
    }

    static {
        CacheStrategy cacheStrategy = new CacheStrategy("NORMAL", 0);
        NORMAL = cacheStrategy;
        CacheStrategy cacheStrategy2 = new CacheStrategy("STRICT", 1);
        STRICT = cacheStrategy2;
        CacheStrategy[] cacheStrategyArr = {cacheStrategy, cacheStrategy2};
        $VALUES = cacheStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheStrategyArr);
    }

    public static CacheStrategy valueOf(String str) {
        return (CacheStrategy) Enum.valueOf(CacheStrategy.class, str);
    }

    public CacheStrategy(String str, int i) {
    }
}
