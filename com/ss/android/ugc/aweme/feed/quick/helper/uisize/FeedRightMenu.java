package com.ss.android.ugc.aweme.feed.quick.helper.uisize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedRightMenu {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedRightMenu[] $VALUES;
    public static final FeedRightMenu AI_SEARCH;
    public static final FeedRightMenu AUTO_PLAY;
    public static final FeedRightMenu AVATAR;
    public static final FeedRightMenu C2_RECOMMEND;
    public static final FeedRightMenu COLLECT;
    public static final FeedRightMenu COMMENT;
    public static final FeedRightMenu DIGG;
    public static final FeedRightMenu DISLIKE;
    public static final FeedRightMenu FLAME;
    public static final FeedRightMenu FLOW;
    public static final FeedRightMenu GOLD_LIKE;
    public static final FeedRightMenu LISTEN_AWEME;
    public static final FeedRightMenu MOMENT_SHOOT;
    public static final FeedRightMenu MORE;
    public static final FeedRightMenu MUSIC;
    public static final FeedRightMenu MUTE;
    public static final FeedRightMenu RED_PACK;
    public static final FeedRightMenu REPLY;
    public static final FeedRightMenu SHARE;
    public static final FeedRightMenu WATCH_LATER;

    public static EnumEntries<FeedRightMenu> getEntries() {
        return $ENTRIES;
    }

    public static FeedRightMenu[] values() {
        return (FeedRightMenu[]) $VALUES.clone();
    }

    static {
        FeedRightMenu feedRightMenu = new FeedRightMenu("AVATAR", 0);
        AVATAR = feedRightMenu;
        FeedRightMenu feedRightMenu2 = new FeedRightMenu("DIGG", 1);
        DIGG = feedRightMenu2;
        FeedRightMenu feedRightMenu3 = new FeedRightMenu("COLLECT", 2);
        COLLECT = feedRightMenu3;
        FeedRightMenu feedRightMenu4 = new FeedRightMenu("COMMENT", 3);
        COMMENT = feedRightMenu4;
        FeedRightMenu feedRightMenu5 = new FeedRightMenu("REPLY", 4);
        REPLY = feedRightMenu5;
        FeedRightMenu feedRightMenu6 = new FeedRightMenu("SHARE", 5);
        SHARE = feedRightMenu6;
        FeedRightMenu feedRightMenu7 = new FeedRightMenu("MUSIC", 6);
        MUSIC = feedRightMenu7;
        FeedRightMenu feedRightMenu8 = new FeedRightMenu("DISLIKE", 7);
        DISLIKE = feedRightMenu8;
        FeedRightMenu feedRightMenu9 = new FeedRightMenu("FLOW", 8);
        FLOW = feedRightMenu9;
        FeedRightMenu feedRightMenu10 = new FeedRightMenu("FLAME", 9);
        FLAME = feedRightMenu10;
        FeedRightMenu feedRightMenu11 = new FeedRightMenu("MOMENT_SHOOT", 10);
        MOMENT_SHOOT = feedRightMenu11;
        FeedRightMenu feedRightMenu12 = new FeedRightMenu("MUTE", 11);
        MUTE = feedRightMenu12;
        FeedRightMenu feedRightMenu13 = new FeedRightMenu("GOLD_LIKE", 12);
        GOLD_LIKE = feedRightMenu13;
        FeedRightMenu feedRightMenu14 = new FeedRightMenu("AUTO_PLAY", 13);
        AUTO_PLAY = feedRightMenu14;
        FeedRightMenu feedRightMenu15 = new FeedRightMenu("RED_PACK", 14);
        RED_PACK = feedRightMenu15;
        FeedRightMenu feedRightMenu16 = new FeedRightMenu("C2_RECOMMEND", 15);
        C2_RECOMMEND = feedRightMenu16;
        FeedRightMenu feedRightMenu17 = new FeedRightMenu("MORE", 16);
        MORE = feedRightMenu17;
        FeedRightMenu feedRightMenu18 = new FeedRightMenu("LISTEN_AWEME", 17);
        LISTEN_AWEME = feedRightMenu18;
        FeedRightMenu feedRightMenu19 = new FeedRightMenu("AI_SEARCH", 18);
        AI_SEARCH = feedRightMenu19;
        FeedRightMenu feedRightMenu20 = new FeedRightMenu("WATCH_LATER", 19);
        WATCH_LATER = feedRightMenu20;
        FeedRightMenu[] feedRightMenuArr = {feedRightMenu, feedRightMenu2, feedRightMenu3, feedRightMenu4, feedRightMenu5, feedRightMenu6, feedRightMenu7, feedRightMenu8, feedRightMenu9, feedRightMenu10, feedRightMenu11, feedRightMenu12, feedRightMenu13, feedRightMenu14, feedRightMenu15, feedRightMenu16, feedRightMenu17, feedRightMenu18, feedRightMenu19, feedRightMenu20};
        $VALUES = feedRightMenuArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedRightMenuArr);
    }

    public static FeedRightMenu valueOf(String str) {
        return (FeedRightMenu) Enum.valueOf(FeedRightMenu.class, str);
    }

    public FeedRightMenu(String str, int i) {
    }
}
