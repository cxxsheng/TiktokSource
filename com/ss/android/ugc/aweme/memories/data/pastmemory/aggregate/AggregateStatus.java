package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AggregateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AggregateStatus[] $VALUES;
    public static final AggregateStatus AGGREGATING;
    public static final AggregateStatus COMPLETED;
    public static final AggregateStatus ERROR;

    public static EnumEntries<AggregateStatus> getEntries() {
        return $ENTRIES;
    }

    public static AggregateStatus[] values() {
        return (AggregateStatus[]) $VALUES.clone();
    }

    static {
        AggregateStatus aggregateStatus = new AggregateStatus("AGGREGATING", 0);
        AGGREGATING = aggregateStatus;
        AggregateStatus aggregateStatus2 = new AggregateStatus("COMPLETED", 1);
        COMPLETED = aggregateStatus2;
        AggregateStatus aggregateStatus3 = new AggregateStatus("ERROR", 2);
        ERROR = aggregateStatus3;
        AggregateStatus[] aggregateStatusArr = {aggregateStatus, aggregateStatus2, aggregateStatus3};
        $VALUES = aggregateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aggregateStatusArr);
    }

    public static AggregateStatus valueOf(String str) {
        return (AggregateStatus) Enum.valueOf(AggregateStatus.class, str);
    }

    public AggregateStatus(String str, int i) {
    }
}
