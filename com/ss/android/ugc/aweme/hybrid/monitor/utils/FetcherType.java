package com.ss.android.ugc.aweme.hybrid.monitor.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FetcherType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetcherType[] $VALUES;
    public static final FetcherType H5_RESOURCE_TIMING;
    public static final FetcherType H5_TIMING;
    public static final FetcherType RN_TIMING;

    public static EnumEntries<FetcherType> getEntries() {
        return $ENTRIES;
    }

    public static FetcherType[] values() {
        return (FetcherType[]) $VALUES.clone();
    }

    static {
        FetcherType fetcherType = new FetcherType("RN_TIMING", 0);
        RN_TIMING = fetcherType;
        FetcherType fetcherType2 = new FetcherType("H5_TIMING", 1);
        H5_TIMING = fetcherType2;
        FetcherType fetcherType3 = new FetcherType("H5_RESOURCE_TIMING", 2);
        H5_RESOURCE_TIMING = fetcherType3;
        FetcherType[] fetcherTypeArr = {fetcherType, fetcherType2, fetcherType3};
        $VALUES = fetcherTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetcherTypeArr);
    }

    public static FetcherType valueOf(String str) {
        return (FetcherType) Enum.valueOf(FetcherType.class, str);
    }

    public FetcherType(String str, int i) {
    }
}
