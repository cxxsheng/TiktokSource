package com.bytedance.android.xr.group.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RoomType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomType[] $VALUES;
    public static final RoomType ROOM_TYPE_CALL = new RoomType("ROOM_TYPE_CALL", 0, 1);
    public final int VALUE;

    public static final /* synthetic */ RoomType[] $values() {
        return new RoomType[]{ROOM_TYPE_CALL};
    }

    public static EnumEntries<RoomType> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static RoomType[] values() {
        return (RoomType[]) $VALUES.clone();
    }

    static {
        RoomType[] roomTypeArr$values = $values();
        $VALUES = roomTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(roomTypeArr$values);
    }

    public static RoomType valueOf(String str) {
        return (RoomType) Enum.valueOf(RoomType.class, str);
    }

    public RoomType(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
