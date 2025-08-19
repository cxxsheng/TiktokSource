package com.bytedance.gamecenter.base.order;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class OrderConstant$RESERVE_TYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderConstant$RESERVE_TYPE[] $VALUES;
    public static final OrderConstant$RESERVE_TYPE ORDER_DOWNLOAD;
    public static final OrderConstant$RESERVE_TYPE ORDER_UPDATE;
    public final int type;

    public static EnumEntries<OrderConstant$RESERVE_TYPE> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static OrderConstant$RESERVE_TYPE[] values() {
        return (OrderConstant$RESERVE_TYPE[]) $VALUES.clone();
    }

    static {
        OrderConstant$RESERVE_TYPE orderConstant$RESERVE_TYPE = new OrderConstant$RESERVE_TYPE("ORDER_DOWNLOAD", 0, 1);
        ORDER_DOWNLOAD = orderConstant$RESERVE_TYPE;
        OrderConstant$RESERVE_TYPE orderConstant$RESERVE_TYPE2 = new OrderConstant$RESERVE_TYPE("ORDER_UPDATE", 1, 2);
        ORDER_UPDATE = orderConstant$RESERVE_TYPE2;
        OrderConstant$RESERVE_TYPE[] orderConstant$RESERVE_TYPEArr = {orderConstant$RESERVE_TYPE, orderConstant$RESERVE_TYPE2};
        $VALUES = orderConstant$RESERVE_TYPEArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderConstant$RESERVE_TYPEArr);
    }

    public static OrderConstant$RESERVE_TYPE valueOf(String str) {
        return (OrderConstant$RESERVE_TYPE) Enum.valueOf(OrderConstant$RESERVE_TYPE.class, str);
    }

    public OrderConstant$RESERVE_TYPE(String str, int i, int i2) {
        this.type = i2;
    }
}
