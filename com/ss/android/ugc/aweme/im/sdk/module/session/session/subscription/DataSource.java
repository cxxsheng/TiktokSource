package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataSource[] $VALUES;
    public static final DataSource CACHE;
    public static final DataSource MOCK;
    public static final DataSource NETWORK;

    public static EnumEntries<DataSource> getEntries() {
        return $ENTRIES;
    }

    public static DataSource[] values() {
        return (DataSource[]) $VALUES.clone();
    }

    static {
        DataSource dataSource = new DataSource("MOCK", 0);
        MOCK = dataSource;
        DataSource dataSource2 = new DataSource("CACHE", 1);
        CACHE = dataSource2;
        DataSource dataSource3 = new DataSource("NETWORK", 2);
        NETWORK = dataSource3;
        DataSource[] dataSourceArr = {dataSource, dataSource2, dataSource3};
        $VALUES = dataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataSourceArr);
    }

    public static DataSource valueOf(String str) {
        return (DataSource) Enum.valueOf(DataSource.class, str);
    }

    public DataSource(String str, int i) {
    }
}
