package com.ss.android.ugc.aweme.im.business.readedpage.hades.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataType[] $VALUES;
    public static final DataType LIST;
    public static final DataType MAP;

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    static {
        DataType dataType = new DataType("LIST", 0);
        LIST = dataType;
        DataType dataType2 = new DataType("MAP", 1);
        MAP = dataType2;
        DataType[] dataTypeArr = {dataType, dataType2};
        $VALUES = dataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public DataType(String str, int i) {
    }
}
