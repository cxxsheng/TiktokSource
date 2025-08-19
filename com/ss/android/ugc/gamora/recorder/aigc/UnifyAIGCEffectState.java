package com.ss.android.ugc.gamora.recorder.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class UnifyAIGCEffectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCEffectState[] $VALUES;
    public static final UnifyAIGCEffectState AIGC_CANCEL;
    public static final UnifyAIGCEffectState AIGC_END;
    public static final UnifyAIGCEffectState AIGC_START;
    public static final UnifyAIGCEffectState DEFAULT;

    public static EnumEntries<UnifyAIGCEffectState> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCEffectState[] values() {
        return (UnifyAIGCEffectState[]) $VALUES.clone();
    }

    static {
        UnifyAIGCEffectState unifyAIGCEffectState = new UnifyAIGCEffectState("DEFAULT", 0);
        DEFAULT = unifyAIGCEffectState;
        UnifyAIGCEffectState unifyAIGCEffectState2 = new UnifyAIGCEffectState("AIGC_START", 1);
        AIGC_START = unifyAIGCEffectState2;
        UnifyAIGCEffectState unifyAIGCEffectState3 = new UnifyAIGCEffectState("AIGC_END", 2);
        AIGC_END = unifyAIGCEffectState3;
        UnifyAIGCEffectState unifyAIGCEffectState4 = new UnifyAIGCEffectState("AIGC_CANCEL", 3);
        AIGC_CANCEL = unifyAIGCEffectState4;
        UnifyAIGCEffectState[] unifyAIGCEffectStateArr = {unifyAIGCEffectState, unifyAIGCEffectState2, unifyAIGCEffectState3, unifyAIGCEffectState4};
        $VALUES = unifyAIGCEffectStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCEffectStateArr);
    }

    public static UnifyAIGCEffectState valueOf(String str) {
        return (UnifyAIGCEffectState) Enum.valueOf(UnifyAIGCEffectState.class, str);
    }

    public UnifyAIGCEffectState(String str, int i) {
    }
}
