package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DispatchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DispatchType[] $VALUES;
    public static final DispatchType EndItemSharing;
    public static final DispatchType ItemSharing;
    public final int value;

    public static EnumEntries<DispatchType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DispatchType[] values() {
        return (DispatchType[]) $VALUES.clone();
    }

    static {
        DispatchType dispatchType = new DispatchType("ItemSharing", 0, 1);
        ItemSharing = dispatchType;
        DispatchType dispatchType2 = new DispatchType("EndItemSharing", 1, 2);
        EndItemSharing = dispatchType2;
        DispatchType[] dispatchTypeArr = {dispatchType, dispatchType2};
        $VALUES = dispatchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dispatchTypeArr);
    }

    public static DispatchType valueOf(String str) {
        return (DispatchType) Enum.valueOf(DispatchType.class, str);
    }

    public DispatchType(String str, int i, int i2) {
        this.value = i2;
    }
}
