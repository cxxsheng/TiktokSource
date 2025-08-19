package com.bytedance.android.shopping.store.home.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopMarketingScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopMarketingScene[] $VALUES;
    public static final ShopMarketingScene CART_UPDATE;
    public static final ShopMarketingScene VIEW_UPDATE;
    public final String value;

    public static EnumEntries<ShopMarketingScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ShopMarketingScene[] values() {
        return (ShopMarketingScene[]) $VALUES.clone();
    }

    static {
        ShopMarketingScene shopMarketingScene = new ShopMarketingScene("CART_UPDATE", 0, "cart_update");
        CART_UPDATE = shopMarketingScene;
        ShopMarketingScene shopMarketingScene2 = new ShopMarketingScene("VIEW_UPDATE", 1, "view_update");
        VIEW_UPDATE = shopMarketingScene2;
        ShopMarketingScene[] shopMarketingSceneArr = {shopMarketingScene, shopMarketingScene2};
        $VALUES = shopMarketingSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopMarketingSceneArr);
    }

    public static ShopMarketingScene valueOf(String str) {
        return (ShopMarketingScene) Enum.valueOf(ShopMarketingScene.class, str);
    }

    public ShopMarketingScene(String str, int i, String str2) {
        this.value = str2;
    }
}
