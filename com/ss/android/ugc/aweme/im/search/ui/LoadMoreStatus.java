package com.ss.android.ugc.aweme.im.search.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMoreStatus[] $VALUES;
    public static final LoadMoreStatus IDLE;
    public static final LoadMoreStatus LOADING;
    public static final LoadMoreStatus LOAD_ERROR;
    public static final LoadMoreStatus LOAD_SUCCESS;
    public static final LoadMoreStatus LOAD_SUCCESS_AND_OVER;
    public final int value;

    public static EnumEntries<LoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoadMoreStatus[] values() {
        return (LoadMoreStatus[]) $VALUES.clone();
    }

    static {
        LoadMoreStatus loadMoreStatus = new LoadMoreStatus("IDLE", 0, -1);
        IDLE = loadMoreStatus;
        LoadMoreStatus loadMoreStatus2 = new LoadMoreStatus("LOADING", 1, 0);
        LOADING = loadMoreStatus2;
        LoadMoreStatus loadMoreStatus3 = new LoadMoreStatus("LOAD_SUCCESS", 2, 1);
        LOAD_SUCCESS = loadMoreStatus3;
        LoadMoreStatus loadMoreStatus4 = new LoadMoreStatus("LOAD_ERROR", 3, 2);
        LOAD_ERROR = loadMoreStatus4;
        LoadMoreStatus loadMoreStatus5 = new LoadMoreStatus("LOAD_SUCCESS_AND_OVER", 4, 3);
        LOAD_SUCCESS_AND_OVER = loadMoreStatus5;
        LoadMoreStatus[] loadMoreStatusArr = {loadMoreStatus, loadMoreStatus2, loadMoreStatus3, loadMoreStatus4, loadMoreStatus5};
        $VALUES = loadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStatusArr);
    }

    public static LoadMoreStatus valueOf(String str) {
        return (LoadMoreStatus) Enum.valueOf(LoadMoreStatus.class, str);
    }

    public LoadMoreStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
