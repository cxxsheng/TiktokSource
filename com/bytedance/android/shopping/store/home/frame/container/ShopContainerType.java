package com.bytedance.android.shopping.store.home.frame.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopContainerType[] $VALUES;
    public static final ShopContainerType BACKGROUND_CONTAINER;
    public static final ShopContainerType BOTTOM_BAR_CONTAINER;
    public static final ShopContainerType LIVE_PREVIEW_CONTAINER;
    public static final ShopContainerType LIVE_TAB_CONTAINER;
    public static final ShopContainerType RIGHT_FLOAT_WIDGET_CONTAINER;
    public static final ShopContainerType ROOT_CONTAINER;
    public static final ShopContainerType SHOP_INFO_CONTAINER;
    public static final ShopContainerType SHOP_LYNX;
    public static final ShopContainerType SHOP_TOPBAR_CONTAINER;
    public static final ShopContainerType TAB_CONTENT_CONTAINER;

    public static EnumEntries<ShopContainerType> getEntries() {
        return $ENTRIES;
    }

    public static ShopContainerType[] values() {
        return (ShopContainerType[]) $VALUES.clone();
    }

    static {
        ShopContainerType shopContainerType = new ShopContainerType("LIVE_PREVIEW_CONTAINER", 0);
        LIVE_PREVIEW_CONTAINER = shopContainerType;
        ShopContainerType shopContainerType2 = new ShopContainerType("BACKGROUND_CONTAINER", 1);
        BACKGROUND_CONTAINER = shopContainerType2;
        ShopContainerType shopContainerType3 = new ShopContainerType("LIVE_TAB_CONTAINER", 2);
        LIVE_TAB_CONTAINER = shopContainerType3;
        ShopContainerType shopContainerType4 = new ShopContainerType("TAB_CONTENT_CONTAINER", 3);
        TAB_CONTENT_CONTAINER = shopContainerType4;
        ShopContainerType shopContainerType5 = new ShopContainerType("SHOP_TOPBAR_CONTAINER", 4);
        SHOP_TOPBAR_CONTAINER = shopContainerType5;
        ShopContainerType shopContainerType6 = new ShopContainerType("SHOP_INFO_CONTAINER", 5);
        SHOP_INFO_CONTAINER = shopContainerType6;
        ShopContainerType shopContainerType7 = new ShopContainerType("SHOP_LYNX", 6);
        SHOP_LYNX = shopContainerType7;
        ShopContainerType shopContainerType8 = new ShopContainerType("BOTTOM_BAR_CONTAINER", 7);
        BOTTOM_BAR_CONTAINER = shopContainerType8;
        ShopContainerType shopContainerType9 = new ShopContainerType("RIGHT_FLOAT_WIDGET_CONTAINER", 8);
        RIGHT_FLOAT_WIDGET_CONTAINER = shopContainerType9;
        ShopContainerType shopContainerType10 = new ShopContainerType("ROOT_CONTAINER", 9);
        ROOT_CONTAINER = shopContainerType10;
        ShopContainerType[] shopContainerTypeArr = {shopContainerType, shopContainerType2, shopContainerType3, shopContainerType4, shopContainerType5, shopContainerType6, shopContainerType7, shopContainerType8, shopContainerType9, shopContainerType10};
        $VALUES = shopContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopContainerTypeArr);
    }

    public static ShopContainerType valueOf(String str) {
        return (ShopContainerType) Enum.valueOf(ShopContainerType.class, str);
    }

    public ShopContainerType(String str, int i) {
    }
}
