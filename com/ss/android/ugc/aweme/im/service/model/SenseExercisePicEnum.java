package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SenseExercisePicEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SenseExercisePicEnum[] $VALUES;
    public static final SenseExercisePicEnum PicOrigin;
    public static final SenseExercisePicEnum PicSpoof;
    public static final SenseExercisePicEnum PicStrongSimilarity;
    public static final SenseExercisePicEnum PicWeakSimilarity;
    public final int value;

    public static EnumEntries<SenseExercisePicEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SenseExercisePicEnum[] values() {
        return (SenseExercisePicEnum[]) $VALUES.clone();
    }

    static {
        SenseExercisePicEnum senseExercisePicEnum = new SenseExercisePicEnum("PicOrigin", 0, 1);
        PicOrigin = senseExercisePicEnum;
        SenseExercisePicEnum senseExercisePicEnum2 = new SenseExercisePicEnum("PicStrongSimilarity", 1, 2);
        PicStrongSimilarity = senseExercisePicEnum2;
        SenseExercisePicEnum senseExercisePicEnum3 = new SenseExercisePicEnum("PicWeakSimilarity", 2, 3);
        PicWeakSimilarity = senseExercisePicEnum3;
        SenseExercisePicEnum senseExercisePicEnum4 = new SenseExercisePicEnum("PicSpoof", 3, 4);
        PicSpoof = senseExercisePicEnum4;
        SenseExercisePicEnum[] senseExercisePicEnumArr = {senseExercisePicEnum, senseExercisePicEnum2, senseExercisePicEnum3, senseExercisePicEnum4};
        $VALUES = senseExercisePicEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(senseExercisePicEnumArr);
    }

    public static SenseExercisePicEnum valueOf(String str) {
        return (SenseExercisePicEnum) Enum.valueOf(SenseExercisePicEnum.class, str);
    }

    public SenseExercisePicEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
