package com.ss.android.ugc.aweme.classpreload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class TriggerEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerEvent[] $VALUES;
    public static final TriggerEvent ON_COLD_BOOT_FINISH;
    public static final TriggerEvent ON_COMMENT_BTN_CLICK;
    public static final TriggerEvent ON_CREATE_SESSION_LIST_FRAGMENT_INSTANCE;
    public static final TriggerEvent ON_CREATE_USER_PROFILE_FRAGMENT_INSTANCE;
    public static final TriggerEvent ON_FIRST_FEED_BIND;
    public static final TriggerEvent ON_FIRST_FEED_FIRST_FRAME;
    public static final TriggerEvent ON_TAB_NAME_FOLLOW_CLICK;
    public static final TriggerEvent ON_TAB_NAME_LUCKY_BAG_CLICK;
    public static final TriggerEvent ON_TAB_NAME_MAIN_CLICK;
    public static final TriggerEvent ON_TAB_NAME_NOTIFICATION_CLICK;
    public static final TriggerEvent ON_TAB_NAME_PROFILE_CLICK;
    public static final TriggerEvent ON_TAB_NAME_PUBLISH_CLICK;
    public static final TriggerEvent ON_TAB_NAME_SECOND_CLICK;
    public static final TriggerEvent ON_TAB_NAME_THEATER_CLICK;

    public static EnumEntries<TriggerEvent> getEntries() {
        return $ENTRIES;
    }

    public static TriggerEvent[] values() {
        return (TriggerEvent[]) $VALUES.clone();
    }

    static {
        TriggerEvent triggerEvent = new TriggerEvent("ON_COLD_BOOT_FINISH", 0);
        ON_COLD_BOOT_FINISH = triggerEvent;
        TriggerEvent triggerEvent2 = new TriggerEvent("ON_FIRST_FEED_FIRST_FRAME", 1);
        ON_FIRST_FEED_FIRST_FRAME = triggerEvent2;
        TriggerEvent triggerEvent3 = new TriggerEvent("ON_FIRST_FEED_BIND", 2);
        ON_FIRST_FEED_BIND = triggerEvent3;
        TriggerEvent triggerEvent4 = new TriggerEvent("ON_COMMENT_BTN_CLICK", 3);
        ON_COMMENT_BTN_CLICK = triggerEvent4;
        TriggerEvent triggerEvent5 = new TriggerEvent("ON_CREATE_USER_PROFILE_FRAGMENT_INSTANCE", 4);
        ON_CREATE_USER_PROFILE_FRAGMENT_INSTANCE = triggerEvent5;
        TriggerEvent triggerEvent6 = new TriggerEvent("ON_CREATE_SESSION_LIST_FRAGMENT_INSTANCE", 5);
        ON_CREATE_SESSION_LIST_FRAGMENT_INSTANCE = triggerEvent6;
        TriggerEvent triggerEvent7 = new TriggerEvent("ON_TAB_NAME_MAIN_CLICK", 6);
        ON_TAB_NAME_MAIN_CLICK = triggerEvent7;
        TriggerEvent triggerEvent8 = new TriggerEvent("ON_TAB_NAME_FOLLOW_CLICK", 7);
        ON_TAB_NAME_FOLLOW_CLICK = triggerEvent8;
        TriggerEvent triggerEvent9 = new TriggerEvent("ON_TAB_NAME_NOTIFICATION_CLICK", 8);
        ON_TAB_NAME_NOTIFICATION_CLICK = triggerEvent9;
        TriggerEvent triggerEvent10 = new TriggerEvent("ON_TAB_NAME_PROFILE_CLICK", 9);
        ON_TAB_NAME_PROFILE_CLICK = triggerEvent10;
        TriggerEvent triggerEvent11 = new TriggerEvent("ON_TAB_NAME_PUBLISH_CLICK", 10);
        ON_TAB_NAME_PUBLISH_CLICK = triggerEvent11;
        TriggerEvent triggerEvent12 = new TriggerEvent("ON_TAB_NAME_LUCKY_BAG_CLICK", 11);
        ON_TAB_NAME_LUCKY_BAG_CLICK = triggerEvent12;
        TriggerEvent triggerEvent13 = new TriggerEvent("ON_TAB_NAME_SECOND_CLICK", 12);
        ON_TAB_NAME_SECOND_CLICK = triggerEvent13;
        TriggerEvent triggerEvent14 = new TriggerEvent("ON_TAB_NAME_THEATER_CLICK", 13);
        ON_TAB_NAME_THEATER_CLICK = triggerEvent14;
        TriggerEvent[] triggerEventArr = {triggerEvent, triggerEvent2, triggerEvent3, triggerEvent4, triggerEvent5, triggerEvent6, triggerEvent7, triggerEvent8, triggerEvent9, triggerEvent10, triggerEvent11, triggerEvent12, triggerEvent13, triggerEvent14};
        $VALUES = triggerEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerEventArr);
    }

    public static TriggerEvent valueOf(String str) {
        return (TriggerEvent) Enum.valueOf(TriggerEvent.class, str);
    }

    public TriggerEvent(String str, int i) {
    }
}
