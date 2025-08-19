package com.bytedance.android.shopping.api.host.store;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RoomExitReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomExitReason[] $VALUES;
    public static final RoomExitReason LIVE_DISTRIBUTION_EXIT;
    public static final RoomExitReason LIVE_END;
    public static final RoomExitReason NEW_ROOM_CREATE;
    public static final RoomExitReason NORMAL;
    public static final RoomExitReason OTHER;
    public static final RoomExitReason REPEAT_ENTER;
    public static final RoomExitReason ROOM_ERROR;
    public static final RoomExitReason SLIDE;
    public static final RoomExitReason USER_PASSIVE_KICTOUT;
    public static final RoomExitReason USER_PROACTIVE_LEAVE;

    public static EnumEntries<RoomExitReason> getEntries() {
        return $ENTRIES;
    }

    public static RoomExitReason[] values() {
        return (RoomExitReason[]) $VALUES.clone();
    }

    static {
        RoomExitReason roomExitReason = new RoomExitReason("LIVE_DISTRIBUTION_EXIT", 0);
        LIVE_DISTRIBUTION_EXIT = roomExitReason;
        RoomExitReason roomExitReason2 = new RoomExitReason("NORMAL", 1);
        NORMAL = roomExitReason2;
        RoomExitReason roomExitReason3 = new RoomExitReason("LIVE_END", 2);
        LIVE_END = roomExitReason3;
        RoomExitReason roomExitReason4 = new RoomExitReason("NEW_ROOM_CREATE", 3);
        NEW_ROOM_CREATE = roomExitReason4;
        RoomExitReason roomExitReason5 = new RoomExitReason("USER_PASSIVE_KICTOUT", 4);
        USER_PASSIVE_KICTOUT = roomExitReason5;
        RoomExitReason roomExitReason6 = new RoomExitReason("USER_PROACTIVE_LEAVE", 5);
        USER_PROACTIVE_LEAVE = roomExitReason6;
        RoomExitReason roomExitReason7 = new RoomExitReason("ROOM_ERROR", 6);
        ROOM_ERROR = roomExitReason7;
        RoomExitReason roomExitReason8 = new RoomExitReason("REPEAT_ENTER", 7);
        REPEAT_ENTER = roomExitReason8;
        RoomExitReason roomExitReason9 = new RoomExitReason("SLIDE", 8);
        SLIDE = roomExitReason9;
        RoomExitReason roomExitReason10 = new RoomExitReason("OTHER", 9);
        OTHER = roomExitReason10;
        RoomExitReason[] roomExitReasonArr = {roomExitReason, roomExitReason2, roomExitReason3, roomExitReason4, roomExitReason5, roomExitReason6, roomExitReason7, roomExitReason8, roomExitReason9, roomExitReason10};
        $VALUES = roomExitReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomExitReasonArr);
    }

    public static RoomExitReason valueOf(String str) {
        return (RoomExitReason) Enum.valueOf(RoomExitReason.class, str);
    }

    public RoomExitReason(String str, int i) {
    }
}
