package com.ss.android.ugc.aweme.familiar.repetition.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FTCacheLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FTCacheLevel[] $VALUES;
    public static final FTCacheLevel BOTH_MEMORY_DISK;
    public static final FTCacheLevel ONLY_MEMORY;

    public static EnumEntries<FTCacheLevel> getEntries() {
        return $ENTRIES;
    }

    public static FTCacheLevel[] values() {
        return (FTCacheLevel[]) $VALUES.clone();
    }

    static {
        FTCacheLevel fTCacheLevel = new FTCacheLevel("ONLY_MEMORY", 0);
        ONLY_MEMORY = fTCacheLevel;
        FTCacheLevel fTCacheLevel2 = new FTCacheLevel("BOTH_MEMORY_DISK", 1);
        BOTH_MEMORY_DISK = fTCacheLevel2;
        FTCacheLevel[] fTCacheLevelArr = {fTCacheLevel, fTCacheLevel2};
        $VALUES = fTCacheLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fTCacheLevelArr);
    }

    public static FTCacheLevel valueOf(String str) {
        return (FTCacheLevel) Enum.valueOf(FTCacheLevel.class, str);
    }

    public FTCacheLevel(String str, int i) {
    }
}
