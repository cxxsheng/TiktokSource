package com.ss.android.ugc.aweme.c2page.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class C2PreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2PreloadType[] $VALUES;
    public static final C2PreloadType BOTTOM_TAB_TOUCH_DOWN;
    public static final C2PreloadType COLD_LANDING_C2;
    public static final C2PreloadType COLD_LAUNCH_APP_BACKGROUND;
    public static final C2PreloadType COLD_LAUNCH_IDLE;
    public static final C2PreloadType COLD_LAUNCH_MAIN;
    public static final C2PreloadType PRE_CLICK;
    public static final C2PreloadType TAB_TOUCH_DOWN;
    public final String type;

    public static EnumEntries<C2PreloadType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static C2PreloadType[] values() {
        return (C2PreloadType[]) $VALUES.clone();
    }

    static {
        C2PreloadType c2PreloadType = new C2PreloadType("COLD_LAUNCH_MAIN", 0, "cold_launch");
        COLD_LAUNCH_MAIN = c2PreloadType;
        C2PreloadType c2PreloadType2 = new C2PreloadType("COLD_LAUNCH_IDLE", 1, "cold_launch_idle");
        COLD_LAUNCH_IDLE = c2PreloadType2;
        C2PreloadType c2PreloadType3 = new C2PreloadType("COLD_LAUNCH_APP_BACKGROUND", 2, "cold_launch_app_background");
        COLD_LAUNCH_APP_BACKGROUND = c2PreloadType3;
        C2PreloadType c2PreloadType4 = new C2PreloadType("COLD_LANDING_C2", 3, "cold_landing_c2");
        COLD_LANDING_C2 = c2PreloadType4;
        C2PreloadType c2PreloadType5 = new C2PreloadType("PRE_CLICK", 4, "pre_click");
        PRE_CLICK = c2PreloadType5;
        C2PreloadType c2PreloadType6 = new C2PreloadType("TAB_TOUCH_DOWN", 5, "tab_touch_down");
        TAB_TOUCH_DOWN = c2PreloadType6;
        C2PreloadType c2PreloadType7 = new C2PreloadType("BOTTOM_TAB_TOUCH_DOWN", 6, "bottom_tab_touch_down");
        BOTTOM_TAB_TOUCH_DOWN = c2PreloadType7;
        C2PreloadType[] c2PreloadTypeArr = {c2PreloadType, c2PreloadType2, c2PreloadType3, c2PreloadType4, c2PreloadType5, c2PreloadType6, c2PreloadType7};
        $VALUES = c2PreloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2PreloadTypeArr);
    }

    public static C2PreloadType valueOf(String str) {
        return (C2PreloadType) Enum.valueOf(C2PreloadType.class, str);
    }

    public C2PreloadType(String str, int i, String str2) {
        this.type = str2;
    }
}
