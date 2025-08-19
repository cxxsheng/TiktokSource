package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiChatCardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatCardState[] $VALUES;
    public static final AiChatCardState ATTACH;
    public static final AiChatCardState BIND;
    public static final AiChatCardState DETACH;
    public static final AiChatCardState INVALID;
    public static final AiChatCardState RENDERED;
    public static final AiChatCardState RENDER_ERROR;

    public static EnumEntries<AiChatCardState> getEntries() {
        return $ENTRIES;
    }

    public static AiChatCardState[] values() {
        return (AiChatCardState[]) $VALUES.clone();
    }

    static {
        AiChatCardState aiChatCardState = new AiChatCardState("INVALID", 0);
        INVALID = aiChatCardState;
        AiChatCardState aiChatCardState2 = new AiChatCardState("BIND", 1);
        BIND = aiChatCardState2;
        AiChatCardState aiChatCardState3 = new AiChatCardState("ATTACH", 2);
        ATTACH = aiChatCardState3;
        AiChatCardState aiChatCardState4 = new AiChatCardState("RENDERED", 3);
        RENDERED = aiChatCardState4;
        AiChatCardState aiChatCardState5 = new AiChatCardState("RENDER_ERROR", 4);
        RENDER_ERROR = aiChatCardState5;
        AiChatCardState aiChatCardState6 = new AiChatCardState("DETACH", 5);
        DETACH = aiChatCardState6;
        AiChatCardState[] aiChatCardStateArr = {aiChatCardState, aiChatCardState2, aiChatCardState3, aiChatCardState4, aiChatCardState5, aiChatCardState6};
        $VALUES = aiChatCardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatCardStateArr);
    }

    public static AiChatCardState valueOf(String str) {
        return (AiChatCardState) Enum.valueOf(AiChatCardState.class, str);
    }

    public AiChatCardState(String str, int i) {
    }
}
