package com.ss.android.ugc.aweme.resize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class TargetResizeMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TargetResizeMode[] $VALUES;
    public static final TargetResizeMode NONE;
    public static final TargetResizeMode SCALE_DOWN_TARGETSIZE;
    public final int value;

    public static EnumEntries<TargetResizeMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TargetResizeMode[] values() {
        return (TargetResizeMode[]) $VALUES.clone();
    }

    static {
        TargetResizeMode targetResizeMode = new TargetResizeMode("NONE", 0, 1);
        NONE = targetResizeMode;
        TargetResizeMode targetResizeMode2 = new TargetResizeMode("SCALE_DOWN_TARGETSIZE", 1, 2);
        SCALE_DOWN_TARGETSIZE = targetResizeMode2;
        TargetResizeMode[] targetResizeModeArr = {targetResizeMode, targetResizeMode2};
        $VALUES = targetResizeModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(targetResizeModeArr);
    }

    public static TargetResizeMode valueOf(String str) {
        return (TargetResizeMode) Enum.valueOf(TargetResizeMode.class, str);
    }

    public TargetResizeMode(String str, int i, int i2) {
        this.value = i2;
    }
}
