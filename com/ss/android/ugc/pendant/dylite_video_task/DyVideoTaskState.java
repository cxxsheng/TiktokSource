package com.ss.android.ugc.pendant.dylite_video_task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DyVideoTaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DyVideoTaskState[] $VALUES;
    public static final DyVideoTaskState FINISH;
    public static final DyVideoTaskState NOT_START;
    public static final DyVideoTaskState START;

    public static EnumEntries<DyVideoTaskState> getEntries() {
        return $ENTRIES;
    }

    public static DyVideoTaskState[] values() {
        return (DyVideoTaskState[]) $VALUES.clone();
    }

    static {
        DyVideoTaskState dyVideoTaskState = new DyVideoTaskState("NOT_START", 0);
        NOT_START = dyVideoTaskState;
        DyVideoTaskState dyVideoTaskState2 = new DyVideoTaskState("START", 1);
        START = dyVideoTaskState2;
        DyVideoTaskState dyVideoTaskState3 = new DyVideoTaskState("FINISH", 2);
        FINISH = dyVideoTaskState3;
        DyVideoTaskState[] dyVideoTaskStateArr = {dyVideoTaskState, dyVideoTaskState2, dyVideoTaskState3};
        $VALUES = dyVideoTaskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dyVideoTaskStateArr);
    }

    public static DyVideoTaskState valueOf(String str) {
        return (DyVideoTaskState) Enum.valueOf(DyVideoTaskState.class, str);
    }

    public DyVideoTaskState(String str, int i) {
    }
}
