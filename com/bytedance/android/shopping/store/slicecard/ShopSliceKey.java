package com.bytedance.android.shopping.store.slicecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopSliceKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopSliceKey[] $VALUES;
    public static final ShopSliceKey FOLLOW_BUTTON;
    public static final ShopSliceKey LONG_TERM_INDICATORS;
    public static final ShopSliceKey PRODUCT_COVER;
    public static final ShopSliceKey SHOP_LOGO;
    public static final ShopSliceKey SHOP_NAME;
    public static final ShopSliceKey SHORT_TERM_INDICATORS;
    public final String key;

    public static EnumEntries<ShopSliceKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ShopSliceKey[] values() {
        return (ShopSliceKey[]) $VALUES.clone();
    }

    static {
        ShopSliceKey shopSliceKey = new ShopSliceKey("PRODUCT_COVER", 0, "product_cover");
        PRODUCT_COVER = shopSliceKey;
        ShopSliceKey shopSliceKey2 = new ShopSliceKey("SHOP_LOGO", 1, "shop_logo");
        SHOP_LOGO = shopSliceKey2;
        ShopSliceKey shopSliceKey3 = new ShopSliceKey("SHOP_NAME", 2, "shop_name");
        SHOP_NAME = shopSliceKey3;
        ShopSliceKey shopSliceKey4 = new ShopSliceKey("FOLLOW_BUTTON", 3, "follow_button");
        FOLLOW_BUTTON = shopSliceKey4;
        ShopSliceKey shopSliceKey5 = new ShopSliceKey("SHORT_TERM_INDICATORS", 4, "short_term_indicators");
        SHORT_TERM_INDICATORS = shopSliceKey5;
        ShopSliceKey shopSliceKey6 = new ShopSliceKey("LONG_TERM_INDICATORS", 5, "long_term_indicators");
        LONG_TERM_INDICATORS = shopSliceKey6;
        ShopSliceKey[] shopSliceKeyArr = {shopSliceKey, shopSliceKey2, shopSliceKey3, shopSliceKey4, shopSliceKey5, shopSliceKey6};
        $VALUES = shopSliceKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopSliceKeyArr);
    }

    public static ShopSliceKey valueOf(String str) {
        return (ShopSliceKey) Enum.valueOf(ShopSliceKey.class, str);
    }

    public ShopSliceKey(String str, int i, String str2) {
        this.key = str2;
    }
}
