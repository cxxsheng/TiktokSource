package com.ss.android.ugc.aweme.lvideo.filter.viewbinder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CardEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardEventType[] $VALUES;
    public static final CardEventType CLICK;
    public static final CardEventType SHOW;

    public static EnumEntries<CardEventType> getEntries() {
        return $ENTRIES;
    }

    public static CardEventType[] values() {
        return (CardEventType[]) $VALUES.clone();
    }

    static {
        CardEventType cardEventType = new CardEventType("CLICK", 0);
        CLICK = cardEventType;
        CardEventType cardEventType2 = new CardEventType("SHOW", 1);
        SHOW = cardEventType2;
        CardEventType[] cardEventTypeArr = {cardEventType, cardEventType2};
        $VALUES = cardEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardEventTypeArr);
    }

    public static CardEventType valueOf(String str) {
        return (CardEventType) Enum.valueOf(CardEventType.class, str);
    }

    public CardEventType(String str, int i) {
    }
}
