package com.bytedance.android.shopping.inflow.common.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStatus[] $VALUES;
    public static final LoadStatus FINISH_EMPTY;
    public static final LoadStatus FINISH_ERROR;
    public static final LoadStatus FINISH_HAS_MORE;
    public static final LoadStatus FINISH_NO_MORE;
    public static final LoadStatus IDLE;
    public static final LoadStatus LOADING;
    public static final LoadStatus SUCCESS;

    public static EnumEntries<LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    static {
        LoadStatus loadStatus = new LoadStatus("IDLE", 0);
        IDLE = loadStatus;
        LoadStatus loadStatus2 = new LoadStatus("LOADING", 1);
        LOADING = loadStatus2;
        LoadStatus loadStatus3 = new LoadStatus("SUCCESS", 2);
        SUCCESS = loadStatus3;
        LoadStatus loadStatus4 = new LoadStatus("FINISH_ERROR", 3);
        FINISH_ERROR = loadStatus4;
        LoadStatus loadStatus5 = new LoadStatus("FINISH_EMPTY", 4);
        FINISH_EMPTY = loadStatus5;
        LoadStatus loadStatus6 = new LoadStatus("FINISH_NO_MORE", 5);
        FINISH_NO_MORE = loadStatus6;
        LoadStatus loadStatus7 = new LoadStatus("FINISH_HAS_MORE", 6);
        FINISH_HAS_MORE = loadStatus7;
        LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5, loadStatus6, loadStatus7};
        $VALUES = loadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
    }

    public static LoadStatus valueOf(String str) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
    }

    public LoadStatus(String str, int i) {
    }
}
