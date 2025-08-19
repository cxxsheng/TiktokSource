package com.bytedance.ies.ugc.aweme.learning.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType ACTIVITY;
    public static final CardType NORMAL;
    public final int type;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("NORMAL", 0, 0);
        NORMAL = cardType;
        CardType cardType2 = new CardType("ACTIVITY", 1, 1);
        ACTIVITY = cardType2;
        CardType[] cardTypeArr = {cardType, cardType2};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public CardType(String str, int i, int i2) {
        this.type = i2;
    }
}
