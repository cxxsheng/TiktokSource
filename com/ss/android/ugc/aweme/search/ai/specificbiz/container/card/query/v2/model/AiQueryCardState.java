package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiQueryCardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiQueryCardState[] $VALUES;
    public static final AiQueryCardState EMPTY;
    public static final AiQueryCardState ERROR;
    public static final AiQueryCardState LOADING;
    public static final AiQueryCardState SUCCESS;

    public static EnumEntries<AiQueryCardState> getEntries() {
        return $ENTRIES;
    }

    public static AiQueryCardState[] values() {
        return (AiQueryCardState[]) $VALUES.clone();
    }

    static {
        AiQueryCardState aiQueryCardState = new AiQueryCardState("LOADING", 0);
        LOADING = aiQueryCardState;
        AiQueryCardState aiQueryCardState2 = new AiQueryCardState("SUCCESS", 1);
        SUCCESS = aiQueryCardState2;
        AiQueryCardState aiQueryCardState3 = new AiQueryCardState("ERROR", 2);
        ERROR = aiQueryCardState3;
        AiQueryCardState aiQueryCardState4 = new AiQueryCardState("EMPTY", 3);
        EMPTY = aiQueryCardState4;
        AiQueryCardState[] aiQueryCardStateArr = {aiQueryCardState, aiQueryCardState2, aiQueryCardState3, aiQueryCardState4};
        $VALUES = aiQueryCardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiQueryCardStateArr);
    }

    public static AiQueryCardState valueOf(String str) {
        return (AiQueryCardState) Enum.valueOf(AiQueryCardState.class, str);
    }

    public AiQueryCardState(String str, int i) {
    }
}
