package com.ss.android.ugc.aweme.familiar.story;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class StoryFlowPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StoryFlowPageState[] $VALUES;
    public static final StoryFlowPageState CONTENT;
    public static final StoryFlowPageState EMPTY;
    public static final StoryFlowPageState ERROR;
    public static final StoryFlowPageState LOADING;
    public static final StoryFlowPageState UNKNOWN;

    public static EnumEntries<StoryFlowPageState> getEntries() {
        return $ENTRIES;
    }

    public static StoryFlowPageState[] values() {
        return (StoryFlowPageState[]) $VALUES.clone();
    }

    static {
        StoryFlowPageState storyFlowPageState = new StoryFlowPageState("UNKNOWN", 0);
        UNKNOWN = storyFlowPageState;
        StoryFlowPageState storyFlowPageState2 = new StoryFlowPageState("CONTENT", 1);
        CONTENT = storyFlowPageState2;
        StoryFlowPageState storyFlowPageState3 = new StoryFlowPageState("LOADING", 2);
        LOADING = storyFlowPageState3;
        StoryFlowPageState storyFlowPageState4 = new StoryFlowPageState("EMPTY", 3);
        EMPTY = storyFlowPageState4;
        StoryFlowPageState storyFlowPageState5 = new StoryFlowPageState("ERROR", 4);
        ERROR = storyFlowPageState5;
        StoryFlowPageState[] storyFlowPageStateArr = {storyFlowPageState, storyFlowPageState2, storyFlowPageState3, storyFlowPageState4, storyFlowPageState5};
        $VALUES = storyFlowPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storyFlowPageStateArr);
    }

    public static StoryFlowPageState valueOf(String str) {
        return (StoryFlowPageState) Enum.valueOf(StoryFlowPageState.class, str);
    }

    public StoryFlowPageState(String str, int i) {
    }
}
