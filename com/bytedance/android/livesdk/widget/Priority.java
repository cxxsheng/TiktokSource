package com.bytedance.android.livesdk.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class Priority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Priority[] $VALUES;
    public static final Priority AdvanceCSGesture;
    public static final Priority ClickPS2CS;
    public static final Priority NormalPinchZoom;
    public static final Priority RightScroll2Leave;
    public static final Priority Unknown;
    public static final Priority VrClearMode;
    public static final Priority VrDirectionIndicator;
    public static final Priority VrPlayer;
    public static final Priority ZoomAndLock;

    public static EnumEntries<Priority> getEntries() {
        return $ENTRIES;
    }

    public static Priority[] values() {
        return (Priority[]) $VALUES.clone();
    }

    static {
        Priority priority = new Priority("VrPlayer", 0);
        VrPlayer = priority;
        Priority priority2 = new Priority("VrDirectionIndicator", 1);
        VrDirectionIndicator = priority2;
        Priority priority3 = new Priority("VrClearMode", 2);
        VrClearMode = priority3;
        Priority priority4 = new Priority("ZoomAndLock", 3);
        ZoomAndLock = priority4;
        Priority priority5 = new Priority("NormalPinchZoom", 4);
        NormalPinchZoom = priority5;
        Priority priority6 = new Priority("RightScroll2Leave", 5);
        RightScroll2Leave = priority6;
        Priority priority7 = new Priority("ClickPS2CS", 6);
        ClickPS2CS = priority7;
        Priority priority8 = new Priority("AdvanceCSGesture", 7);
        AdvanceCSGesture = priority8;
        Priority priority9 = new Priority("Unknown", 8);
        Unknown = priority9;
        Priority[] priorityArr = {priority, priority2, priority3, priority4, priority5, priority6, priority7, priority8, priority9};
        $VALUES = priorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(priorityArr);
    }

    public static Priority valueOf(String str) {
        return (Priority) Enum.valueOf(Priority.class, str);
    }

    public Priority(String str, int i) {
    }
}
