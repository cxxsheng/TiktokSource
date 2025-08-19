package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiTextTypeWriterState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiTextTypeWriterState[] $VALUES;
    public static final AiTextTypeWriterState END;
    public static final AiTextTypeWriterState PAUSE;
    public static final AiTextTypeWriterState RESUME;
    public static final AiTextTypeWriterState START;

    public static EnumEntries<AiTextTypeWriterState> getEntries() {
        return $ENTRIES;
    }

    public static AiTextTypeWriterState[] values() {
        return (AiTextTypeWriterState[]) $VALUES.clone();
    }

    static {
        AiTextTypeWriterState aiTextTypeWriterState = new AiTextTypeWriterState("START", 0);
        START = aiTextTypeWriterState;
        AiTextTypeWriterState aiTextTypeWriterState2 = new AiTextTypeWriterState("PAUSE", 1);
        PAUSE = aiTextTypeWriterState2;
        AiTextTypeWriterState aiTextTypeWriterState3 = new AiTextTypeWriterState("RESUME", 2);
        RESUME = aiTextTypeWriterState3;
        AiTextTypeWriterState aiTextTypeWriterState4 = new AiTextTypeWriterState("END", 3);
        END = aiTextTypeWriterState4;
        AiTextTypeWriterState[] aiTextTypeWriterStateArr = {aiTextTypeWriterState, aiTextTypeWriterState2, aiTextTypeWriterState3, aiTextTypeWriterState4};
        $VALUES = aiTextTypeWriterStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiTextTypeWriterStateArr);
    }

    public static AiTextTypeWriterState valueOf(String str) {
        return (AiTextTypeWriterState) Enum.valueOf(AiTextTypeWriterState.class, str);
    }

    public AiTextTypeWriterState(String str, int i) {
    }
}
