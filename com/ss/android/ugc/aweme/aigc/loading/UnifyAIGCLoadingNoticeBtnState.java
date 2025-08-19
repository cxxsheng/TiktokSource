package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class UnifyAIGCLoadingNoticeBtnState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCLoadingNoticeBtnState[] $VALUES;
    public static final UnifyAIGCLoadingNoticeBtnState DISABLE;
    public static final UnifyAIGCLoadingNoticeBtnState ENABLE;
    public static final UnifyAIGCLoadingNoticeBtnState GONE;
    public static final UnifyAIGCLoadingNoticeBtnState VISIBLE;

    public static EnumEntries<UnifyAIGCLoadingNoticeBtnState> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCLoadingNoticeBtnState[] values() {
        return (UnifyAIGCLoadingNoticeBtnState[]) $VALUES.clone();
    }

    static {
        UnifyAIGCLoadingNoticeBtnState unifyAIGCLoadingNoticeBtnState = new UnifyAIGCLoadingNoticeBtnState("VISIBLE", 0);
        VISIBLE = unifyAIGCLoadingNoticeBtnState;
        UnifyAIGCLoadingNoticeBtnState unifyAIGCLoadingNoticeBtnState2 = new UnifyAIGCLoadingNoticeBtnState("ENABLE", 1);
        ENABLE = unifyAIGCLoadingNoticeBtnState2;
        UnifyAIGCLoadingNoticeBtnState unifyAIGCLoadingNoticeBtnState3 = new UnifyAIGCLoadingNoticeBtnState("DISABLE", 2);
        DISABLE = unifyAIGCLoadingNoticeBtnState3;
        UnifyAIGCLoadingNoticeBtnState unifyAIGCLoadingNoticeBtnState4 = new UnifyAIGCLoadingNoticeBtnState("GONE", 3);
        GONE = unifyAIGCLoadingNoticeBtnState4;
        UnifyAIGCLoadingNoticeBtnState[] unifyAIGCLoadingNoticeBtnStateArr = {unifyAIGCLoadingNoticeBtnState, unifyAIGCLoadingNoticeBtnState2, unifyAIGCLoadingNoticeBtnState3, unifyAIGCLoadingNoticeBtnState4};
        $VALUES = unifyAIGCLoadingNoticeBtnStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCLoadingNoticeBtnStateArr);
    }

    public static UnifyAIGCLoadingNoticeBtnState valueOf(String str) {
        return (UnifyAIGCLoadingNoticeBtnState) Enum.valueOf(UnifyAIGCLoadingNoticeBtnState.class, str);
    }

    public UnifyAIGCLoadingNoticeBtnState(String str, int i) {
    }
}
