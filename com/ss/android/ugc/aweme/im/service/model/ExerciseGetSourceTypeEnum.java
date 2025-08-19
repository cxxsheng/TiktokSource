package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExerciseGetSourceTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExerciseGetSourceTypeEnum[] $VALUES;
    public static final ExerciseGetSourceTypeEnum ExerciseGetSourceOnClick;
    public static final ExerciseGetSourceTypeEnum ExerciseGetSourceOnShow;
    public final int value;

    public static EnumEntries<ExerciseGetSourceTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExerciseGetSourceTypeEnum[] values() {
        return (ExerciseGetSourceTypeEnum[]) $VALUES.clone();
    }

    static {
        ExerciseGetSourceTypeEnum exerciseGetSourceTypeEnum = new ExerciseGetSourceTypeEnum("ExerciseGetSourceOnShow", 0, 1);
        ExerciseGetSourceOnShow = exerciseGetSourceTypeEnum;
        ExerciseGetSourceTypeEnum exerciseGetSourceTypeEnum2 = new ExerciseGetSourceTypeEnum("ExerciseGetSourceOnClick", 1, 2);
        ExerciseGetSourceOnClick = exerciseGetSourceTypeEnum2;
        ExerciseGetSourceTypeEnum[] exerciseGetSourceTypeEnumArr = {exerciseGetSourceTypeEnum, exerciseGetSourceTypeEnum2};
        $VALUES = exerciseGetSourceTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exerciseGetSourceTypeEnumArr);
    }

    public static ExerciseGetSourceTypeEnum valueOf(String str) {
        return (ExerciseGetSourceTypeEnum) Enum.valueOf(ExerciseGetSourceTypeEnum.class, str);
    }

    public ExerciseGetSourceTypeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
