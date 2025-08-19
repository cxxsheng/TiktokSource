package com.ss.android.ugc.aweme.c2feed.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ExitMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExitMethod[] $VALUES;
    public static final ExitMethod BACKGROUND;
    public static final ExitMethod CLICK_BACK_KEY;
    public static final ExitMethod CLICK_BACK_SINGLE_SNACK_BAR;
    public static final ExitMethod CLICK_BOTTOM_TAB;
    public static final ExitMethod CLICK_BUTTON;
    public static final ExitMethod CLICK_HOME_VIEW;
    public static final ExitMethod CLICK_INNER_WINDOW;
    public static final ExitMethod CLICK_TOP_TAB;
    public static final ExitMethod HOMEPAGE_CONTROL;
    public static final ExitMethod MINI_CONTROL;
    public static final ExitMethod PINCH_ZOOM_IN;
    public static final ExitMethod REPEAT_CLICK_BOTTOM_TAB;
    public static final ExitMethod REPEAT_CLICK_TOP_TAB;
    public static final ExitMethod SLIDE_TOP_TAB;
    public static final ExitMethod TERMINATE;
    public final String method;

    public static EnumEntries<ExitMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getMethod() {
        return this.method;
    }

    public static ExitMethod[] values() {
        return (ExitMethod[]) $VALUES.clone();
    }

    static {
        ExitMethod exitMethod = new ExitMethod("REPEAT_CLICK_TOP_TAB", 0, "repeat_click_top_tab");
        REPEAT_CLICK_TOP_TAB = exitMethod;
        ExitMethod exitMethod2 = new ExitMethod("REPEAT_CLICK_BOTTOM_TAB", 1, "repeat_click_bottom_tab");
        REPEAT_CLICK_BOTTOM_TAB = exitMethod2;
        ExitMethod exitMethod3 = new ExitMethod("CLICK_HOME_VIEW", 2, "click_home_view");
        CLICK_HOME_VIEW = exitMethod3;
        ExitMethod exitMethod4 = new ExitMethod("HOMEPAGE_CONTROL", 3, "homepage_control");
        HOMEPAGE_CONTROL = exitMethod4;
        ExitMethod exitMethod5 = new ExitMethod("PINCH_ZOOM_IN", 4, "pinch_zoom_in");
        PINCH_ZOOM_IN = exitMethod5;
        ExitMethod exitMethod6 = new ExitMethod("CLICK_BUTTON", 5, "click_button");
        CLICK_BUTTON = exitMethod6;
        ExitMethod exitMethod7 = new ExitMethod("MINI_CONTROL", 6, "mini_control");
        MINI_CONTROL = exitMethod7;
        ExitMethod exitMethod8 = new ExitMethod("CLICK_BACK_SINGLE_SNACK_BAR", 7, "click_back_single_snack_bar");
        CLICK_BACK_SINGLE_SNACK_BAR = exitMethod8;
        ExitMethod exitMethod9 = new ExitMethod("CLICK_INNER_WINDOW", 8, "click_inner_window");
        CLICK_INNER_WINDOW = exitMethod9;
        ExitMethod exitMethod10 = new ExitMethod("CLICK_TOP_TAB", 9, "click_top_tab");
        CLICK_TOP_TAB = exitMethod10;
        ExitMethod exitMethod11 = new ExitMethod("SLIDE_TOP_TAB", 10, "slide_top_tab");
        SLIDE_TOP_TAB = exitMethod11;
        ExitMethod exitMethod12 = new ExitMethod("CLICK_BOTTOM_TAB", 11, "click_bottom_tab");
        CLICK_BOTTOM_TAB = exitMethod12;
        ExitMethod exitMethod13 = new ExitMethod("BACKGROUND", 12, "background");
        BACKGROUND = exitMethod13;
        ExitMethod exitMethod14 = new ExitMethod("TERMINATE", 13, "terminate");
        TERMINATE = exitMethod14;
        ExitMethod exitMethod15 = new ExitMethod("CLICK_BACK_KEY", 14, "click_back_key");
        CLICK_BACK_KEY = exitMethod15;
        ExitMethod[] exitMethodArr = {exitMethod, exitMethod2, exitMethod3, exitMethod4, exitMethod5, exitMethod6, exitMethod7, exitMethod8, exitMethod9, exitMethod10, exitMethod11, exitMethod12, exitMethod13, exitMethod14, exitMethod15};
        $VALUES = exitMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exitMethodArr);
    }

    public static ExitMethod valueOf(String str) {
        return (ExitMethod) Enum.valueOf(ExitMethod.class, str);
    }

    public ExitMethod(String str, int i, String str2) {
        this.method = str2;
    }
}
