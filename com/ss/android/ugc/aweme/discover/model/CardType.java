package com.ss.android.ugc.aweme.discover.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType SEARCH_BULLET_CARD;
    public static final CardType TYPE_CLUSTER;
    public static final CardType TYPE_FILTER_TAB;
    public static final CardType TYPE_MUSICIAN;
    public static final CardType TYPE_NORMAL;
    public static final CardType TYPE_PLAY_ALL_BUTTON;
    public final int value;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("TYPE_NORMAL", 0, 1);
        TYPE_NORMAL = cardType;
        CardType cardType2 = new CardType("TYPE_CLUSTER", 1, 2);
        TYPE_CLUSTER = cardType2;
        CardType cardType3 = new CardType("TYPE_MUSICIAN", 2, 3);
        TYPE_MUSICIAN = cardType3;
        CardType cardType4 = new CardType("TYPE_FILTER_TAB", 3, 158);
        TYPE_FILTER_TAB = cardType4;
        CardType cardType5 = new CardType("TYPE_PLAY_ALL_BUTTON", 4, 157);
        TYPE_PLAY_ALL_BUTTON = cardType5;
        CardType cardType6 = new CardType("SEARCH_BULLET_CARD", 5, 999);
        SEARCH_BULLET_CARD = cardType6;
        CardType[] cardTypeArr = {cardType, cardType2, cardType3, cardType4, cardType5, cardType6};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public CardType(String str, int i, int i2) {
        this.value = i2;
    }
}
