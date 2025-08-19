package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStatus[] $VALUES;
    public static final LoadStatus DEFAULT;
    public static final LoadStatus EMPTY;
    public static final LoadStatus FAILED;
    public static final LoadStatus LOADING;
    public static final LoadStatus LOADING_DELETE;
    public static final LoadStatus LOADING_DELETE_EMPTY;
    public static final LoadStatus LOADING_DELETE_FAILED;
    public static final LoadStatus LOADING_DELETE_SUCCESS;
    public static final LoadStatus LOADING_MORE;
    public static final LoadStatus LOADING_MORE_EMPTY;
    public static final LoadStatus LOADING_MORE_FAILED;
    public static final LoadStatus LOADING_MORE_SUCCESS;
    public static final LoadStatus SUCCESS;
    public final int status;

    public static EnumEntries<LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    static {
        LoadStatus loadStatus = new LoadStatus("LOADING", 0, 0);
        LOADING = loadStatus;
        LoadStatus loadStatus2 = new LoadStatus("EMPTY", 1, 1);
        EMPTY = loadStatus2;
        LoadStatus loadStatus3 = new LoadStatus("FAILED", 2, 2);
        FAILED = loadStatus3;
        LoadStatus loadStatus4 = new LoadStatus("SUCCESS", 3, 3);
        SUCCESS = loadStatus4;
        LoadStatus loadStatus5 = new LoadStatus("LOADING_MORE", 4, 4);
        LOADING_MORE = loadStatus5;
        LoadStatus loadStatus6 = new LoadStatus("LOADING_MORE_EMPTY", 5, 5);
        LOADING_MORE_EMPTY = loadStatus6;
        LoadStatus loadStatus7 = new LoadStatus("LOADING_MORE_FAILED", 6, 6);
        LOADING_MORE_FAILED = loadStatus7;
        LoadStatus loadStatus8 = new LoadStatus("LOADING_MORE_SUCCESS", 7, 7);
        LOADING_MORE_SUCCESS = loadStatus8;
        LoadStatus loadStatus9 = new LoadStatus("LOADING_DELETE", 8, 8);
        LOADING_DELETE = loadStatus9;
        LoadStatus loadStatus10 = new LoadStatus("LOADING_DELETE_EMPTY", 9, 9);
        LOADING_DELETE_EMPTY = loadStatus10;
        LoadStatus loadStatus11 = new LoadStatus("LOADING_DELETE_FAILED", 10, 10);
        LOADING_DELETE_FAILED = loadStatus11;
        LoadStatus loadStatus12 = new LoadStatus("LOADING_DELETE_SUCCESS", 11, 11);
        LOADING_DELETE_SUCCESS = loadStatus12;
        LoadStatus loadStatus13 = new LoadStatus("DEFAULT", 12, 12);
        DEFAULT = loadStatus13;
        LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5, loadStatus6, loadStatus7, loadStatus8, loadStatus9, loadStatus10, loadStatus11, loadStatus12, loadStatus13};
        $VALUES = loadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
    }

    public static LoadStatus valueOf(String str) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
    }

    public LoadStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
