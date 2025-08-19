package com.ss.android.ugc.aweme.route_preload.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadTaskStatus[] $VALUES;
    public static final PreloadTaskStatus EXECUTING;
    public static final PreloadTaskStatus FAILED;
    public static final PreloadTaskStatus IN_EXECUTOR;
    public static final PreloadTaskStatus NEW;
    public static final PreloadTaskStatus SUCCEED;

    public static EnumEntries<PreloadTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static PreloadTaskStatus[] values() {
        return (PreloadTaskStatus[]) $VALUES.clone();
    }

    static {
        PreloadTaskStatus preloadTaskStatus = new PreloadTaskStatus("NEW", 0);
        NEW = preloadTaskStatus;
        PreloadTaskStatus preloadTaskStatus2 = new PreloadTaskStatus("IN_EXECUTOR", 1);
        IN_EXECUTOR = preloadTaskStatus2;
        PreloadTaskStatus preloadTaskStatus3 = new PreloadTaskStatus("EXECUTING", 2);
        EXECUTING = preloadTaskStatus3;
        PreloadTaskStatus preloadTaskStatus4 = new PreloadTaskStatus("SUCCEED", 3);
        SUCCEED = preloadTaskStatus4;
        PreloadTaskStatus preloadTaskStatus5 = new PreloadTaskStatus("FAILED", 4);
        FAILED = preloadTaskStatus5;
        PreloadTaskStatus[] preloadTaskStatusArr = {preloadTaskStatus, preloadTaskStatus2, preloadTaskStatus3, preloadTaskStatus4, preloadTaskStatus5};
        $VALUES = preloadTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTaskStatusArr);
    }

    public static PreloadTaskStatus valueOf(String str) {
        return (PreloadTaskStatus) Enum.valueOf(PreloadTaskStatus.class, str);
    }

    public PreloadTaskStatus(String str, int i) {
    }
}
