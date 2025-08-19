package com.ss.ugc.aweme.creation.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class HighQualityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HighQualityType[] $VALUES;
    public static final HighQualityType CloseHighQuality;
    public static final HighQualityType OpenHighQuality;
    public final int value;

    public static EnumEntries<HighQualityType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HighQualityType[] values() {
        return (HighQualityType[]) $VALUES.clone();
    }

    static {
        HighQualityType highQualityType = new HighQualityType("OpenHighQuality", 0, 1);
        OpenHighQuality = highQualityType;
        HighQualityType highQualityType2 = new HighQualityType("CloseHighQuality", 1, 2);
        CloseHighQuality = highQualityType2;
        HighQualityType[] highQualityTypeArr = {highQualityType, highQualityType2};
        $VALUES = highQualityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(highQualityTypeArr);
    }

    public static HighQualityType valueOf(String str) {
        return (HighQualityType) Enum.valueOf(HighQualityType.class, str);
    }

    public HighQualityType(String str, int i, int i2) {
        this.value = i2;
    }
}
