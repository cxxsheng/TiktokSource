package com.bytedance.gamecenter.base.order;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OrderDownloadTriggerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderDownloadTriggerFrom[] $VALUES;
    public static final OrderDownloadTriggerFrom USER_ACTIVE;
    public static final OrderDownloadTriggerFrom WEB_SOCKET;
    public final int value;

    public static EnumEntries<OrderDownloadTriggerFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderDownloadTriggerFrom[] values() {
        return (OrderDownloadTriggerFrom[]) $VALUES.clone();
    }

    static {
        OrderDownloadTriggerFrom orderDownloadTriggerFrom = new OrderDownloadTriggerFrom("USER_ACTIVE", 0, 0);
        USER_ACTIVE = orderDownloadTriggerFrom;
        OrderDownloadTriggerFrom orderDownloadTriggerFrom2 = new OrderDownloadTriggerFrom("WEB_SOCKET", 1, 1);
        WEB_SOCKET = orderDownloadTriggerFrom2;
        OrderDownloadTriggerFrom[] orderDownloadTriggerFromArr = {orderDownloadTriggerFrom, orderDownloadTriggerFrom2};
        $VALUES = orderDownloadTriggerFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderDownloadTriggerFromArr);
    }

    public static OrderDownloadTriggerFrom valueOf(String str) {
        return (OrderDownloadTriggerFrom) Enum.valueOf(OrderDownloadTriggerFrom.class, str);
    }

    public OrderDownloadTriggerFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
