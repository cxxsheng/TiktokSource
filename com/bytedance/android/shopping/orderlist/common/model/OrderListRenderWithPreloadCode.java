package com.bytedance.android.shopping.orderlist.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderListRenderWithPreloadCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderListRenderWithPreloadCode[] $VALUES;
    public static final OrderListRenderWithPreloadCode RESULT_EMPTY;
    public static final OrderListRenderWithPreloadCode RESULT_OUT_OF_DATE;
    public static final OrderListRenderWithPreloadCode RESULT_SCHEMA_CHANGED;
    public static final OrderListRenderWithPreloadCode RESULT_SUCCESS;
    public static final OrderListRenderWithPreloadCode RESULT_UID_CHANGED;
    public final int code;

    public static EnumEntries<OrderListRenderWithPreloadCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static OrderListRenderWithPreloadCode[] values() {
        return (OrderListRenderWithPreloadCode[]) $VALUES.clone();
    }

    static {
        OrderListRenderWithPreloadCode orderListRenderWithPreloadCode = new OrderListRenderWithPreloadCode("RESULT_SUCCESS", 0, 0);
        RESULT_SUCCESS = orderListRenderWithPreloadCode;
        OrderListRenderWithPreloadCode orderListRenderWithPreloadCode2 = new OrderListRenderWithPreloadCode("RESULT_EMPTY", 1, -1);
        RESULT_EMPTY = orderListRenderWithPreloadCode2;
        OrderListRenderWithPreloadCode orderListRenderWithPreloadCode3 = new OrderListRenderWithPreloadCode("RESULT_OUT_OF_DATE", 2, -2);
        RESULT_OUT_OF_DATE = orderListRenderWithPreloadCode3;
        OrderListRenderWithPreloadCode orderListRenderWithPreloadCode4 = new OrderListRenderWithPreloadCode("RESULT_SCHEMA_CHANGED", 3, -3);
        RESULT_SCHEMA_CHANGED = orderListRenderWithPreloadCode4;
        OrderListRenderWithPreloadCode orderListRenderWithPreloadCode5 = new OrderListRenderWithPreloadCode("RESULT_UID_CHANGED", 4, -4);
        RESULT_UID_CHANGED = orderListRenderWithPreloadCode5;
        OrderListRenderWithPreloadCode[] orderListRenderWithPreloadCodeArr = {orderListRenderWithPreloadCode, orderListRenderWithPreloadCode2, orderListRenderWithPreloadCode3, orderListRenderWithPreloadCode4, orderListRenderWithPreloadCode5};
        $VALUES = orderListRenderWithPreloadCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderListRenderWithPreloadCodeArr);
    }

    public static OrderListRenderWithPreloadCode valueOf(String str) {
        return (OrderListRenderWithPreloadCode) Enum.valueOf(OrderListRenderWithPreloadCode.class, str);
    }

    public OrderListRenderWithPreloadCode(String str, int i, int i2) {
        this.code = i2;
    }
}
