package com.ss.android.ugc.aweme.music.v2.header;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FrequencyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FrequencyType[] $VALUES;
    public static final FrequencyType FIRST;
    public static final FrequencyType SECOND;

    public static EnumEntries<FrequencyType> getEntries() {
        return $ENTRIES;
    }

    public static FrequencyType[] values() {
        return (FrequencyType[]) $VALUES.clone();
    }

    static {
        FrequencyType frequencyType = new FrequencyType("FIRST", 0);
        FIRST = frequencyType;
        FrequencyType frequencyType2 = new FrequencyType("SECOND", 1);
        SECOND = frequencyType2;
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
