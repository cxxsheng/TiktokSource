package com.bytedance.android.livesdk.room.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class RoomDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomDataType[] $VALUES;
    public static final RoomDataType ALL_ROOM;
    public static final RoomDataType PRE_LOAD;

    public static EnumEntries<RoomDataType> getEntries() {
        return $ENTRIES;
    }

    public static RoomDataType[] values() {
        return (RoomDataType[]) $VALUES.clone();
    }

    static {
        RoomDataType roomDataType = new RoomDataType("PRE_LOAD", 0);
        PRE_LOAD = roomDataType;
        RoomDataType roomDataType2 = new RoomDataType("ALL_ROOM", 1);
        ALL_ROOM = roomDataType2;
        RoomDataType[] roomDataTypeArr = {roomDataType, roomDataType2};
        $VALUES = roomDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomDataTypeArr);
    }

    public static RoomDataType valueOf(String str) {
        return (RoomDataType) Enum.valueOf(RoomDataType.class, str);
    }

    public RoomDataType(String str, int i) {
    }
}
