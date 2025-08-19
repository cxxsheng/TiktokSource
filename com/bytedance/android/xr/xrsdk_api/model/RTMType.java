package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RTMType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RTMType[] $VALUES;
    public static final RTMType CLOCK;
    public static final RTMType NONE;
    public static final RTMType OPERATION;
    public final int value;

    public static EnumEntries<RTMType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RTMType[] values() {
        return (RTMType[]) $VALUES.clone();
    }

    static {
        RTMType rTMType = new RTMType("NONE", 0, 0);
        NONE = rTMType;
        RTMType rTMType2 = new RTMType("CLOCK", 1, 1);
        CLOCK = rTMType2;
        RTMType rTMType3 = new RTMType("OPERATION", 2, 2);
        OPERATION = rTMType3;
        RTMType[] rTMTypeArr = {rTMType, rTMType2, rTMType3};
        $VALUES = rTMTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rTMTypeArr);
    }

    public static RTMType valueOf(String str) {
        return (RTMType) Enum.valueOf(RTMType.class, str);
    }

    public RTMType(String str, int i, int i2) {
        this.value = i2;
    }
}
