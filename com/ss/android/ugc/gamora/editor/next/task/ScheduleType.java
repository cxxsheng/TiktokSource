package com.ss.android.ugc.gamora.editor.next.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ScheduleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScheduleType[] $VALUES;
    public static final ScheduleType BACKGROUND;
    public static final ScheduleType MAIN;

    public static EnumEntries<ScheduleType> getEntries() {
        return $ENTRIES;
    }

    public static ScheduleType[] values() {
        return (ScheduleType[]) $VALUES.clone();
    }

    static {
        ScheduleType scheduleType = new ScheduleType("MAIN", 0);
        MAIN = scheduleType;
        ScheduleType scheduleType2 = new ScheduleType("BACKGROUND", 1);
        BACKGROUND = scheduleType2;
        ScheduleType[] scheduleTypeArr = {scheduleType, scheduleType2};
        $VALUES = scheduleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scheduleTypeArr);
    }

    public static ScheduleType valueOf(String str) {
        return (ScheduleType) Enum.valueOf(ScheduleType.class, str);
    }

    public ScheduleType(String str, int i) {
    }
}
