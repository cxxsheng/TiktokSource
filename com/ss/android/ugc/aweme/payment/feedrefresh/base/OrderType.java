package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class OrderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderType[] $VALUES;
    public static final OrderType ALL_CONTENT;
    public static final OrderType ERROR;
    public static final OrderType LONG_VIDEO_VIP;
    public static final OrderType MULTIPLE_CONTENT;
    public static final OrderType OPEN_SERIES_VIP;
    public static final OrderType OPEN_VIP;
    public static final OrderType PLAY_AHEAD;
    public static final OrderType PUBLIC_SHARE_TICKET;
    public static final OrderType SHARE_TICKET;
    public static final OrderType SINGLE_CONTENT;
    public static final OrderType SINGLE_VIDEO;
    public final int type;

    public static EnumEntries<OrderType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static OrderType[] values() {
        return (OrderType[]) $VALUES.clone();
    }

    static {
        OrderType orderType = new OrderType("ERROR", 0, -1);
        ERROR = orderType;
        OrderType orderType2 = new OrderType("SINGLE_VIDEO", 1, 1);
        SINGLE_VIDEO = orderType2;
        OrderType orderType3 = new OrderType("SINGLE_CONTENT", 2, 2);
        SINGLE_CONTENT = orderType3;
        OrderType orderType4 = new OrderType("MULTIPLE_CONTENT", 3, 3);
        MULTIPLE_CONTENT = orderType4;
        OrderType orderType5 = new OrderType("ALL_CONTENT", 4, 4);
        ALL_CONTENT = orderType5;
        OrderType orderType6 = new OrderType("OPEN_VIP", 5, 5);
        OPEN_VIP = orderType6;
        OrderType orderType7 = new OrderType("OPEN_SERIES_VIP", 6, 6);
        OPEN_SERIES_VIP = orderType7;
        OrderType orderType8 = new OrderType("PLAY_AHEAD", 7, 7);
        PLAY_AHEAD = orderType8;
        OrderType orderType9 = new OrderType("SHARE_TICKET", 8, 8);
        SHARE_TICKET = orderType9;
        OrderType orderType10 = new OrderType("PUBLIC_SHARE_TICKET", 9, 9);
        PUBLIC_SHARE_TICKET = orderType10;
        OrderType orderType11 = new OrderType("LONG_VIDEO_VIP", 10, 10);
        LONG_VIDEO_VIP = orderType11;
        OrderType[] orderTypeArr = {orderType, orderType2, orderType3, orderType4, orderType5, orderType6, orderType7, orderType8, orderType9, orderType10, orderType11};
        $VALUES = orderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderTypeArr);
    }

    public static OrderType valueOf(String str) {
        return (OrderType) Enum.valueOf(OrderType.class, str);
    }

    public OrderType(String str, int i, int i2) {
        this.type = i2;
    }
}
