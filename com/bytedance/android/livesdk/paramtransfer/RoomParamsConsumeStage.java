package com.bytedance.android.livesdk.paramtransfer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RoomParamsConsumeStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomParamsConsumeStage[] $VALUES;
    public static final RoomParamsConsumeStage CHANGE_PAGE_TO_FIRST;
    public static final RoomParamsConsumeStage CREATE_ROOM_FRAGMENT;
    public static final RoomParamsConsumeStage DEFAULT;
    public static final RoomParamsConsumeStage LIVEROOM_DESTROY;
    public static final RoomParamsConsumeStage PLAY_FRAGMENT_CREATE;
    public static final RoomParamsConsumeStage POST_DO_CHANGE_PAGE;
    public static final RoomParamsConsumeStage POST_INIT_LOGGER;
    public static final RoomParamsConsumeStage PRE_DO_CHANGE_PAGE;
    public static final RoomParamsConsumeStage PRE_INIT_LOGGER;
    public static final RoomParamsConsumeStage ROOM_FRAGMENT_HANDLE_INTENT;
    public static final RoomParamsConsumeStage SEND_ENTER_REQUEST;
    public static final RoomParamsConsumeStage START_FIRST_ROOM;

    public static EnumEntries<RoomParamsConsumeStage> getEntries() {
        return $ENTRIES;
    }

    public static RoomParamsConsumeStage[] values() {
        return (RoomParamsConsumeStage[]) $VALUES.clone();
    }

    static {
        RoomParamsConsumeStage roomParamsConsumeStage = new RoomParamsConsumeStage("DEFAULT", 0);
        DEFAULT = roomParamsConsumeStage;
        RoomParamsConsumeStage roomParamsConsumeStage2 = new RoomParamsConsumeStage("CREATE_ROOM_FRAGMENT", 1);
        CREATE_ROOM_FRAGMENT = roomParamsConsumeStage2;
        RoomParamsConsumeStage roomParamsConsumeStage3 = new RoomParamsConsumeStage("SEND_ENTER_REQUEST", 2);
        SEND_ENTER_REQUEST = roomParamsConsumeStage3;
        RoomParamsConsumeStage roomParamsConsumeStage4 = new RoomParamsConsumeStage("START_FIRST_ROOM", 3);
        START_FIRST_ROOM = roomParamsConsumeStage4;
        RoomParamsConsumeStage roomParamsConsumeStage5 = new RoomParamsConsumeStage("ROOM_FRAGMENT_HANDLE_INTENT", 4);
        ROOM_FRAGMENT_HANDLE_INTENT = roomParamsConsumeStage5;
        RoomParamsConsumeStage roomParamsConsumeStage6 = new RoomParamsConsumeStage("PRE_INIT_LOGGER", 5);
        PRE_INIT_LOGGER = roomParamsConsumeStage6;
        RoomParamsConsumeStage roomParamsConsumeStage7 = new RoomParamsConsumeStage("POST_INIT_LOGGER", 6);
        POST_INIT_LOGGER = roomParamsConsumeStage7;
        RoomParamsConsumeStage roomParamsConsumeStage8 = new RoomParamsConsumeStage("CHANGE_PAGE_TO_FIRST", 7);
        CHANGE_PAGE_TO_FIRST = roomParamsConsumeStage8;
        RoomParamsConsumeStage roomParamsConsumeStage9 = new RoomParamsConsumeStage("PRE_DO_CHANGE_PAGE", 8);
        PRE_DO_CHANGE_PAGE = roomParamsConsumeStage9;
        RoomParamsConsumeStage roomParamsConsumeStage10 = new RoomParamsConsumeStage("POST_DO_CHANGE_PAGE", 9);
        POST_DO_CHANGE_PAGE = roomParamsConsumeStage10;
        RoomParamsConsumeStage roomParamsConsumeStage11 = new RoomParamsConsumeStage("PLAY_FRAGMENT_CREATE", 10);
        PLAY_FRAGMENT_CREATE = roomParamsConsumeStage11;
        RoomParamsConsumeStage roomParamsConsumeStage12 = new RoomParamsConsumeStage("LIVEROOM_DESTROY", 11);
        LIVEROOM_DESTROY = roomParamsConsumeStage12;
        RoomParamsConsumeStage[] roomParamsConsumeStageArr = {roomParamsConsumeStage, roomParamsConsumeStage2, roomParamsConsumeStage3, roomParamsConsumeStage4, roomParamsConsumeStage5, roomParamsConsumeStage6, roomParamsConsumeStage7, roomParamsConsumeStage8, roomParamsConsumeStage9, roomParamsConsumeStage10, roomParamsConsumeStage11, roomParamsConsumeStage12};
        $VALUES = roomParamsConsumeStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomParamsConsumeStageArr);
    }

    public static RoomParamsConsumeStage valueOf(String str) {
        return (RoomParamsConsumeStage) Enum.valueOf(RoomParamsConsumeStage.class, str);
    }

    public RoomParamsConsumeStage(String str, int i) {
    }
}
