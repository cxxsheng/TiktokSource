package com.bytedance.android.shopping.mall.homepage.card.flexible.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EventTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventTrigger[] $VALUES;
    public static final EventTrigger Click;
    public static final EventTrigger LongClick;
    public static final EventTrigger VisibleChanged;

    public static EnumEntries<EventTrigger> getEntries() {
        return $ENTRIES;
    }

    public static EventTrigger[] values() {
        return (EventTrigger[]) $VALUES.clone();
    }

    static {
        EventTrigger eventTrigger = new EventTrigger("Click", 0);
        Click = eventTrigger;
        EventTrigger eventTrigger2 = new EventTrigger("LongClick", 1);
        LongClick = eventTrigger2;
        EventTrigger eventTrigger3 = new EventTrigger("VisibleChanged", 2);
        VisibleChanged = eventTrigger3;
        EventTrigger[] eventTriggerArr = {eventTrigger, eventTrigger2, eventTrigger3};
        $VALUES = eventTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTriggerArr);
    }

    public static EventTrigger valueOf(String str) {
        return (EventTrigger) Enum.valueOf(EventTrigger.class, str);
    }

    public EventTrigger(String str, int i) {
    }
}
