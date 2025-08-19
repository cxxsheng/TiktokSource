package com.ss.android.ugc.aweme.homepage.bubble.ability.listener;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class FailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FailType[] $VALUES;
    public static final FailType BUBBLE_BLOCKED;
    public static final FailType BUBBLE_COMPONENT_ID_EMPTY;
    public static final FailType BUBBLE_CREATE_FAIL;
    public static final FailType BUBBLE_TOO_LONG;
    public static final FailType BUBBLE_VERIFY_FAILED;
    public static final FailType FRAGMENT_COVER_HOMEPAGE;
    public static final FailType HAS_AWESOME_SPLASH_SHOWING;
    public static final FailType HAS_BUBBLE_SHOWING;
    public static final FailType HAS_OTHER_POPUP_WINDOW_SHOWING;
    public static final FailType HAS_SKYLIGHT_SHOWING;
    public static final FailType PARAM_INIT_FAIL;
    public static final FailType POPVIEW_FAIL;
    public static final FailType POPVIEW_TRIGGER_INTERCEPT;
    public static final FailType TAB_IS_HIDE;
    public static final FailType TAB_NOT_FIND;
    public final String message;

    public static EnumEntries<FailType> getEntries() {
        return $ENTRIES;
    }

    public final String getMessage() {
        return this.message;
    }

    public static FailType[] values() {
        return (FailType[]) $VALUES.clone();
    }

    static {
        FailType failType = new FailType("BUBBLE_COMPONENT_ID_EMPTY", 0, "bubble_component_id_empty");
        BUBBLE_COMPONENT_ID_EMPTY = failType;
        FailType failType2 = new FailType("HAS_OTHER_POPUP_WINDOW_SHOWING", 1, "has_other_popup_window_showing");
        HAS_OTHER_POPUP_WINDOW_SHOWING = failType2;
        FailType failType3 = new FailType("HAS_AWESOME_SPLASH_SHOWING", 2, "has_awesome_splash_showing");
        HAS_AWESOME_SPLASH_SHOWING = failType3;
        FailType failType4 = new FailType("HAS_BUBBLE_SHOWING", 3, "has_bubble_showing");
        HAS_BUBBLE_SHOWING = failType4;
        FailType failType5 = new FailType("PARAM_INIT_FAIL", 4, "param_init_fail");
        PARAM_INIT_FAIL = failType5;
        FailType failType6 = new FailType("TAB_NOT_FIND", 5, "tab_not_find");
        TAB_NOT_FIND = failType6;
        FailType failType7 = new FailType("TAB_IS_HIDE", 6, "tab_is_hide");
        TAB_IS_HIDE = failType7;
        FailType failType8 = new FailType("FRAGMENT_COVER_HOMEPAGE", 7, "fragment_cover_homepage");
        FRAGMENT_COVER_HOMEPAGE = failType8;
        FailType failType9 = new FailType("BUBBLE_CREATE_FAIL", 8, "bubble_create_fail");
        BUBBLE_CREATE_FAIL = failType9;
        FailType failType10 = new FailType("BUBBLE_TOO_LONG", 9, "bubble_too_long");
        BUBBLE_TOO_LONG = failType10;
        FailType failType11 = new FailType("POPVIEW_FAIL", 10, "popview_fail");
        POPVIEW_FAIL = failType11;
        FailType failType12 = new FailType("POPVIEW_TRIGGER_INTERCEPT", 11, "popview_trigger_intercept");
        POPVIEW_TRIGGER_INTERCEPT = failType12;
        FailType failType13 = new FailType("BUBBLE_BLOCKED", 12, "xtab_bubble_blocked");
        BUBBLE_BLOCKED = failType13;
        FailType failType14 = new FailType("BUBBLE_VERIFY_FAILED", 13, "bubble_verify_failed");
        BUBBLE_VERIFY_FAILED = failType14;
        FailType failType15 = new FailType("HAS_SKYLIGHT_SHOWING", 14, "has_skylight_showing");
        HAS_SKYLIGHT_SHOWING = failType15;
        FailType[] failTypeArr = {failType, failType2, failType3, failType4, failType5, failType6, failType7, failType8, failType9, failType10, failType11, failType12, failType13, failType14, failType15};
        $VALUES = failTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(failTypeArr);
    }

    public static FailType valueOf(String str) {
        return (FailType) Enum.valueOf(FailType.class, str);
    }

    public FailType(String str, int i, String str2) {
        this.message = str2;
    }
}
