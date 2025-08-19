package com.bytedance.android.livesdk.room.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class RoomStateChangeLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomStateChangeLifecycle[] $VALUES;
    public static final RoomStateChangeLifecycle LIVE_HORIZONTAL_PLAY_EVENT;
    public static final RoomStateChangeLifecycle LIVE_PAGE_ON_IN_VISIBLE;
    public static final RoomStateChangeLifecycle LIVE_PAGE_ON_VISIBLE;

    public static EnumEntries<RoomStateChangeLifecycle> getEntries() {
        return $ENTRIES;
    }

    public static RoomStateChangeLifecycle[] values() {
        return (RoomStateChangeLifecycle[]) $VALUES.clone();
    }

    static {
        RoomStateChangeLifecycle roomStateChangeLifecycle = new RoomStateChangeLifecycle("LIVE_PAGE_ON_VISIBLE", 0);
        LIVE_PAGE_ON_VISIBLE = roomStateChangeLifecycle;
        RoomStateChangeLifecycle roomStateChangeLifecycle2 = new RoomStateChangeLifecycle("LIVE_PAGE_ON_IN_VISIBLE", 1);
        LIVE_PAGE_ON_IN_VISIBLE = roomStateChangeLifecycle2;
        RoomStateChangeLifecycle roomStateChangeLifecycle3 = new RoomStateChangeLifecycle("LIVE_HORIZONTAL_PLAY_EVENT", 2);
        LIVE_HORIZONTAL_PLAY_EVENT = roomStateChangeLifecycle3;
        RoomStateChangeLifecycle[] roomStateChangeLifecycleArr = {roomStateChangeLifecycle, roomStateChangeLifecycle2, roomStateChangeLifecycle3};
        $VALUES = roomStateChangeLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomStateChangeLifecycleArr);
    }

    public static RoomStateChangeLifecycle valueOf(String str) {
        return (RoomStateChangeLifecycle) Enum.valueOf(RoomStateChangeLifecycle.class, str);
    }

    public RoomStateChangeLifecycle(String str, int i) {
    }
}
