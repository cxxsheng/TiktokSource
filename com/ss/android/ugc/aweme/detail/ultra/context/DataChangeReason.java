package com.ss.android.ugc.aweme.detail.ultra.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DataChangeReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataChangeReason[] $VALUES;
    public static final DataChangeReason INIT;
    public static final DataChangeReason LOAD_LATEST_AUTO;
    public static final DataChangeReason LOAD_LATEST_MANUAL;
    public static final DataChangeReason LOAD_MORE_AUTO;
    public static final DataChangeReason LOAD_MORE_MANUAL;
    public static final DataChangeReason REFRESH;
    public static final DataChangeReason UPDATE;

    public static EnumEntries<DataChangeReason> getEntries() {
        return $ENTRIES;
    }

    public static DataChangeReason[] values() {
        return (DataChangeReason[]) $VALUES.clone();
    }

    static {
        DataChangeReason dataChangeReason = new DataChangeReason("INIT", 0);
        INIT = dataChangeReason;
        DataChangeReason dataChangeReason2 = new DataChangeReason("REFRESH", 1);
        REFRESH = dataChangeReason2;
        DataChangeReason dataChangeReason3 = new DataChangeReason("LOAD_MORE_AUTO", 2);
        LOAD_MORE_AUTO = dataChangeReason3;
        DataChangeReason dataChangeReason4 = new DataChangeReason("LOAD_MORE_MANUAL", 3);
        LOAD_MORE_MANUAL = dataChangeReason4;
        DataChangeReason dataChangeReason5 = new DataChangeReason("LOAD_LATEST_AUTO", 4);
        LOAD_LATEST_AUTO = dataChangeReason5;
        DataChangeReason dataChangeReason6 = new DataChangeReason("LOAD_LATEST_MANUAL", 5);
        LOAD_LATEST_MANUAL = dataChangeReason6;
        DataChangeReason dataChangeReason7 = new DataChangeReason("UPDATE", 6);
        UPDATE = dataChangeReason7;
        DataChangeReason[] dataChangeReasonArr = {dataChangeReason, dataChangeReason2, dataChangeReason3, dataChangeReason4, dataChangeReason5, dataChangeReason6, dataChangeReason7};
        $VALUES = dataChangeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataChangeReasonArr);
    }

    public static DataChangeReason valueOf(String str) {
        return (DataChangeReason) Enum.valueOf(DataChangeReason.class, str);
    }

    public DataChangeReason(String str, int i) {
    }
}
