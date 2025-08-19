package com.ss.android.ugc.aweme.discover.mixfeed.components;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class SearchComponentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchComponentType[] $VALUES;
    public static final SearchComponentType AVATAR;
    public static final SearchComponentType BOTTOM_BAR;
    public static final SearchComponentType COLLECT;
    public static final SearchComponentType COMMENT;
    public static final SearchComponentType CoverTag;
    public static final SearchComponentType CustomTag;
    public static final SearchComponentType DIGG;
    public static final SearchComponentType FEEDBACK;
    public static final SearchComponentType HEADER_CONTENT;
    public static final SearchComponentType HEADER_GROUP;
    public static final SearchComponentType INTERACTION_GROUP;
    public static final SearchComponentType PARAGRAPH_TEXT;
    public static final SearchComponentType PaidTag;
    public static final SearchComponentType SHARE;
    public static final SearchComponentType SMASK_BOTTOM_LEFT_MODULE;
    public static final SearchComponentType SMASK_BOTTOM_MODULE;
    public static final SearchComponentType SMASK_TOP_LEFT_MODULE;
    public static final SearchComponentType SMASK_TOP_LEFT_MODULE_USER;
    public static final SearchComponentType STRONG_ANCHOR;
    public static final SearchComponentType VIDEO;
    public static final SearchComponentType VIDEO_PLAYER;
    public static final SearchComponentType VIDEO_TO_TEXT;
    public static final SearchComponentType WEAK_ANCHOR;
    public final String componentName;

    public static EnumEntries<SearchComponentType> getEntries() {
        return $ENTRIES;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public static SearchComponentType[] values() {
        return (SearchComponentType[]) $VALUES.clone();
    }

    static {
        SearchComponentType searchComponentType = new SearchComponentType("PARAGRAPH_TEXT", 0, "ParagraphText");
        PARAGRAPH_TEXT = searchComponentType;
        SearchComponentType searchComponentType2 = new SearchComponentType("VIDEO", 1, "Video");
        VIDEO = searchComponentType2;
        SearchComponentType searchComponentType3 = new SearchComponentType("HEADER_GROUP", 2, "HeaderGroup");
        HEADER_GROUP = searchComponentType3;
        SearchComponentType searchComponentType4 = new SearchComponentType("AVATAR", 3, "Avatar");
        AVATAR = searchComponentType4;
        SearchComponentType searchComponentType5 = new SearchComponentType("FEEDBACK", 4, "Feedback");
        FEEDBACK = searchComponentType5;
        SearchComponentType searchComponentType6 = new SearchComponentType("HEADER_CONTENT", 5, "HeaderContent");
        HEADER_CONTENT = searchComponentType6;
        SearchComponentType searchComponentType7 = new SearchComponentType("WEAK_ANCHOR", 6, "WeakAnchor");
        WEAK_ANCHOR = searchComponentType7;
        SearchComponentType searchComponentType8 = new SearchComponentType("STRONG_ANCHOR", 7, "StrongAnchor");
        STRONG_ANCHOR = searchComponentType8;
        SearchComponentType searchComponentType9 = new SearchComponentType("VIDEO_PLAYER", 8, "VideoPlayer");
        VIDEO_PLAYER = searchComponentType9;
        SearchComponentType searchComponentType10 = new SearchComponentType("SMASK_TOP_LEFT_MODULE", 9, "SMaskTopLeftModule");
        SMASK_TOP_LEFT_MODULE = searchComponentType10;
        SearchComponentType searchComponentType11 = new SearchComponentType("CoverTag", 10, "CoverTag");
        CoverTag = searchComponentType11;
        SearchComponentType searchComponentType12 = new SearchComponentType("PaidTag", 11, "PaidTag");
        PaidTag = searchComponentType12;
        SearchComponentType searchComponentType13 = new SearchComponentType("CustomTag", 12, "CustomTag");
        CustomTag = searchComponentType13;
        SearchComponentType searchComponentType14 = new SearchComponentType("SMASK_BOTTOM_LEFT_MODULE", 13, "SMaskBottomLeftModule");
        SMASK_BOTTOM_LEFT_MODULE = searchComponentType14;
        SearchComponentType searchComponentType15 = new SearchComponentType("SMASK_TOP_LEFT_MODULE_USER", 14, "SMaskTopLeftModuleUser");
        SMASK_TOP_LEFT_MODULE_USER = searchComponentType15;
        SearchComponentType searchComponentType16 = new SearchComponentType("VIDEO_TO_TEXT", 15, "video_to_text");
        VIDEO_TO_TEXT = searchComponentType16;
        SearchComponentType searchComponentType17 = new SearchComponentType("SMASK_BOTTOM_MODULE", 16, "SMaskBottomModule");
        SMASK_BOTTOM_MODULE = searchComponentType17;
        SearchComponentType searchComponentType18 = new SearchComponentType("INTERACTION_GROUP", 17, "InteractionGroup");
        INTERACTION_GROUP = searchComponentType18;
        SearchComponentType searchComponentType19 = new SearchComponentType("DIGG", 18, "Digg");
        DIGG = searchComponentType19;
        SearchComponentType searchComponentType20 = new SearchComponentType("COMMENT", 19, "Comment");
        COMMENT = searchComponentType20;
        SearchComponentType searchComponentType21 = new SearchComponentType("COLLECT", 20, "Collect");
        COLLECT = searchComponentType21;
        SearchComponentType searchComponentType22 = new SearchComponentType("SHARE", 21, "Share");
        SHARE = searchComponentType22;
        SearchComponentType searchComponentType23 = new SearchComponentType("BOTTOM_BAR", 22, "BottomBar");
        BOTTOM_BAR = searchComponentType23;
        SearchComponentType[] searchComponentTypeArr = {searchComponentType, searchComponentType2, searchComponentType3, searchComponentType4, searchComponentType5, searchComponentType6, searchComponentType7, searchComponentType8, searchComponentType9, searchComponentType10, searchComponentType11, searchComponentType12, searchComponentType13, searchComponentType14, searchComponentType15, searchComponentType16, searchComponentType17, searchComponentType18, searchComponentType19, searchComponentType20, searchComponentType21, searchComponentType22, searchComponentType23};
        $VALUES = searchComponentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchComponentTypeArr);
    }

    public static SearchComponentType valueOf(String str) {
        return (SearchComponentType) Enum.valueOf(SearchComponentType.class, str);
    }

    public SearchComponentType(String str, int i, String str2) {
        this.componentName = str2;
    }
}
