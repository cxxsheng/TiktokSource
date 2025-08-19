package com.ss.android.ugc.aweme.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class CollectSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectSource[] $VALUES;
    public static final CollectSource AggCard;
    public static final CollectSource ComponentCardBtn;
    public static final CollectSource ComponentCardContent;
    public static final CollectSource ShortTouchBigCard;
    public static final CollectSource ShortTouchSmallCard;
    public static final CollectSource ShortTouchWindowBtn;
    public static final CollectSource ShowingCardBtn;
    public static final CollectSource ShowingCardContent;
    public final int value;

    public static EnumEntries<CollectSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CollectSource[] values() {
        return (CollectSource[]) $VALUES.clone();
    }

    static {
        CollectSource collectSource = new CollectSource("ShortTouchBigCard", 0, 1);
        ShortTouchBigCard = collectSource;
        CollectSource collectSource2 = new CollectSource("ShortTouchSmallCard", 1, 2);
        ShortTouchSmallCard = collectSource2;
        CollectSource collectSource3 = new CollectSource("ShortTouchWindowBtn", 2, 3);
        ShortTouchWindowBtn = collectSource3;
        CollectSource collectSource4 = new CollectSource("AggCard", 3, 4);
        AggCard = collectSource4;
        CollectSource collectSource5 = new CollectSource("ComponentCardBtn", 4, 5);
        ComponentCardBtn = collectSource5;
        CollectSource collectSource6 = new CollectSource("ComponentCardContent", 5, 6);
        ComponentCardContent = collectSource6;
        CollectSource collectSource7 = new CollectSource("ShowingCardBtn", 6, 7);
        ShowingCardBtn = collectSource7;
        CollectSource collectSource8 = new CollectSource("ShowingCardContent", 7, 8);
        ShowingCardContent = collectSource8;
        CollectSource[] collectSourceArr = {collectSource, collectSource2, collectSource3, collectSource4, collectSource5, collectSource6, collectSource7, collectSource8};
        $VALUES = collectSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectSourceArr);
    }

    public static CollectSource valueOf(String str) {
        return (CollectSource) Enum.valueOf(CollectSource.class, str);
    }

    public CollectSource(String str, int i, int i2) {
        this.value = i2;
    }
}
