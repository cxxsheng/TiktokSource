package com.bytedance.gamecp.cloudgame_impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SidebarHistoryFilterEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SidebarHistoryFilterEvent[] $VALUES;
    public static final SidebarHistoryFilterEvent FIRST_FRAME;
    public static final SidebarHistoryFilterEvent GAME_PLAY_FINISHED;
    public static final SidebarHistoryFilterEvent X_SECOND_REACH;
    public final int value;

    public static EnumEntries<SidebarHistoryFilterEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SidebarHistoryFilterEvent[] values() {
        return (SidebarHistoryFilterEvent[]) $VALUES.clone();
    }

    static {
        SidebarHistoryFilterEvent sidebarHistoryFilterEvent = new SidebarHistoryFilterEvent("FIRST_FRAME", 0, 2);
        FIRST_FRAME = sidebarHistoryFilterEvent;
        SidebarHistoryFilterEvent sidebarHistoryFilterEvent2 = new SidebarHistoryFilterEvent("X_SECOND_REACH", 1, 3);
        X_SECOND_REACH = sidebarHistoryFilterEvent2;
        SidebarHistoryFilterEvent sidebarHistoryFilterEvent3 = new SidebarHistoryFilterEvent("GAME_PLAY_FINISHED", 2, 4);
        GAME_PLAY_FINISHED = sidebarHistoryFilterEvent3;
        SidebarHistoryFilterEvent[] sidebarHistoryFilterEventArr = {sidebarHistoryFilterEvent, sidebarHistoryFilterEvent2, sidebarHistoryFilterEvent3};
        $VALUES = sidebarHistoryFilterEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sidebarHistoryFilterEventArr);
    }

    public static SidebarHistoryFilterEvent valueOf(String str) {
        return (SidebarHistoryFilterEvent) Enum.valueOf(SidebarHistoryFilterEvent.class, str);
    }

    public SidebarHistoryFilterEvent(String str, int i, int i2) {
        this.value = i2;
    }
}
