package com.ss.android.ugc.aweme.commerce.service.models;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ShopTitleStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopTitleStyle[] $VALUES;
    public static final ShopTitleStyle ShopTitleStyleDefault;
    public static final ShopTitleStyle ShopTitleStyleSubTitle;
    public static final ShopTitleStyle ShopTitleStyleTitle;

    public static EnumEntries<ShopTitleStyle> getEntries() {
        return $ENTRIES;
    }

    public static ShopTitleStyle[] values() {
        return (ShopTitleStyle[]) $VALUES.clone();
    }

    static {
        ShopTitleStyle shopTitleStyle = new ShopTitleStyle("ShopTitleStyleDefault", 0);
        ShopTitleStyleDefault = shopTitleStyle;
        ShopTitleStyle shopTitleStyle2 = new ShopTitleStyle("ShopTitleStyleTitle", 1);
        ShopTitleStyleTitle = shopTitleStyle2;
        ShopTitleStyle shopTitleStyle3 = new ShopTitleStyle("ShopTitleStyleSubTitle", 2);
        ShopTitleStyleSubTitle = shopTitleStyle3;
        ShopTitleStyle[] shopTitleStyleArr = {shopTitleStyle, shopTitleStyle2, shopTitleStyle3};
        $VALUES = shopTitleStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopTitleStyleArr);
    }

    public static ShopTitleStyle valueOf(String str) {
        return (ShopTitleStyle) Enum.valueOf(ShopTitleStyle.class, str);
    }

    public ShopTitleStyle(String str, int i) {
    }
}
