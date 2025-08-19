package com.ss.android.ugc.aweme.im.business.danmuemojipage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyBoardViewModelState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyBoardViewModelState[] $VALUES;
    public static final KeyBoardViewModelState ADD;
    public static final KeyBoardViewModelState DISMISS;
    public static final KeyBoardViewModelState INIT;
    public final int type;

    public static EnumEntries<KeyBoardViewModelState> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static KeyBoardViewModelState[] values() {
        return (KeyBoardViewModelState[]) $VALUES.clone();
    }

    static {
        KeyBoardViewModelState keyBoardViewModelState = new KeyBoardViewModelState("INIT", 0, 0);
        INIT = keyBoardViewModelState;
        KeyBoardViewModelState keyBoardViewModelState2 = new KeyBoardViewModelState("ADD", 1, 1);
        ADD = keyBoardViewModelState2;
        KeyBoardViewModelState keyBoardViewModelState3 = new KeyBoardViewModelState("DISMISS", 2, 2);
        DISMISS = keyBoardViewModelState3;
        KeyBoardViewModelState[] keyBoardViewModelStateArr = {keyBoardViewModelState, keyBoardViewModelState2, keyBoardViewModelState3};
        $VALUES = keyBoardViewModelStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyBoardViewModelStateArr);
    }

    public static KeyBoardViewModelState valueOf(String str) {
        return (KeyBoardViewModelState) Enum.valueOf(KeyBoardViewModelState.class, str);
    }

    public KeyBoardViewModelState(String str, int i, int i2) {
        this.type = i2;
    }
}
