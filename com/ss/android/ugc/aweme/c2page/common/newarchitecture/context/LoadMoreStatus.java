package com.ss.android.ugc.aweme.c2page.common.newarchitecture.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMoreStatus[] $VALUES;
    public static final LoadMoreStatus LoadMoreFailed;
    public static final LoadMoreStatus LoadMoreSuccess;
    public static final LoadMoreStatus LoadingMore;
    public static final LoadMoreStatus LoadingMoreFinish;

    public static EnumEntries<LoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadMoreStatus[] values() {
        return (LoadMoreStatus[]) $VALUES.clone();
    }

    static {
        LoadMoreStatus loadMoreStatus = new LoadMoreStatus("LoadingMore", 0);
        LoadingMore = loadMoreStatus;
        LoadMoreStatus loadMoreStatus2 = new LoadMoreStatus("LoadingMoreFinish", 1);
        LoadingMoreFinish = loadMoreStatus2;
        LoadMoreStatus loadMoreStatus3 = new LoadMoreStatus("LoadMoreSuccess", 2);
        LoadMoreSuccess = loadMoreStatus3;
        LoadMoreStatus loadMoreStatus4 = new LoadMoreStatus("LoadMoreFailed", 3);
        LoadMoreFailed = loadMoreStatus4;
        LoadMoreStatus[] loadMoreStatusArr = {loadMoreStatus, loadMoreStatus2, loadMoreStatus3, loadMoreStatus4};
        $VALUES = loadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStatusArr);
    }

    public static LoadMoreStatus valueOf(String str) {
        return (LoadMoreStatus) Enum.valueOf(LoadMoreStatus.class, str);
    }

    public LoadMoreStatus(String str, int i) {
    }
}
