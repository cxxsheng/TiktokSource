package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingRetryState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCEditLoadingRetryState[] $VALUES;
    public static final UnifyAIGCEditLoadingRetryState CANCEL;
    public static final UnifyAIGCEditLoadingRetryState NULL;
    public static final UnifyAIGCEditLoadingRetryState PROGRESSING;
    public static final UnifyAIGCEditLoadingRetryState RETRY;
    public static final UnifyAIGCEditLoadingRetryState REUPLOAD;

    public static EnumEntries<UnifyAIGCEditLoadingRetryState> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCEditLoadingRetryState[] values() {
        return (UnifyAIGCEditLoadingRetryState[]) $VALUES.clone();
    }

    static {
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = new UnifyAIGCEditLoadingRetryState("RETRY", 0);
        RETRY = unifyAIGCEditLoadingRetryState;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState2 = new UnifyAIGCEditLoadingRetryState("REUPLOAD", 1);
        REUPLOAD = unifyAIGCEditLoadingRetryState2;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState3 = new UnifyAIGCEditLoadingRetryState("NULL", 2);
        NULL = unifyAIGCEditLoadingRetryState3;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState4 = new UnifyAIGCEditLoadingRetryState("PROGRESSING", 3);
        PROGRESSING = unifyAIGCEditLoadingRetryState4;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState5 = new UnifyAIGCEditLoadingRetryState("CANCEL", 4);
        CANCEL = unifyAIGCEditLoadingRetryState5;
        UnifyAIGCEditLoadingRetryState[] unifyAIGCEditLoadingRetryStateArr = {unifyAIGCEditLoadingRetryState, unifyAIGCEditLoadingRetryState2, unifyAIGCEditLoadingRetryState3, unifyAIGCEditLoadingRetryState4, unifyAIGCEditLoadingRetryState5};
        $VALUES = unifyAIGCEditLoadingRetryStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCEditLoadingRetryStateArr);
    }

    public static UnifyAIGCEditLoadingRetryState valueOf(String str) {
        return (UnifyAIGCEditLoadingRetryState) Enum.valueOf(UnifyAIGCEditLoadingRetryState.class, str);
    }

    public UnifyAIGCEditLoadingRetryState(String str, int i) {
    }
}
