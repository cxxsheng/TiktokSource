package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ExerciseStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExerciseStatusEnum[] $VALUES;
    public static final ExerciseStatusEnum ExerciseStatusDefault;
    public static final ExerciseStatusEnum ExerciseStatusDelete;
    public static final ExerciseStatusEnum ExerciseStatusDone;
    public static final ExerciseStatusEnum ExerciseStatusExpired;
    public final int value;

    public static EnumEntries<ExerciseStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExerciseStatusEnum[] values() {
        return (ExerciseStatusEnum[]) $VALUES.clone();
    }

    static {
        ExerciseStatusEnum exerciseStatusEnum = new ExerciseStatusEnum("ExerciseStatusDefault", 0, 0);
        ExerciseStatusDefault = exerciseStatusEnum;
        ExerciseStatusEnum exerciseStatusEnum2 = new ExerciseStatusEnum("ExerciseStatusDone", 1, 1);
        ExerciseStatusDone = exerciseStatusEnum2;
        ExerciseStatusEnum exerciseStatusEnum3 = new ExerciseStatusEnum("ExerciseStatusDelete", 2, 2);
        ExerciseStatusDelete = exerciseStatusEnum3;
        ExerciseStatusEnum exerciseStatusEnum4 = new ExerciseStatusEnum("ExerciseStatusExpired", 3, 3);
        ExerciseStatusExpired = exerciseStatusEnum4;
        ExerciseStatusEnum[] exerciseStatusEnumArr = {exerciseStatusEnum, exerciseStatusEnum2, exerciseStatusEnum3, exerciseStatusEnum4};
        $VALUES = exerciseStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exerciseStatusEnumArr);
    }

    public static ExerciseStatusEnum valueOf(String str) {
        return (ExerciseStatusEnum) Enum.valueOf(ExerciseStatusEnum.class, str);
    }

    public ExerciseStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
