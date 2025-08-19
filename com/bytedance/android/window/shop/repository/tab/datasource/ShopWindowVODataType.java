package com.bytedance.android.window.shop.repository.tab.datasource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopWindowVODataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopWindowVODataType[] $VALUES;
    public static final ShopWindowVODataType NORMAL;
    public static final ShopWindowVODataType PIN;

    public static EnumEntries<ShopWindowVODataType> getEntries() {
        return $ENTRIES;
    }

    public static ShopWindowVODataType[] values() {
        return (ShopWindowVODataType[]) $VALUES.clone();
    }

    static {
        ShopWindowVODataType shopWindowVODataType = new ShopWindowVODataType("PIN", 0);
        PIN = shopWindowVODataType;
        ShopWindowVODataType shopWindowVODataType2 = new ShopWindowVODataType("NORMAL", 1);
        NORMAL = shopWindowVODataType2;
        ShopWindowVODataType[] shopWindowVODataTypeArr = {shopWindowVODataType, shopWindowVODataType2};
        $VALUES = shopWindowVODataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopWindowVODataTypeArr);
    }

    public static ShopWindowVODataType valueOf(String str) {
        return (ShopWindowVODataType) Enum.valueOf(ShopWindowVODataType.class, str);
    }

    public ShopWindowVODataType(String str, int i) {
    }
}
