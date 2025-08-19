package com.ss.android.ugc.aweme.services.composer.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ScheduleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScheduleType[] $VALUES;
    public static final ScheduleType DEFAULT = new ScheduleType("DEFAULT", 0);
    public static final ScheduleType ACTIVITY_CREATED = new ScheduleType("ACTIVITY_CREATED", 1);
    public static final ScheduleType ACTIVITY_STARTED = new ScheduleType("ACTIVITY_STARTED", 2);
    public static final ScheduleType ACTIVITY_RESUME = new ScheduleType("ACTIVITY_RESUME", 3);
    public static final ScheduleType UI_FRAME_AVAILABLE = new ScheduleType("UI_FRAME_AVAILABLE", 4);
    public static final ScheduleType ACTIVITY_ENTER_ANIMATION_END = new ScheduleType("ACTIVITY_ENTER_ANIMATION_END", 5);
    public static final ScheduleType CAMERA_FRAME_AVAILABLE = new ScheduleType("CAMERA_FRAME_AVAILABLE", 6);
    public static final ScheduleType EFFECT_UI_FRAME_AVAILABLE = new ScheduleType("EFFECT_UI_FRAME_AVAILABLE", 7);
    public static final ScheduleType ACTIVITY_DESTROY = new ScheduleType("ACTIVITY_DESTROY", 8);

    public static final /* synthetic */ ScheduleType[] $values() {
        return new ScheduleType[]{DEFAULT, ACTIVITY_CREATED, ACTIVITY_STARTED, ACTIVITY_RESUME, UI_FRAME_AVAILABLE, ACTIVITY_ENTER_ANIMATION_END, CAMERA_FRAME_AVAILABLE, EFFECT_UI_FRAME_AVAILABLE, ACTIVITY_DESTROY};
    }

    public static EnumEntries<ScheduleType> getEntries() {
        return $ENTRIES;
    }

    public static ScheduleType[] values() {
        return (ScheduleType[]) $VALUES.clone();
    }

    static {
        ScheduleType[] scheduleTypeArr$values = $values();
        $VALUES = scheduleTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scheduleTypeArr$values);
    }

    public static ScheduleType valueOf(String str) {
        return (ScheduleType) Enum.valueOf(ScheduleType.class, str);
    }

    public ScheduleType(String str, int i) {
    }
}
