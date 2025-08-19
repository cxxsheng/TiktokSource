package com.ss.android.ugc.aweme.profile.cardentry;

import X.C19414110qe;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class Event {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Event[] $VALUES;
    public static final Event ADD_TO_DISPLAY_CARD;
    public static final Event CARD_CLICK;
    public static final C19414110qe Companion;
    public static final Event INSERT_PARAMS;
    public static final Event PAGE_VISIBLE_CHANGE;
    public static final Event REMOVE_TO_NOT_DISPLAY_CARD;
    public static final Event SWAP_CARD_POSITION;

    public static EnumEntries<Event> getEntries() {
        return $ENTRIES;
    }

    public static Event[] values() {
        return (Event[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.10qe] */
    static {
        Event event = new Event("PAGE_VISIBLE_CHANGE", 0);
        PAGE_VISIBLE_CHANGE = event;
        Event event2 = new Event("REMOVE_TO_NOT_DISPLAY_CARD", 1);
        REMOVE_TO_NOT_DISPLAY_CARD = event2;
        Event event3 = new Event("ADD_TO_DISPLAY_CARD", 2);
        ADD_TO_DISPLAY_CARD = event3;
        Event event4 = new Event("SWAP_CARD_POSITION", 3);
        SWAP_CARD_POSITION = event4;
        Event event5 = new Event("CARD_CLICK", 4);
        CARD_CLICK = event5;
        Event event6 = new Event("INSERT_PARAMS", 5);
        INSERT_PARAMS = event6;
        Event[] eventArr = {event, event2, event3, event4, event5, event6};
        $VALUES = eventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        Companion = new Object() { // from class: X.10qe
        };
    }

    public static Event valueOf(String str) {
        return (Event) Enum.valueOf(Event.class, str);
    }

    public Event(String str, int i) {
    }
}
