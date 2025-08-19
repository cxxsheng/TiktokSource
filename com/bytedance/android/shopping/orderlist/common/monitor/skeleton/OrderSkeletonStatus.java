package com.bytedance.android.shopping.orderlist.common.monitor.skeleton;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderSkeletonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderSkeletonStatus[] $VALUES;
    public static final OrderSkeletonStatus Completed;
    public static final OrderSkeletonStatus Pending;
    public static final OrderSkeletonStatus Rendering;
    public final int value;

    public static EnumEntries<OrderSkeletonStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderSkeletonStatus[] values() {
        return (OrderSkeletonStatus[]) $VALUES.clone();
    }

    static {
        OrderSkeletonStatus orderSkeletonStatus = new OrderSkeletonStatus("Pending", 0, 0);
        Pending = orderSkeletonStatus;
        OrderSkeletonStatus orderSkeletonStatus2 = new OrderSkeletonStatus("Rendering", 1, 1);
        Rendering = orderSkeletonStatus2;
        OrderSkeletonStatus orderSkeletonStatus3 = new OrderSkeletonStatus("Completed", 2, 2);
        Completed = orderSkeletonStatus3;
        OrderSkeletonStatus[] orderSkeletonStatusArr = {orderSkeletonStatus, orderSkeletonStatus2, orderSkeletonStatus3};
        $VALUES = orderSkeletonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderSkeletonStatusArr);
    }

    public static OrderSkeletonStatus valueOf(String str) {
        return (OrderSkeletonStatus) Enum.valueOf(OrderSkeletonStatus.class, str);
    }

    public OrderSkeletonStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
