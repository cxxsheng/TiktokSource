package com.ss.android.ugc.aweme.im.incentive_chat.api.group;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class DataUpdateSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataUpdateSource[] $VALUES;
    public static final DataUpdateSource DB;
    public static final DataUpdateSource EXT;
    public static final DataUpdateSource MEMORY;
    public static final DataUpdateSource NET;
    public final int source;

    public static EnumEntries<DataUpdateSource> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static DataUpdateSource[] values() {
        return (DataUpdateSource[]) $VALUES.clone();
    }

    static {
        DataUpdateSource dataUpdateSource = new DataUpdateSource("MEMORY", 0, 0);
        MEMORY = dataUpdateSource;
        DataUpdateSource dataUpdateSource2 = new DataUpdateSource("DB", 1, 1);
        DB = dataUpdateSource2;
        DataUpdateSource dataUpdateSource3 = new DataUpdateSource("EXT", 2, 2);
        EXT = dataUpdateSource3;
        DataUpdateSource dataUpdateSource4 = new DataUpdateSource("NET", 3, 3);
        NET = dataUpdateSource4;
        DataUpdateSource[] dataUpdateSourceArr = {dataUpdateSource, dataUpdateSource2, dataUpdateSource3, dataUpdateSource4};
        $VALUES = dataUpdateSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataUpdateSourceArr);
    }

    public static DataUpdateSource valueOf(String str) {
        return (DataUpdateSource) Enum.valueOf(DataUpdateSource.class, str);
    }

    public DataUpdateSource(String str, int i, int i2) {
        this.source = i2;
    }
}
