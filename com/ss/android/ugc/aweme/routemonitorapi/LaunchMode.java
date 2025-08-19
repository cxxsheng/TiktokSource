package com.ss.android.ugc.aweme.routemonitorapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class LaunchMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LaunchMode[] $VALUES;
    public static final LaunchMode EXTERNAL;
    public static final LaunchMode INNER;
    public static final LaunchMode MAIN;
    public static final LaunchMode PUSH;
    public static final LaunchMode UNKNOWN;
    public static final LaunchMode WIDGET;

    public static EnumEntries<LaunchMode> getEntries() {
        return $ENTRIES;
    }

    public static LaunchMode[] values() {
        return (LaunchMode[]) $VALUES.clone();
    }

    static {
        LaunchMode launchMode = new LaunchMode("UNKNOWN", 0);
        UNKNOWN = launchMode;
        LaunchMode launchMode2 = new LaunchMode("MAIN", 1);
        MAIN = launchMode2;
        LaunchMode launchMode3 = new LaunchMode("PUSH", 2);
        PUSH = launchMode3;
        LaunchMode launchMode4 = new LaunchMode("EXTERNAL", 3);
        EXTERNAL = launchMode4;
        LaunchMode launchMode5 = new LaunchMode("INNER", 4);
        INNER = launchMode5;
        LaunchMode launchMode6 = new LaunchMode("WIDGET", 5);
        WIDGET = launchMode6;
        LaunchMode[] launchModeArr = {launchMode, launchMode2, launchMode3, launchMode4, launchMode5, launchMode6};
        $VALUES = launchModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(launchModeArr);
    }

    public static LaunchMode valueOf(String str) {
        return (LaunchMode) Enum.valueOf(LaunchMode.class, str);
    }

    public LaunchMode(String str, int i) {
    }
}
