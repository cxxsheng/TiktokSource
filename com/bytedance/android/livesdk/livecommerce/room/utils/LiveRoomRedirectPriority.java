package com.bytedance.android.livesdk.livecommerce.room.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class LiveRoomRedirectPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRoomRedirectPriority[] $VALUES;
    public static final LiveRoomRedirectPriority ENTER_ROOM;
    public static final LiveRoomRedirectPriority LIVE_HIGH_HEAT_MESSAGE;
    public static final LiveRoomRedirectPriority ROOM_ENTER;
    public static final LiveRoomRedirectPriority TOOL_BAR_CONTROL_MESSAGE;
    public static final LiveRoomRedirectPriority UNDEFINED;
    public final int value;

    public static EnumEntries<LiveRoomRedirectPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LiveRoomRedirectPriority[] values() {
        return (LiveRoomRedirectPriority[]) $VALUES.clone();
    }

    static {
        LiveRoomRedirectPriority liveRoomRedirectPriority = new LiveRoomRedirectPriority("UNDEFINED", 0, -1);
        UNDEFINED = liveRoomRedirectPriority;
        LiveRoomRedirectPriority liveRoomRedirectPriority2 = new LiveRoomRedirectPriority("ENTER_ROOM", 1, 0);
        ENTER_ROOM = liveRoomRedirectPriority2;
        LiveRoomRedirectPriority liveRoomRedirectPriority3 = new LiveRoomRedirectPriority("ROOM_ENTER", 2, 1);
        ROOM_ENTER = liveRoomRedirectPriority3;
        LiveRoomRedirectPriority liveRoomRedirectPriority4 = new LiveRoomRedirectPriority("TOOL_BAR_CONTROL_MESSAGE", 3, 2);
        TOOL_BAR_CONTROL_MESSAGE = liveRoomRedirectPriority4;
        LiveRoomRedirectPriority liveRoomRedirectPriority5 = new LiveRoomRedirectPriority("LIVE_HIGH_HEAT_MESSAGE", 4, 3);
        LIVE_HIGH_HEAT_MESSAGE = liveRoomRedirectPriority5;
        LiveRoomRedirectPriority[] liveRoomRedirectPriorityArr = {liveRoomRedirectPriority, liveRoomRedirectPriority2, liveRoomRedirectPriority3, liveRoomRedirectPriority4, liveRoomRedirectPriority5};
        $VALUES = liveRoomRedirectPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRoomRedirectPriorityArr);
    }

    public static LiveRoomRedirectPriority valueOf(String str) {
        return (LiveRoomRedirectPriority) Enum.valueOf(LiveRoomRedirectPriority.class, str);
    }

    public LiveRoomRedirectPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
