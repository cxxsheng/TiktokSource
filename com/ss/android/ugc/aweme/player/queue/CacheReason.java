package com.ss.android.ugc.aweme.player.queue;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CacheReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheReason[] $VALUES;
    public static final CacheReason CACHE_ENOUGH;
    public static final CacheReason CACHE_FULLY;
    public static final CacheReason CACHE_LEGACY;
    public static final CacheReason CACHE_LUNA_BASIC;
    public final String msg;
    public final int reason;

    public static EnumEntries<CacheReason> getEntries() {
        return $ENTRIES;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getReason() {
        return this.reason;
    }

    public static CacheReason[] values() {
        return (CacheReason[]) $VALUES.clone();
    }

    static {
        CacheReason cacheReason = new CacheReason("CACHE_LEGACY", 0, "use_cache_legacy", 0);
        CACHE_LEGACY = cacheReason;
        CacheReason cacheReason2 = new CacheReason("CACHE_FULLY", 1, "use_cache_fully", 1);
        CACHE_FULLY = cacheReason2;
        CacheReason cacheReason3 = new CacheReason("CACHE_ENOUGH", 2, "use_cache_enough", 2);
        CACHE_ENOUGH = cacheReason3;
        CacheReason cacheReason4 = new CacheReason("CACHE_LUNA_BASIC", 3, "cache_luna_basic", 3);
        CACHE_LUNA_BASIC = cacheReason4;
        CacheReason[] cacheReasonArr = {cacheReason, cacheReason2, cacheReason3, cacheReason4};
        $VALUES = cacheReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheReasonArr);
    }

    public static CacheReason valueOf(String str) {
        return (CacheReason) Enum.valueOf(CacheReason.class, str);
    }

    public CacheReason(String str, int i, String str2, int i2) {
        this.msg = str2;
        this.reason = i2;
    }
}
