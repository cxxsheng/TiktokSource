package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class RefreshMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshMethod[] $VALUES;
    public static final RefreshMethod BOOT_PRELOAD;
    public static final RefreshMethod ERROR_TRIGGER_MANUAL;
    public static final RefreshMethod MANUAL;
    public static final RefreshMethod MYAPPOINT_FORCE_INSERT;
    public static final RefreshMethod REFRESH_AUTO;
    public static final RefreshMethod REFRESH_AUTO_FORCE;
    public static final RefreshMethod REFRESH_AUTO_TRIGGER;
    public static final RefreshMethod REFRESH_NAV;
    public static final RefreshMethod REVISIT_FORCE_REFRESH;
    public static final RefreshMethod SKYLIGHT_FORCE_INSERT;
    public static final RefreshMethod SKYLIGHT_REMOVE;
    public static final RefreshMethod TIMER;

    public static EnumEntries<RefreshMethod> getEntries() {
        return $ENTRIES;
    }

    public static RefreshMethod[] values() {
        return (RefreshMethod[]) $VALUES.clone();
    }

    static {
        RefreshMethod refreshMethod = new RefreshMethod("REFRESH_AUTO", 0);
        REFRESH_AUTO = refreshMethod;
        RefreshMethod refreshMethod2 = new RefreshMethod("REFRESH_NAV", 1);
        REFRESH_NAV = refreshMethod2;
        RefreshMethod refreshMethod3 = new RefreshMethod("MANUAL", 2);
        MANUAL = refreshMethod3;
        RefreshMethod refreshMethod4 = new RefreshMethod("ERROR_TRIGGER_MANUAL", 3);
        ERROR_TRIGGER_MANUAL = refreshMethod4;
        RefreshMethod refreshMethod5 = new RefreshMethod("TIMER", 4);
        TIMER = refreshMethod5;
        RefreshMethod refreshMethod6 = new RefreshMethod("SKYLIGHT_FORCE_INSERT", 5);
        SKYLIGHT_FORCE_INSERT = refreshMethod6;
        RefreshMethod refreshMethod7 = new RefreshMethod("BOOT_PRELOAD", 6);
        BOOT_PRELOAD = refreshMethod7;
        RefreshMethod refreshMethod8 = new RefreshMethod("REFRESH_AUTO_TRIGGER", 7);
        REFRESH_AUTO_TRIGGER = refreshMethod8;
        RefreshMethod refreshMethod9 = new RefreshMethod("SKYLIGHT_REMOVE", 8);
        SKYLIGHT_REMOVE = refreshMethod9;
        RefreshMethod refreshMethod10 = new RefreshMethod("REFRESH_AUTO_FORCE", 9);
        REFRESH_AUTO_FORCE = refreshMethod10;
        RefreshMethod refreshMethod11 = new RefreshMethod("MYAPPOINT_FORCE_INSERT", 10);
        MYAPPOINT_FORCE_INSERT = refreshMethod11;
        RefreshMethod refreshMethod12 = new RefreshMethod("REVISIT_FORCE_REFRESH", 11);
        REVISIT_FORCE_REFRESH = refreshMethod12;
        RefreshMethod[] refreshMethodArr = {refreshMethod, refreshMethod2, refreshMethod3, refreshMethod4, refreshMethod5, refreshMethod6, refreshMethod7, refreshMethod8, refreshMethod9, refreshMethod10, refreshMethod11, refreshMethod12};
        $VALUES = refreshMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshMethodArr);
    }

    public static RefreshMethod valueOf(String str) {
        return (RefreshMethod) Enum.valueOf(RefreshMethod.class, str);
    }

    public RefreshMethod(String str, int i) {
    }
}
