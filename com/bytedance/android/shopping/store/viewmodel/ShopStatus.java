package com.bytedance.android.shopping.store.viewmodel;

import X.C602330Nd6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopStatus[] $VALUES;
    public static final C602330Nd6 Companion;
    public static final ShopStatus HIDE;
    public static final ShopStatus IN_PROGRESS;
    public static final ShopStatus NORMAL;
    public static final ShopStatus PREVIEW_COLLAPSE;
    public static final ShopStatus PREVIEW_EXPANDED;
    public final int value;

    public static EnumEntries<ShopStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShopStatus[] values() {
        return (ShopStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Nd6] */
    static {
        ShopStatus shopStatus = new ShopStatus("NORMAL", 0, 0);
        NORMAL = shopStatus;
        ShopStatus shopStatus2 = new ShopStatus("IN_PROGRESS", 1, 2);
        IN_PROGRESS = shopStatus2;
        ShopStatus shopStatus3 = new ShopStatus("PREVIEW_COLLAPSE", 2, 3);
        PREVIEW_COLLAPSE = shopStatus3;
        ShopStatus shopStatus4 = new ShopStatus("PREVIEW_EXPANDED", 3, 4);
        PREVIEW_EXPANDED = shopStatus4;
        ShopStatus shopStatus5 = new ShopStatus("HIDE", 4, 5);
        HIDE = shopStatus5;
        ShopStatus[] shopStatusArr = {shopStatus, shopStatus2, shopStatus3, shopStatus4, shopStatus5};
        $VALUES = shopStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopStatusArr);
        Companion = new Object() { // from class: X.0Nd6
        };
    }

    public static ShopStatus valueOf(String str) {
        return (ShopStatus) Enum.valueOf(ShopStatus.class, str);
    }

    public ShopStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
