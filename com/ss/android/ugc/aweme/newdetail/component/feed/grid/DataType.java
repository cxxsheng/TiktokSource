package com.ss.android.ugc.aweme.newdetail.component.feed.grid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class DataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataType[] $VALUES;
    public static final DataType IMAGE;
    public static final DataType LIVE;
    public static final DataType VIDEO;

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    static {
        DataType dataType = new DataType("LIVE", 0);
        LIVE = dataType;
        DataType dataType2 = new DataType("IMAGE", 1);
        IMAGE = dataType2;
        DataType dataType3 = new DataType("VIDEO", 2);
        VIDEO = dataType3;
        DataType[] dataTypeArr = {dataType, dataType2, dataType3};
        $VALUES = dataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public DataType(String str, int i) {
    }
}
