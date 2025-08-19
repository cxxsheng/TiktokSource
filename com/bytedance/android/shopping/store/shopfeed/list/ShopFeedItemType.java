package com.bytedance.android.shopping.store.shopfeed.list;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopFeedItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopFeedItemType[] $VALUES;
    public static final ShopFeedItemType LYNX_CARD;
    public final int typeValue = 1;

    public static EnumEntries<ShopFeedItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static ShopFeedItemType[] values() {
        return (ShopFeedItemType[]) $VALUES.clone();
    }

    static {
        ShopFeedItemType shopFeedItemType = new ShopFeedItemType();
        LYNX_CARD = shopFeedItemType;
        ShopFeedItemType[] shopFeedItemTypeArr = {shopFeedItemType};
        $VALUES = shopFeedItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopFeedItemTypeArr);
    }

    public static ShopFeedItemType valueOf(String str) {
        return (ShopFeedItemType) Enum.valueOf(ShopFeedItemType.class, str);
    }
}
