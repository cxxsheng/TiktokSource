package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.C845000Wyd;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LessonListSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LessonListSourceType[] $VALUES;
    public static final LessonListSourceType AUDIO_ONLY_LESSON;
    public static final C845000Wyd Companion;
    public static final LessonListSourceType FILTER_CATEGORY;
    public static final LessonListSourceType MIXED;
    public static final LessonListSourceType ONLY_CATEGORY;
    public static final LessonListSourceType ONLY_LESSON;
    public final boolean isMixed;
    public final int value;

    public static EnumEntries<LessonListSourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean isMixed() {
        return this.isMixed;
    }

    public static LessonListSourceType[] values() {
        return (LessonListSourceType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Wyd] */
    static {
        LessonListSourceType lessonListSourceType = new LessonListSourceType("MIXED", 0, 1, true);
        MIXED = lessonListSourceType;
        LessonListSourceType lessonListSourceType2 = new LessonListSourceType("ONLY_CATEGORY", 1, 2, false);
        ONLY_CATEGORY = lessonListSourceType2;
        LessonListSourceType lessonListSourceType3 = new LessonListSourceType("FILTER_CATEGORY", 2, 3, true);
        FILTER_CATEGORY = lessonListSourceType3;
        LessonListSourceType lessonListSourceType4 = new LessonListSourceType("ONLY_LESSON", 3, 4, false);
        ONLY_LESSON = lessonListSourceType4;
        LessonListSourceType lessonListSourceType5 = new LessonListSourceType("AUDIO_ONLY_LESSON", 4, 5, true);
        AUDIO_ONLY_LESSON = lessonListSourceType5;
        LessonListSourceType[] lessonListSourceTypeArr = {lessonListSourceType, lessonListSourceType2, lessonListSourceType3, lessonListSourceType4, lessonListSourceType5};
        $VALUES = lessonListSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lessonListSourceTypeArr);
        Companion = new Object() { // from class: X.0Wyd
        };
    }

    public static LessonListSourceType valueOf(String str) {
        return (LessonListSourceType) Enum.valueOf(LessonListSourceType.class, str);
    }

    public LessonListSourceType(String str, int i, int i2, boolean z) {
        this.value = i2;
        this.isMixed = z;
    }
}
