package com.ss.android.ugc.aweme.tetris;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State BEFORE_ON_CONFIGURATION_CHANGED;
    public static final State BEFORE_SUPER_ON_CREATE;
    public static final State BEFORE_SUPER_ON_DESTROY;
    public static final State BEFORE_SUPER_ON_DESTROY_VIEW;
    public static final State BEFORE_SUPER_ON_PAUSE;
    public static final State BEFORE_SUPER_ON_RESUME;
    public static final State BEFORE_SUPER_ON_START;
    public static final State BEFORE_SUPER_ON_STOP;
    public static final State BEFORE_SUPER_ON_VIEW_CREATED;
    public static final State BOTTOM_TAB_CLICK;
    public static final State NULL;
    public static final State ON_ACTIVITY_RESULT;
    public static final State ON_CONFIGURATION_CHANGED;
    public static final State ON_CREATE;
    public static final State ON_CREATE_VIEW;
    public static final State ON_CREATE_VIEW_BEFORE;
    public static final State ON_DESTROY;
    public static final State ON_DESTROY_VIEW;
    public static final State ON_HANDLE_PAGE_RESUME;
    public static final State ON_NEW_INTNET;
    public static final State ON_NIGHT_MODE_CHANGED;
    public static final State ON_PAUSE;
    public static final State ON_RESTORE_INSTANCE_STATE;
    public static final State ON_RESUME;
    public static final State ON_RETAIN_CUSTOM_NON_CONFIGURATION_INSTANCE;
    public static final State ON_SAVE_INSTANCE_STATE;
    public static final State ON_SET_STATUS_BAR_COLOR;
    public static final State ON_SET_USER_VISIBLE_HINT;
    public static final State ON_START;
    public static final State ON_STOP;
    public static final State ON_VIEW_CREATED;
    public static final State ON_WINDOW_FOCUS_CHANGED;
    public static final State ON_WINDOW_FOCUS_CHANGED_END;
    public static final State ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE;
    public static final State PAGE_SELECTED;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("BEFORE_SUPER_ON_CREATE", 0);
        BEFORE_SUPER_ON_CREATE = state;
        State state2 = new State("ON_CREATE", 1);
        ON_CREATE = state2;
        State state3 = new State("BEFORE_SUPER_ON_START", 2);
        BEFORE_SUPER_ON_START = state3;
        State state4 = new State("ON_START", 3);
        ON_START = state4;
        State state5 = new State("BEFORE_SUPER_ON_RESUME", 4);
        BEFORE_SUPER_ON_RESUME = state5;
        State state6 = new State("ON_RESUME", 5);
        ON_RESUME = state6;
        State state7 = new State("BEFORE_SUPER_ON_PAUSE", 6);
        BEFORE_SUPER_ON_PAUSE = state7;
        State state8 = new State("ON_PAUSE", 7);
        ON_PAUSE = state8;
        State state9 = new State("BEFORE_SUPER_ON_STOP", 8);
        BEFORE_SUPER_ON_STOP = state9;
        State state10 = new State("ON_STOP", 9);
        ON_STOP = state10;
        State state11 = new State("ON_RETAIN_CUSTOM_NON_CONFIGURATION_INSTANCE", 10);
        ON_RETAIN_CUSTOM_NON_CONFIGURATION_INSTANCE = state11;
        State state12 = new State("BEFORE_SUPER_ON_DESTROY", 11);
        BEFORE_SUPER_ON_DESTROY = state12;
        State state13 = new State("ON_DESTROY", 12);
        ON_DESTROY = state13;
        State state14 = new State("ON_ACTIVITY_RESULT", 13);
        ON_ACTIVITY_RESULT = state14;
        State state15 = new State("ON_WINDOW_FOCUS_CHANGED", 14);
        ON_WINDOW_FOCUS_CHANGED = state15;
        State state16 = new State("ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE", 15);
        ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE = state16;
        State state17 = new State("ON_WINDOW_FOCUS_CHANGED_END", 16);
        ON_WINDOW_FOCUS_CHANGED_END = state17;
        State state18 = new State("ON_SAVE_INSTANCE_STATE", 17);
        ON_SAVE_INSTANCE_STATE = state18;
        State state19 = new State("ON_RESTORE_INSTANCE_STATE", 18);
        ON_RESTORE_INSTANCE_STATE = state19;
        State state20 = new State("ON_NIGHT_MODE_CHANGED", 19);
        ON_NIGHT_MODE_CHANGED = state20;
        State state21 = new State("BEFORE_ON_CONFIGURATION_CHANGED", 20);
        BEFORE_ON_CONFIGURATION_CHANGED = state21;
        State state22 = new State("ON_CONFIGURATION_CHANGED", 21);
        ON_CONFIGURATION_CHANGED = state22;
        State state23 = new State("ON_SET_STATUS_BAR_COLOR", 22);
        ON_SET_STATUS_BAR_COLOR = state23;
        State state24 = new State("ON_HANDLE_PAGE_RESUME", 23);
        ON_HANDLE_PAGE_RESUME = state24;
        State state25 = new State("ON_NEW_INTNET", 24);
        ON_NEW_INTNET = state25;
        State state26 = new State("ON_SET_USER_VISIBLE_HINT", 25);
        ON_SET_USER_VISIBLE_HINT = state26;
        State state27 = new State("ON_CREATE_VIEW_BEFORE", 26);
        ON_CREATE_VIEW_BEFORE = state27;
        State state28 = new State("ON_CREATE_VIEW", 27);
        ON_CREATE_VIEW = state28;
        State state29 = new State("BEFORE_SUPER_ON_VIEW_CREATED", 28);
        BEFORE_SUPER_ON_VIEW_CREATED = state29;
        State state30 = new State("ON_VIEW_CREATED", 29);
        ON_VIEW_CREATED = state30;
        State state31 = new State("BEFORE_SUPER_ON_DESTROY_VIEW", 30);
        BEFORE_SUPER_ON_DESTROY_VIEW = state31;
        State state32 = new State("ON_DESTROY_VIEW", 31);
        ON_DESTROY_VIEW = state32;
        State state33 = new State("NULL", 32);
        NULL = state33;
        State state34 = new State("BOTTOM_TAB_CLICK", 33);
        BOTTOM_TAB_CLICK = state34;
        State state35 = new State("PAGE_SELECTED", 34);
        PAGE_SELECTED = state35;
        State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12, state13, state14, state15, state16, state17, state18, state19, state20, state21, state22, state23, state24, state25, state26, state27, state28, state29, state30, state31, state32, state33, state34, state35};
        $VALUES = stateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public State(String str, int i) {
    }
}
