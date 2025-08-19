package com.ss.android.ugc.aweme.storytab.ui.holder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class StoryTabHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StoryTabHolderType[] $VALUES;
    public static final StoryTabHolderType POST;
    public static final StoryTabHolderType POST_IMAGE;
    public static final StoryTabHolderType PRIVIEW;
    public static final StoryTabHolderType PUBLISH;
    public static final StoryTabHolderType SECTION_DATE;
    public static final StoryTabHolderType SECTION_SPACE;
    public static final StoryTabHolderType SECTION_YEAR_TITLE;
    public static final StoryTabHolderType STORY_SHOOT;

    public static EnumEntries<StoryTabHolderType> getEntries() {
        return $ENTRIES;
    }

    public static StoryTabHolderType[] values() {
        return (StoryTabHolderType[]) $VALUES.clone();
    }

    static {
        StoryTabHolderType storyTabHolderType = new StoryTabHolderType("POST", 0);
        POST = storyTabHolderType;
        StoryTabHolderType storyTabHolderType2 = new StoryTabHolderType("POST_IMAGE", 1);
        POST_IMAGE = storyTabHolderType2;
        StoryTabHolderType storyTabHolderType3 = new StoryTabHolderType("PRIVIEW", 2);
        PRIVIEW = storyTabHolderType3;
        StoryTabHolderType storyTabHolderType4 = new StoryTabHolderType("PUBLISH", 3);
        PUBLISH = storyTabHolderType4;
        StoryTabHolderType storyTabHolderType5 = new StoryTabHolderType("SECTION_SPACE", 4);
        SECTION_SPACE = storyTabHolderType5;
        StoryTabHolderType storyTabHolderType6 = new StoryTabHolderType("SECTION_DATE", 5);
        SECTION_DATE = storyTabHolderType6;
        StoryTabHolderType storyTabHolderType7 = new StoryTabHolderType("SECTION_YEAR_TITLE", 6);
        SECTION_YEAR_TITLE = storyTabHolderType7;
        StoryTabHolderType storyTabHolderType8 = new StoryTabHolderType("STORY_SHOOT", 7);
        STORY_SHOOT = storyTabHolderType8;
        StoryTabHolderType[] storyTabHolderTypeArr = {storyTabHolderType, storyTabHolderType2, storyTabHolderType3, storyTabHolderType4, storyTabHolderType5, storyTabHolderType6, storyTabHolderType7, storyTabHolderType8};
        $VALUES = storyTabHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storyTabHolderTypeArr);
    }

    public static StoryTabHolderType valueOf(String str) {
        return (StoryTabHolderType) Enum.valueOf(StoryTabHolderType.class, str);
    }

    public StoryTabHolderType(String str, int i) {
    }
}
