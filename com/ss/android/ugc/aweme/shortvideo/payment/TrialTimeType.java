package com.ss.android.ugc.aweme.shortvideo.payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class TrialTimeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrialTimeType[] $VALUES;
    public static final TrialTimeType CLOSE;
    public static final TrialTimeType CUSTOM;
    public static final TrialTimeType RECOMMEND;

    public static EnumEntries<TrialTimeType> getEntries() {
        return $ENTRIES;
    }

    public static TrialTimeType[] values() {
        return (TrialTimeType[]) $VALUES.clone();
    }

    static {
        TrialTimeType trialTimeType = new TrialTimeType("RECOMMEND", 0);
        RECOMMEND = trialTimeType;
        TrialTimeType trialTimeType2 = new TrialTimeType("CUSTOM", 1);
        CUSTOM = trialTimeType2;
        TrialTimeType trialTimeType3 = new TrialTimeType("CLOSE", 2);
        CLOSE = trialTimeType3;
        TrialTimeType[] trialTimeTypeArr = {trialTimeType, trialTimeType2, trialTimeType3};
        $VALUES = trialTimeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trialTimeTypeArr);
    }

    public static TrialTimeType valueOf(String str) {
        return (TrialTimeType) Enum.valueOf(TrialTimeType.class, str);
    }

    public TrialTimeType(String str, int i) {
    }
}
