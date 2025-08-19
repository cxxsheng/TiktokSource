package com.bytedance.classroom.classroom_base.tools.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ClassroomConstants$Router$Params$PopupCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClassroomConstants$Router$Params$PopupCardType[] $VALUES;
    public static final ClassroomConstants$Router$Params$PopupCardType GUIDE_CARD;
    public static final ClassroomConstants$Router$Params$PopupCardType UNKNOWN;
    public final int value;

    public static EnumEntries<ClassroomConstants$Router$Params$PopupCardType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ClassroomConstants$Router$Params$PopupCardType[] values() {
        return (ClassroomConstants$Router$Params$PopupCardType[]) $VALUES.clone();
    }

    static {
        ClassroomConstants$Router$Params$PopupCardType classroomConstants$Router$Params$PopupCardType = new ClassroomConstants$Router$Params$PopupCardType("UNKNOWN", 0, 0);
        UNKNOWN = classroomConstants$Router$Params$PopupCardType;
        ClassroomConstants$Router$Params$PopupCardType classroomConstants$Router$Params$PopupCardType2 = new ClassroomConstants$Router$Params$PopupCardType("GUIDE_CARD", 1, 1);
        GUIDE_CARD = classroomConstants$Router$Params$PopupCardType2;
        ClassroomConstants$Router$Params$PopupCardType[] classroomConstants$Router$Params$PopupCardTypeArr = {classroomConstants$Router$Params$PopupCardType, classroomConstants$Router$Params$PopupCardType2};
        $VALUES = classroomConstants$Router$Params$PopupCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(classroomConstants$Router$Params$PopupCardTypeArr);
    }

    public static ClassroomConstants$Router$Params$PopupCardType valueOf(String str) {
        return (ClassroomConstants$Router$Params$PopupCardType) Enum.valueOf(ClassroomConstants$Router$Params$PopupCardType.class, str);
    }

    public ClassroomConstants$Router$Params$PopupCardType(String str, int i, int i2) {
        this.value = i2;
    }
}
