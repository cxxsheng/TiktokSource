package com.ss.android.ugc.aweme.ml.video.channel.extensions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType NORMAL;
    public static final CardType SELECTED;
    public final String value;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("SELECTED", 0, "精选");
        SELECTED = cardType;
        CardType cardType2 = new CardType("NORMAL", 1, "普通");
        NORMAL = cardType2;
        CardType[] cardTypeArr = {cardType, cardType2};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public CardType(String str, int i, String str2) {
        this.value = str2;
    }
}
