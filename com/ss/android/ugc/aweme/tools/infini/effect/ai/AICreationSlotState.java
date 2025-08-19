package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AICreationSlotState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AICreationSlotState[] $VALUES;
    public static final AICreationSlotState FAILURE;
    public static final AICreationSlotState LOADING;
    public static final AICreationSlotState SUCCESS;

    public static EnumEntries<AICreationSlotState> getEntries() {
        return $ENTRIES;
    }

    public static AICreationSlotState[] values() {
        return (AICreationSlotState[]) $VALUES.clone();
    }

    static {
        AICreationSlotState aICreationSlotState = new AICreationSlotState("LOADING", 0);
        LOADING = aICreationSlotState;
        AICreationSlotState aICreationSlotState2 = new AICreationSlotState("SUCCESS", 1);
        SUCCESS = aICreationSlotState2;
        AICreationSlotState aICreationSlotState3 = new AICreationSlotState("FAILURE", 2);
        FAILURE = aICreationSlotState3;
        AICreationSlotState[] aICreationSlotStateArr = {aICreationSlotState, aICreationSlotState2, aICreationSlotState3};
        $VALUES = aICreationSlotStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aICreationSlotStateArr);
    }

    public static AICreationSlotState valueOf(String str) {
        return (AICreationSlotState) Enum.valueOf(AICreationSlotState.class, str);
    }

    public AICreationSlotState(String str, int i) {
    }
}
