package com.ss.android.ugc.aweme.feed.recommend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FamiliarRecommendScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FamiliarRecommendScene[] $VALUES;
    public static final FamiliarRecommendScene CHAT;
    public static final FamiliarRecommendScene COMPILATION_PLAY;
    public static final FamiliarRecommendScene GENERAL_SEARCH;
    public static final FamiliarRecommendScene HOMEPAGE_FOLLOW;
    public static final FamiliarRecommendScene HOMEPAGE_FRESH;
    public static final FamiliarRecommendScene HOMEPAGE_HOT;
    public static final FamiliarRecommendScene HOMEPAGE_MEDIUMVIDEO;
    public static final FamiliarRecommendScene HOMEPAGE_TRENDING;
    public static final FamiliarRecommendScene MEDIA_HISTORY;
    public static final FamiliarRecommendScene MESSAGE;
    public static final FamiliarRecommendScene OTHERS_HOMEPAGE;
    public static final FamiliarRecommendScene PERSONAL_HOMEPAGE;
    public static final FamiliarRecommendScene SEARCH_RESULT;
    public static final FamiliarRecommendScene SINGLE_SONG;
    public static final FamiliarRecommendScene TRENDING_PAGE;

    public static EnumEntries<FamiliarRecommendScene> getEntries() {
        return $ENTRIES;
    }

    public static FamiliarRecommendScene[] values() {
        return (FamiliarRecommendScene[]) $VALUES.clone();
    }

    static {
        FamiliarRecommendScene familiarRecommendScene = new FamiliarRecommendScene("HOMEPAGE_HOT", 0);
        HOMEPAGE_HOT = familiarRecommendScene;
        FamiliarRecommendScene familiarRecommendScene2 = new FamiliarRecommendScene("OTHERS_HOMEPAGE", 1);
        OTHERS_HOMEPAGE = familiarRecommendScene2;
        FamiliarRecommendScene familiarRecommendScene3 = new FamiliarRecommendScene("HOMEPAGE_FOLLOW", 2);
        HOMEPAGE_FOLLOW = familiarRecommendScene3;
        FamiliarRecommendScene familiarRecommendScene4 = new FamiliarRecommendScene("GENERAL_SEARCH", 3);
        GENERAL_SEARCH = familiarRecommendScene4;
        FamiliarRecommendScene familiarRecommendScene5 = new FamiliarRecommendScene("HOMEPAGE_FRESH", 4);
        HOMEPAGE_FRESH = familiarRecommendScene5;
        FamiliarRecommendScene familiarRecommendScene6 = new FamiliarRecommendScene("CHAT", 5);
        CHAT = familiarRecommendScene6;
        FamiliarRecommendScene familiarRecommendScene7 = new FamiliarRecommendScene("PERSONAL_HOMEPAGE", 6);
        PERSONAL_HOMEPAGE = familiarRecommendScene7;
        FamiliarRecommendScene familiarRecommendScene8 = new FamiliarRecommendScene("MESSAGE", 7);
        MESSAGE = familiarRecommendScene8;
        FamiliarRecommendScene familiarRecommendScene9 = new FamiliarRecommendScene("TRENDING_PAGE", 8);
        TRENDING_PAGE = familiarRecommendScene9;
        FamiliarRecommendScene familiarRecommendScene10 = new FamiliarRecommendScene("HOMEPAGE_TRENDING", 9);
        HOMEPAGE_TRENDING = familiarRecommendScene10;
        FamiliarRecommendScene familiarRecommendScene11 = new FamiliarRecommendScene("HOMEPAGE_MEDIUMVIDEO", 10);
        HOMEPAGE_MEDIUMVIDEO = familiarRecommendScene11;
        FamiliarRecommendScene familiarRecommendScene12 = new FamiliarRecommendScene("COMPILATION_PLAY", 11);
        COMPILATION_PLAY = familiarRecommendScene12;
        FamiliarRecommendScene familiarRecommendScene13 = new FamiliarRecommendScene("MEDIA_HISTORY", 12);
        MEDIA_HISTORY = familiarRecommendScene13;
        FamiliarRecommendScene familiarRecommendScene14 = new FamiliarRecommendScene("SINGLE_SONG", 13);
        SINGLE_SONG = familiarRecommendScene14;
        FamiliarRecommendScene familiarRecommendScene15 = new FamiliarRecommendScene("SEARCH_RESULT", 14);
        SEARCH_RESULT = familiarRecommendScene15;
        FamiliarRecommendScene[] familiarRecommendSceneArr = {familiarRecommendScene, familiarRecommendScene2, familiarRecommendScene3, familiarRecommendScene4, familiarRecommendScene5, familiarRecommendScene6, familiarRecommendScene7, familiarRecommendScene8, familiarRecommendScene9, familiarRecommendScene10, familiarRecommendScene11, familiarRecommendScene12, familiarRecommendScene13, familiarRecommendScene14, familiarRecommendScene15};
        $VALUES = familiarRecommendSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(familiarRecommendSceneArr);
    }

    public static FamiliarRecommendScene valueOf(String str) {
        return (FamiliarRecommendScene) Enum.valueOf(FamiliarRecommendScene.class, str);
    }

    public FamiliarRecommendScene(String str, int i) {
    }
}
