package com.ss.android.ugc.aweme.aigc.loading;

import X.C418780GNl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCEditLoadingState[] $VALUES;
    public static final UnifyAIGCEditLoadingState CANCEL;
    public static final UnifyAIGCEditLoadingState ERROR;
    public static final UnifyAIGCEditLoadingState LOADING_LONG;
    public static final UnifyAIGCEditLoadingState LOADING_MEDIUM;
    public static final UnifyAIGCEditLoadingState LOADING_SHORT;
    public static final UnifyAIGCEditLoadingState NONE;

    public static EnumEntries<UnifyAIGCEditLoadingState> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCEditLoadingState[] values() {
        return (UnifyAIGCEditLoadingState[]) $VALUES.clone();
    }

    public final boolean isLoadingState() {
        int i = C418780GNl.LIZ[ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }

    static {
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState = new UnifyAIGCEditLoadingState("LOADING_SHORT", 0);
        LOADING_SHORT = unifyAIGCEditLoadingState;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState2 = new UnifyAIGCEditLoadingState("LOADING_MEDIUM", 1);
        LOADING_MEDIUM = unifyAIGCEditLoadingState2;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState3 = new UnifyAIGCEditLoadingState("LOADING_LONG", 2);
        LOADING_LONG = unifyAIGCEditLoadingState3;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState4 = new UnifyAIGCEditLoadingState("ERROR", 3);
        ERROR = unifyAIGCEditLoadingState4;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState5 = new UnifyAIGCEditLoadingState("CANCEL", 4);
        CANCEL = unifyAIGCEditLoadingState5;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState6 = new UnifyAIGCEditLoadingState("NONE", 5);
        NONE = unifyAIGCEditLoadingState6;
        UnifyAIGCEditLoadingState[] unifyAIGCEditLoadingStateArr = {unifyAIGCEditLoadingState, unifyAIGCEditLoadingState2, unifyAIGCEditLoadingState3, unifyAIGCEditLoadingState4, unifyAIGCEditLoadingState5, unifyAIGCEditLoadingState6};
        $VALUES = unifyAIGCEditLoadingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCEditLoadingStateArr);
    }

    public static UnifyAIGCEditLoadingState valueOf(String str) {
        return (UnifyAIGCEditLoadingState) Enum.valueOf(UnifyAIGCEditLoadingState.class, str);
    }

    public UnifyAIGCEditLoadingState(String str, int i) {
    }
}
