package com.bytedance.android.window.shop.repository.tab.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CardPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardPosition[] $VALUES;
    public static final CardPosition GLOBAL;
    public static final CardPosition NORMAL;

    public static EnumEntries<CardPosition> getEntries() {
        return $ENTRIES;
    }

    public static CardPosition[] values() {
        return (CardPosition[]) $VALUES.clone();
    }

    static {
        CardPosition cardPosition = new CardPosition("NORMAL", 0);
        NORMAL = cardPosition;
        CardPosition cardPosition2 = new CardPosition("GLOBAL", 1);
        GLOBAL = cardPosition2;
        CardPosition[] cardPositionArr = {cardPosition, cardPosition2};
        $VALUES = cardPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardPositionArr);
    }

    public static CardPosition valueOf(String str) {
        return (CardPosition) Enum.valueOf(CardPosition.class, str);
    }

    public CardPosition(String str, int i) {
    }
}
