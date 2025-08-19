package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ExerciseActivityStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExerciseActivityStatusEnum[] $VALUES;
    public static final ExerciseActivityStatusEnum ExerciseActivityStatusActive;
    public static final ExerciseActivityStatusEnum ExerciseActivityStatusActiveDown;
    public static final ExerciseActivityStatusEnum ExerciseActivityStatusAllDown;
    public static final ExerciseActivityStatusEnum ExerciseActivityStatusNotHit;
    public final int value;

    public static EnumEntries<ExerciseActivityStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExerciseActivityStatusEnum[] values() {
        return (ExerciseActivityStatusEnum[]) $VALUES.clone();
    }

    static {
        ExerciseActivityStatusEnum exerciseActivityStatusEnum = new ExerciseActivityStatusEnum("ExerciseActivityStatusActive", 0, 0);
        ExerciseActivityStatusActive = exerciseActivityStatusEnum;
        ExerciseActivityStatusEnum exerciseActivityStatusEnum2 = new ExerciseActivityStatusEnum("ExerciseActivityStatusActiveDown", 1, 1);
        ExerciseActivityStatusActiveDown = exerciseActivityStatusEnum2;
        ExerciseActivityStatusEnum exerciseActivityStatusEnum3 = new ExerciseActivityStatusEnum("ExerciseActivityStatusAllDown", 2, 2);
        ExerciseActivityStatusAllDown = exerciseActivityStatusEnum3;
        ExerciseActivityStatusEnum exerciseActivityStatusEnum4 = new ExerciseActivityStatusEnum("ExerciseActivityStatusNotHit", 3, 3);
        ExerciseActivityStatusNotHit = exerciseActivityStatusEnum4;
        ExerciseActivityStatusEnum[] exerciseActivityStatusEnumArr = {exerciseActivityStatusEnum, exerciseActivityStatusEnum2, exerciseActivityStatusEnum3, exerciseActivityStatusEnum4};
        $VALUES = exerciseActivityStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exerciseActivityStatusEnumArr);
    }

    public static ExerciseActivityStatusEnum valueOf(String str) {
        return (ExerciseActivityStatusEnum) Enum.valueOf(ExerciseActivityStatusEnum.class, str);
    }

    public ExerciseActivityStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
