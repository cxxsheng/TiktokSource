package com.bytedance.android.shopping.model.abscontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderPerformancePointType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderPerformancePointType[] $VALUES;
    public static final OrderPerformancePointType END;
    public static final OrderPerformancePointType ORDER_CHECK_END;
    public static final OrderPerformancePointType ORDER_CHECK_START;
    public static final OrderPerformancePointType ORDER_CREATE_END;
    public static final OrderPerformancePointType ORDER_CREATE_NET_END;
    public static final OrderPerformancePointType ORDER_CREATE_NET_START;
    public static final OrderPerformancePointType ORDER_CREATE_START;
    public static final OrderPerformancePointType ORDER_SUBMIT;
    public static final OrderPerformancePointType ORDER_TTPAY_CALL_END;
    public static final OrderPerformancePointType ORDER_TTPAY_CALL_START;
    public static final OrderPerformancePointType REQUEST_END;
    public static final OrderPerformancePointType REQUEST_START;
    public static final OrderPerformancePointType STANDARD_RENDER_END;
    public static final OrderPerformancePointType STANDARD_RENDER_START;
    public final String value;

    public static EnumEntries<OrderPerformancePointType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OrderPerformancePointType[] values() {
        return (OrderPerformancePointType[]) $VALUES.clone();
    }

    static {
        OrderPerformancePointType orderPerformancePointType = new OrderPerformancePointType("ORDER_SUBMIT", 0, "C_ORDER_SUBMIT");
        ORDER_SUBMIT = orderPerformancePointType;
        OrderPerformancePointType orderPerformancePointType2 = new OrderPerformancePointType("ORDER_CREATE_START", 1, "C_ORDER_CREATE_START");
        ORDER_CREATE_START = orderPerformancePointType2;
        OrderPerformancePointType orderPerformancePointType3 = new OrderPerformancePointType("ORDER_CREATE_NET_START", 2, "C_ORDER_CREATE_NET_START");
        ORDER_CREATE_NET_START = orderPerformancePointType3;
        OrderPerformancePointType orderPerformancePointType4 = new OrderPerformancePointType("ORDER_CREATE_NET_END", 3, "C_ORDER_CREATE_NET_END");
        ORDER_CREATE_NET_END = orderPerformancePointType4;
        OrderPerformancePointType orderPerformancePointType5 = new OrderPerformancePointType("ORDER_CREATE_END", 4, "C_ORDER_CREATE_END");
        ORDER_CREATE_END = orderPerformancePointType5;
        OrderPerformancePointType orderPerformancePointType6 = new OrderPerformancePointType("ORDER_TTPAY_CALL_START", 5, "C_ORDER_TTPAY_CALL_START");
        ORDER_TTPAY_CALL_START = orderPerformancePointType6;
        OrderPerformancePointType orderPerformancePointType7 = new OrderPerformancePointType("ORDER_TTPAY_CALL_END", 6, "C_ORDER_TTPAY_CALL_END");
        ORDER_TTPAY_CALL_END = orderPerformancePointType7;
        OrderPerformancePointType orderPerformancePointType8 = new OrderPerformancePointType("ORDER_CHECK_START", 7, "C_ORDER_CHECK_START");
        ORDER_CHECK_START = orderPerformancePointType8;
        OrderPerformancePointType orderPerformancePointType9 = new OrderPerformancePointType("ORDER_CHECK_END", 8, "C_ORDER_CHECK_END");
        ORDER_CHECK_END = orderPerformancePointType9;
        OrderPerformancePointType orderPerformancePointType10 = new OrderPerformancePointType("END", 9, "C_END");
        END = orderPerformancePointType10;
        OrderPerformancePointType orderPerformancePointType11 = new OrderPerformancePointType("REQUEST_START", 10, "request_start");
        REQUEST_START = orderPerformancePointType11;
        OrderPerformancePointType orderPerformancePointType12 = new OrderPerformancePointType("REQUEST_END", 11, "request_end");
        REQUEST_END = orderPerformancePointType12;
        OrderPerformancePointType orderPerformancePointType13 = new OrderPerformancePointType("STANDARD_RENDER_START", 12, "render_start");
        STANDARD_RENDER_START = orderPerformancePointType13;
        OrderPerformancePointType orderPerformancePointType14 = new OrderPerformancePointType("STANDARD_RENDER_END", 13, "render_end");
        STANDARD_RENDER_END = orderPerformancePointType14;
        OrderPerformancePointType[] orderPerformancePointTypeArr = {orderPerformancePointType, orderPerformancePointType2, orderPerformancePointType3, orderPerformancePointType4, orderPerformancePointType5, orderPerformancePointType6, orderPerformancePointType7, orderPerformancePointType8, orderPerformancePointType9, orderPerformancePointType10, orderPerformancePointType11, orderPerformancePointType12, orderPerformancePointType13, orderPerformancePointType14};
        $VALUES = orderPerformancePointTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderPerformancePointTypeArr);
    }

    public static OrderPerformancePointType valueOf(String str) {
        return (OrderPerformancePointType) Enum.valueOf(OrderPerformancePointType.class, str);
    }

    public OrderPerformancePointType(String str, int i, String str2) {
        this.value = str2;
    }
}
