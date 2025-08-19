package com.bytedance.android.xr.business.manager.xr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class StateMachine {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StateMachine[] $VALUES;
    public static final StateMachine END;
    public static final StateMachine IDLE;
    public static final StateMachine ONLY_AUDIO;
    public static final StateMachine ONLY_VIDEO;
    public static final StateMachine START;
    public static final StateMachine VIDEO_AND_AUDIO;

    public static EnumEntries<StateMachine> getEntries() {
        return $ENTRIES;
    }

    public static StateMachine[] values() {
        return (StateMachine[]) $VALUES.clone();
    }

    static {
        StateMachine stateMachine = new StateMachine("START", 0);
        START = stateMachine;
        StateMachine stateMachine2 = new StateMachine("IDLE", 1);
        IDLE = stateMachine2;
        StateMachine stateMachine3 = new StateMachine("ONLY_VIDEO", 2);
        ONLY_VIDEO = stateMachine3;
        StateMachine stateMachine4 = new StateMachine("ONLY_AUDIO", 3);
        ONLY_AUDIO = stateMachine4;
        StateMachine stateMachine5 = new StateMachine("VIDEO_AND_AUDIO", 4);
        VIDEO_AND_AUDIO = stateMachine5;
        StateMachine stateMachine6 = new StateMachine("END", 5);
        END = stateMachine6;
        StateMachine[] stateMachineArr = {stateMachine, stateMachine2, stateMachine3, stateMachine4, stateMachine5, stateMachine6};
        $VALUES = stateMachineArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateMachineArr);
    }

    public static StateMachine valueOf(String str) {
        return (StateMachine) Enum.valueOf(StateMachine.class, str);
    }

    public StateMachine(String str, int i) {
    }
}
