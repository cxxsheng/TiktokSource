package com.bytedance.android.xr.statemachine;

import X.C1814930xDk;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RoomState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomState[] $VALUES;
    public static final RoomState ACCEPTED;
    public static final RoomState CALLING;
    public static final RoomState CANCELED;
    public static final C1814930xDk Companion;
    public static final RoomState END;
    public static final RoomState OCCUPIED;
    public static final RoomState ONTHECALL;
    public static final RoomState REFUSED;
    public static final RoomState RINGING;
    public static final RoomState START;
    public static final RoomState TERMINATED;
    public static final RoomState UNAVAILABLE;
    public static final RoomState WAITCLOSE;
    public static final Set<RoomState> endStateList;
    public final String value;

    public static EnumEntries<RoomState> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RoomState[] values() {
        return (RoomState[]) $VALUES.clone();
    }

    static {
        RoomState roomState = new RoomState("START", 0, "Start");
        START = roomState;
        RoomState roomState2 = new RoomState("CALLING", 1, "Calling");
        CALLING = roomState2;
        RoomState roomState3 = new RoomState("RINGING", 2, "Ringing");
        RINGING = roomState3;
        RoomState roomState4 = new RoomState("ACCEPTED", 3, "Accepted");
        ACCEPTED = roomState4;
        RoomState roomState5 = new RoomState("ONTHECALL", 4, "OnTheCall");
        ONTHECALL = roomState5;
        RoomState roomState6 = new RoomState("TERMINATED", 5, "Terminated");
        TERMINATED = roomState6;
        RoomState roomState7 = new RoomState("OCCUPIED", 6, "Occupied");
        OCCUPIED = roomState7;
        RoomState roomState8 = new RoomState("CANCELED", 7, "Canceled");
        CANCELED = roomState8;
        RoomState roomState9 = new RoomState("REFUSED", 8, "Refused");
        REFUSED = roomState9;
        RoomState roomState10 = new RoomState("UNAVAILABLE", 9, "Unavailable");
        UNAVAILABLE = roomState10;
        RoomState roomState11 = new RoomState("WAITCLOSE", 10, "WaitClose");
        WAITCLOSE = roomState11;
        RoomState roomState12 = new RoomState("END", 11, "End");
        END = roomState12;
        RoomState[] roomStateArr = {roomState, roomState2, roomState3, roomState4, roomState5, roomState6, roomState7, roomState8, roomState9, roomState10, roomState11, roomState12};
        $VALUES = roomStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomStateArr);
        Companion = new C1814930xDk();
        endStateList = SetsKt__SetsKt.setOf((Object[]) new RoomState[]{roomState6, roomState7, roomState8, roomState9, roomState10, roomState12});
    }

    public static RoomState valueOf(String str) {
        return (RoomState) Enum.valueOf(RoomState.class, str);
    }

    public RoomState(String str, int i, String str2) {
        this.value = str2;
    }
}
