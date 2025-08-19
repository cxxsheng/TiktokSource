package com.ss.android.ugc.aweme.lvideo.videotask.flower;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IFlowerCountDownManager$TaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IFlowerCountDownManager$TaskState[] $VALUES;
    public static final IFlowerCountDownManager$TaskState FINISH;
    public static final IFlowerCountDownManager$TaskState IDLE;
    public static final IFlowerCountDownManager$TaskState RESUME;
    public static final IFlowerCountDownManager$TaskState START;
    public static final IFlowerCountDownManager$TaskState TIMING;

    public static EnumEntries<IFlowerCountDownManager$TaskState> getEntries() {
        return $ENTRIES;
    }

    public static IFlowerCountDownManager$TaskState[] values() {
        return (IFlowerCountDownManager$TaskState[]) $VALUES.clone();
    }

    static {
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState = new IFlowerCountDownManager$TaskState("IDLE", 0);
        IDLE = iFlowerCountDownManager$TaskState;
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState2 = new IFlowerCountDownManager$TaskState("START", 1);
        START = iFlowerCountDownManager$TaskState2;
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState3 = new IFlowerCountDownManager$TaskState("RESUME", 2);
        RESUME = iFlowerCountDownManager$TaskState3;
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState4 = new IFlowerCountDownManager$TaskState("TIMING", 3);
        TIMING = iFlowerCountDownManager$TaskState4;
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState5 = new IFlowerCountDownManager$TaskState("FINISH", 4);
        FINISH = iFlowerCountDownManager$TaskState5;
        IFlowerCountDownManager$TaskState[] iFlowerCountDownManager$TaskStateArr = {iFlowerCountDownManager$TaskState, iFlowerCountDownManager$TaskState2, iFlowerCountDownManager$TaskState3, iFlowerCountDownManager$TaskState4, iFlowerCountDownManager$TaskState5};
        $VALUES = iFlowerCountDownManager$TaskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iFlowerCountDownManager$TaskStateArr);
    }

    public static IFlowerCountDownManager$TaskState valueOf(String str) {
        return (IFlowerCountDownManager$TaskState) Enum.valueOf(IFlowerCountDownManager$TaskState.class, str);
    }

    public IFlowerCountDownManager$TaskState(String str, int i) {
    }
}
