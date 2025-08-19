package com.bytedance.android.shopping.orderlist.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderListPreloadResultCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderListPreloadResultCode[] $VALUES;
    public static final OrderListPreloadResultCode ALREADY_IN_ORDER_LIST;
    public static final OrderListPreloadResultCode ALREADY_REQUESTING;
    public static final OrderListPreloadResultCode EXIST_VALID_PRELOAD_RESPONSE;
    public static final OrderListPreloadResultCode GET_QUERY_RESPONSE_FAILURE;
    public static final OrderListPreloadResultCode GET_SCHEMA_FAILURE;
    public static final OrderListPreloadResultCode INVALID_ENTER_FROM;
    public static final OrderListPreloadResultCode SCHEMA_PROCESSOR_INVALID;
    public static final OrderListPreloadResultCode SUCCESS;
    public final int code;
    public final String msg;

    public static EnumEntries<OrderListPreloadResultCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static OrderListPreloadResultCode[] values() {
        return (OrderListPreloadResultCode[]) $VALUES.clone();
    }

    static {
        OrderListPreloadResultCode orderListPreloadResultCode = new OrderListPreloadResultCode("ALREADY_REQUESTING", 0, -1, "当前正在请求中");
        ALREADY_REQUESTING = orderListPreloadResultCode;
        OrderListPreloadResultCode orderListPreloadResultCode2 = new OrderListPreloadResultCode("ALREADY_IN_ORDER_LIST", 1, -2, "当前在订单列表页面");
        ALREADY_IN_ORDER_LIST = orderListPreloadResultCode2;
        OrderListPreloadResultCode orderListPreloadResultCode3 = new OrderListPreloadResultCode("INVALID_ENTER_FROM", 2, -3, "输入enterFrom为空");
        INVALID_ENTER_FROM = orderListPreloadResultCode3;
        OrderListPreloadResultCode orderListPreloadResultCode4 = new OrderListPreloadResultCode("GET_SCHEMA_FAILURE", 3, -4, "获取最新scheme失败");
        GET_SCHEMA_FAILURE = orderListPreloadResultCode4;
        OrderListPreloadResultCode orderListPreloadResultCode5 = new OrderListPreloadResultCode("SCHEMA_PROCESSOR_INVALID", 4, -5, "业务返回scheme为空");
        SCHEMA_PROCESSOR_INVALID = orderListPreloadResultCode5;
        OrderListPreloadResultCode orderListPreloadResultCode6 = new OrderListPreloadResultCode("EXIST_VALID_PRELOAD_RESPONSE", 5, -6, "已存在有效的预加载结果");
        EXIST_VALID_PRELOAD_RESPONSE = orderListPreloadResultCode6;
        OrderListPreloadResultCode orderListPreloadResultCode7 = new OrderListPreloadResultCode("GET_QUERY_RESPONSE_FAILURE", 6, -7, "获取订单列表协议失败");
        GET_QUERY_RESPONSE_FAILURE = orderListPreloadResultCode7;
        OrderListPreloadResultCode orderListPreloadResultCode8 = new OrderListPreloadResultCode("SUCCESS", 7, 0, "预加载成功");
        SUCCESS = orderListPreloadResultCode8;
        OrderListPreloadResultCode[] orderListPreloadResultCodeArr = {orderListPreloadResultCode, orderListPreloadResultCode2, orderListPreloadResultCode3, orderListPreloadResultCode4, orderListPreloadResultCode5, orderListPreloadResultCode6, orderListPreloadResultCode7, orderListPreloadResultCode8};
        $VALUES = orderListPreloadResultCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderListPreloadResultCodeArr);
    }

    public static OrderListPreloadResultCode valueOf(String str) {
        return (OrderListPreloadResultCode) Enum.valueOf(OrderListPreloadResultCode.class, str);
    }

    public OrderListPreloadResultCode(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }
}
