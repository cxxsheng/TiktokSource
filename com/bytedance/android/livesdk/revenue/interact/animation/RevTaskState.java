package com.bytedance.android.livesdk.revenue.interact.animation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class RevTaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevTaskState[] $VALUES;
    public static final RevTaskState CANCEL;
    public static final RevTaskState COMPLETE;
    public static final RevTaskState START;

    public static EnumEntries<RevTaskState> getEntries() {
        return $ENTRIES;
    }

    public static RevTaskState[] values() {
        return (RevTaskState[]) $VALUES.clone();
    }

    static {
        RevTaskState revTaskState = new RevTaskState("START", 0);
        START = revTaskState;
        RevTaskState revTaskState2 = new RevTaskState("COMPLETE", 1);
        COMPLETE = revTaskState2;
        RevTaskState revTaskState3 = new RevTaskState("CANCEL", 2);
        CANCEL = revTaskState3;
        RevTaskState[] revTaskStateArr = {revTaskState, revTaskState2, revTaskState3};
        $VALUES = revTaskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revTaskStateArr);
    }

    public static RevTaskState valueOf(String str) {
        return (RevTaskState) Enum.valueOf(RevTaskState.class, str);
    }

    public RevTaskState(String str, int i) {
    }
}
