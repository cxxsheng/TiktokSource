package com.bytedance.android.livesdkapi.distribution;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RoomExitAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomExitAction[] $VALUES;
    public static final RoomExitAction BACK_TO_FIRST;
    public static final RoomExitAction MOVE_TO_NEXT;
    public static final RoomExitAction NO_ACTION;
    public static final RoomExitAction REMOVE_CONTAINER;
    public final String action;

    public static EnumEntries<RoomExitAction> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public static RoomExitAction[] values() {
        return (RoomExitAction[]) $VALUES.clone();
    }

    static {
        RoomExitAction roomExitAction = new RoomExitAction("NO_ACTION", 0, "no_action");
        NO_ACTION = roomExitAction;
        RoomExitAction roomExitAction2 = new RoomExitAction("REMOVE_CONTAINER", 1, "remove_container");
        REMOVE_CONTAINER = roomExitAction2;
        RoomExitAction roomExitAction3 = new RoomExitAction("BACK_TO_FIRST", 2, "back_to_first");
        BACK_TO_FIRST = roomExitAction3;
        RoomExitAction roomExitAction4 = new RoomExitAction("MOVE_TO_NEXT", 3, "move_to_next");
        MOVE_TO_NEXT = roomExitAction4;
        RoomExitAction[] roomExitActionArr = {roomExitAction, roomExitAction2, roomExitAction3, roomExitAction4};
        $VALUES = roomExitActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomExitActionArr);
    }

    public static RoomExitAction valueOf(String str) {
        return (RoomExitAction) Enum.valueOf(RoomExitAction.class, str);
    }

    public RoomExitAction(String str, int i, String str2) {
        this.action = str2;
    }
}
