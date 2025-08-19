package com.bytedance.android.xr.group.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RoomRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomRole[] $VALUES;
    public static final RoomRole CALLEE;
    public static final RoomRole CALLER;
    public static final RoomRole JOINER;
    public static final RoomRole VIEWER;

    public static EnumEntries<RoomRole> getEntries() {
        return $ENTRIES;
    }

    public static RoomRole[] values() {
        return (RoomRole[]) $VALUES.clone();
    }

    static {
        RoomRole roomRole = new RoomRole("CALLER", 0);
        CALLER = roomRole;
        RoomRole roomRole2 = new RoomRole("CALLEE", 1);
        CALLEE = roomRole2;
        RoomRole roomRole3 = new RoomRole("JOINER", 2);
        JOINER = roomRole3;
        RoomRole roomRole4 = new RoomRole("VIEWER", 3);
        VIEWER = roomRole4;
        RoomRole[] roomRoleArr = {roomRole, roomRole2, roomRole3, roomRole4};
        $VALUES = roomRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomRoleArr);
    }

    public static RoomRole valueOf(String str) {
        return (RoomRole) Enum.valueOf(RoomRole.class, str);
    }

    public RoomRole(String str, int i) {
    }
}
