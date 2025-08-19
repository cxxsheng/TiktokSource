package com.ss.android.ugc.aweme.minigame.merge.views;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class LiveWindowEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveWindowEvent[] $VALUES;
    public static final LiveWindowEvent ATTACH_TO_EDGE;
    public static final LiveWindowEvent CLICK_BACK_ARROW;
    public static final LiveWindowEvent CLICK_ICON;
    public static final LiveWindowEvent MOVE_END;

    public static EnumEntries<LiveWindowEvent> getEntries() {
        return $ENTRIES;
    }

    public static LiveWindowEvent[] values() {
        return (LiveWindowEvent[]) $VALUES.clone();
    }

    static {
        LiveWindowEvent liveWindowEvent = new LiveWindowEvent("CLICK_ICON", 0);
        CLICK_ICON = liveWindowEvent;
        LiveWindowEvent liveWindowEvent2 = new LiveWindowEvent("CLICK_BACK_ARROW", 1);
        CLICK_BACK_ARROW = liveWindowEvent2;
        LiveWindowEvent liveWindowEvent3 = new LiveWindowEvent("ATTACH_TO_EDGE", 2);
        ATTACH_TO_EDGE = liveWindowEvent3;
        LiveWindowEvent liveWindowEvent4 = new LiveWindowEvent("MOVE_END", 3);
        MOVE_END = liveWindowEvent4;
        LiveWindowEvent[] liveWindowEventArr = {liveWindowEvent, liveWindowEvent2, liveWindowEvent3, liveWindowEvent4};
        $VALUES = liveWindowEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveWindowEventArr);
    }

    public static LiveWindowEvent valueOf(String str) {
        return (LiveWindowEvent) Enum.valueOf(LiveWindowEvent.class, str);
    }

    public LiveWindowEvent(String str, int i) {
    }
}
