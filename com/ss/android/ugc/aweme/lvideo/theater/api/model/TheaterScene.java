package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class TheaterScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TheaterScene[] $VALUES;
    public static final TheaterScene PadChildSecondPage;
    public static final TheaterScene PadChildSkyLight;
    public static final TheaterScene PadCinemaTab;
    public static final TheaterScene PayVideoPaid;
    public static final TheaterScene PaymentRecommend;
    public static final TheaterScene RELATE_RECOMMEND;
    public static final TheaterScene SubAppointment;
    public static final TheaterScene SubCollection;
    public static final TheaterScene SubHistory;
    public static final TheaterScene SubOrderList;
    public static final TheaterScene TheaterBanner;
    public static final TheaterScene TheaterFeed;
    public static final TheaterScene TheaterHistory;
    public static final TheaterScene TheaterLibrary;
    public static final TheaterScene TheaterOperation;
    public static final TheaterScene Unknown;
    public static final TheaterScene UserProfileFavourite;
    public final int value;

    public static EnumEntries<TheaterScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TheaterScene[] values() {
        return (TheaterScene[]) $VALUES.clone();
    }

    static {
        TheaterScene theaterScene = new TheaterScene("Unknown", 0, 0);
        Unknown = theaterScene;
        TheaterScene theaterScene2 = new TheaterScene("TheaterBanner", 1, 1);
        TheaterBanner = theaterScene2;
        TheaterScene theaterScene3 = new TheaterScene("TheaterLibrary", 2, 2);
        TheaterLibrary = theaterScene3;
        TheaterScene theaterScene4 = new TheaterScene("TheaterHistory", 3, 3);
        TheaterHistory = theaterScene4;
        TheaterScene theaterScene5 = new TheaterScene("TheaterFeed", 4, 4);
        TheaterFeed = theaterScene5;
        TheaterScene theaterScene6 = new TheaterScene("TheaterOperation", 5, 5);
        TheaterOperation = theaterScene6;
        TheaterScene theaterScene7 = new TheaterScene("SubHistory", 6, 6);
        SubHistory = theaterScene7;
        TheaterScene theaterScene8 = new TheaterScene("SubCollection", 7, 7);
        SubCollection = theaterScene8;
        TheaterScene theaterScene9 = new TheaterScene("SubAppointment", 8, 8);
        SubAppointment = theaterScene9;
        TheaterScene theaterScene10 = new TheaterScene("SubOrderList", 9, 9);
        SubOrderList = theaterScene10;
        TheaterScene theaterScene11 = new TheaterScene("UserProfileFavourite", 10, 10);
        UserProfileFavourite = theaterScene11;
        TheaterScene theaterScene12 = new TheaterScene("PaymentRecommend", 11, 11);
        PaymentRecommend = theaterScene12;
        TheaterScene theaterScene13 = new TheaterScene("RELATE_RECOMMEND", 12, 14);
        RELATE_RECOMMEND = theaterScene13;
        TheaterScene theaterScene14 = new TheaterScene("PadCinemaTab", 13, 15);
        PadCinemaTab = theaterScene14;
        TheaterScene theaterScene15 = new TheaterScene("PadChildSkyLight", 14, 16);
        PadChildSkyLight = theaterScene15;
        TheaterScene theaterScene16 = new TheaterScene("PadChildSecondPage", 15, 17);
        PadChildSecondPage = theaterScene16;
        TheaterScene theaterScene17 = new TheaterScene("PayVideoPaid", 16, 19);
        PayVideoPaid = theaterScene17;
        TheaterScene[] theaterSceneArr = {theaterScene, theaterScene2, theaterScene3, theaterScene4, theaterScene5, theaterScene6, theaterScene7, theaterScene8, theaterScene9, theaterScene10, theaterScene11, theaterScene12, theaterScene13, theaterScene14, theaterScene15, theaterScene16, theaterScene17};
        $VALUES = theaterSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(theaterSceneArr);
    }

    public static TheaterScene valueOf(String str) {
        return (TheaterScene) Enum.valueOf(TheaterScene.class, str);
    }

    public TheaterScene(String str, int i, int i2) {
        this.value = i2;
    }
}
