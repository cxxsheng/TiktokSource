package com.ss.android.ugc.aweme.search.module.stream;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiStreamExternalState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiStreamExternalState[] $VALUES;
    public static final AiStreamExternalState GENERATE_FINISHED;
    public static final AiStreamExternalState LOADING;
    public static final AiStreamExternalState NETWORK_ERROR;
    public static final AiStreamExternalState PAUSE_FINISHED;
    public static final AiStreamExternalState STREAMING;
    public static final AiStreamExternalState TIMEOUT;

    public static EnumEntries<AiStreamExternalState> getEntries() {
        return $ENTRIES;
    }

    public static AiStreamExternalState[] values() {
        return (AiStreamExternalState[]) $VALUES.clone();
    }

    static {
        AiStreamExternalState aiStreamExternalState = new AiStreamExternalState("LOADING", 0);
        LOADING = aiStreamExternalState;
        AiStreamExternalState aiStreamExternalState2 = new AiStreamExternalState("STREAMING", 1);
        STREAMING = aiStreamExternalState2;
        AiStreamExternalState aiStreamExternalState3 = new AiStreamExternalState("GENERATE_FINISHED", 2);
        GENERATE_FINISHED = aiStreamExternalState3;
        AiStreamExternalState aiStreamExternalState4 = new AiStreamExternalState("PAUSE_FINISHED", 3);
        PAUSE_FINISHED = aiStreamExternalState4;
        AiStreamExternalState aiStreamExternalState5 = new AiStreamExternalState("TIMEOUT", 4);
        TIMEOUT = aiStreamExternalState5;
        AiStreamExternalState aiStreamExternalState6 = new AiStreamExternalState("NETWORK_ERROR", 5);
        NETWORK_ERROR = aiStreamExternalState6;
        AiStreamExternalState[] aiStreamExternalStateArr = {aiStreamExternalState, aiStreamExternalState2, aiStreamExternalState3, aiStreamExternalState4, aiStreamExternalState5, aiStreamExternalState6};
        $VALUES = aiStreamExternalStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiStreamExternalStateArr);
    }

    public static AiStreamExternalState valueOf(String str) {
        return (AiStreamExternalState) Enum.valueOf(AiStreamExternalState.class, str);
    }

    public AiStreamExternalState(String str, int i) {
    }
}
