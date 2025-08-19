package com.bytedance.ies.ugc.aweme.classroom.mob.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ClassroomMonitor$Value$CourseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClassroomMonitor$Value$CourseType[] $VALUES;
    public static final ClassroomMonitor$Value$CourseType AUDIO;
    public static final ClassroomMonitor$Value$CourseType COMBINATION;
    public static final ClassroomMonitor$Value$CourseType Live;
    public static final ClassroomMonitor$Value$CourseType VIDEO;
    public final int type;

    public static EnumEntries<ClassroomMonitor$Value$CourseType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ClassroomMonitor$Value$CourseType[] values() {
        return (ClassroomMonitor$Value$CourseType[]) $VALUES.clone();
    }

    static {
        ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType = new ClassroomMonitor$Value$CourseType("VIDEO", 0, 1);
        VIDEO = classroomMonitor$Value$CourseType;
        ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType2 = new ClassroomMonitor$Value$CourseType("AUDIO", 1, 2);
        AUDIO = classroomMonitor$Value$CourseType2;
        ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType3 = new ClassroomMonitor$Value$CourseType("Live", 2, 3);
        Live = classroomMonitor$Value$CourseType3;
        ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType4 = new ClassroomMonitor$Value$CourseType("COMBINATION", 3, 4);
        COMBINATION = classroomMonitor$Value$CourseType4;
        ClassroomMonitor$Value$CourseType[] classroomMonitor$Value$CourseTypeArr = {classroomMonitor$Value$CourseType, classroomMonitor$Value$CourseType2, classroomMonitor$Value$CourseType3, classroomMonitor$Value$CourseType4};
        $VALUES = classroomMonitor$Value$CourseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(classroomMonitor$Value$CourseTypeArr);
    }

    public static ClassroomMonitor$Value$CourseType valueOf(String str) {
        return (ClassroomMonitor$Value$CourseType) Enum.valueOf(ClassroomMonitor$Value$CourseType.class, str);
    }

    public ClassroomMonitor$Value$CourseType(String str, int i, int i2) {
        this.type = i2;
    }
}
