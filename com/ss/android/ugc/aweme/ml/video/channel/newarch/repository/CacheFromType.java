package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CacheFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheFromType[] $VALUES;
    public static final CacheFromType COLD_START;
    public static final CacheFromType FILTER_REPEAT;
    public static final CacheFromType FIRST_DATA;
    public static final CacheFromType LAST_FEED_UPDATE;
    public static final CacheFromType NEW_UPDATE;
    public static final CacheFromType UNCONSUMED;

    public static EnumEntries<CacheFromType> getEntries() {
        return $ENTRIES;
    }

    public static CacheFromType[] values() {
        return (CacheFromType[]) $VALUES.clone();
    }

    static {
        CacheFromType cacheFromType = new CacheFromType("UNCONSUMED", 0);
        UNCONSUMED = cacheFromType;
        CacheFromType cacheFromType2 = new CacheFromType("COLD_START", 1);
        COLD_START = cacheFromType2;
        CacheFromType cacheFromType3 = new CacheFromType("NEW_UPDATE", 2);
        NEW_UPDATE = cacheFromType3;
        CacheFromType cacheFromType4 = new CacheFromType("FILTER_REPEAT", 3);
        FILTER_REPEAT = cacheFromType4;
        CacheFromType cacheFromType5 = new CacheFromType("FIRST_DATA", 4);
        FIRST_DATA = cacheFromType5;
        CacheFromType cacheFromType6 = new CacheFromType("LAST_FEED_UPDATE", 5);
        LAST_FEED_UPDATE = cacheFromType6;
        CacheFromType[] cacheFromTypeArr = {cacheFromType, cacheFromType2, cacheFromType3, cacheFromType4, cacheFromType5, cacheFromType6};
        $VALUES = cacheFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheFromTypeArr);
    }

    public static CacheFromType valueOf(String str) {
        return (CacheFromType) Enum.valueOf(CacheFromType.class, str);
    }

    public CacheFromType(String str, int i) {
    }
}
