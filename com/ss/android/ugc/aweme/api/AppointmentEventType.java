package com.ss.android.ugc.aweme.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AppointmentEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AppointmentEventType[] $VALUES;
    public static final AppointmentEventType CLICK;
    public static final AppointmentEventType RESULT;
    public static final AppointmentEventType SHOW;

    public static EnumEntries<AppointmentEventType> getEntries() {
        return $ENTRIES;
    }

    public static AppointmentEventType[] values() {
        return (AppointmentEventType[]) $VALUES.clone();
    }

    static {
        AppointmentEventType appointmentEventType = new AppointmentEventType("SHOW", 0);
        SHOW = appointmentEventType;
        AppointmentEventType appointmentEventType2 = new AppointmentEventType("CLICK", 1);
        CLICK = appointmentEventType2;
        AppointmentEventType appointmentEventType3 = new AppointmentEventType("RESULT", 2);
        RESULT = appointmentEventType3;
        AppointmentEventType[] appointmentEventTypeArr = {appointmentEventType, appointmentEventType2, appointmentEventType3};
        $VALUES = appointmentEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(appointmentEventTypeArr);
    }

    public static AppointmentEventType valueOf(String str) {
        return (AppointmentEventType) Enum.valueOf(AppointmentEventType.class, str);
    }

    public AppointmentEventType(String str, int i) {
    }
}
