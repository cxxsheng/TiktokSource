package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiTextRenderState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiTextRenderState[] $VALUES;
    public static final AiTextRenderState END;
    public static final AiTextRenderState INIT;
    public static final AiTextRenderState INTERRUPTED;
    public static final AiTextRenderState STREAMING;
    public static final AiTextRenderState TIMEOUT;
    public static final AiTextRenderState TYPING;

    public static EnumEntries<AiTextRenderState> getEntries() {
        return $ENTRIES;
    }

    public static AiTextRenderState[] values() {
        return (AiTextRenderState[]) $VALUES.clone();
    }

    static {
        AiTextRenderState aiTextRenderState = new AiTextRenderState("INIT", 0);
        INIT = aiTextRenderState;
        AiTextRenderState aiTextRenderState2 = new AiTextRenderState("STREAMING", 1);
        STREAMING = aiTextRenderState2;
        AiTextRenderState aiTextRenderState3 = new AiTextRenderState("TYPING", 2);
        TYPING = aiTextRenderState3;
        AiTextRenderState aiTextRenderState4 = new AiTextRenderState("INTERRUPTED", 3);
        INTERRUPTED = aiTextRenderState4;
        AiTextRenderState aiTextRenderState5 = new AiTextRenderState("END", 4);
        END = aiTextRenderState5;
        AiTextRenderState aiTextRenderState6 = new AiTextRenderState("TIMEOUT", 5);
        TIMEOUT = aiTextRenderState6;
        AiTextRenderState[] aiTextRenderStateArr = {aiTextRenderState, aiTextRenderState2, aiTextRenderState3, aiTextRenderState4, aiTextRenderState5, aiTextRenderState6};
        $VALUES = aiTextRenderStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiTextRenderStateArr);
    }

    public static AiTextRenderState valueOf(String str) {
        return (AiTextRenderState) Enum.valueOf(AiTextRenderState.class, str);
    }

    public AiTextRenderState(String str, int i) {
    }
}
