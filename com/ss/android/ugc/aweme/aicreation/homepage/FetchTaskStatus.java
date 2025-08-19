package com.ss.android.ugc.aweme.aicreation.homepage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FetchTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchTaskStatus[] $VALUES;
    public static final FetchTaskStatus CACHE;
    public static final FetchTaskStatus NO_MORE;
    public static final FetchTaskStatus SUCCESS;

    public static EnumEntries<FetchTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static FetchTaskStatus[] values() {
        return (FetchTaskStatus[]) $VALUES.clone();
    }

    static {
        FetchTaskStatus fetchTaskStatus = new FetchTaskStatus("SUCCESS", 0);
        SUCCESS = fetchTaskStatus;
        FetchTaskStatus fetchTaskStatus2 = new FetchTaskStatus("CACHE", 1);
        CACHE = fetchTaskStatus2;
        FetchTaskStatus fetchTaskStatus3 = new FetchTaskStatus("NO_MORE", 2);
        NO_MORE = fetchTaskStatus3;
        FetchTaskStatus[] fetchTaskStatusArr = {fetchTaskStatus, fetchTaskStatus2, fetchTaskStatus3};
        $VALUES = fetchTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchTaskStatusArr);
    }

    public static FetchTaskStatus valueOf(String str) {
        return (FetchTaskStatus) Enum.valueOf(FetchTaskStatus.class, str);
    }

    public FetchTaskStatus(String str, int i) {
    }
}
