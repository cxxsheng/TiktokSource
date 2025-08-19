package com.ss.android.ugc.aweme.detail.ultra;

import X.C551580LdR;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DetailFeedScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailFeedScene[] $VALUES;
    public static final C551580LdR Companion;
    public static final DetailFeedScene GENERAL;
    public static final DetailFeedScene HOMEPAGE_HANGOUT;
    public static final DetailFeedScene HOMEPAGE_SQUARE;
    public static final DetailFeedScene LEGOU_DISCOVERY;
    public static final DetailFeedScene MINIGAME_FEED_GAME;
    public static final DetailFeedScene OTHERS_HOMEPAGE;
    public static final DetailFeedScene PERSONAL_HOMEPAGE;
    public static final DetailFeedScene RECOMMEND_PAGE;
    public final String value;

    public static EnumEntries<DetailFeedScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DetailFeedScene[] values() {
        return (DetailFeedScene[]) $VALUES.clone();
    }

    static {
        DetailFeedScene detailFeedScene = new DetailFeedScene("GENERAL", 0, "general");
        GENERAL = detailFeedScene;
        DetailFeedScene detailFeedScene2 = new DetailFeedScene("HOMEPAGE_HANGOUT", 1, "homepage_hangout");
        HOMEPAGE_HANGOUT = detailFeedScene2;
        DetailFeedScene detailFeedScene3 = new DetailFeedScene("HOMEPAGE_SQUARE", 2, "homepage_square");
        HOMEPAGE_SQUARE = detailFeedScene3;
        DetailFeedScene detailFeedScene4 = new DetailFeedScene("PERSONAL_HOMEPAGE", 3, "personal_homepage");
        PERSONAL_HOMEPAGE = detailFeedScene4;
        DetailFeedScene detailFeedScene5 = new DetailFeedScene("OTHERS_HOMEPAGE", 4, "others_homepage");
        OTHERS_HOMEPAGE = detailFeedScene5;
        DetailFeedScene detailFeedScene6 = new DetailFeedScene("RECOMMEND_PAGE", 5, "recommend_page");
        RECOMMEND_PAGE = detailFeedScene6;
        DetailFeedScene detailFeedScene7 = new DetailFeedScene("MINIGAME_FEED_GAME", 6, "minigame_feed_game");
        MINIGAME_FEED_GAME = detailFeedScene7;
        DetailFeedScene detailFeedScene8 = new DetailFeedScene("LEGOU_DISCOVERY", 7, "discovery_goods_detail_page");
        LEGOU_DISCOVERY = detailFeedScene8;
        DetailFeedScene[] detailFeedSceneArr = {detailFeedScene, detailFeedScene2, detailFeedScene3, detailFeedScene4, detailFeedScene5, detailFeedScene6, detailFeedScene7, detailFeedScene8};
        $VALUES = detailFeedSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailFeedSceneArr);
        Companion = new C551580LdR();
    }

    public static DetailFeedScene valueOf(String str) {
        return (DetailFeedScene) Enum.valueOf(DetailFeedScene.class, str);
    }

    public DetailFeedScene(String str, int i, String str2) {
        this.value = str2;
    }
}
