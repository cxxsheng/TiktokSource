package com.ss.android.ugc.aweme.im;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class SenseEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SenseEnum[] $VALUES;
    public static final SenseEnum SenseEye;
    public static final SenseEnum SenseEyebrow;
    public static final SenseEnum SenseFaceFeature;
    public static final SenseEnum SenseMouth;
    public static final SenseEnum SenseNose;
    public static final SenseEnum Unknown;
    public final int value;

    public static EnumEntries<SenseEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SenseEnum[] values() {
        return (SenseEnum[]) $VALUES.clone();
    }

    static {
        SenseEnum senseEnum = new SenseEnum("SenseEye", 0, 1);
        SenseEye = senseEnum;
        SenseEnum senseEnum2 = new SenseEnum("SenseEyebrow", 1, 2);
        SenseEyebrow = senseEnum2;
        SenseEnum senseEnum3 = new SenseEnum("SenseNose", 2, 3);
        SenseNose = senseEnum3;
        SenseEnum senseEnum4 = new SenseEnum("SenseMouth", 3, 4);
        SenseMouth = senseEnum4;
        SenseEnum senseEnum5 = new SenseEnum("SenseFaceFeature", 4, 5);
        SenseFaceFeature = senseEnum5;
        SenseEnum senseEnum6 = new SenseEnum("Unknown", 5, 0);
        Unknown = senseEnum6;
        SenseEnum[] senseEnumArr = {senseEnum, senseEnum2, senseEnum3, senseEnum4, senseEnum5, senseEnum6};
        $VALUES = senseEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(senseEnumArr);
    }

    public static SenseEnum valueOf(String str) {
        return (SenseEnum) Enum.valueOf(SenseEnum.class, str);
    }

    public SenseEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
