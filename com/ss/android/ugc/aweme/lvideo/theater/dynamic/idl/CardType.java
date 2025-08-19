package com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType BANNER;
    public static final CardType FE_ANNIEX_CARD;
    public static final CardType FE_HUNTER_CARD;
    public static final CardType KING_KONG;
    public static final CardType LV_THEATER_DIRECT;
    public static final CardType LV_THEATER_RECOMMEND_LONG_VIDEO;
    public static final CardType LV_THEATER_RECOMMEND_RESERVATION;
    public static final CardType LV_THEATER_RECOMMEND_SERIES;
    public static final CardType SPACE;
    public static final CardType TITLE;
    public static final CardType TREND_LIVE;
    public static final CardType UNKNOWN;
    public static final CardType WATCHED_HISTORY;
    public final int VALUE;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("UNKNOWN", 0, 0);
        UNKNOWN = cardType;
        CardType cardType2 = new CardType("BANNER", 1, 1);
        BANNER = cardType2;
        CardType cardType3 = new CardType("KING_KONG", 2, 2);
        KING_KONG = cardType3;
        CardType cardType4 = new CardType("WATCHED_HISTORY", 3, 3);
        WATCHED_HISTORY = cardType4;
        CardType cardType5 = new CardType("TREND_LIVE", 4, 4);
        TREND_LIVE = cardType5;
        CardType cardType6 = new CardType("LV_THEATER_DIRECT", 5, 5);
        LV_THEATER_DIRECT = cardType6;
        CardType cardType7 = new CardType("LV_THEATER_RECOMMEND_LONG_VIDEO", 6, 6);
        LV_THEATER_RECOMMEND_LONG_VIDEO = cardType7;
        CardType cardType8 = new CardType("LV_THEATER_RECOMMEND_SERIES", 7, 7);
        LV_THEATER_RECOMMEND_SERIES = cardType8;
        CardType cardType9 = new CardType("FE_ANNIEX_CARD", 8, 8);
        FE_ANNIEX_CARD = cardType9;
        CardType cardType10 = new CardType("LV_THEATER_RECOMMEND_RESERVATION", 9, 9);
        LV_THEATER_RECOMMEND_RESERVATION = cardType10;
        CardType cardType11 = new CardType("TITLE", 10, 999);
        TITLE = cardType11;
        CardType cardType12 = new CardType("FE_HUNTER_CARD", 11, 11);
        FE_HUNTER_CARD = cardType12;
        CardType cardType13 = new CardType("SPACE", 12, -99);
        SPACE = cardType13;
        CardType[] cardTypeArr = {cardType, cardType2, cardType3, cardType4, cardType5, cardType6, cardType7, cardType8, cardType9, cardType10, cardType11, cardType12, cardType13};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public CardType(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
