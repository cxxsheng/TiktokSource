package com.bytedance.android.livesdkapi.broadcastgame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ScreenState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenState[] $VALUES;
    public static final ScreenState NONE;
    public static final ScreenState START;
    public static final ScreenState STOP;

    public static EnumEntries<ScreenState> getEntries() {
        return $ENTRIES;
    }

    public static ScreenState[] values() {
        return (ScreenState[]) $VALUES.clone();
    }

    static {
        ScreenState screenState = new ScreenState("NONE", 0);
        NONE = screenState;
        ScreenState screenState2 = new ScreenState("START", 1);
        START = screenState2;
        ScreenState screenState3 = new ScreenState("STOP", 2);
        STOP = screenState3;
        ScreenState[] screenStateArr = {screenState, screenState2, screenState3};
        $VALUES = screenStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenStateArr);
    }

    public static ScreenState valueOf(String str) {
        return (ScreenState) Enum.valueOf(ScreenState.class, str);
    }

    public ScreenState(String str, int i) {
    }
}
