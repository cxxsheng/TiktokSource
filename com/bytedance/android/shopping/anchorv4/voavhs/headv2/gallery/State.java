package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State ANIM_END;
    public static final State HIDE;
    public static final State NORMAL;
    public static final State SHOW;
    public final int value;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("HIDE", 0, 0);
        HIDE = state;
        State state2 = new State("SHOW", 1, 1);
        SHOW = state2;
        State state3 = new State("ANIM_END", 2, 2);
        ANIM_END = state3;
        State state4 = new State("NORMAL", 3, 3);
        NORMAL = state4;
        State[] stateArr = {state, state2, state3, state4};
        $VALUES = stateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public State(String str, int i, int i2) {
        this.value = i2;
    }
}
