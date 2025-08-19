package com.bytedance.android.xr.group.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WindowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowType[] $VALUES;
    public static final WindowType FLOATING;
    public static final WindowType FULLSCREEN;
    public static final WindowType INVALID;

    public static EnumEntries<WindowType> getEntries() {
        return $ENTRIES;
    }

    public static WindowType[] values() {
        return (WindowType[]) $VALUES.clone();
    }

    static {
        WindowType windowType = new WindowType("FLOATING", 0);
        FLOATING = windowType;
        WindowType windowType2 = new WindowType("FULLSCREEN", 1);
        FULLSCREEN = windowType2;
        WindowType windowType3 = new WindowType("INVALID", 2);
        INVALID = windowType3;
        WindowType[] windowTypeArr = {windowType, windowType2, windowType3};
        $VALUES = windowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowTypeArr);
    }

    public static WindowType valueOf(String str) {
        return (WindowType) Enum.valueOf(WindowType.class, str);
    }

    public WindowType(String str, int i) {
    }
}
