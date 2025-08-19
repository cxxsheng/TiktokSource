package com.bytedance.android.shopping.orderlist.common.eventcenter.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderCommonJsFuncType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderCommonJsFuncType[] $VALUES;
    public static final OrderCommonJsFuncType TYPE_REFRESH;
    public static final OrderCommonJsFuncType TYPE_SEARCH_FEEDS_REQUEST_FINISH;
    public static final OrderCommonJsFuncType TYPE_YATA_EVENT;
    public final String type;

    public static EnumEntries<OrderCommonJsFuncType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static OrderCommonJsFuncType[] values() {
        return (OrderCommonJsFuncType[]) $VALUES.clone();
    }

    static {
        OrderCommonJsFuncType orderCommonJsFuncType = new OrderCommonJsFuncType("TYPE_REFRESH", 0, "refresh");
        TYPE_REFRESH = orderCommonJsFuncType;
        OrderCommonJsFuncType orderCommonJsFuncType2 = new OrderCommonJsFuncType("TYPE_YATA_EVENT", 1, "yata_event");
        TYPE_YATA_EVENT = orderCommonJsFuncType2;
        OrderCommonJsFuncType orderCommonJsFuncType3 = new OrderCommonJsFuncType("TYPE_SEARCH_FEEDS_REQUEST_FINISH", 2, "search_feeds_request_finish");
        TYPE_SEARCH_FEEDS_REQUEST_FINISH = orderCommonJsFuncType3;
        OrderCommonJsFuncType[] orderCommonJsFuncTypeArr = {orderCommonJsFuncType, orderCommonJsFuncType2, orderCommonJsFuncType3};
        $VALUES = orderCommonJsFuncTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderCommonJsFuncTypeArr);
    }

    public static OrderCommonJsFuncType valueOf(String str) {
        return (OrderCommonJsFuncType) Enum.valueOf(OrderCommonJsFuncType.class, str);
    }

    public OrderCommonJsFuncType(String str, int i, String str2) {
        this.type = str2;
    }
}
