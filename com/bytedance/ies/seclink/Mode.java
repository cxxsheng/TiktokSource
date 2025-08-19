package com.bytedance.ies.seclink;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Mode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Mode[] $VALUES;
    public static final Mode TYPE_ASYNC;
    public static final Mode TYPE_FULLY_ASYNC;
    public static final Mode TYPE_STANDARD;
    public final int value;

    public static EnumEntries<Mode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Mode[] values() {
        return (Mode[]) $VALUES.clone();
    }

    static {
        Mode mode = new Mode("TYPE_STANDARD", 0, 0);
        TYPE_STANDARD = mode;
        Mode mode2 = new Mode("TYPE_ASYNC", 1, 1);
        TYPE_ASYNC = mode2;
        Mode mode3 = new Mode("TYPE_FULLY_ASYNC", 2, 2);
        TYPE_FULLY_ASYNC = mode3;
        Mode[] modeArr = {mode, mode2, mode3};
        $VALUES = modeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
    }

    public static Mode valueOf(String str) {
        return (Mode) Enum.valueOf(Mode.class, str);
    }

    public Mode(String str, int i, int i2) {
        this.value = i2;
    }
}
