package com.ss.android.ugc.aweme.lvideo.filter.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMoreStatus[] $VALUES;
    public static final LoadMoreStatus IDLE;
    public static final LoadMoreStatus LOADING;

    public static EnumEntries<LoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadMoreStatus[] values() {
        return (LoadMoreStatus[]) $VALUES.clone();
    }

    static {
        LoadMoreStatus loadMoreStatus = new LoadMoreStatus("LOADING", 0);
        LOADING = loadMoreStatus;
        LoadMoreStatus loadMoreStatus2 = new LoadMoreStatus("IDLE", 1);
        IDLE = loadMoreStatus2;
        LoadMoreStatus[] loadMoreStatusArr = {loadMoreStatus, loadMoreStatus2};
        $VALUES = loadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStatusArr);
    }

    public static LoadMoreStatus valueOf(String str) {
        return (LoadMoreStatus) Enum.valueOf(LoadMoreStatus.class, str);
    }

    public LoadMoreStatus(String str, int i) {
    }
}
