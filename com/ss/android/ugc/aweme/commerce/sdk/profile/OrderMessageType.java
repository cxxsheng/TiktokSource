package com.ss.android.ugc.aweme.commerce.sdk.profile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class OrderMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderMessageType[] $VALUES;
    public static final OrderMessageType LOGISTICS;
    public static final OrderMessageType ORDER;
    public final int value;

    public static EnumEntries<OrderMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderMessageType[] values() {
        return (OrderMessageType[]) $VALUES.clone();
    }

    static {
        OrderMessageType orderMessageType = new OrderMessageType("ORDER", 0, 1);
        ORDER = orderMessageType;
        OrderMessageType orderMessageType2 = new OrderMessageType("LOGISTICS", 1, 2);
        LOGISTICS = orderMessageType2;
        OrderMessageType[] orderMessageTypeArr = {orderMessageType, orderMessageType2};
        $VALUES = orderMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderMessageTypeArr);
    }

    public static OrderMessageType valueOf(String str) {
        return (OrderMessageType) Enum.valueOf(OrderMessageType.class, str);
    }

    public OrderMessageType(String str, int i, int i2) {
        this.value = i2;
    }
}
