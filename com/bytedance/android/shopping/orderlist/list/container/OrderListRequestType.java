package com.bytedance.android.shopping.orderlist.list.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderListRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderListRequestType[] $VALUES;
    public static final OrderListRequestType CHANGE_TAB_ERROR_RETRY_REQUEST;
    public static final OrderListRequestType CLICK_TAB_REQUEST;
    public static final OrderListRequestType FIRST_REQUEST;
    public static final OrderListRequestType FIRST_SCREEN_ERROR_RETRY_REQUEST;
    public static final OrderListRequestType FOOT_REQUEST;
    public static final OrderListRequestType HEAD_REQUEST;
    public static final OrderListRequestType NORMAL;
    public static final OrderListRequestType PRELOAD_REQUEST;
    public static final OrderListRequestType SIDE_SLIP_TAB_REQUEST;

    public static EnumEntries<OrderListRequestType> getEntries() {
        return $ENTRIES;
    }

    public static OrderListRequestType[] values() {
        return (OrderListRequestType[]) $VALUES.clone();
    }

    static {
        OrderListRequestType orderListRequestType = new OrderListRequestType("NORMAL", 0);
        NORMAL = orderListRequestType;
        OrderListRequestType orderListRequestType2 = new OrderListRequestType("FIRST_REQUEST", 1);
        FIRST_REQUEST = orderListRequestType2;
        OrderListRequestType orderListRequestType3 = new OrderListRequestType("FIRST_SCREEN_ERROR_RETRY_REQUEST", 2);
        FIRST_SCREEN_ERROR_RETRY_REQUEST = orderListRequestType3;
        OrderListRequestType orderListRequestType4 = new OrderListRequestType("CHANGE_TAB_ERROR_RETRY_REQUEST", 3);
        CHANGE_TAB_ERROR_RETRY_REQUEST = orderListRequestType4;
        OrderListRequestType orderListRequestType5 = new OrderListRequestType("HEAD_REQUEST", 4);
        HEAD_REQUEST = orderListRequestType5;
        OrderListRequestType orderListRequestType6 = new OrderListRequestType("FOOT_REQUEST", 5);
        FOOT_REQUEST = orderListRequestType6;
        OrderListRequestType orderListRequestType7 = new OrderListRequestType("PRELOAD_REQUEST", 6);
        PRELOAD_REQUEST = orderListRequestType7;
        OrderListRequestType orderListRequestType8 = new OrderListRequestType("CLICK_TAB_REQUEST", 7);
        CLICK_TAB_REQUEST = orderListRequestType8;
        OrderListRequestType orderListRequestType9 = new OrderListRequestType("SIDE_SLIP_TAB_REQUEST", 8);
        SIDE_SLIP_TAB_REQUEST = orderListRequestType9;
        OrderListRequestType[] orderListRequestTypeArr = {orderListRequestType, orderListRequestType2, orderListRequestType3, orderListRequestType4, orderListRequestType5, orderListRequestType6, orderListRequestType7, orderListRequestType8, orderListRequestType9};
        $VALUES = orderListRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderListRequestTypeArr);
    }

    public static OrderListRequestType valueOf(String str) {
        return (OrderListRequestType) Enum.valueOf(OrderListRequestType.class, str);
    }

    public OrderListRequestType(String str, int i) {
    }
}
