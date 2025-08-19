package com.bytedance.android.livesdk.room.Task.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class LiveTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveTaskType[] $VALUES;
    public static final LiveTaskType ASYNC;
    public static final LiveTaskType BOOT;
    public static final LiveTaskType MAIN;
    public static final LiveTaskType POST;

    public static EnumEntries<LiveTaskType> getEntries() {
        return $ENTRIES;
    }

    public static LiveTaskType[] values() {
        return (LiveTaskType[]) $VALUES.clone();
    }

    static {
        LiveTaskType liveTaskType = new LiveTaskType("BOOT", 0);
        BOOT = liveTaskType;
        LiveTaskType liveTaskType2 = new LiveTaskType("MAIN", 1);
        MAIN = liveTaskType2;
        LiveTaskType liveTaskType3 = new LiveTaskType("POST", 2);
        POST = liveTaskType3;
        LiveTaskType liveTaskType4 = new LiveTaskType("ASYNC", 3);
        ASYNC = liveTaskType4;
        LiveTaskType[] liveTaskTypeArr = {liveTaskType, liveTaskType2, liveTaskType3, liveTaskType4};
        $VALUES = liveTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTaskTypeArr);
    }

    public static LiveTaskType valueOf(String str) {
        return (LiveTaskType) Enum.valueOf(LiveTaskType.class, str);
    }

    public LiveTaskType(String str, int i) {
    }
}
