package com.ss.android.ugc.aweme.groot.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class C2FeedQuestionnaireState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2FeedQuestionnaireState[] $VALUES;
    public static final C2FeedQuestionnaireState CONSUMED;
    public static final C2FeedQuestionnaireState PENDING;

    public static EnumEntries<C2FeedQuestionnaireState> getEntries() {
        return $ENTRIES;
    }

    public static C2FeedQuestionnaireState[] values() {
        return (C2FeedQuestionnaireState[]) $VALUES.clone();
    }

    static {
        C2FeedQuestionnaireState c2FeedQuestionnaireState = new C2FeedQuestionnaireState("PENDING", 0);
        PENDING = c2FeedQuestionnaireState;
        C2FeedQuestionnaireState c2FeedQuestionnaireState2 = new C2FeedQuestionnaireState("CONSUMED", 1);
        CONSUMED = c2FeedQuestionnaireState2;
        C2FeedQuestionnaireState[] c2FeedQuestionnaireStateArr = {c2FeedQuestionnaireState, c2FeedQuestionnaireState2};
        $VALUES = c2FeedQuestionnaireStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2FeedQuestionnaireStateArr);
    }

    public static C2FeedQuestionnaireState valueOf(String str) {
        return (C2FeedQuestionnaireState) Enum.valueOf(C2FeedQuestionnaireState.class, str);
    }

    public C2FeedQuestionnaireState(String str, int i) {
    }
}
