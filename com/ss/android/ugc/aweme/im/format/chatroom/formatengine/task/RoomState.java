package com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class RoomState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomState[] $VALUES;
    public static final RoomState IDLE;
    public static final RoomState PREPARED;
    public static final RoomState STOPPED;

    public static EnumEntries<RoomState> getEntries() {
        return $ENTRIES;
    }

    public static RoomState[] values() {
        return (RoomState[]) $VALUES.clone();
    }

    static {
        RoomState roomState = new RoomState("IDLE", 0);
        IDLE = roomState;
        RoomState roomState2 = new RoomState("PREPARED", 1);
        PREPARED = roomState2;
        RoomState roomState3 = new RoomState("STOPPED", 2);
        STOPPED = roomState3;
        RoomState[] roomStateArr = {roomState, roomState2, roomState3};
        $VALUES = roomStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomStateArr);
    }

    public static RoomState valueOf(String str) {
        return (RoomState) Enum.valueOf(RoomState.class, str);
    }

    public RoomState(String str, int i) {
    }
}
