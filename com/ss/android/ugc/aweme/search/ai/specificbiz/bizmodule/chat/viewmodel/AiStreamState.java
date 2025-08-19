package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiStreamState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiStreamState[] $VALUES;
    public static final AiStreamState GENERATE_CONTENT;
    public static final AiStreamState GENERATE_FINISHED;
    public static final AiStreamState LOADING;
    public static final AiStreamState NETWORK_ERROR;
    public static final AiStreamState PAUSE_FINISHED;
    public static final AiStreamState TIMEOUT;
    public static final AiStreamState TOKEN_ANALYZE;

    public static EnumEntries<AiStreamState> getEntries() {
        return $ENTRIES;
    }

    public static AiStreamState[] values() {
        return (AiStreamState[]) $VALUES.clone();
    }

    static {
        AiStreamState aiStreamState = new AiStreamState("LOADING", 0);
        LOADING = aiStreamState;
        AiStreamState aiStreamState2 = new AiStreamState("TOKEN_ANALYZE", 1);
        TOKEN_ANALYZE = aiStreamState2;
        AiStreamState aiStreamState3 = new AiStreamState("GENERATE_CONTENT", 2);
        GENERATE_CONTENT = aiStreamState3;
        AiStreamState aiStreamState4 = new AiStreamState("GENERATE_FINISHED", 3);
        GENERATE_FINISHED = aiStreamState4;
        AiStreamState aiStreamState5 = new AiStreamState("PAUSE_FINISHED", 4);
        PAUSE_FINISHED = aiStreamState5;
        AiStreamState aiStreamState6 = new AiStreamState("TIMEOUT", 5);
        TIMEOUT = aiStreamState6;
        AiStreamState aiStreamState7 = new AiStreamState("NETWORK_ERROR", 6);
        NETWORK_ERROR = aiStreamState7;
        AiStreamState[] aiStreamStateArr = {aiStreamState, aiStreamState2, aiStreamState3, aiStreamState4, aiStreamState5, aiStreamState6, aiStreamState7};
        $VALUES = aiStreamStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiStreamStateArr);
    }

    public static AiStreamState valueOf(String str) {
        return (AiStreamState) Enum.valueOf(AiStreamState.class, str);
    }

    public AiStreamState(String str, int i) {
    }
}
