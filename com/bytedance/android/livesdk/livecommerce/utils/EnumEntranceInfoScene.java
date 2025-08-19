package com.bytedance.android.livesdk.livecommerce.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class EnumEntranceInfoScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnumEntranceInfoScene[] $VALUES;
    public static final EnumEntranceInfoScene ECOM_LIVE_REQUEST;
    public static final EnumEntranceInfoScene ENTER_ORDER_PAGE;
    public static final EnumEntranceInfoScene ENTER_PRODUCT_DETAIL;
    public static final EnumEntranceInfoScene ENTER_SKU;
    public final String value;

    public static EnumEntries<EnumEntranceInfoScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EnumEntranceInfoScene[] values() {
        return (EnumEntranceInfoScene[]) $VALUES.clone();
    }

    static {
        EnumEntranceInfoScene enumEntranceInfoScene = new EnumEntranceInfoScene("ENTER_PRODUCT_DETAIL", 0, "enterProductDetail");
        ENTER_PRODUCT_DETAIL = enumEntranceInfoScene;
        EnumEntranceInfoScene enumEntranceInfoScene2 = new EnumEntranceInfoScene("ENTER_ORDER_PAGE", 1, "enterOrderPage");
        ENTER_ORDER_PAGE = enumEntranceInfoScene2;
        EnumEntranceInfoScene enumEntranceInfoScene3 = new EnumEntranceInfoScene("ENTER_SKU", 2, "enterSku");
        ENTER_SKU = enumEntranceInfoScene3;
        EnumEntranceInfoScene enumEntranceInfoScene4 = new EnumEntranceInfoScene("ECOM_LIVE_REQUEST", 3, "ecomLiveRequest");
        ECOM_LIVE_REQUEST = enumEntranceInfoScene4;
        EnumEntranceInfoScene[] enumEntranceInfoSceneArr = {enumEntranceInfoScene, enumEntranceInfoScene2, enumEntranceInfoScene3, enumEntranceInfoScene4};
        $VALUES = enumEntranceInfoSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enumEntranceInfoSceneArr);
    }

    public static EnumEntranceInfoScene valueOf(String str) {
        return (EnumEntranceInfoScene) Enum.valueOf(EnumEntranceInfoScene.class, str);
    }

    public EnumEntranceInfoScene(String str, int i, String str2) {
        this.value = str2;
    }
}
