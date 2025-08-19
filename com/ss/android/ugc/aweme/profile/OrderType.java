package com.ss.android.ugc.aweme.profile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class OrderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderType[] $VALUES;
    public static final OrderType APP_DOWNLOAD;
    public static final OrderType CLUES;
    public static final OrderType UNKNOWN;
    public final String mobValue;
    public final int value;

    public static EnumEntries<OrderType> getEntries() {
        return $ENTRIES;
    }

    public final String getMobValue() {
        return this.mobValue;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderType[] values() {
        return (OrderType[]) $VALUES.clone();
    }

    static {
        OrderType orderType = new OrderType("UNKNOWN", 0, 0, "");
        UNKNOWN = orderType;
        OrderType orderType2 = new OrderType("CLUES", 1, 1, "lead_ads");
        CLUES = orderType2;
        OrderType orderType3 = new OrderType("APP_DOWNLOAD", 2, 2, "app_download");
        APP_DOWNLOAD = orderType3;
        OrderType[] orderTypeArr = {orderType, orderType2, orderType3};
        $VALUES = orderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderTypeArr);
    }

    public static OrderType valueOf(String str) {
        return (OrderType) Enum.valueOf(OrderType.class, str);
    }

    public OrderType(String str, int i, int i2, String str2) {
        this.value = i2;
        this.mobValue = str2;
    }
}
