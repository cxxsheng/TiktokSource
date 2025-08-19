package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType ADD;
    public static final EventType LOAD_MORE;
    public static final EventType REFRESH;
    public static final EventType REMOVE;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("LOAD_MORE", 0);
        LOAD_MORE = eventType;
        EventType eventType2 = new EventType("REFRESH", 1);
        REFRESH = eventType2;
        EventType eventType3 = new EventType("ADD", 2);
        ADD = eventType3;
        EventType eventType4 = new EventType("REMOVE", 3);
        REMOVE = eventType4;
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
