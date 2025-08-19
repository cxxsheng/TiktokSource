package com.bytedance.android.shopping.store.home.entity;

import X.C602500NdN;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopCartStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopCartStatus[] $VALUES;
    public static final ShopCartStatus BOTTOM;
    public static final C602500NdN Companion;
    public static final ShopCartStatus ICON;
    public static final ShopCartStatus SLIDE;
    public final int status;

    public static EnumEntries<ShopCartStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static ShopCartStatus[] values() {
        return (ShopCartStatus[]) $VALUES.clone();
    }

    static {
        ShopCartStatus shopCartStatus = new ShopCartStatus("ICON", 0, 1);
        ICON = shopCartStatus;
        ShopCartStatus shopCartStatus2 = new ShopCartStatus("BOTTOM", 1, 2);
        BOTTOM = shopCartStatus2;
        ShopCartStatus shopCartStatus3 = new ShopCartStatus("SLIDE", 2, 3);
        SLIDE = shopCartStatus3;
        ShopCartStatus[] shopCartStatusArr = {shopCartStatus, shopCartStatus2, shopCartStatus3};
        $VALUES = shopCartStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopCartStatusArr);
        Companion = new C602500NdN();
    }

    public static ShopCartStatus valueOf(String str) {
        return (ShopCartStatus) Enum.valueOf(ShopCartStatus.class, str);
    }

    public ShopCartStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
