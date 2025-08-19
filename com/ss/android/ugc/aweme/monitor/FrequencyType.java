package com.ss.android.ugc.aweme.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FrequencyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FrequencyType[] $VALUES;
    public static final FrequencyType AT_LEAST_ONCE;
    public static final FrequencyType AT_MOST_ONCE;

    public static EnumEntries<FrequencyType> getEntries() {
        return $ENTRIES;
    }

    public static FrequencyType[] values() {
        return (FrequencyType[]) $VALUES.clone();
    }

    static {
        FrequencyType frequencyType = new FrequencyType("AT_LEAST_ONCE", 0);
        AT_LEAST_ONCE = frequencyType;
        FrequencyType frequencyType2 = new FrequencyType("AT_MOST_ONCE", 1);
        AT_MOST_ONCE = frequencyType2;
        FrequencyType[] frequencyTypeArr = {frequencyType, frequencyType2};
        $VALUES = frequencyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(frequencyTypeArr);
    }

    public static FrequencyType valueOf(String str) {
        return (FrequencyType) Enum.valueOf(FrequencyType.class, str);
    }

    public FrequencyType(String str, int i) {
    }
}
