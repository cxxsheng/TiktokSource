package com.ss.android.ugc.aweme.search.component.keyboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyboardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyboardState[] $VALUES;
    public static final KeyboardState HIDE;
    public static final KeyboardState SHOW;

    public static EnumEntries<KeyboardState> getEntries() {
        return $ENTRIES;
    }

    public static KeyboardState[] values() {
        return (KeyboardState[]) $VALUES.clone();
    }

    static {
        KeyboardState keyboardState = new KeyboardState("SHOW", 0);
        SHOW = keyboardState;
        KeyboardState keyboardState2 = new KeyboardState("HIDE", 1);
        HIDE = keyboardState2;
        KeyboardState[] keyboardStateArr = {keyboardState, keyboardState2};
        $VALUES = keyboardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyboardStateArr);
    }

    public static KeyboardState valueOf(String str) {
        return (KeyboardState) Enum.valueOf(KeyboardState.class, str);
    }

    public KeyboardState(String str, int i) {
    }
}
