package com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher;

import X.InterfaceC534800KrT;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes6.dex */
public interface IDispatcher {
    <I extends InterfaceC534800KrT> void M70(I i, EventType eventType);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType NONE;
        public static final EventType STICKY_CONSUMED_ONCE;
        public static final EventType STICKY_CONSUMED_REPEAT;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("STICKY_CONSUMED_ONCE", 0);
            STICKY_CONSUMED_ONCE = eventType;
            EventType eventType2 = new EventType("STICKY_CONSUMED_REPEAT", 1);
            STICKY_CONSUMED_REPEAT = eventType2;
            EventType eventType3 = new EventType("NONE", 2);
            NONE = eventType3;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }
}
