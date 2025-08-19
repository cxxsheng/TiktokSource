package com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DataChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataChangeType[] $VALUES;
    public static final DataChangeType ADD;
    public static final DataChangeType REMOVE;

    public static EnumEntries<DataChangeType> getEntries() {
        return $ENTRIES;
    }

    public static DataChangeType[] values() {
        return (DataChangeType[]) $VALUES.clone();
    }

    static {
        DataChangeType dataChangeType = new DataChangeType("ADD", 0);
        ADD = dataChangeType;
        DataChangeType dataChangeType2 = new DataChangeType("REMOVE", 1);
        REMOVE = dataChangeType2;
        DataChangeType[] dataChangeTypeArr = {dataChangeType, dataChangeType2};
        $VALUES = dataChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataChangeTypeArr);
    }

    public static DataChangeType valueOf(String str) {
        return (DataChangeType) Enum.valueOf(DataChangeType.class, str);
    }

    public DataChangeType(String str, int i) {
    }
}
