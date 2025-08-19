package com.bytedance.android.shopping.orderlist.common.monitor.skeleton;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderSkeletonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderSkeletonType[] $VALUES;
    public static final OrderSkeletonType CHANGE_TAB;
    public static final OrderSkeletonType FIRST_SCREEN;
    public final int value;

    public static EnumEntries<OrderSkeletonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderSkeletonType[] values() {
        return (OrderSkeletonType[]) $VALUES.clone();
    }

    static {
        OrderSkeletonType orderSkeletonType = new OrderSkeletonType("FIRST_SCREEN", 0, 0);
        FIRST_SCREEN = orderSkeletonType;
        OrderSkeletonType orderSkeletonType2 = new OrderSkeletonType("CHANGE_TAB", 1, 1);
        CHANGE_TAB = orderSkeletonType2;
        OrderSkeletonType[] orderSkeletonTypeArr = {orderSkeletonType, orderSkeletonType2};
        $VALUES = orderSkeletonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderSkeletonTypeArr);
    }

    public static OrderSkeletonType valueOf(String str) {
        return (OrderSkeletonType) Enum.valueOf(OrderSkeletonType.class, str);
    }

    public OrderSkeletonType(String str, int i, int i2) {
        this.value = i2;
    }
}
