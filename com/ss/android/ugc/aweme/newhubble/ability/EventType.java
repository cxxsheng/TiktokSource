package com.ss.android.ugc.aweme.newhubble.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType APPEND_SEARCH;
    public static final EventType PRE_START_NEW_SEARCH;
    public static final EventType REFRESH_CURRENT_PAGE;
    public static final EventType START_NEW_SEARCH;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("APPEND_SEARCH", 0);
        APPEND_SEARCH = eventType;
        EventType eventType2 = new EventType("PRE_START_NEW_SEARCH", 1);
        PRE_START_NEW_SEARCH = eventType2;
        EventType eventType3 = new EventType("START_NEW_SEARCH", 2);
        START_NEW_SEARCH = eventType3;
        EventType eventType4 = new EventType("REFRESH_CURRENT_PAGE", 3);
        REFRESH_CURRENT_PAGE = eventType4;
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
