package com.ss.android.ugc.aweme.comment.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CommentPublishScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentPublishScene[] $VALUES;
    public static final CommentPublishScene AD_EVALUATION;
    public static final CommentPublishScene AI_ORIGINAL_PAGE;
    public static final CommentPublishScene BOOK_PAGE;
    public static final CommentPublishScene COMMENT_LIST;
    public static final CommentPublishScene COMMENT_MANAGER_PAGE;
    public static final CommentPublishScene COMMENT_MEDIA_FEED;
    public static final CommentPublishScene COMMENT_QUICKLY;
    public static final CommentPublishScene DANMAKU;
    public static final CommentPublishScene DETAIL_PAGE;
    public static final CommentPublishScene FORWARD;
    public static final CommentPublishScene FRIENDS;
    public static final CommentPublishScene HOT_SPOT;
    public static final CommentPublishScene HYBRID;
    public static final CommentPublishScene IMAGE_DETAIL;
    public static final CommentPublishScene JX_FEED;
    public static final CommentPublishScene LISTEN_AWEME;
    public static final CommentPublishScene LONG_ARTICLE;
    public static final CommentPublishScene LOTTERY;
    public static final CommentPublishScene MARK_ANCHOR_COMMENT;
    public static final CommentPublishScene MENTION_FEED;
    public static final CommentPublishScene NOTICE;
    public static final CommentPublishScene PRODUCT_EVALUATION;
    public static final CommentPublishScene RELATED_RECOMMEND;
    public static final CommentPublishScene SCHOOL_STORY;
    public static final CommentPublishScene SEARCH;
    public static final CommentPublishScene UNKNOWN;

    public static EnumEntries<CommentPublishScene> getEntries() {
        return $ENTRIES;
    }

    public static CommentPublishScene[] values() {
        return (CommentPublishScene[]) $VALUES.clone();
    }

    static {
        CommentPublishScene commentPublishScene = new CommentPublishScene("UNKNOWN", 0);
        UNKNOWN = commentPublishScene;
        CommentPublishScene commentPublishScene2 = new CommentPublishScene("COMMENT_LIST", 1);
        COMMENT_LIST = commentPublishScene2;
        CommentPublishScene commentPublishScene3 = new CommentPublishScene("COMMENT_MEDIA_FEED", 2);
        COMMENT_MEDIA_FEED = commentPublishScene3;
        CommentPublishScene commentPublishScene4 = new CommentPublishScene("DETAIL_PAGE", 3);
        DETAIL_PAGE = commentPublishScene4;
        CommentPublishScene commentPublishScene5 = new CommentPublishScene("IMAGE_DETAIL", 4);
        IMAGE_DETAIL = commentPublishScene5;
        CommentPublishScene commentPublishScene6 = new CommentPublishScene("NOTICE", 5);
        NOTICE = commentPublishScene6;
        CommentPublishScene commentPublishScene7 = new CommentPublishScene("COMMENT_QUICKLY", 6);
        COMMENT_QUICKLY = commentPublishScene7;
        CommentPublishScene commentPublishScene8 = new CommentPublishScene("DANMAKU", 7);
        DANMAKU = commentPublishScene8;
        CommentPublishScene commentPublishScene9 = new CommentPublishScene("BOOK_PAGE", 8);
        BOOK_PAGE = commentPublishScene9;
        CommentPublishScene commentPublishScene10 = new CommentPublishScene("SEARCH", 9);
        SEARCH = commentPublishScene10;
        CommentPublishScene commentPublishScene11 = new CommentPublishScene("HOT_SPOT", 10);
        HOT_SPOT = commentPublishScene11;
        CommentPublishScene commentPublishScene12 = new CommentPublishScene("FRIENDS", 11);
        FRIENDS = commentPublishScene12;
        CommentPublishScene commentPublishScene13 = new CommentPublishScene("PRODUCT_EVALUATION", 12);
        PRODUCT_EVALUATION = commentPublishScene13;
        CommentPublishScene commentPublishScene14 = new CommentPublishScene("AD_EVALUATION", 13);
        AD_EVALUATION = commentPublishScene14;
        CommentPublishScene commentPublishScene15 = new CommentPublishScene("HYBRID", 14);
        HYBRID = commentPublishScene15;
        CommentPublishScene commentPublishScene16 = new CommentPublishScene("RELATED_RECOMMEND", 15);
        RELATED_RECOMMEND = commentPublishScene16;
        CommentPublishScene commentPublishScene17 = new CommentPublishScene("MENTION_FEED", 16);
        MENTION_FEED = commentPublishScene17;
        CommentPublishScene commentPublishScene18 = new CommentPublishScene("COMMENT_MANAGER_PAGE", 17);
        COMMENT_MANAGER_PAGE = commentPublishScene18;
        CommentPublishScene commentPublishScene19 = new CommentPublishScene("LOTTERY", 18);
        LOTTERY = commentPublishScene19;
        CommentPublishScene commentPublishScene20 = new CommentPublishScene("SCHOOL_STORY", 19);
        SCHOOL_STORY = commentPublishScene20;
        CommentPublishScene commentPublishScene21 = new CommentPublishScene("FORWARD", 20);
        FORWARD = commentPublishScene21;
        CommentPublishScene commentPublishScene22 = new CommentPublishScene("JX_FEED", 21);
        JX_FEED = commentPublishScene22;
        CommentPublishScene commentPublishScene23 = new CommentPublishScene("LISTEN_AWEME", 22);
        LISTEN_AWEME = commentPublishScene23;
        CommentPublishScene commentPublishScene24 = new CommentPublishScene("AI_ORIGINAL_PAGE", 23);
        AI_ORIGINAL_PAGE = commentPublishScene24;
        CommentPublishScene commentPublishScene25 = new CommentPublishScene("LONG_ARTICLE", 24);
        LONG_ARTICLE = commentPublishScene25;
        CommentPublishScene commentPublishScene26 = new CommentPublishScene("MARK_ANCHOR_COMMENT", 25);
        MARK_ANCHOR_COMMENT = commentPublishScene26;
        CommentPublishScene[] commentPublishSceneArr = {commentPublishScene, commentPublishScene2, commentPublishScene3, commentPublishScene4, commentPublishScene5, commentPublishScene6, commentPublishScene7, commentPublishScene8, commentPublishScene9, commentPublishScene10, commentPublishScene11, commentPublishScene12, commentPublishScene13, commentPublishScene14, commentPublishScene15, commentPublishScene16, commentPublishScene17, commentPublishScene18, commentPublishScene19, commentPublishScene20, commentPublishScene21, commentPublishScene22, commentPublishScene23, commentPublishScene24, commentPublishScene25, commentPublishScene26};
        $VALUES = commentPublishSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentPublishSceneArr);
    }

    public static CommentPublishScene valueOf(String str) {
        return (CommentPublishScene) Enum.valueOf(CommentPublishScene.class, str);
    }

    public CommentPublishScene(String str, int i) {
    }
}
