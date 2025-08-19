package com.bytedance.android.shopping.store.home.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopType[] $VALUES;
    public static final ShopType DEFAULT;
    public static final ShopType RED_MAN;
    public static final ShopType WHITE_BRAND;
    public final int type;

    public static EnumEntries<ShopType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ShopType[] values() {
        return (ShopType[]) $VALUES.clone();
    }

    static {
        ShopType shopType = new ShopType("WHITE_BRAND", 0, 3);
        WHITE_BRAND = shopType;
        ShopType shopType2 = new ShopType("RED_MAN", 1, 4);
        RED_MAN = shopType2;
        ShopType shopType3 = new ShopType("DEFAULT", 2, 0);
        DEFAULT = shopType3;
        ShopType[] shopTypeArr = {shopType, shopType2, shopType3};
        $VALUES = shopTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopTypeArr);
    }

    public static ShopType valueOf(String str) {
        return (ShopType) Enum.valueOf(ShopType.class, str);
    }

    public ShopType(String str, int i, int i2) {
        this.type = i2;
    }
}
