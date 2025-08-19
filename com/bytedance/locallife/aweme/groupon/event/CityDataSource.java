package com.bytedance.locallife.aweme.groupon.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CityDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CityDataSource[] $VALUES;
    public static final CityDataSource FEED_DATA;
    public static final CityDataSource NO_LOGIN_SAME_CITY_DATA;

    public static EnumEntries<CityDataSource> getEntries() {
        return $ENTRIES;
    }

    public static CityDataSource[] values() {
        return (CityDataSource[]) $VALUES.clone();
    }

    static {
        CityDataSource cityDataSource = new CityDataSource("FEED_DATA", 0);
        FEED_DATA = cityDataSource;
        CityDataSource cityDataSource2 = new CityDataSource("NO_LOGIN_SAME_CITY_DATA", 1);
        NO_LOGIN_SAME_CITY_DATA = cityDataSource2;
        CityDataSource[] cityDataSourceArr = {cityDataSource, cityDataSource2};
        $VALUES = cityDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cityDataSourceArr);
    }

    public static CityDataSource valueOf(String str) {
        return (CityDataSource) Enum.valueOf(CityDataSource.class, str);
    }

    public CityDataSource(String str, int i) {
    }
}
