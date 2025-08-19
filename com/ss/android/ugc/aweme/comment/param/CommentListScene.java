package com.ss.android.ugc.aweme.comment.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CommentListScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentListScene[] $VALUES;
    public static final CommentListScene AD_EVALUATION;
    public static final CommentListScene AI_SEARCH_ORIGINAL;
    public static final CommentListScene CHANNEL;
    public static final CommentListScene CHAPTER;
    public static final CommentListScene COMMENT_MEDIA_FEED;
    public static final CommentListScene DETAIL_PAGE;
    public static final CommentListScene FEED_COMMENT_TAG;
    public static final CommentListScene FLAME_POPUP;
    public static final CommentListScene GAME;
    public static final CommentListScene GOLD_INTERACTION;
    public static final CommentListScene HOT_SPOT;
    public static final CommentListScene HYBRID;
    public static final CommentListScene IMAGE_DETAIL;
    public static final CommentListScene LANDSCAPE;
    public static final CommentListScene LISTEN_AWEME;
    public static final CommentListScene LONG_ARTICLE;
    public static final CommentListScene MEDIUM_VIDEO;
    public static final CommentListScene MENTION_FEED;
    public static final CommentListScene MUSIC;
    public static final CommentListScene PLAY_REMOTE;
    public static final CommentListScene PRODUCT_EVALUATION;
    public static final CommentListScene RELATED_VIDEO;
    public static final CommentListScene SCHOOL_STORY;
    public static final CommentListScene SEARCH;
    public static final CommentListScene STORY_FLOW;
    public static final CommentListScene UNKNOWN;
    public static final CommentListScene VISUAL_SPEECH;

    public static EnumEntries<CommentListScene> getEntries() {
        return $ENTRIES;
    }

    public static CommentListScene[] values() {
        return (CommentListScene[]) $VALUES.clone();
    }

    static {
        CommentListScene commentListScene = new CommentListScene("UNKNOWN", 0);
        UNKNOWN = commentListScene;
        CommentListScene commentListScene2 = new CommentListScene("CHANNEL", 1);
        CHANNEL = commentListScene2;
        CommentListScene commentListScene3 = new CommentListScene("DETAIL_PAGE", 2);
        DETAIL_PAGE = commentListScene3;
        CommentListScene commentListScene4 = new CommentListScene("LANDSCAPE", 3);
        LANDSCAPE = commentListScene4;
        CommentListScene commentListScene5 = new CommentListScene("IMAGE_DETAIL", 4);
        IMAGE_DETAIL = commentListScene5;
        CommentListScene commentListScene6 = new CommentListScene("SEARCH", 5);
        SEARCH = commentListScene6;
        CommentListScene commentListScene7 = new CommentListScene("HOT_SPOT", 6);
        HOT_SPOT = commentListScene7;
        CommentListScene commentListScene8 = new CommentListScene("CHAPTER", 7);
        CHAPTER = commentListScene8;
        CommentListScene commentListScene9 = new CommentListScene("RELATED_VIDEO", 8);
        RELATED_VIDEO = commentListScene9;
        CommentListScene commentListScene10 = new CommentListScene("MEDIUM_VIDEO", 9);
        MEDIUM_VIDEO = commentListScene10;
        CommentListScene commentListScene11 = new CommentListScene("SCHOOL_STORY", 10);
        SCHOOL_STORY = commentListScene11;
        CommentListScene commentListScene12 = new CommentListScene("MUSIC", 11);
        MUSIC = commentListScene12;
        CommentListScene commentListScene13 = new CommentListScene("GAME", 12);
        GAME = commentListScene13;
        CommentListScene commentListScene14 = new CommentListScene("PLAY_REMOTE", 13);
        PLAY_REMOTE = commentListScene14;
        CommentListScene commentListScene15 = new CommentListScene("HYBRID", 14);
        HYBRID = commentListScene15;
        CommentListScene commentListScene16 = new CommentListScene("PRODUCT_EVALUATION", 15);
        PRODUCT_EVALUATION = commentListScene16;
        CommentListScene commentListScene17 = new CommentListScene("AD_EVALUATION", 16);
        AD_EVALUATION = commentListScene17;
        CommentListScene commentListScene18 = new CommentListScene("COMMENT_MEDIA_FEED", 17);
        COMMENT_MEDIA_FEED = commentListScene18;
        CommentListScene commentListScene19 = new CommentListScene("GOLD_INTERACTION", 18);
        GOLD_INTERACTION = commentListScene19;
        CommentListScene commentListScene20 = new CommentListScene("FEED_COMMENT_TAG", 19);
        FEED_COMMENT_TAG = commentListScene20;
        CommentListScene commentListScene21 = new CommentListScene("MENTION_FEED", 20);
        MENTION_FEED = commentListScene21;
        CommentListScene commentListScene22 = new CommentListScene("VISUAL_SPEECH", 21);
        VISUAL_SPEECH = commentListScene22;
        CommentListScene commentListScene23 = new CommentListScene("FLAME_POPUP", 22);
        FLAME_POPUP = commentListScene23;
        CommentListScene commentListScene24 = new CommentListScene("STORY_FLOW", 23);
        STORY_FLOW = commentListScene24;
        CommentListScene commentListScene25 = new CommentListScene("LISTEN_AWEME", 24);
        LISTEN_AWEME = commentListScene25;
        CommentListScene commentListScene26 = new CommentListScene("AI_SEARCH_ORIGINAL", 25);
        AI_SEARCH_ORIGINAL = commentListScene26;
        CommentListScene commentListScene27 = new CommentListScene("LONG_ARTICLE", 26);
        LONG_ARTICLE = commentListScene27;
        CommentListScene[] commentListSceneArr = {commentListScene, commentListScene2, commentListScene3, commentListScene4, commentListScene5, commentListScene6, commentListScene7, commentListScene8, commentListScene9, commentListScene10, commentListScene11, commentListScene12, commentListScene13, commentListScene14, commentListScene15, commentListScene16, commentListScene17, commentListScene18, commentListScene19, commentListScene20, commentListScene21, commentListScene22, commentListScene23, commentListScene24, commentListScene25, commentListScene26, commentListScene27};
        $VALUES = commentListSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentListSceneArr);
    }

    public static CommentListScene valueOf(String str) {
        return (CommentListScene) Enum.valueOf(CommentListScene.class, str);
    }

    public CommentListScene(String str, int i) {
    }
}
