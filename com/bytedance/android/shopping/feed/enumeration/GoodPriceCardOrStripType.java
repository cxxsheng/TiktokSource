package com.bytedance.android.shopping.feed.enumeration;

import X.C0DFT;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class GoodPriceCardOrStripType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GoodPriceCardOrStripType[] $VALUES;
    public static final C0DFT Companion;
    public static final GoodPriceCardOrStripType FAVOURITE_BAR;
    public static final GoodPriceCardOrStripType GOOD_PRICE_CARD_1;
    public static final GoodPriceCardOrStripType GOOD_PRICE_CARD_2;
    public static final GoodPriceCardOrStripType MAIN_PRODUCT_BAR;
    public final String type;

    public static EnumEntries<GoodPriceCardOrStripType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static GoodPriceCardOrStripType[] values() {
        return (GoodPriceCardOrStripType[]) $VALUES.clone();
    }

    static {
        GoodPriceCardOrStripType goodPriceCardOrStripType = new GoodPriceCardOrStripType("GOOD_PRICE_CARD_1", 0, "good_price_card_1");
        GOOD_PRICE_CARD_1 = goodPriceCardOrStripType;
        GoodPriceCardOrStripType goodPriceCardOrStripType2 = new GoodPriceCardOrStripType("GOOD_PRICE_CARD_2", 1, "good_price_card_2");
        GOOD_PRICE_CARD_2 = goodPriceCardOrStripType2;
        GoodPriceCardOrStripType goodPriceCardOrStripType3 = new GoodPriceCardOrStripType("MAIN_PRODUCT_BAR", 2, "main_card_bar");
        MAIN_PRODUCT_BAR = goodPriceCardOrStripType3;
        GoodPriceCardOrStripType goodPriceCardOrStripType4 = new GoodPriceCardOrStripType("FAVOURITE_BAR", 3, "favourite_card_bar");
        FAVOURITE_BAR = goodPriceCardOrStripType4;
        GoodPriceCardOrStripType[] goodPriceCardOrStripTypeArr = {goodPriceCardOrStripType, goodPriceCardOrStripType2, goodPriceCardOrStripType3, goodPriceCardOrStripType4};
        $VALUES = goodPriceCardOrStripTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(goodPriceCardOrStripTypeArr);
        Companion = new C0DFT();
    }

    public static GoodPriceCardOrStripType valueOf(String str) {
        return (GoodPriceCardOrStripType) Enum.valueOf(GoodPriceCardOrStripType.class, str);
    }

    public GoodPriceCardOrStripType(String str, int i, String str2) {
        this.type = str2;
    }
}
