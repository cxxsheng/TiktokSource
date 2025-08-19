package com.bytedance.classroom.classroom_base.tools.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LessonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LessonType[] $VALUES;
    public static final LessonType AudioLesson;
    public static final LessonType LessonUnit;
    public static final LessonType LiveLesson;
    public static final LessonType VideoLesson;
    public final int value;

    public static EnumEntries<LessonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LessonType[] values() {
        return (LessonType[]) $VALUES.clone();
    }

    static {
        LessonType lessonType = new LessonType("LiveLesson", 0, 1);
        LiveLesson = lessonType;
        LessonType lessonType2 = new LessonType("VideoLesson", 1, 2);
        VideoLesson = lessonType2;
        LessonType lessonType3 = new LessonType("LessonUnit", 2, 3);
        LessonUnit = lessonType3;
        LessonType lessonType4 = new LessonType("AudioLesson", 3, 4);
        AudioLesson = lessonType4;
        LessonType[] lessonTypeArr = {lessonType, lessonType2, lessonType3, lessonType4};
        $VALUES = lessonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lessonTypeArr);
    }

    public static LessonType valueOf(String str) {
        return (LessonType) Enum.valueOf(LessonType.class, str);
    }

    public LessonType(String str, int i, int i2) {
        this.value = i2;
    }
}
