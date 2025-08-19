package com.ss.android.ugc.aweme.enterprise.servicerating;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStatus[] $VALUES;
    public static final LoadStatus INITIAL;
    public static final LoadStatus LOAD_MORE_EMPTY;
    public static final LoadStatus LOAD_MORE_FAILED;
    public static final LoadStatus LOAD_MORE_FINISHED;
    public static final LoadStatus LOAD_MORE_LOADING;
    public static final LoadStatus LOAD_MORE_NO_MORE;
    public static final LoadStatus REFRESH_EMPTY;
    public static final LoadStatus REFRESH_FAILED;
    public static final LoadStatus REFRESH_HAS_MORE;
    public static final LoadStatus REFRESH_LOADING;
    public static final LoadStatus REFRESH_NO_MORE;

    public static EnumEntries<LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    static {
        LoadStatus loadStatus = new LoadStatus("INITIAL", 0);
        INITIAL = loadStatus;
        LoadStatus loadStatus2 = new LoadStatus("REFRESH_LOADING", 1);
        REFRESH_LOADING = loadStatus2;
        LoadStatus loadStatus3 = new LoadStatus("REFRESH_EMPTY", 2);
        REFRESH_EMPTY = loadStatus3;
        LoadStatus loadStatus4 = new LoadStatus("REFRESH_HAS_MORE", 3);
        REFRESH_HAS_MORE = loadStatus4;
        LoadStatus loadStatus5 = new LoadStatus("REFRESH_NO_MORE", 4);
        REFRESH_NO_MORE = loadStatus5;
        LoadStatus loadStatus6 = new LoadStatus("REFRESH_FAILED", 5);
        REFRESH_FAILED = loadStatus6;
        LoadStatus loadStatus7 = new LoadStatus("LOAD_MORE_LOADING", 6);
        LOAD_MORE_LOADING = loadStatus7;
        LoadStatus loadStatus8 = new LoadStatus("LOAD_MORE_EMPTY", 7);
        LOAD_MORE_EMPTY = loadStatus8;
        LoadStatus loadStatus9 = new LoadStatus("LOAD_MORE_FINISHED", 8);
        LOAD_MORE_FINISHED = loadStatus9;
        LoadStatus loadStatus10 = new LoadStatus("LOAD_MORE_NO_MORE", 9);
        LOAD_MORE_NO_MORE = loadStatus10;
        LoadStatus loadStatus11 = new LoadStatus("LOAD_MORE_FAILED", 10);
        LOAD_MORE_FAILED = loadStatus11;
        LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5, loadStatus6, loadStatus7, loadStatus8, loadStatus9, loadStatus10, loadStatus11};
        $VALUES = loadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
    }

    public static LoadStatus valueOf(String str) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
    }

    public LoadStatus(String str, int i) {
    }
}
