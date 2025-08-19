package com.ss.android.ugc.aweme.search.module.copilot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiCopilotState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiCopilotState[] $VALUES;
    public static final AiCopilotState CHECK_INFORMATION;
    public static final AiCopilotState DEEP_SEARCHING;
    public static final AiCopilotState FINISH;
    public static final AiCopilotState HIDE;
    public static final AiCopilotState PROGRESS;
    public static final AiCopilotState QUESTION_ANALYZE;
    public static final AiCopilotState SEARCHING_QUERY;
    public static final AiCopilotState SEARCHING_WITHOUT_QUERY;
    public static final AiCopilotState UNKNOWN;

    public static EnumEntries<AiCopilotState> getEntries() {
        return $ENTRIES;
    }

    public static AiCopilotState[] values() {
        return (AiCopilotState[]) $VALUES.clone();
    }

    static {
        AiCopilotState aiCopilotState = new AiCopilotState("UNKNOWN", 0);
        UNKNOWN = aiCopilotState;
        AiCopilotState aiCopilotState2 = new AiCopilotState("QUESTION_ANALYZE", 1);
        QUESTION_ANALYZE = aiCopilotState2;
        AiCopilotState aiCopilotState3 = new AiCopilotState("CHECK_INFORMATION", 2);
        CHECK_INFORMATION = aiCopilotState3;
        AiCopilotState aiCopilotState4 = new AiCopilotState("SEARCHING_WITHOUT_QUERY", 3);
        SEARCHING_WITHOUT_QUERY = aiCopilotState4;
        AiCopilotState aiCopilotState5 = new AiCopilotState("DEEP_SEARCHING", 4);
        DEEP_SEARCHING = aiCopilotState5;
        AiCopilotState aiCopilotState6 = new AiCopilotState("SEARCHING_QUERY", 5);
        SEARCHING_QUERY = aiCopilotState6;
        AiCopilotState aiCopilotState7 = new AiCopilotState("PROGRESS", 6);
        PROGRESS = aiCopilotState7;
        AiCopilotState aiCopilotState8 = new AiCopilotState("FINISH", 7);
        FINISH = aiCopilotState8;
        AiCopilotState aiCopilotState9 = new AiCopilotState("HIDE", 8);
        HIDE = aiCopilotState9;
        AiCopilotState[] aiCopilotStateArr = {aiCopilotState, aiCopilotState2, aiCopilotState3, aiCopilotState4, aiCopilotState5, aiCopilotState6, aiCopilotState7, aiCopilotState8, aiCopilotState9};
        $VALUES = aiCopilotStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiCopilotStateArr);
    }

    public static AiCopilotState valueOf(String str) {
        return (AiCopilotState) Enum.valueOf(AiCopilotState.class, str);
    }

    public AiCopilotState(String str, int i) {
    }
}
