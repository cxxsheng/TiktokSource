package com.bytedance.android.shopping.base.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingStatus[] $VALUES;
    public static final LoadingStatus ERROR;
    public static final LoadingStatus LOADING;
    public static final LoadingStatus SUCCESS;

    public static EnumEntries<LoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadingStatus[] values() {
        return (LoadingStatus[]) $VALUES.clone();
    }

    static {
        LoadingStatus loadingStatus = new LoadingStatus("SUCCESS", 0);
        SUCCESS = loadingStatus;
        LoadingStatus loadingStatus2 = new LoadingStatus("ERROR", 1);
        ERROR = loadingStatus2;
        LoadingStatus loadingStatus3 = new LoadingStatus("LOADING", 2);
        LOADING = loadingStatus3;
        LoadingStatus[] loadingStatusArr = {loadingStatus, loadingStatus2, loadingStatus3};
        $VALUES = loadingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingStatusArr);
    }

    public static LoadingStatus valueOf(String str) {
        return (LoadingStatus) Enum.valueOf(LoadingStatus.class, str);
    }

    public LoadingStatus(String str, int i) {
    }
}
