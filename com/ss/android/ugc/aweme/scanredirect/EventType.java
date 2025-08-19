package com.ss.android.ugc.aweme.scanredirect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType ALERT;
    public static final EventType ROUTER;
    public static final EventType TOAST;
    public final int value;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("TOAST", 0, 1);
        TOAST = eventType;
        EventType eventType2 = new EventType("ALERT", 1, 2);
        ALERT = eventType2;
        EventType eventType3 = new EventType("ROUTER", 2, 3);
        ROUTER = eventType3;
        EventType[] eventTypeArr = {eventType, eventType2, eventType3};
        $VALUES = eventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public EventType(String str, int i, int i2) {
        this.value = i2;
    }
}
