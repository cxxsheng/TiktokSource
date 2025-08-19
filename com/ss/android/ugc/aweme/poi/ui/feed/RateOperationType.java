package com.ss.android.ugc.aweme.poi.ui.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RateOperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateOperationType[] $VALUES;
    public static final RateOperationType CANCEL;
    public static final RateOperationType DELETE_RATE;
    public static final RateOperationType UPDATE_ANONYMOUS_STATUS;

    public static EnumEntries<RateOperationType> getEntries() {
        return $ENTRIES;
    }

    public static RateOperationType[] values() {
        return (RateOperationType[]) $VALUES.clone();
    }

    static {
        RateOperationType rateOperationType = new RateOperationType("DELETE_RATE", 0);
        DELETE_RATE = rateOperationType;
        RateOperationType rateOperationType2 = new RateOperationType("UPDATE_ANONYMOUS_STATUS", 1);
        UPDATE_ANONYMOUS_STATUS = rateOperationType2;
        RateOperationType rateOperationType3 = new RateOperationType("CANCEL", 2);
        CANCEL = rateOperationType3;
        RateOperationType[] rateOperationTypeArr = {rateOperationType, rateOperationType2, rateOperationType3};
        $VALUES = rateOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateOperationTypeArr);
    }

    public static RateOperationType valueOf(String str) {
        return (RateOperationType) Enum.valueOf(RateOperationType.class, str);
    }

    public RateOperationType(String str, int i) {
    }
}
