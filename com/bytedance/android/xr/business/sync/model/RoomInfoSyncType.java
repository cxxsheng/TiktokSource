package com.bytedance.android.xr.business.sync.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RoomInfoSyncType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomInfoSyncType[] $VALUES;
    public final int value;
    public static final RoomInfoSyncType UPDATE_BY_VERSION = new RoomInfoSyncType("UPDATE_BY_VERSION", 0, 0);
    public static final RoomInfoSyncType UPDATE_BY_ACTION = new RoomInfoSyncType("UPDATE_BY_ACTION", 1, 1);

    public static final /* synthetic */ RoomInfoSyncType[] $values() {
        return new RoomInfoSyncType[]{UPDATE_BY_VERSION, UPDATE_BY_ACTION};
    }

    public static EnumEntries<RoomInfoSyncType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RoomInfoSyncType[] values() {
        return (RoomInfoSyncType[]) $VALUES.clone();
    }

    static {
        RoomInfoSyncType[] roomInfoSyncTypeArr$values = $values();
        $VALUES = roomInfoSyncTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(roomInfoSyncTypeArr$values);
    }

    public static RoomInfoSyncType valueOf(String str) {
        return (RoomInfoSyncType) Enum.valueOf(RoomInfoSyncType.class, str);
    }

    public RoomInfoSyncType(String str, int i, int i2) {
        this.value = i2;
    }
}
