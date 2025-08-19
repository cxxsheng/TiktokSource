package com.bytedance.android.shopping.store.home.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ShopCartIconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopCartIconType[] $VALUES;
    public static final ShopCartIconType DEFAULT;
    public static final ShopCartIconType RED;
    public final String type;

    public static EnumEntries<ShopCartIconType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ShopCartIconType[] values() {
        return (ShopCartIconType[]) $VALUES.clone();
    }

    static {
        ShopCartIconType shopCartIconType = new ShopCartIconType("RED", 0, "red");
        RED = shopCartIconType;
        ShopCartIconType shopCartIconType2 = new ShopCartIconType("DEFAULT", 1, "default");
        DEFAULT = shopCartIconType2;
        ShopCartIconType[] shopCartIconTypeArr = {shopCartIconType, shopCartIconType2};
        $VALUES = shopCartIconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopCartIconTypeArr);
    }

    public static ShopCartIconType valueOf(String str) {
        return (ShopCartIconType) Enum.valueOf(ShopCartIconType.class, str);
    }

    public ShopCartIconType(String str, int i, String str2) {
        this.type = str2;
    }
}
