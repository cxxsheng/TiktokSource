package com.bytedance.android.shopping.anchorv3.utils.purchaseV2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class Business {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Business[] $VALUES;
    public static final Business VIDEO_SKU;
    public static final Business VIDEO_SUBMIT_ORDER;
    public static final Business VIDEO_ULTIMATE_BUY;
    public final String value;

    public static EnumEntries<Business> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Business[] values() {
        return (Business[]) $VALUES.clone();
    }

    static {
        Business business = new Business("VIDEO_SKU", 0, "video_sku_android");
        VIDEO_SKU = business;
        Business business2 = new Business("VIDEO_SUBMIT_ORDER", 1, "video_submit_order_android");
        VIDEO_SUBMIT_ORDER = business2;
        Business business3 = new Business("VIDEO_ULTIMATE_BUY", 2, "video_ultimate_buy_android");
        VIDEO_ULTIMATE_BUY = business3;
        Business[] businessArr = {business, business2, business3};
        $VALUES = businessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessArr);
    }

    public static Business valueOf(String str) {
        return (Business) Enum.valueOf(Business.class, str);
    }

    public Business(String str, int i, String str2) {
        this.value = str2;
    }
}
