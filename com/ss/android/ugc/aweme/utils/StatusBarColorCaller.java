package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class StatusBarColorCaller {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarColorCaller[] $VALUES;
    public static final StatusBarColorCaller BACK_TO_MAIN_FRAGMENT;
    public static final StatusBarColorCaller HOME_SIDE_BAR_OPEN;
    public static final StatusBarColorCaller INTEREST_ACTIVITY_START;
    public static final StatusBarColorCaller TOP_TAB_REFRESH_BAR;

    public static EnumEntries<StatusBarColorCaller> getEntries() {
        return $ENTRIES;
    }

    public static StatusBarColorCaller[] values() {
        return (StatusBarColorCaller[]) $VALUES.clone();
    }

    static {
        StatusBarColorCaller statusBarColorCaller = new StatusBarColorCaller("TOP_TAB_REFRESH_BAR", 0);
        TOP_TAB_REFRESH_BAR = statusBarColorCaller;
        StatusBarColorCaller statusBarColorCaller2 = new StatusBarColorCaller("BACK_TO_MAIN_FRAGMENT", 1);
        BACK_TO_MAIN_FRAGMENT = statusBarColorCaller2;
        StatusBarColorCaller statusBarColorCaller3 = new StatusBarColorCaller("HOME_SIDE_BAR_OPEN", 2);
        HOME_SIDE_BAR_OPEN = statusBarColorCaller3;
        StatusBarColorCaller statusBarColorCaller4 = new StatusBarColorCaller("INTEREST_ACTIVITY_START", 3);
        INTEREST_ACTIVITY_START = statusBarColorCaller4;
        StatusBarColorCaller[] statusBarColorCallerArr = {statusBarColorCaller, statusBarColorCaller2, statusBarColorCaller3, statusBarColorCaller4};
        $VALUES = statusBarColorCallerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarColorCallerArr);
    }

    public static StatusBarColorCaller valueOf(String str) {
        return (StatusBarColorCaller) Enum.valueOf(StatusBarColorCaller.class, str);
    }

    public StatusBarColorCaller(String str, int i) {
    }
}
