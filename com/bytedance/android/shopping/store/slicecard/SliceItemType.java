package com.bytedance.android.shopping.store.slicecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SliceItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SliceItemType[] $VALUES;
    public static final SliceItemType SHOP_PRODUCT_LIST_PRODUCT_CARD;
    public static final SliceItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK;
    public static final SliceItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_TREND;
    public static final SliceItemType SHOP_PROFILE;
    public static final SliceItemType SHOP_PROFILE_CONCISE;
    public final String type;

    public static EnumEntries<SliceItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SliceItemType[] values() {
        return (SliceItemType[]) $VALUES.clone();
    }

    static {
        SliceItemType sliceItemType = new SliceItemType("SHOP_PROFILE", 0, "shop_profile");
        SHOP_PROFILE = sliceItemType;
        SliceItemType sliceItemType2 = new SliceItemType("SHOP_PROFILE_CONCISE", 1, "shop_profile_concise");
        SHOP_PROFILE_CONCISE = sliceItemType2;
        SliceItemType sliceItemType3 = new SliceItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD", 2, "3");
        SHOP_PRODUCT_LIST_PRODUCT_CARD = sliceItemType3;
        SliceItemType sliceItemType4 = new SliceItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK", 3, "102");
        SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK = sliceItemType4;
        SliceItemType sliceItemType5 = new SliceItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_TREND", 4, "17");
        SHOP_PRODUCT_LIST_PRODUCT_CARD_TREND = sliceItemType5;
        SliceItemType[] sliceItemTypeArr = {sliceItemType, sliceItemType2, sliceItemType3, sliceItemType4, sliceItemType5};
        $VALUES = sliceItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sliceItemTypeArr);
    }

    public static SliceItemType valueOf(String str) {
        return (SliceItemType) Enum.valueOf(SliceItemType.class, str);
    }

    public SliceItemType(String str, int i, String str2) {
        this.type = str2;
    }
}
