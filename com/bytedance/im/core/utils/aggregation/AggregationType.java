package com.bytedance.im.core.utils.aggregation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AggregationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AggregationType[] $VALUES;
    public static final AggregationType CUSTOMIZE;
    public static final AggregationType MANUAL_TRIGGER;

    public static EnumEntries<AggregationType> getEntries() {
        return $ENTRIES;
    }

    public static AggregationType[] values() {
        return (AggregationType[]) $VALUES.clone();
    }

    static {
        AggregationType aggregationType = new AggregationType("CUSTOMIZE", 0);
        CUSTOMIZE = aggregationType;
        AggregationType aggregationType2 = new AggregationType("MANUAL_TRIGGER", 1);
        MANUAL_TRIGGER = aggregationType2;
        AggregationType[] aggregationTypeArr = {aggregationType, aggregationType2};
        $VALUES = aggregationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aggregationTypeArr);
    }

    public static AggregationType valueOf(String str) {
        return (AggregationType) Enum.valueOf(AggregationType.class, str);
    }

    public AggregationType(String str, int i) {
    }
}
