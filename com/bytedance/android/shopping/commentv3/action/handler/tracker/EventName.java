package com.bytedance.android.shopping.commentv3.action.handler.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EventName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventName[] $VALUES;
    public static final EventName CLICK;
    public static final EventName ERROR;
    public static final EventName SHOW;
    public static final EventName STATE;
    public final String event;

    public static EnumEntries<EventName> getEntries() {
        return $ENTRIES;
    }

    public final String getEvent() {
        return this.event;
    }

    public static EventName[] values() {
        return (EventName[]) $VALUES.clone();
    }

    static {
        EventName eventName = new EventName("SHOW", 0, "ec_comment_page_entrance_show");
        SHOW = eventName;
        EventName eventName2 = new EventName("CLICK", 1, "ec_comment_page_entrance_click");
        CLICK = eventName2;
        EventName eventName3 = new EventName("STATE", 2, "ec_comment_page_entrance_state");
        STATE = eventName3;
        EventName eventName4 = new EventName("ERROR", 3, "ec_comment_list_error");
        ERROR = eventName4;
        EventName[] eventNameArr = {eventName, eventName2, eventName3, eventName4};
        $VALUES = eventNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
    }

    public static EventName valueOf(String str) {
        return (EventName) Enum.valueOf(EventName.class, str);
    }

    public EventName(String str, int i, String str2) {
        this.event = str2;
    }
}
