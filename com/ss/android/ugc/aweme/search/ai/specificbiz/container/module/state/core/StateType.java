package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class StateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StateType[] $VALUES;
    public static final StateType ACTIVITY_STATE;
    public static final StateType AI_ENTITY;
    public static final StateType APP;
    public static final StateType ASR;
    public static final StateType IDEA_PANEL;
    public static final StateType INPUT_PANEL;
    public static final StateType MEDIA_CONTEXT;
    public static final StateType RUYI_AUDIO;
    public static final StateType RUYI_VIDEO;
    public static final StateType SHARE;
    public static final StateType STREAM_TYPING;
    public static final StateType VIDEO;
    public static final StateType VOICE_BROADCAST;

    public static EnumEntries<StateType> getEntries() {
        return $ENTRIES;
    }

    public static StateType[] values() {
        return (StateType[]) $VALUES.clone();
    }

    static {
        StateType stateType = new StateType("APP", 0);
        APP = stateType;
        StateType stateType2 = new StateType("VIDEO", 1);
        VIDEO = stateType2;
        StateType stateType3 = new StateType("VOICE_BROADCAST", 2);
        VOICE_BROADCAST = stateType3;
        StateType stateType4 = new StateType("ACTIVITY_STATE", 3);
        ACTIVITY_STATE = stateType4;
        StateType stateType5 = new StateType("ASR", 4);
        ASR = stateType5;
        StateType stateType6 = new StateType("SHARE", 5);
        SHARE = stateType6;
        StateType stateType7 = new StateType("RUYI_VIDEO", 6);
        RUYI_VIDEO = stateType7;
        StateType stateType8 = new StateType("STREAM_TYPING", 7);
        STREAM_TYPING = stateType8;
        StateType stateType9 = new StateType("AI_ENTITY", 8);
        AI_ENTITY = stateType9;
        StateType stateType10 = new StateType("RUYI_AUDIO", 9);
        RUYI_AUDIO = stateType10;
        StateType stateType11 = new StateType("INPUT_PANEL", 10);
        INPUT_PANEL = stateType11;
        StateType stateType12 = new StateType("IDEA_PANEL", 11);
        IDEA_PANEL = stateType12;
        StateType stateType13 = new StateType("MEDIA_CONTEXT", 12);
        MEDIA_CONTEXT = stateType13;
        StateType[] stateTypeArr = {stateType, stateType2, stateType3, stateType4, stateType5, stateType6, stateType7, stateType8, stateType9, stateType10, stateType11, stateType12, stateType13};
        $VALUES = stateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateTypeArr);
    }

    public static StateType valueOf(String str) {
        return (StateType) Enum.valueOf(StateType.class, str);
    }

    public StateType(String str, int i) {
    }
}
