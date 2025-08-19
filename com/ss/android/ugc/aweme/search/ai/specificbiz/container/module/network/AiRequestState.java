package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiRequestState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiRequestState[] $VALUES;
    public static final AiRequestState CANCEL;
    public static final AiRequestState ERROR;
    public static final AiRequestState FINISH;
    public static final AiRequestState INIT;
    public static final AiRequestState START;
    public static final AiRequestState SUCCESS;

    public static EnumEntries<AiRequestState> getEntries() {
        return $ENTRIES;
    }

    public static AiRequestState[] values() {
        return (AiRequestState[]) $VALUES.clone();
    }

    static {
        AiRequestState aiRequestState = new AiRequestState("START", 0);
        START = aiRequestState;
        AiRequestState aiRequestState2 = new AiRequestState("SUCCESS", 1);
        SUCCESS = aiRequestState2;
        AiRequestState aiRequestState3 = new AiRequestState("ERROR", 2);
        ERROR = aiRequestState3;
        AiRequestState aiRequestState4 = new AiRequestState("CANCEL", 3);
        CANCEL = aiRequestState4;
        AiRequestState aiRequestState5 = new AiRequestState("FINISH", 4);
        FINISH = aiRequestState5;
        AiRequestState aiRequestState6 = new AiRequestState("INIT", 5);
        INIT = aiRequestState6;
        AiRequestState[] aiRequestStateArr = {aiRequestState, aiRequestState2, aiRequestState3, aiRequestState4, aiRequestState5, aiRequestState6};
        $VALUES = aiRequestStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiRequestStateArr);
    }

    public static AiRequestState valueOf(String str) {
        return (AiRequestState) Enum.valueOf(AiRequestState.class, str);
    }

    public AiRequestState(String str, int i) {
    }
}
