package com.ss.android.ugc.aweme.commerce.sdk.profile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class OrderStatusCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderStatusCode[] $VALUES;
    public static final OrderStatusCode HIDE;
    public static final OrderStatusCode NO_HISTORY;
    public static final OrderStatusCode SHOW;

    public static EnumEntries<OrderStatusCode> getEntries() {
        return $ENTRIES;
    }

    public static OrderStatusCode[] values() {
        return (OrderStatusCode[]) $VALUES.clone();
    }

    static {
        OrderStatusCode orderStatusCode = new OrderStatusCode("NO_HISTORY", 0);
        NO_HISTORY = orderStatusCode;
        OrderStatusCode orderStatusCode2 = new OrderStatusCode("SHOW", 1);
        SHOW = orderStatusCode2;
        OrderStatusCode orderStatusCode3 = new OrderStatusCode("HIDE", 2);
        HIDE = orderStatusCode3;
        OrderStatusCode[] orderStatusCodeArr = {orderStatusCode, orderStatusCode2, orderStatusCode3};
        $VALUES = orderStatusCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderStatusCodeArr);
    }

    public static OrderStatusCode valueOf(String str) {
        return (OrderStatusCode) Enum.valueOf(OrderStatusCode.class, str);
    }

    public OrderStatusCode(String str, int i) {
    }
}
