package com.bytedance.gamecenter.base.order;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OrderConstant$TAG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderConstant$TAG[] $VALUES;
    public static final OrderConstant$TAG TAG_ORDER_UPDATE;
    public final String tag = "order_update";

    public static EnumEntries<OrderConstant$TAG> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static OrderConstant$TAG[] values() {
        return (OrderConstant$TAG[]) $VALUES.clone();
    }

    static {
        OrderConstant$TAG orderConstant$TAG = new OrderConstant$TAG();
        TAG_ORDER_UPDATE = orderConstant$TAG;
        OrderConstant$TAG[] orderConstant$TAGArr = {orderConstant$TAG};
        $VALUES = orderConstant$TAGArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderConstant$TAGArr);
    }

    public static OrderConstant$TAG valueOf(String str) {
        return (OrderConstant$TAG) Enum.valueOf(OrderConstant$TAG.class, str);
    }
}
