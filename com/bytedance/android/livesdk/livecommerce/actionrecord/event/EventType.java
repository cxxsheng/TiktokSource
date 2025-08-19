package com.bytedance.android.livesdk.livecommerce.actionrecord.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType RATE_FAILURE;
    public static final EventType RATE_SINGLE;
    public static final EventType RATE_START;
    public static final EventType RATE_SUCCESS;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("RATE_START", 0);
        RATE_START = eventType;
        EventType eventType2 = new EventType("RATE_SUCCESS", 1);
        RATE_SUCCESS = eventType2;
        EventType eventType3 = new EventType("RATE_FAILURE", 2);
        RATE_FAILURE = eventType3;
        EventType eventType4 = new EventType("RATE_SINGLE", 3);
        RATE_SINGLE = eventType4;
        EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4};
        $VALUES = eventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public EventType(String str, int i) {
    }
}
