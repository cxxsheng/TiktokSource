package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyboardAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyboardAction[] $VALUES;
    public static final KeyboardAction HIDE;
    public static final KeyboardAction NONE;
    public static final KeyboardAction SHOW;
    public final int status;

    public static EnumEntries<KeyboardAction> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static KeyboardAction[] values() {
        return (KeyboardAction[]) $VALUES.clone();
    }

    static {
        KeyboardAction keyboardAction = new KeyboardAction("NONE", 0, -1);
        NONE = keyboardAction;
        KeyboardAction keyboardAction2 = new KeyboardAction("HIDE", 1, 0);
        HIDE = keyboardAction2;
        KeyboardAction keyboardAction3 = new KeyboardAction("SHOW", 2, 1);
        SHOW = keyboardAction3;
        KeyboardAction[] keyboardActionArr = {keyboardAction, keyboardAction2, keyboardAction3};
        $VALUES = keyboardActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyboardActionArr);
    }

    public static KeyboardAction valueOf(String str) {
        return (KeyboardAction) Enum.valueOf(KeyboardAction.class, str);
    }

    public KeyboardAction(String str, int i, int i2) {
        this.status = i2;
    }
}
