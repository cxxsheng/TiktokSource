package com.ss.android.ugc.aweme.o.c2feed.core.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class C2FeedState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2FeedState[] $VALUES;
    public static final C2FeedState EMPTY;
    public static final C2FeedState ERROR;
    public static final C2FeedState FILLED;
    public static final C2FeedState INITIAL;

    public static EnumEntries<C2FeedState> getEntries() {
        return $ENTRIES;
    }

    public static C2FeedState[] values() {
        return (C2FeedState[]) $VALUES.clone();
    }

    static {
        C2FeedState c2FeedState = new C2FeedState("INITIAL", 0);
        INITIAL = c2FeedState;
        C2FeedState c2FeedState2 = new C2FeedState("FILLED", 1);
        FILLED = c2FeedState2;
        C2FeedState c2FeedState3 = new C2FeedState("EMPTY", 2);
        EMPTY = c2FeedState3;
        C2FeedState c2FeedState4 = new C2FeedState("ERROR", 3);
        ERROR = c2FeedState4;
        C2FeedState[] c2FeedStateArr = {c2FeedState, c2FeedState2, c2FeedState3, c2FeedState4};
        $VALUES = c2FeedStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2FeedStateArr);
    }

    public static C2FeedState valueOf(String str) {
        return (C2FeedState) Enum.valueOf(C2FeedState.class, str);
    }

    public C2FeedState(String str, int i) {
    }
}
