package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiTextCardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiTextCardState[] $VALUES;
    public static final AiTextCardState BIND;
    public static final AiTextCardState END;
    public static final AiTextCardState INIT;
    public static final AiTextCardState INTERRUPTED;
    public static final AiTextCardState STREAMING;
    public static final AiTextCardState TIMEOUT;
    public static final AiTextCardState UNBIND;

    public static EnumEntries<AiTextCardState> getEntries() {
        return $ENTRIES;
    }

    public static AiTextCardState[] values() {
        return (AiTextCardState[]) $VALUES.clone();
    }

    static {
        AiTextCardState aiTextCardState = new AiTextCardState("INIT", 0);
        INIT = aiTextCardState;
        AiTextCardState aiTextCardState2 = new AiTextCardState("BIND", 1);
        BIND = aiTextCardState2;
        AiTextCardState aiTextCardState3 = new AiTextCardState("STREAMING", 2);
        STREAMING = aiTextCardState3;
        AiTextCardState aiTextCardState4 = new AiTextCardState("INTERRUPTED", 3);
        INTERRUPTED = aiTextCardState4;
        AiTextCardState aiTextCardState5 = new AiTextCardState("END", 4);
        END = aiTextCardState5;
        AiTextCardState aiTextCardState6 = new AiTextCardState("TIMEOUT", 5);
        TIMEOUT = aiTextCardState6;
        AiTextCardState aiTextCardState7 = new AiTextCardState("UNBIND", 6);
        UNBIND = aiTextCardState7;
        AiTextCardState[] aiTextCardStateArr = {aiTextCardState, aiTextCardState2, aiTextCardState3, aiTextCardState4, aiTextCardState5, aiTextCardState6, aiTextCardState7};
        $VALUES = aiTextCardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiTextCardStateArr);
    }

    public static AiTextCardState valueOf(String str) {
        return (AiTextCardState) Enum.valueOf(AiTextCardState.class, str);
    }

    public AiTextCardState(String str, int i) {
    }
}
