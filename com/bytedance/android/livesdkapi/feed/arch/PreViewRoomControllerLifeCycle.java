package com.bytedance.android.livesdkapi.feed.arch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PreViewRoomControllerLifeCycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreViewRoomControllerLifeCycle[] $VALUES;
    public static final PreViewRoomControllerLifeCycle CLEAR_ROOM_CONTROLLER;
    public static final PreViewRoomControllerLifeCycle PREVIEW_INJECT_HANDLE_FUN;
    public static final PreViewRoomControllerLifeCycle PREVIEW_MESSAGE_CAN_LISTENER;
    public static final PreViewRoomControllerLifeCycle PREVIEW_SPECIFIC_BEHAVIOR_LOAD;
    public static final PreViewRoomControllerLifeCycle PREVIEW_SPECIFIC_BEHAVIOR_UN_LOAD;
    public static final PreViewRoomControllerLifeCycle PREVIEW_SPECIFIC_WIDGET_LOADED;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_ON_BIND_END;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_ON_BIND_START;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_ON_PAUSE;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_SELECT;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_START_VIEW;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_UN_BIND;
    public static final PreViewRoomControllerLifeCycle PREVIEW_VIEW_HOLDER_UN_SELECT;

    public static EnumEntries<PreViewRoomControllerLifeCycle> getEntries() {
        return $ENTRIES;
    }

    public static PreViewRoomControllerLifeCycle[] values() {
        return (PreViewRoomControllerLifeCycle[]) $VALUES.clone();
    }

    static {
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_ON_BIND_START", 0);
        PREVIEW_VIEW_HOLDER_ON_BIND_START = preViewRoomControllerLifeCycle;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle2 = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_ON_BIND_END", 1);
        PREVIEW_VIEW_HOLDER_ON_BIND_END = preViewRoomControllerLifeCycle2;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle3 = new PreViewRoomControllerLifeCycle("PREVIEW_INJECT_HANDLE_FUN", 2);
        PREVIEW_INJECT_HANDLE_FUN = preViewRoomControllerLifeCycle3;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle4 = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_UN_BIND", 3);
        PREVIEW_VIEW_HOLDER_UN_BIND = preViewRoomControllerLifeCycle4;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle5 = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_SELECT", 4);
        PREVIEW_VIEW_HOLDER_SELECT = preViewRoomControllerLifeCycle5;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle6 = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_UN_SELECT", 5);
        PREVIEW_VIEW_HOLDER_UN_SELECT = preViewRoomControllerLifeCycle6;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle7 = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_START_VIEW", 6);
        PREVIEW_VIEW_HOLDER_START_VIEW = preViewRoomControllerLifeCycle7;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle8 = new PreViewRoomControllerLifeCycle("PREVIEW_VIEW_HOLDER_ON_PAUSE", 7);
        PREVIEW_VIEW_HOLDER_ON_PAUSE = preViewRoomControllerLifeCycle8;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle9 = new PreViewRoomControllerLifeCycle("PREVIEW_MESSAGE_CAN_LISTENER", 8);
        PREVIEW_MESSAGE_CAN_LISTENER = preViewRoomControllerLifeCycle9;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle10 = new PreViewRoomControllerLifeCycle("PREVIEW_SPECIFIC_BEHAVIOR_LOAD", 9);
        PREVIEW_SPECIFIC_BEHAVIOR_LOAD = preViewRoomControllerLifeCycle10;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle11 = new PreViewRoomControllerLifeCycle("PREVIEW_SPECIFIC_WIDGET_LOADED", 10);
        PREVIEW_SPECIFIC_WIDGET_LOADED = preViewRoomControllerLifeCycle11;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle12 = new PreViewRoomControllerLifeCycle("PREVIEW_SPECIFIC_BEHAVIOR_UN_LOAD", 11);
        PREVIEW_SPECIFIC_BEHAVIOR_UN_LOAD = preViewRoomControllerLifeCycle12;
        PreViewRoomControllerLifeCycle preViewRoomControllerLifeCycle13 = new PreViewRoomControllerLifeCycle("CLEAR_ROOM_CONTROLLER", 12);
        CLEAR_ROOM_CONTROLLER = preViewRoomControllerLifeCycle13;
        PreViewRoomControllerLifeCycle[] preViewRoomControllerLifeCycleArr = {preViewRoomControllerLifeCycle, preViewRoomControllerLifeCycle2, preViewRoomControllerLifeCycle3, preViewRoomControllerLifeCycle4, preViewRoomControllerLifeCycle5, preViewRoomControllerLifeCycle6, preViewRoomControllerLifeCycle7, preViewRoomControllerLifeCycle8, preViewRoomControllerLifeCycle9, preViewRoomControllerLifeCycle10, preViewRoomControllerLifeCycle11, preViewRoomControllerLifeCycle12, preViewRoomControllerLifeCycle13};
        $VALUES = preViewRoomControllerLifeCycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preViewRoomControllerLifeCycleArr);
    }

    public static PreViewRoomControllerLifeCycle valueOf(String str) {
        return (PreViewRoomControllerLifeCycle) Enum.valueOf(PreViewRoomControllerLifeCycle.class, str);
    }

    public PreViewRoomControllerLifeCycle(String str, int i) {
    }
}
