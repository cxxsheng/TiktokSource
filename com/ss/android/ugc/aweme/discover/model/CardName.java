package com.ss.android.ugc.aweme.discover.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CardName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardName[] $VALUES;
    public static final CardName FILTER_TAB;
    public static final CardName PLAY_ALL_BUTTON;
    public final String value;

    public static EnumEntries<CardName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CardName[] values() {
        return (CardName[]) $VALUES.clone();
    }

    static {
        CardName cardName = new CardName("FILTER_TAB", 0, "search_music_filter_tab");
        FILTER_TAB = cardName;
        CardName cardName2 = new CardName("PLAY_ALL_BUTTON", 1, "search_music_play_all_tab");
        PLAY_ALL_BUTTON = cardName2;
        CardName[] cardNameArr = {cardName, cardName2};
        $VALUES = cardNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardNameArr);
    }

    public static CardName valueOf(String str) {
        return (CardName) Enum.valueOf(CardName.class, str);
    }

    public CardName(String str, int i, String str2) {
        this.value = str2;
    }
}
