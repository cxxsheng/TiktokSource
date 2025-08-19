package com.ss.android.ugc.gamora.recorder.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AIGCSyncEffectRecordState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCSyncEffectRecordState[] $VALUES;
    public static final AIGCSyncEffectRecordState CANCEL;
    public static final AIGCSyncEffectRecordState DEFAULT;
    public static final AIGCSyncEffectRecordState END_GENERATING;
    public static final AIGCSyncEffectRecordState END_LOADING;
    public static final AIGCSyncEffectRecordState MAXIMUM_LIMIT;
    public static final AIGCSyncEffectRecordState START_GENERATING;

    public static EnumEntries<AIGCSyncEffectRecordState> getEntries() {
        return $ENTRIES;
    }

    public static AIGCSyncEffectRecordState[] values() {
        return (AIGCSyncEffectRecordState[]) $VALUES.clone();
    }

    static {
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState = new AIGCSyncEffectRecordState("DEFAULT", 0);
        DEFAULT = aIGCSyncEffectRecordState;
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState2 = new AIGCSyncEffectRecordState("START_GENERATING", 1);
        START_GENERATING = aIGCSyncEffectRecordState2;
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState3 = new AIGCSyncEffectRecordState("END_LOADING", 2);
        END_LOADING = aIGCSyncEffectRecordState3;
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState4 = new AIGCSyncEffectRecordState("CANCEL", 3);
        CANCEL = aIGCSyncEffectRecordState4;
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState5 = new AIGCSyncEffectRecordState("END_GENERATING", 4);
        END_GENERATING = aIGCSyncEffectRecordState5;
        AIGCSyncEffectRecordState aIGCSyncEffectRecordState6 = new AIGCSyncEffectRecordState("MAXIMUM_LIMIT", 5);
        MAXIMUM_LIMIT = aIGCSyncEffectRecordState6;
        AIGCSyncEffectRecordState[] aIGCSyncEffectRecordStateArr = {aIGCSyncEffectRecordState, aIGCSyncEffectRecordState2, aIGCSyncEffectRecordState3, aIGCSyncEffectRecordState4, aIGCSyncEffectRecordState5, aIGCSyncEffectRecordState6};
        $VALUES = aIGCSyncEffectRecordStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCSyncEffectRecordStateArr);
    }

    public static AIGCSyncEffectRecordState valueOf(String str) {
        return (AIGCSyncEffectRecordState) Enum.valueOf(AIGCSyncEffectRecordState.class, str);
    }

    public AIGCSyncEffectRecordState(String str, int i) {
    }
}
