package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class SwitchLessonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchLessonType[] $VALUES;
    public static final SwitchLessonType AUTO_PLAY;
    public static final SwitchLessonType CLICK_LESSON;
    public static final SwitchLessonType CLICK_REPLAY;
    public static final SwitchLessonType INITIAL;
    public static final SwitchLessonType INITIATIVE_CLICK_NEXT;

    public static EnumEntries<SwitchLessonType> getEntries() {
        return $ENTRIES;
    }

    public static SwitchLessonType[] values() {
        return (SwitchLessonType[]) $VALUES.clone();
    }

    static {
        SwitchLessonType switchLessonType = new SwitchLessonType("INITIAL", 0);
        INITIAL = switchLessonType;
        SwitchLessonType switchLessonType2 = new SwitchLessonType("CLICK_LESSON", 1);
        CLICK_LESSON = switchLessonType2;
        SwitchLessonType switchLessonType3 = new SwitchLessonType("INITIATIVE_CLICK_NEXT", 2);
        INITIATIVE_CLICK_NEXT = switchLessonType3;
        SwitchLessonType switchLessonType4 = new SwitchLessonType("AUTO_PLAY", 3);
        AUTO_PLAY = switchLessonType4;
        SwitchLessonType switchLessonType5 = new SwitchLessonType("CLICK_REPLAY", 4);
        CLICK_REPLAY = switchLessonType5;
        SwitchLessonType[] switchLessonTypeArr = {switchLessonType, switchLessonType2, switchLessonType3, switchLessonType4, switchLessonType5};
        $VALUES = switchLessonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchLessonTypeArr);
    }

    public static SwitchLessonType valueOf(String str) {
        return (SwitchLessonType) Enum.valueOf(SwitchLessonType.class, str);
    }

    public SwitchLessonType(String str, int i) {
    }
}
