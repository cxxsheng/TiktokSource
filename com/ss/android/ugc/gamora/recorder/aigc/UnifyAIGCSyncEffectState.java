package com.ss.android.ugc.gamora.recorder.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class UnifyAIGCSyncEffectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCSyncEffectState[] $VALUES;
    public static final UnifyAIGCSyncEffectState AIGC_CANCEL;
    public static final UnifyAIGCSyncEffectState AIGC_FAILED;
    public static final UnifyAIGCSyncEffectState AIGC_LOADING;
    public static final UnifyAIGCSyncEffectState AIGC_PREPROCESS;
    public static final UnifyAIGCSyncEffectState AIGC_RECORD;
    public static final UnifyAIGCSyncEffectState AIGC_START;
    public static final UnifyAIGCSyncEffectState AIGC_SUCCESS;
    public static final UnifyAIGCSyncEffectState DEFAULT;

    public static EnumEntries<UnifyAIGCSyncEffectState> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCSyncEffectState[] values() {
        return (UnifyAIGCSyncEffectState[]) $VALUES.clone();
    }

    static {
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState = new UnifyAIGCSyncEffectState("DEFAULT", 0);
        DEFAULT = unifyAIGCSyncEffectState;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState2 = new UnifyAIGCSyncEffectState("AIGC_START", 1);
        AIGC_START = unifyAIGCSyncEffectState2;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState3 = new UnifyAIGCSyncEffectState("AIGC_PREPROCESS", 2);
        AIGC_PREPROCESS = unifyAIGCSyncEffectState3;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState4 = new UnifyAIGCSyncEffectState("AIGC_RECORD", 3);
        AIGC_RECORD = unifyAIGCSyncEffectState4;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState5 = new UnifyAIGCSyncEffectState("AIGC_LOADING", 4);
        AIGC_LOADING = unifyAIGCSyncEffectState5;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState6 = new UnifyAIGCSyncEffectState("AIGC_FAILED", 5);
        AIGC_FAILED = unifyAIGCSyncEffectState6;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState7 = new UnifyAIGCSyncEffectState("AIGC_CANCEL", 6);
        AIGC_CANCEL = unifyAIGCSyncEffectState7;
        UnifyAIGCSyncEffectState unifyAIGCSyncEffectState8 = new UnifyAIGCSyncEffectState("AIGC_SUCCESS", 7);
        AIGC_SUCCESS = unifyAIGCSyncEffectState8;
        UnifyAIGCSyncEffectState[] unifyAIGCSyncEffectStateArr = {unifyAIGCSyncEffectState, unifyAIGCSyncEffectState2, unifyAIGCSyncEffectState3, unifyAIGCSyncEffectState4, unifyAIGCSyncEffectState5, unifyAIGCSyncEffectState6, unifyAIGCSyncEffectState7, unifyAIGCSyncEffectState8};
        $VALUES = unifyAIGCSyncEffectStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCSyncEffectStateArr);
    }

    public static UnifyAIGCSyncEffectState valueOf(String str) {
        return (UnifyAIGCSyncEffectState) Enum.valueOf(UnifyAIGCSyncEffectState.class, str);
    }

    public UnifyAIGCSyncEffectState(String str, int i) {
    }
}
