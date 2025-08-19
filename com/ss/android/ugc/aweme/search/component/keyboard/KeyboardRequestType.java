package com.ss.android.ugc.aweme.search.component.keyboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KeyboardRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyboardRequestType[] $VALUES;
    public static final KeyboardRequestType HIDE;
    public static final KeyboardRequestType SHOW;

    public static EnumEntries<KeyboardRequestType> getEntries() {
        return $ENTRIES;
    }

    public static KeyboardRequestType[] values() {
        return (KeyboardRequestType[]) $VALUES.clone();
    }

    static {
        KeyboardRequestType keyboardRequestType = new KeyboardRequestType("SHOW", 0);
        SHOW = keyboardRequestType;
        KeyboardRequestType keyboardRequestType2 = new KeyboardRequestType("HIDE", 1);
        HIDE = keyboardRequestType2;
        KeyboardRequestType[] keyboardRequestTypeArr = {keyboardRequestType, keyboardRequestType2};
        $VALUES = keyboardRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyboardRequestTypeArr);
    }

    public static KeyboardRequestType valueOf(String str) {
        return (KeyboardRequestType) Enum.valueOf(KeyboardRequestType.class, str);
    }

    public KeyboardRequestType(String str, int i) {
    }
}
