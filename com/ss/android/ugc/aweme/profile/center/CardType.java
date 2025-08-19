package com.ss.android.ugc.aweme.profile.center;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType GRID;
    public final int value = 2;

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
        CardType cardType = new CardType();
        GRID = cardType;
        CardType[] cardTypeArr = {cardType};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }
}
