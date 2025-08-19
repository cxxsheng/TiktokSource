package com.bytedance.gamecp.cloudgame_impl.jsb;

import X.C12A9;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ControlPanelAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ControlPanelAction[] $VALUES;
    public static final ControlPanelAction ADD_TO_DESK;
    public static final ControlPanelAction CLOSE;
    public static final ControlPanelAction COLLECT;
    public static final C12A9 Companion;
    public static final ControlPanelAction FEEDBACK;
    public static final ControlPanelAction HELP;
    public static final ControlPanelAction LIVE_VOICE;
    public static final ControlPanelAction LIVE_WINDOW;
    public static final ControlPanelAction NET_STATE;
    public static final ControlPanelAction RESOLUTION;
    public static final ControlPanelAction RESTART;
    public static final ControlPanelAction SHARE;
    public static final ControlPanelAction SWITCH_SUBSCRIBE_SCENE;
    public final String key;

    public static EnumEntries<ControlPanelAction> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ControlPanelAction[] values() {
        return (ControlPanelAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.12A9] */
    static {
        ControlPanelAction controlPanelAction = new ControlPanelAction("RESOLUTION", 0, "HD");
        RESOLUTION = controlPanelAction;
        ControlPanelAction controlPanelAction2 = new ControlPanelAction("RESTART", 1, "restart");
        RESTART = controlPanelAction2;
        ControlPanelAction controlPanelAction3 = new ControlPanelAction("ADD_TO_DESK", 2, "add_to_desk");
        ADD_TO_DESK = controlPanelAction3;
        ControlPanelAction controlPanelAction4 = new ControlPanelAction("LIVE_WINDOW", 3, "live_window");
        LIVE_WINDOW = controlPanelAction4;
        ControlPanelAction controlPanelAction5 = new ControlPanelAction("LIVE_VOICE", 4, "live_voice");
        LIVE_VOICE = controlPanelAction5;
        ControlPanelAction controlPanelAction6 = new ControlPanelAction("FEEDBACK", 5, "feedback");
        FEEDBACK = controlPanelAction6;
        ControlPanelAction controlPanelAction7 = new ControlPanelAction("HELP", 6, "help");
        HELP = controlPanelAction7;
        ControlPanelAction controlPanelAction8 = new ControlPanelAction("SHARE", 7, "share");
        SHARE = controlPanelAction8;
        ControlPanelAction controlPanelAction9 = new ControlPanelAction("COLLECT", 8, "collect");
        COLLECT = controlPanelAction9;
        ControlPanelAction controlPanelAction10 = new ControlPanelAction("NET_STATE", 9, "net_state");
        NET_STATE = controlPanelAction10;
        ControlPanelAction controlPanelAction11 = new ControlPanelAction("CLOSE", 10, "close");
        CLOSE = controlPanelAction11;
        ControlPanelAction controlPanelAction12 = new ControlPanelAction("SWITCH_SUBSCRIBE_SCENE", 11, "switch_subscribe_scene");
        SWITCH_SUBSCRIBE_SCENE = controlPanelAction12;
        ControlPanelAction[] controlPanelActionArr = {controlPanelAction, controlPanelAction2, controlPanelAction3, controlPanelAction4, controlPanelAction5, controlPanelAction6, controlPanelAction7, controlPanelAction8, controlPanelAction9, controlPanelAction10, controlPanelAction11, controlPanelAction12};
        $VALUES = controlPanelActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(controlPanelActionArr);
        Companion = new Object() { // from class: X.12A9
        };
    }

    public static ControlPanelAction valueOf(String str) {
        return (ControlPanelAction) Enum.valueOf(ControlPanelAction.class, str);
    }

    public ControlPanelAction(String str, int i, String str2) {
        this.key = str2;
    }
}
