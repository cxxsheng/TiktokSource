package com.ss.android.ugc.aweme.profile.panda.titlebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class TitleBarEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TitleBarEvent[] $VALUES;
    public static final TitleBarEvent EVENT_CLEAR_DATA;
    public static final TitleBarEvent EVENT_LOAD_FULL_USER;
    public static final TitleBarEvent EVENT_LOAD_SIMPLE_USER;
    public static final TitleBarEvent EVENT_ON_DESTROY;
    public static final TitleBarEvent EVENT_ON_PAUSE;
    public static final TitleBarEvent EVENT_ON_RESUME;

    public static EnumEntries<TitleBarEvent> getEntries() {
        return $ENTRIES;
    }

    public static TitleBarEvent[] values() {
        return (TitleBarEvent[]) $VALUES.clone();
    }

    static {
        TitleBarEvent titleBarEvent = new TitleBarEvent("EVENT_LOAD_SIMPLE_USER", 0);
        EVENT_LOAD_SIMPLE_USER = titleBarEvent;
        TitleBarEvent titleBarEvent2 = new TitleBarEvent("EVENT_LOAD_FULL_USER", 1);
        EVENT_LOAD_FULL_USER = titleBarEvent2;
        TitleBarEvent titleBarEvent3 = new TitleBarEvent("EVENT_CLEAR_DATA", 2);
        EVENT_CLEAR_DATA = titleBarEvent3;
        TitleBarEvent titleBarEvent4 = new TitleBarEvent("EVENT_ON_RESUME", 3);
        EVENT_ON_RESUME = titleBarEvent4;
        TitleBarEvent titleBarEvent5 = new TitleBarEvent("EVENT_ON_PAUSE", 4);
        EVENT_ON_PAUSE = titleBarEvent5;
        TitleBarEvent titleBarEvent6 = new TitleBarEvent("EVENT_ON_DESTROY", 5);
        EVENT_ON_DESTROY = titleBarEvent6;
        TitleBarEvent[] titleBarEventArr = {titleBarEvent, titleBarEvent2, titleBarEvent3, titleBarEvent4, titleBarEvent5, titleBarEvent6};
        $VALUES = titleBarEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(titleBarEventArr);
    }

    public static TitleBarEvent valueOf(String str) {
        return (TitleBarEvent) Enum.valueOf(TitleBarEvent.class, str);
    }

    public TitleBarEvent(String str, int i) {
    }
}
