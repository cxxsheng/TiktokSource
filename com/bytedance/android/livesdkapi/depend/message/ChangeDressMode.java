package com.bytedance.android.livesdkapi.depend.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class ChangeDressMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeDressMode[] $VALUES;
    public static final ChangeDressMode CHANGE_MODE_UNDRESS;
    public static final ChangeDressMode CHANGE_MODE_UNKNOWN;
    public static final ChangeDressMode CHANGE_MODE_UPDATE;
    public final int value;

    public static EnumEntries<ChangeDressMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChangeDressMode[] values() {
        return (ChangeDressMode[]) $VALUES.clone();
    }

    static {
        ChangeDressMode changeDressMode = new ChangeDressMode("CHANGE_MODE_UNKNOWN", 0, 0);
        CHANGE_MODE_UNKNOWN = changeDressMode;
        ChangeDressMode changeDressMode2 = new ChangeDressMode("CHANGE_MODE_UPDATE", 1, 1);
        CHANGE_MODE_UPDATE = changeDressMode2;
        ChangeDressMode changeDressMode3 = new ChangeDressMode("CHANGE_MODE_UNDRESS", 2, 2);
        CHANGE_MODE_UNDRESS = changeDressMode3;
        ChangeDressMode[] changeDressModeArr = {changeDressMode, changeDressMode2, changeDressMode3};
        $VALUES = changeDressModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeDressModeArr);
    }

    public static ChangeDressMode valueOf(String str) {
        return (ChangeDressMode) Enum.valueOf(ChangeDressMode.class, str);
    }

    public ChangeDressMode(String str, int i, int i2) {
        this.value = i2;
    }
}
