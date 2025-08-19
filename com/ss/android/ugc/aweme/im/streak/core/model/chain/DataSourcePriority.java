package com.ss.android.ugc.aweme.im.streak.core.model.chain;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class DataSourcePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataSourcePriority[] $VALUES;
    public static final DataSourcePriority EXT_DATA_SOURCE;
    public static final DataSourcePriority FAKE_DATA_SOURCE;
    public final int priority;

    public static EnumEntries<DataSourcePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static DataSourcePriority[] values() {
        return (DataSourcePriority[]) $VALUES.clone();
    }

    static {
        DataSourcePriority dataSourcePriority = new DataSourcePriority("EXT_DATA_SOURCE", 0, 1);
        EXT_DATA_SOURCE = dataSourcePriority;
        DataSourcePriority dataSourcePriority2 = new DataSourcePriority("FAKE_DATA_SOURCE", 1, 2);
        FAKE_DATA_SOURCE = dataSourcePriority2;
        DataSourcePriority[] dataSourcePriorityArr = {dataSourcePriority, dataSourcePriority2};
        $VALUES = dataSourcePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataSourcePriorityArr);
    }

    public static DataSourcePriority valueOf(String str) {
        return (DataSourcePriority) Enum.valueOf(DataSourcePriority.class, str);
    }

    public DataSourcePriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
