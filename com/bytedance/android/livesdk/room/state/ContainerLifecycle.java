package com.bytedance.android.livesdk.room.state;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class ContainerLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerLifecycle[] $VALUES;
    public static final ContainerLifecycle ON_ACTIVITY_CREATED;
    public static final ContainerLifecycle ON_ATTACH;
    public static final ContainerLifecycle ON_BACK_PRESSED;
    public static final ContainerLifecycle ON_CONFIGURATION_CHANGED;
    public static final ContainerLifecycle ON_CREATE_VIEW;
    public static final ContainerLifecycle ON_DESTROY;
    public static final ContainerLifecycle ON_DRAWER_CLOSE;
    public static final ContainerLifecycle ON_DRAWER_OPENED;

    @Deprecated(level = DeprecationLevel.WARNING, message = "临时兼容旧的代码，该方法不建议使用，请使用 enterRoomV2 来替代", replaceWith = @ReplaceWith(expression = "enterRoomV2", imports = {}))
    public static final ContainerLifecycle ON_INTERACTION_UPDATE_ROOM;
    public static final ContainerLifecycle ON_JUMP_OTHER_ROOM;
    public static final ContainerLifecycle ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK;
    public static final ContainerLifecycle ON_PAUSE;
    public static final ContainerLifecycle ON_PICTURE_IN_PICTURE_MODE_CHANGED;
    public static final ContainerLifecycle ON_RESUME;
    public static final ContainerLifecycle ON_ROOM_DATA_CHANGED;
    public static final ContainerLifecycle ON_SAVE_INSTANCE_STATE;
    public static final ContainerLifecycle ON_SET_USER_VISIBLE_HINT;
    public static final ContainerLifecycle ON_START;
    public static final ContainerLifecycle ON_STOP;

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法不建议使用，请使用 exitRoom 来替代", replaceWith = @ReplaceWith(expression = "exitRoom", imports = {}))
    public static final ContainerLifecycle ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER;
    public static final ContainerLifecycle ON_VIEW_CREATE;
    public static final ContainerLifecycle ON_VIEW_MODULE_PREPARED;

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法不建议使用，请使用 exitRoom 来替代", replaceWith = @ReplaceWith(expression = "exitRoom", imports = {}))
    public static final ContainerLifecycle ROOM_DISPOSE_CONTEXT;
    public static final ContainerLifecycle TRY_USER_CLOSE;
    public final String des;

    public static EnumEntries<ContainerLifecycle> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static ContainerLifecycle[] values() {
        return (ContainerLifecycle[]) $VALUES.clone();
    }

    static {
        ContainerLifecycle containerLifecycle = new ContainerLifecycle("ON_CREATE_VIEW", 0, "fragment->onCreateView");
        ON_CREATE_VIEW = containerLifecycle;
        ContainerLifecycle containerLifecycle2 = new ContainerLifecycle("ON_VIEW_CREATE", 1, "fragment->onViewCreate");
        ON_VIEW_CREATE = containerLifecycle2;
        ContainerLifecycle containerLifecycle3 = new ContainerLifecycle("ON_ATTACH", 2, "fragment->onAttach");
        ON_ATTACH = containerLifecycle3;
        ContainerLifecycle containerLifecycle4 = new ContainerLifecycle("ON_ACTIVITY_CREATED", 3, "fragment->onActivityCreated");
        ON_ACTIVITY_CREATED = containerLifecycle4;
        ContainerLifecycle containerLifecycle5 = new ContainerLifecycle("ON_START", 4, "fragment->onStart");
        ON_START = containerLifecycle5;
        ContainerLifecycle containerLifecycle6 = new ContainerLifecycle("ON_RESUME", 5, "fragment->onResume");
        ON_RESUME = containerLifecycle6;
        ContainerLifecycle containerLifecycle7 = new ContainerLifecycle("ON_PAUSE", 6, "fragment->onPause");
        ON_PAUSE = containerLifecycle7;
        ContainerLifecycle containerLifecycle8 = new ContainerLifecycle("ON_STOP", 7, "fragment->onStop");
        ON_STOP = containerLifecycle8;
        ContainerLifecycle containerLifecycle9 = new ContainerLifecycle("ON_DESTROY", 8, "fragment->onDestroy");
        ON_DESTROY = containerLifecycle9;
        ContainerLifecycle containerLifecycle10 = new ContainerLifecycle("ON_ROOM_DATA_CHANGED", 9, "viewpager->notifyDataSetChanged");
        ON_ROOM_DATA_CHANGED = containerLifecycle10;
        ContainerLifecycle containerLifecycle11 = new ContainerLifecycle("ON_CONFIGURATION_CHANGED", 10, "fragment->onConfigurationChanged");
        ON_CONFIGURATION_CHANGED = containerLifecycle11;
        ContainerLifecycle containerLifecycle12 = new ContainerLifecycle("TRY_USER_CLOSE", 11, "fragment->tryUserClose");
        TRY_USER_CLOSE = containerLifecycle12;
        ContainerLifecycle containerLifecycle13 = new ContainerLifecycle("ON_JUMP_OTHER_ROOM", 12, "fragment->jump2Other");
        ON_JUMP_OTHER_ROOM = containerLifecycle13;
        ContainerLifecycle containerLifecycle14 = new ContainerLifecycle("ON_PICTURE_IN_PICTURE_MODE_CHANGED", 13, "fragment->onPictureInPictureModeChanged");
        ON_PICTURE_IN_PICTURE_MODE_CHANGED = containerLifecycle14;
        ContainerLifecycle containerLifecycle15 = new ContainerLifecycle("ON_BACK_PRESSED", 14, "activity->onBackPressed");
        ON_BACK_PRESSED = containerLifecycle15;
        ContainerLifecycle containerLifecycle16 = new ContainerLifecycle("ON_SET_USER_VISIBLE_HINT", 15, "fragment->setUserVisibleHint");
        ON_SET_USER_VISIBLE_HINT = containerLifecycle16;
        ContainerLifecycle containerLifecycle17 = new ContainerLifecycle("ON_SAVE_INSTANCE_STATE", 16, "activity->onSaveInstanceState");
        ON_SAVE_INSTANCE_STATE = containerLifecycle17;
        ContainerLifecycle containerLifecycle18 = new ContainerLifecycle("ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK", 17, "roomFragment->onPageScrollStateChanged");
        ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK = containerLifecycle18;
        ContainerLifecycle containerLifecycle19 = new ContainerLifecycle("ON_DRAWER_OPENED", 18, "直播侧滑打开");
        ON_DRAWER_OPENED = containerLifecycle19;
        ContainerLifecycle containerLifecycle20 = new ContainerLifecycle("ON_DRAWER_CLOSE", 19, "直播侧滑关闭");
        ON_DRAWER_CLOSE = containerLifecycle20;
        ContainerLifecycle containerLifecycle21 = new ContainerLifecycle("ROOM_DISPOSE_CONTEXT", 20, "LivePlayFragment->disposeContext");
        ROOM_DISPOSE_CONTEXT = containerLifecycle21;
        ContainerLifecycle containerLifecycle22 = new ContainerLifecycle("ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER", 21, "LivePlayFragment->stopRoomWithoutReleasePlayer");
        ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER = containerLifecycle22;
        ContainerLifecycle containerLifecycle23 = new ContainerLifecycle("ON_VIEW_MODULE_PREPARED", 22, "OnViewModulePrepared");
        ON_VIEW_MODULE_PREPARED = containerLifecycle23;
        ContainerLifecycle containerLifecycle24 = new ContainerLifecycle("ON_INTERACTION_UPDATE_ROOM", 23, "setRoom");
        ON_INTERACTION_UPDATE_ROOM = containerLifecycle24;
        ContainerLifecycle[] containerLifecycleArr = {containerLifecycle, containerLifecycle2, containerLifecycle3, containerLifecycle4, containerLifecycle5, containerLifecycle6, containerLifecycle7, containerLifecycle8, containerLifecycle9, containerLifecycle10, containerLifecycle11, containerLifecycle12, containerLifecycle13, containerLifecycle14, containerLifecycle15, containerLifecycle16, containerLifecycle17, containerLifecycle18, containerLifecycle19, containerLifecycle20, containerLifecycle21, containerLifecycle22, containerLifecycle23, containerLifecycle24};
        $VALUES = containerLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerLifecycleArr);
    }

    public static ContainerLifecycle valueOf(String str) {
        return (ContainerLifecycle) Enum.valueOf(ContainerLifecycle.class, str);
    }

    public ContainerLifecycle(String str, int i, String str2) {
        this.des = str2;
    }
}
