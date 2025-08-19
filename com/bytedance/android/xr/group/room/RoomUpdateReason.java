package com.bytedance.android.xr.group.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RoomUpdateReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomUpdateReason[] $VALUES;
    public static final RoomUpdateReason CMD;
    public static final RoomUpdateReason DEBUG_HELPER;
    public static final RoomUpdateReason HTTP;
    public static final RoomUpdateReason IM_CMD;
    public static final RoomUpdateReason INVITE;
    public static final RoomUpdateReason LOGIN_SUCCESS;
    public static final RoomUpdateReason MOCK;
    public static final RoomUpdateReason NOTIFY;
    public static final RoomUpdateReason PULL;
    public static final RoomUpdateReason PULL_COLD_START;
    public static final RoomUpdateReason PULL_RECONNECT;
    public static final RoomUpdateReason PUSH;
    public static final RoomUpdateReason SHAREEYE;
    public static final RoomUpdateReason SYNC;

    public static EnumEntries<RoomUpdateReason> getEntries() {
        return $ENTRIES;
    }

    public static RoomUpdateReason[] values() {
        return (RoomUpdateReason[]) $VALUES.clone();
    }

    static {
        RoomUpdateReason roomUpdateReason = new RoomUpdateReason("PULL", 0);
        PULL = roomUpdateReason;
        RoomUpdateReason roomUpdateReason2 = new RoomUpdateReason("NOTIFY", 1);
        NOTIFY = roomUpdateReason2;
        RoomUpdateReason roomUpdateReason3 = new RoomUpdateReason("IM_CMD", 2);
        IM_CMD = roomUpdateReason3;
        RoomUpdateReason roomUpdateReason4 = new RoomUpdateReason("CMD", 3);
        CMD = roomUpdateReason4;
        RoomUpdateReason roomUpdateReason5 = new RoomUpdateReason("HTTP", 4);
        HTTP = roomUpdateReason5;
        RoomUpdateReason roomUpdateReason6 = new RoomUpdateReason("PUSH", 5);
        PUSH = roomUpdateReason6;
        RoomUpdateReason roomUpdateReason7 = new RoomUpdateReason("SHAREEYE", 6);
        SHAREEYE = roomUpdateReason7;
        RoomUpdateReason roomUpdateReason8 = new RoomUpdateReason("INVITE", 7);
        INVITE = roomUpdateReason8;
        RoomUpdateReason roomUpdateReason9 = new RoomUpdateReason("PULL_COLD_START", 8);
        PULL_COLD_START = roomUpdateReason9;
        RoomUpdateReason roomUpdateReason10 = new RoomUpdateReason("PULL_RECONNECT", 9);
        PULL_RECONNECT = roomUpdateReason10;
        RoomUpdateReason roomUpdateReason11 = new RoomUpdateReason("LOGIN_SUCCESS", 10);
        LOGIN_SUCCESS = roomUpdateReason11;
        RoomUpdateReason roomUpdateReason12 = new RoomUpdateReason("DEBUG_HELPER", 11);
        DEBUG_HELPER = roomUpdateReason12;
        RoomUpdateReason roomUpdateReason13 = new RoomUpdateReason("MOCK", 12);
        MOCK = roomUpdateReason13;
        RoomUpdateReason roomUpdateReason14 = new RoomUpdateReason("SYNC", 13);
        SYNC = roomUpdateReason14;
        RoomUpdateReason[] roomUpdateReasonArr = {roomUpdateReason, roomUpdateReason2, roomUpdateReason3, roomUpdateReason4, roomUpdateReason5, roomUpdateReason6, roomUpdateReason7, roomUpdateReason8, roomUpdateReason9, roomUpdateReason10, roomUpdateReason11, roomUpdateReason12, roomUpdateReason13, roomUpdateReason14};
        $VALUES = roomUpdateReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomUpdateReasonArr);
    }

    public static RoomUpdateReason valueOf(String str) {
        return (RoomUpdateReason) Enum.valueOf(RoomUpdateReason.class, str);
    }

    public RoomUpdateReason(String str, int i) {
    }
}
