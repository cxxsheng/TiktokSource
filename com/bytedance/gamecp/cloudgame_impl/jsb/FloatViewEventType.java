package com.bytedance.gamecp.cloudgame_impl.jsb;

import X.C12AZ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class FloatViewEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatViewEventType[] $VALUES;
    public static final FloatViewEventType CHANGE_CONTAINER_SIZE;
    public static final FloatViewEventType CHANGE_DRAG_STATE;
    public static final FloatViewEventType CLOSE_FUNCTION_PANEL;
    public static final C12AZ Companion;
    public static final FloatViewEventType EXIT_CLOUD_GAME;
    public static final FloatViewEventType EXPAND_CONTAINER;
    public static final FloatViewEventType FOLD_CONTAINER;
    public static final FloatViewEventType HIDE_CONTAINER;
    public static final FloatViewEventType INIT_CONTAINER;
    public static final FloatViewEventType IS_SHOW_ANNOUNCEMENT_DIALOG;
    public static final FloatViewEventType RESET_CONTAINER;
    public static final FloatViewEventType SHOW_CONTAINER;
    public static final FloatViewEventType SHOW_FUNCTION_PANEL;
    public final String value;

    public static EnumEntries<FloatViewEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FloatViewEventType[] values() {
        return (FloatViewEventType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.12AZ] */
    static {
        FloatViewEventType floatViewEventType = new FloatViewEventType("INIT_CONTAINER", 0, "init_container");
        INIT_CONTAINER = floatViewEventType;
        FloatViewEventType floatViewEventType2 = new FloatViewEventType("CHANGE_CONTAINER_SIZE", 1, "change_container_size");
        CHANGE_CONTAINER_SIZE = floatViewEventType2;
        FloatViewEventType floatViewEventType3 = new FloatViewEventType("HIDE_CONTAINER", 2, "hide_container");
        HIDE_CONTAINER = floatViewEventType3;
        FloatViewEventType floatViewEventType4 = new FloatViewEventType("SHOW_CONTAINER", 3, "show_container");
        SHOW_CONTAINER = floatViewEventType4;
        FloatViewEventType floatViewEventType5 = new FloatViewEventType("RESET_CONTAINER", 4, "reset_container");
        RESET_CONTAINER = floatViewEventType5;
        FloatViewEventType floatViewEventType6 = new FloatViewEventType("SHOW_FUNCTION_PANEL", 5, "show_function_panel");
        SHOW_FUNCTION_PANEL = floatViewEventType6;
        FloatViewEventType floatViewEventType7 = new FloatViewEventType("CLOSE_FUNCTION_PANEL", 6, "close_function_panel");
        CLOSE_FUNCTION_PANEL = floatViewEventType7;
        FloatViewEventType floatViewEventType8 = new FloatViewEventType("FOLD_CONTAINER", 7, "fold_container");
        FOLD_CONTAINER = floatViewEventType8;
        FloatViewEventType floatViewEventType9 = new FloatViewEventType("EXPAND_CONTAINER", 8, "expand_container");
        EXPAND_CONTAINER = floatViewEventType9;
        FloatViewEventType floatViewEventType10 = new FloatViewEventType("EXIT_CLOUD_GAME", 9, "exit_cloud_game");
        EXIT_CLOUD_GAME = floatViewEventType10;
        FloatViewEventType floatViewEventType11 = new FloatViewEventType("IS_SHOW_ANNOUNCEMENT_DIALOG", 10, "is_show_announcement_dialog");
        IS_SHOW_ANNOUNCEMENT_DIALOG = floatViewEventType11;
        FloatViewEventType floatViewEventType12 = new FloatViewEventType("CHANGE_DRAG_STATE", 11, "change_drag_state");
        CHANGE_DRAG_STATE = floatViewEventType12;
        FloatViewEventType[] floatViewEventTypeArr = {floatViewEventType, floatViewEventType2, floatViewEventType3, floatViewEventType4, floatViewEventType5, floatViewEventType6, floatViewEventType7, floatViewEventType8, floatViewEventType9, floatViewEventType10, floatViewEventType11, floatViewEventType12};
        $VALUES = floatViewEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatViewEventTypeArr);
        Companion = new Object() { // from class: X.12AZ
        };
    }

    public static FloatViewEventType valueOf(String str) {
        return (FloatViewEventType) Enum.valueOf(FloatViewEventType.class, str);
    }

    public FloatViewEventType(String str, int i, String str2) {
        this.value = str2;
    }
}
