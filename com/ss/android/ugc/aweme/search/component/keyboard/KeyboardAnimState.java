package com.ss.android.ugc.aweme.search.component.keyboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyboardAnimState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyboardAnimState[] $VALUES;
    public static final KeyboardAnimState END;
    public static final KeyboardAnimState START;

    public static EnumEntries<KeyboardAnimState> getEntries() {
        return $ENTRIES;
    }

    public static KeyboardAnimState[] values() {
        return (KeyboardAnimState[]) $VALUES.clone();
    }

    static {
        KeyboardAnimState keyboardAnimState = new KeyboardAnimState("START", 0);
        START = keyboardAnimState;
        KeyboardAnimState keyboardAnimState2 = new KeyboardAnimState("END", 1);
        END = keyboardAnimState2;
        KeyboardAnimState[] keyboardAnimStateArr = {keyboardAnimState, keyboardAnimState2};
        $VALUES = keyboardAnimStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyboardAnimStateArr);
    }

    public static KeyboardAnimState valueOf(String str) {
        return (KeyboardAnimState) Enum.valueOf(KeyboardAnimState.class, str);
    }

    public KeyboardAnimState(String str, int i) {
    }
}
