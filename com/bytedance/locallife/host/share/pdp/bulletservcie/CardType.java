package com.bytedance.locallife.host.share.pdp.bulletservcie;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType Aweme;
    public static final CardType Goods;
    public static final CardType Poi;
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
        CardType cardType = new CardType("Poi", 0, 1);
        Poi = cardType;
        CardType cardType2 = new CardType("Goods", 1, 2);
        Goods = cardType2;
        CardType cardType3 = new CardType("Aweme", 2, 3);
        Aweme = cardType3;
        CardType[] cardTypeArr = {cardType, cardType2, cardType3};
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
