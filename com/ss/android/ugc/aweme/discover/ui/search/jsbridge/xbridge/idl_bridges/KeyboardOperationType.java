package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyboardOperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyboardOperationType[] $VALUES;
    public static final KeyboardOperationType HIDE;
    public static final KeyboardOperationType SHOW;

    public static EnumEntries<KeyboardOperationType> getEntries() {
        return $ENTRIES;
    }

    public static KeyboardOperationType[] values() {
        return (KeyboardOperationType[]) $VALUES.clone();
    }

    static {
        KeyboardOperationType keyboardOperationType = new KeyboardOperationType("SHOW", 0);
        SHOW = keyboardOperationType;
        KeyboardOperationType keyboardOperationType2 = new KeyboardOperationType("HIDE", 1);
        HIDE = keyboardOperationType2;
        KeyboardOperationType[] keyboardOperationTypeArr = {keyboardOperationType, keyboardOperationType2};
        $VALUES = keyboardOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyboardOperationTypeArr);
    }

    public static KeyboardOperationType valueOf(String str) {
        return (KeyboardOperationType) Enum.valueOf(KeyboardOperationType.class, str);
    }

    public KeyboardOperationType(String str, int i) {
    }
}
