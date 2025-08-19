package com.bytedance.android.livesdk.revenue.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType BUSSINESS_API_CALL;
    public static final EventType MESSAGE_RECEIVED;
    public static final EventType SDK_CALLBACK;
    public static final EventType SDK_INTERFACE_CALL;
    public static final EventType SERVER_API_CALL;
    public final String value;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("BUSSINESS_API_CALL", 0, "bussiness_api_call");
        BUSSINESS_API_CALL = eventType;
        EventType eventType2 = new EventType("SERVER_API_CALL", 1, "server_api_call");
        SERVER_API_CALL = eventType2;
        EventType eventType3 = new EventType("MESSAGE_RECEIVED", 2, "message_received");
        MESSAGE_RECEIVED = eventType3;
        EventType eventType4 = new EventType("SDK_INTERFACE_CALL", 3, "sdk_interface_call");
        SDK_INTERFACE_CALL = eventType4;
        EventType eventType5 = new EventType("SDK_CALLBACK", 4, "sdk_callback");
        SDK_CALLBACK = eventType5;
        EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4, eventType5};
        $VALUES = eventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public EventType(String str, int i, String str2) {
        this.value = str2;
    }
}
