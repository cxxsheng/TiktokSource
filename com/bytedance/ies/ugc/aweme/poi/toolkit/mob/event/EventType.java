package com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType CLICK;
    public static final EventType PAGE;
    public static final EventType VIEW;
    public final int type;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("PAGE", 0, 2001);
        PAGE = eventType;
        EventType eventType2 = new EventType("CLICK", 1, 3001);
        CLICK = eventType2;
        EventType eventType3 = new EventType("VIEW", 2, 2002);
        VIEW = eventType3;
        EventType[] eventTypeArr = {eventType, eventType2, eventType3};
        $VALUES = eventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public EventType(String str, int i, int i2) {
        this.type = i2;
    }
}
