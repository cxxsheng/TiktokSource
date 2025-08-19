package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class StartState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StartState[] $VALUES;
    public static final StartState ON_CREATE;
    public static final StartState ON_PRE_JUMP;
    public static final StartState ON_RESUME;
    public static final StartState OTHER;
    public final int state;

    public static EnumEntries<StartState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static StartState[] values() {
        return (StartState[]) $VALUES.clone();
    }

    static {
        StartState startState = new StartState("ON_CREATE", 0, 0);
        ON_CREATE = startState;
        StartState startState2 = new StartState("ON_RESUME", 1, 1);
        ON_RESUME = startState2;
        StartState startState3 = new StartState("OTHER", 2, 2);
        OTHER = startState3;
        StartState startState4 = new StartState("ON_PRE_JUMP", 3, 3);
        ON_PRE_JUMP = startState4;
        StartState[] startStateArr = {startState, startState2, startState3, startState4};
        $VALUES = startStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(startStateArr);
    }

    public static StartState valueOf(String str) {
        return (StartState) Enum.valueOf(StartState.class, str);
    }

    public StartState(String str, int i, int i2) {
        this.state = i2;
    }
}
