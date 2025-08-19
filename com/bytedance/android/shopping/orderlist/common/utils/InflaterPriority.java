package com.bytedance.android.shopping.orderlist.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class InflaterPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InflaterPriority[] $VALUES;
    public static final InflaterPriority ASYNC_ORIGIN_CONTEXT;
    public static final InflaterPriority CONTEXT_ORIGIN_ASYNC;
    public static final InflaterPriority ORIGIN_ASYNC_CONTEXT;

    public static EnumEntries<InflaterPriority> getEntries() {
        return $ENTRIES;
    }

    public static InflaterPriority[] values() {
        return (InflaterPriority[]) $VALUES.clone();
    }

    static {
        InflaterPriority inflaterPriority = new InflaterPriority("ORIGIN_ASYNC_CONTEXT", 0);
        ORIGIN_ASYNC_CONTEXT = inflaterPriority;
        InflaterPriority inflaterPriority2 = new InflaterPriority("ASYNC_ORIGIN_CONTEXT", 1);
        ASYNC_ORIGIN_CONTEXT = inflaterPriority2;
        InflaterPriority inflaterPriority3 = new InflaterPriority("CONTEXT_ORIGIN_ASYNC", 2);
        CONTEXT_ORIGIN_ASYNC = inflaterPriority3;
        InflaterPriority[] inflaterPriorityArr = {inflaterPriority, inflaterPriority2, inflaterPriority3};
        $VALUES = inflaterPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inflaterPriorityArr);
    }

    public static InflaterPriority valueOf(String str) {
        return (InflaterPriority) Enum.valueOf(InflaterPriority.class, str);
    }

    public InflaterPriority(String str, int i) {
    }
}
