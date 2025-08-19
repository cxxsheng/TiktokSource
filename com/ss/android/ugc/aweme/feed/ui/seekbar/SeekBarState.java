package com.ss.android.ugc.aweme.feed.ui.seekbar;

import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeekBarState {
    public final Function2<State, Action, Unit> LIZ;
    public State LIZIZ;
    public State LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action ADSORB_PROGRESS;
        public static final Action CONTINUE_PLAY;
        public static final Action DRAG;
        public static final Action FREEZE;
        public static final Action LONG_PRESS;
        public static final Action PAUSE;
        public static final Action QUIT_ADSORB_PROGRESS;
        public static final Action RELEASE;
        public static final Action RELEASE_LONG_PRESS;
        public static final Action RENDER_FIRST;
        public static final Action RESUME;
        public static final Action SEARCH_SEEK;
        public static final Action TIMEOUT;
        public static final Action UNFREEZE;
        public static final Action VIDEO_CHANGE;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("PAUSE", 0);
            PAUSE = action;
            Action action2 = new Action("RESUME", 1);
            RESUME = action2;
            Action action3 = new Action("DRAG", 2);
            DRAG = action3;
            Action action4 = new Action("RELEASE", 3);
            RELEASE = action4;
            Action action5 = new Action("TIMEOUT", 4);
            TIMEOUT = action5;
            Action action6 = new Action("FREEZE", 5);
            FREEZE = action6;
            Action action7 = new Action("UNFREEZE", 6);
            UNFREEZE = action7;
            Action action8 = new Action("VIDEO_CHANGE", 7);
            VIDEO_CHANGE = action8;
            Action action9 = new Action("RENDER_FIRST", 8);
            RENDER_FIRST = action9;
            Action action10 = new Action("SEARCH_SEEK", 9);
            SEARCH_SEEK = action10;
            Action action11 = new Action("LONG_PRESS", 10);
            LONG_PRESS = action11;
            Action action12 = new Action("RELEASE_LONG_PRESS", 11);
            RELEASE_LONG_PRESS = action12;
            Action action13 = new Action("CONTINUE_PLAY", 12);
            CONTINUE_PLAY = action13;
            Action action14 = new Action("ADSORB_PROGRESS", 13);
            ADSORB_PROGRESS = action14;
            Action action15 = new Action("QUIT_ADSORB_PROGRESS", 14);
            QUIT_ADSORB_PROGRESS = action15;
            Action[] actionArr = {action, action2, action3, action4, action5, action6, action7, action8, action9, action10, action11, action12, action13, action14, action15};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ACTIVE;
        public static final State DEFAULT;
        public static final State DRAGGING;
        public static final State EXPAND;
        public static final State FROZEN;
        public static final State NONE;
        public static final State REFRESH;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("NONE", 0);
            NONE = state;
            State state2 = new State("FROZEN", 1);
            FROZEN = state2;
            State state3 = new State("DEFAULT", 2);
            DEFAULT = state3;
            State state4 = new State("ACTIVE", 3);
            ACTIVE = state4;
            State state5 = new State("DRAGGING", 4);
            DRAGGING = state5;
            State state6 = new State("EXPAND", 5);
            EXPAND = state6;
            State state7 = new State("REFRESH", 6);
            REFRESH = state7;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeekBarState(Function2<? super State, ? super Action, Unit> onStateChangeListener) {
        Intrinsics.checkNotNullParameter(onStateChangeListener, "onStateChangeListener");
        this.LIZ = onStateChangeListener;
        State state = State.NONE;
        this.LIZIZ = state;
        this.LIZJ = state;
    }
}
