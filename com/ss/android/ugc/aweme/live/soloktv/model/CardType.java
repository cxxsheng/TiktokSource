package com.ss.android.ugc.aweme.live.soloktv.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType CHORUS;
    public static final CardType KARAOKE_VIDEO;
    public static final CardType SING_KARAOKE;
    public static final CardType SONG_DETAIL;
    public static final CardType UNKNOWN;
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
        CardType cardType = new CardType("UNKNOWN", 0, 0);
        UNKNOWN = cardType;
        CardType cardType2 = new CardType("SONG_DETAIL", 1, 1);
        SONG_DETAIL = cardType2;
        CardType cardType3 = new CardType("SING_KARAOKE", 2, 2);
        SING_KARAOKE = cardType3;
        CardType cardType4 = new CardType("KARAOKE_VIDEO", 3, 3);
        KARAOKE_VIDEO = cardType4;
        CardType cardType5 = new CardType("CHORUS", 4, 4);
        CHORUS = cardType5;
        CardType[] cardTypeArr = {cardType, cardType2, cardType3, cardType4, cardType5};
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
