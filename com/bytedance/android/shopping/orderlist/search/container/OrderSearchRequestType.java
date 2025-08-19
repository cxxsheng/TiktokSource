package com.bytedance.android.shopping.orderlist.search.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderSearchRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderSearchRequestType[] $VALUES;
    public static final OrderSearchRequestType FIRST_REQUEST;
    public static final OrderSearchRequestType FIRST_SCREEN_ERROR_RETRY_REQUEST;
    public static final OrderSearchRequestType FOOT_REQUEST;
    public static final OrderSearchRequestType NORMAL;

    public static EnumEntries<OrderSearchRequestType> getEntries() {
        return $ENTRIES;
    }

    public static OrderSearchRequestType[] values() {
        return (OrderSearchRequestType[]) $VALUES.clone();
    }

    static {
        OrderSearchRequestType orderSearchRequestType = new OrderSearchRequestType("NORMAL", 0);
        NORMAL = orderSearchRequestType;
        OrderSearchRequestType orderSearchRequestType2 = new OrderSearchRequestType("FIRST_REQUEST", 1);
        FIRST_REQUEST = orderSearchRequestType2;
        OrderSearchRequestType orderSearchRequestType3 = new OrderSearchRequestType("FIRST_SCREEN_ERROR_RETRY_REQUEST", 2);
        FIRST_SCREEN_ERROR_RETRY_REQUEST = orderSearchRequestType3;
        OrderSearchRequestType orderSearchRequestType4 = new OrderSearchRequestType("FOOT_REQUEST", 3);
        FOOT_REQUEST = orderSearchRequestType4;
        OrderSearchRequestType[] orderSearchRequestTypeArr = {orderSearchRequestType, orderSearchRequestType2, orderSearchRequestType3, orderSearchRequestType4};
        $VALUES = orderSearchRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderSearchRequestTypeArr);
    }

    public static OrderSearchRequestType valueOf(String str) {
        return (OrderSearchRequestType) Enum.valueOf(OrderSearchRequestType.class, str);
    }

    public OrderSearchRequestType(String str, int i) {
    }
}
