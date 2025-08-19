package com.bytedance.im.core.utils.aggregation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class AggregationTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AggregationTrigger[] $VALUES;
    public static final AggregationTrigger CONV_KV_WRITE;
    public static final AggregationTrigger GET_CONV_MEMBER_LIST;
    public static final AggregationTrigger MANUAL_TRIGGER_GET_CONV_MEMBER_LIST;

    public static EnumEntries<AggregationTrigger> getEntries() {
        return $ENTRIES;
    }

    public static AggregationTrigger[] values() {
        return (AggregationTrigger[]) $VALUES.clone();
    }

    static {
        AggregationTrigger aggregationTrigger = new AggregationTrigger("CONV_KV_WRITE", 0);
        CONV_KV_WRITE = aggregationTrigger;
        AggregationTrigger aggregationTrigger2 = new AggregationTrigger("GET_CONV_MEMBER_LIST", 1);
        GET_CONV_MEMBER_LIST = aggregationTrigger2;
        AggregationTrigger aggregationTrigger3 = new AggregationTrigger("MANUAL_TRIGGER_GET_CONV_MEMBER_LIST", 2);
        MANUAL_TRIGGER_GET_CONV_MEMBER_LIST = aggregationTrigger3;
        AggregationTrigger[] aggregationTriggerArr = {aggregationTrigger, aggregationTrigger2, aggregationTrigger3};
        $VALUES = aggregationTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aggregationTriggerArr);
    }

    public static AggregationTrigger valueOf(String str) {
        return (AggregationTrigger) Enum.valueOf(AggregationTrigger.class, str);
    }

    public AggregationTrigger(String str, int i) {
    }
}
