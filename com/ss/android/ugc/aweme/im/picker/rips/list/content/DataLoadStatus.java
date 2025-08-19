package com.ss.android.ugc.aweme.im.picker.rips.list.content;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DataLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataLoadStatus[] $VALUES;
    public static final DataLoadStatus LOADING_FIRST_PAGE;
    public static final DataLoadStatus LOADING_MORE;
    public static final DataLoadStatus LOAD_FIRST_PAGE_ERROR;
    public static final DataLoadStatus LOAD_FIRST_PAGE_FINISH;
    public static final DataLoadStatus LOAD_MORE_ERROR;
    public static final DataLoadStatus LOAD_MORE_FINISH;

    public static EnumEntries<DataLoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static DataLoadStatus[] values() {
        return (DataLoadStatus[]) $VALUES.clone();
    }

    static {
        DataLoadStatus dataLoadStatus = new DataLoadStatus("LOADING_FIRST_PAGE", 0);
        LOADING_FIRST_PAGE = dataLoadStatus;
        DataLoadStatus dataLoadStatus2 = new DataLoadStatus("LOAD_FIRST_PAGE_ERROR", 1);
        LOAD_FIRST_PAGE_ERROR = dataLoadStatus2;
        DataLoadStatus dataLoadStatus3 = new DataLoadStatus("LOAD_FIRST_PAGE_FINISH", 2);
        LOAD_FIRST_PAGE_FINISH = dataLoadStatus3;
        DataLoadStatus dataLoadStatus4 = new DataLoadStatus("LOADING_MORE", 3);
        LOADING_MORE = dataLoadStatus4;
        DataLoadStatus dataLoadStatus5 = new DataLoadStatus("LOAD_MORE_ERROR", 4);
        LOAD_MORE_ERROR = dataLoadStatus5;
        DataLoadStatus dataLoadStatus6 = new DataLoadStatus("LOAD_MORE_FINISH", 5);
        LOAD_MORE_FINISH = dataLoadStatus6;
        DataLoadStatus[] dataLoadStatusArr = {dataLoadStatus, dataLoadStatus2, dataLoadStatus3, dataLoadStatus4, dataLoadStatus5, dataLoadStatus6};
        $VALUES = dataLoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataLoadStatusArr);
    }

    public static DataLoadStatus valueOf(String str) {
        return (DataLoadStatus) Enum.valueOf(DataLoadStatus.class, str);
    }

    public DataLoadStatus(String str, int i) {
    }
}
