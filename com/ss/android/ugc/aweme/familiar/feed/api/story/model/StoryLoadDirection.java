package com.ss.android.ugc.aweme.familiar.feed.api.story.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class StoryLoadDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StoryLoadDirection[] $VALUES;
    public static final StoryLoadDirection LOAD_MORE;
    public static final StoryLoadDirection LOAD_PRE;
    public final int value;

    public static EnumEntries<StoryLoadDirection> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StoryLoadDirection[] values() {
        return (StoryLoadDirection[]) $VALUES.clone();
    }

    static {
        StoryLoadDirection storyLoadDirection = new StoryLoadDirection("LOAD_MORE", 0, 0);
        LOAD_MORE = storyLoadDirection;
        StoryLoadDirection storyLoadDirection2 = new StoryLoadDirection("LOAD_PRE", 1, 1);
        LOAD_PRE = storyLoadDirection2;
        StoryLoadDirection[] storyLoadDirectionArr = {storyLoadDirection, storyLoadDirection2};
        $VALUES = storyLoadDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storyLoadDirectionArr);
    }

    public static StoryLoadDirection valueOf(String str) {
        return (StoryLoadDirection) Enum.valueOf(StoryLoadDirection.class, str);
    }

    public StoryLoadDirection(String str, int i, int i2) {
        this.value = i2;
    }
}
