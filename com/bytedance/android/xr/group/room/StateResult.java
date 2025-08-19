package com.bytedance.android.xr.group.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StateResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StateResult[] $VALUES;
    public static final StateResult DOWNGRADE;
    public static final StateResult KEEP;
    public static final StateResult REVERSE;

    public static EnumEntries<StateResult> getEntries() {
        return $ENTRIES;
    }

    public static StateResult[] values() {
        return (StateResult[]) $VALUES.clone();
    }

    static {
        StateResult stateResult = new StateResult("KEEP", 0);
        KEEP = stateResult;
        StateResult stateResult2 = new StateResult("DOWNGRADE", 1);
        DOWNGRADE = stateResult2;
        StateResult stateResult3 = new StateResult("REVERSE", 2);
        REVERSE = stateResult3;
        StateResult[] stateResultArr = {stateResult, stateResult2, stateResult3};
        $VALUES = stateResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateResultArr);
    }

    public static StateResult valueOf(String str) {
        return (StateResult) Enum.valueOf(StateResult.class, str);
    }

    public StateResult(String str, int i) {
    }
}
