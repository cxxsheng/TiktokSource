package com.bytedance.android.shopping.store.slicecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopSliceUniqueId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopSliceUniqueId[] $VALUES;
    public static final ShopSliceUniqueId SHOP_PRODUCT_CARD;
    public static final ShopSliceUniqueId SHOP_PROFILE;
    public static final ShopSliceUniqueId SHOP_PROFILE_CONCISE;
    public final String id;

    public static EnumEntries<ShopSliceUniqueId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static ShopSliceUniqueId[] values() {
        return (ShopSliceUniqueId[]) $VALUES.clone();
    }

    static {
        ShopSliceUniqueId shopSliceUniqueId = new ShopSliceUniqueId("SHOP_PRODUCT_CARD", 0, "shop_product_card");
        SHOP_PRODUCT_CARD = shopSliceUniqueId;
        ShopSliceUniqueId shopSliceUniqueId2 = new ShopSliceUniqueId("SHOP_PROFILE", 1, "shop_profile");
        SHOP_PROFILE = shopSliceUniqueId2;
        ShopSliceUniqueId shopSliceUniqueId3 = new ShopSliceUniqueId("SHOP_PROFILE_CONCISE", 2, "shop_profile_concise");
        SHOP_PROFILE_CONCISE = shopSliceUniqueId3;
        ShopSliceUniqueId[] shopSliceUniqueIdArr = {shopSliceUniqueId, shopSliceUniqueId2, shopSliceUniqueId3};
        $VALUES = shopSliceUniqueIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopSliceUniqueIdArr);
    }

    public static ShopSliceUniqueId valueOf(String str) {
        return (ShopSliceUniqueId) Enum.valueOf(ShopSliceUniqueId.class, str);
    }

    public ShopSliceUniqueId(String str, int i, String str2) {
        this.id = str2;
    }
}
