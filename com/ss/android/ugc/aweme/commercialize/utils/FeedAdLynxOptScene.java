package com.ss.android.ugc.aweme.commercialize.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class FeedAdLynxOptScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdLynxOptScene[] $VALUES;
    public static final FeedAdLynxOptScene AD_ANCHOR;
    public static final FeedAdLynxOptScene AD_BOTTOM_LABEL;
    public static final FeedAdLynxOptScene AD_BUTTON;
    public static final FeedAdLynxOptScene AD_CARD;
    public static final FeedAdLynxOptScene AD_FEEDBACK;
    public static final FeedAdLynxOptScene AD_LIGHT_WEB_PAGE;
    public static final FeedAdLynxOptScene AD_MASK;
    public static final FeedAdLynxOptScene AD_POPUP_WEB_PAGE;
    public static final FeedAdLynxOptScene AD_RIFLE_INTERACTION;
    public static final FeedAdLynxOptScene AD_RIFLE_LAND_PAGE;
    public static final FeedAdLynxOptScene AD_RIFLE_LYNX_BUTTON;
    public static final FeedAdLynxOptScene AD_RIFLE_MIX_CARD;

    public static EnumEntries<FeedAdLynxOptScene> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdLynxOptScene[] values() {
        return (FeedAdLynxOptScene[]) $VALUES.clone();
    }

    static {
        FeedAdLynxOptScene feedAdLynxOptScene = new FeedAdLynxOptScene("AD_CARD", 0);
        AD_CARD = feedAdLynxOptScene;
        FeedAdLynxOptScene feedAdLynxOptScene2 = new FeedAdLynxOptScene("AD_BUTTON", 1);
        AD_BUTTON = feedAdLynxOptScene2;
        FeedAdLynxOptScene feedAdLynxOptScene3 = new FeedAdLynxOptScene("AD_BOTTOM_LABEL", 2);
        AD_BOTTOM_LABEL = feedAdLynxOptScene3;
        FeedAdLynxOptScene feedAdLynxOptScene4 = new FeedAdLynxOptScene("AD_FEEDBACK", 3);
        AD_FEEDBACK = feedAdLynxOptScene4;
        FeedAdLynxOptScene feedAdLynxOptScene5 = new FeedAdLynxOptScene("AD_MASK", 4);
        AD_MASK = feedAdLynxOptScene5;
        FeedAdLynxOptScene feedAdLynxOptScene6 = new FeedAdLynxOptScene("AD_LIGHT_WEB_PAGE", 5);
        AD_LIGHT_WEB_PAGE = feedAdLynxOptScene6;
        FeedAdLynxOptScene feedAdLynxOptScene7 = new FeedAdLynxOptScene("AD_ANCHOR", 6);
        AD_ANCHOR = feedAdLynxOptScene7;
        FeedAdLynxOptScene feedAdLynxOptScene8 = new FeedAdLynxOptScene("AD_POPUP_WEB_PAGE", 7);
        AD_POPUP_WEB_PAGE = feedAdLynxOptScene8;
        FeedAdLynxOptScene feedAdLynxOptScene9 = new FeedAdLynxOptScene("AD_RIFLE_LYNX_BUTTON", 8);
        AD_RIFLE_LYNX_BUTTON = feedAdLynxOptScene9;
        FeedAdLynxOptScene feedAdLynxOptScene10 = new FeedAdLynxOptScene("AD_RIFLE_MIX_CARD", 9);
        AD_RIFLE_MIX_CARD = feedAdLynxOptScene10;
        FeedAdLynxOptScene feedAdLynxOptScene11 = new FeedAdLynxOptScene("AD_RIFLE_INTERACTION", 10);
        AD_RIFLE_INTERACTION = feedAdLynxOptScene11;
        FeedAdLynxOptScene feedAdLynxOptScene12 = new FeedAdLynxOptScene("AD_RIFLE_LAND_PAGE", 11);
        AD_RIFLE_LAND_PAGE = feedAdLynxOptScene12;
        FeedAdLynxOptScene[] feedAdLynxOptSceneArr = {feedAdLynxOptScene, feedAdLynxOptScene2, feedAdLynxOptScene3, feedAdLynxOptScene4, feedAdLynxOptScene5, feedAdLynxOptScene6, feedAdLynxOptScene7, feedAdLynxOptScene8, feedAdLynxOptScene9, feedAdLynxOptScene10, feedAdLynxOptScene11, feedAdLynxOptScene12};
        $VALUES = feedAdLynxOptSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdLynxOptSceneArr);
    }

    public static FeedAdLynxOptScene valueOf(String str) {
        return (FeedAdLynxOptScene) Enum.valueOf(FeedAdLynxOptScene.class, str);
    }

    public FeedAdLynxOptScene(String str, int i) {
    }
}
