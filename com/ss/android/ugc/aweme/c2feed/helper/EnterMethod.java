package com.ss.android.ugc.aweme.c2feed.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class EnterMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterMethod[] $VALUES;
    public static final EnterMethod C2_RECOMMEND_CLICK_HOMEPAGE_HOME;
    public static final EnterMethod C2_RECOMMEND_DEFAULT_LANDING;
    public static final EnterMethod C2_RECOMMEND_SLIDE;
    public static final EnterMethod CLICK_BOTTOM_HOMEPAGE_TAB;
    public static final EnterMethod CLICK_HOMEPAGE_HOT_CONTAINER;
    public static final EnterMethod CLICK_HOME_VIEW;
    public static final EnterMethod CLICK_INTERACTED_BUTTON;
    public static final EnterMethod CLICK_TRANS_TAB;
    public static final EnterMethod HANGOUT_CLICK;
    public static final EnterMethod HANGOUT_CLICK_HOMEPAGE_HOME;
    public static final EnterMethod HANGOUT_SLIDE;
    public static final EnterMethod HOMEPAGE_CONTROL;
    public static final EnterMethod HOTSOON_CLICK;
    public static final EnterMethod HOTSOON_CLICK_HOMEPAGE_HOME;
    public static final EnterMethod HOTSOON_DEFAULT_LANDING;
    public static final EnterMethod HOTSOON_SLIDE;
    public static final EnterMethod IDLE_PRE_CREATE;
    public static final EnterMethod LEAVE_DETAIL_PAGE;
    public static final EnterMethod MEMORY_LANDING;
    public static final EnterMethod MINI_CONTROL;
    public static final EnterMethod PINCH_ZOOM_OUT;
    public static final EnterMethod PUBLISH_LANDING;
    public static final EnterMethod REPEAT_CLICK_BOTTOM_TAB;
    public static final EnterMethod REPEAT_CLICK_TOP_TAB;
    public static final EnterMethod TOKEN;
    public final String method;

    public static EnumEntries<EnterMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getMethod() {
        return this.method;
    }

    public static EnterMethod[] values() {
        return (EnterMethod[]) $VALUES.clone();
    }

    static {
        EnterMethod enterMethod = new EnterMethod("REPEAT_CLICK_TOP_TAB", 0, "repeat_click_top_tab");
        REPEAT_CLICK_TOP_TAB = enterMethod;
        EnterMethod enterMethod2 = new EnterMethod("REPEAT_CLICK_BOTTOM_TAB", 1, "repeat_click_bottom_tab");
        REPEAT_CLICK_BOTTOM_TAB = enterMethod2;
        EnterMethod enterMethod3 = new EnterMethod("CLICK_BOTTOM_HOMEPAGE_TAB", 2, "click_bottom_homepage_tab");
        CLICK_BOTTOM_HOMEPAGE_TAB = enterMethod3;
        EnterMethod enterMethod4 = new EnterMethod("CLICK_HOME_VIEW", 3, "click_home_view");
        CLICK_HOME_VIEW = enterMethod4;
        EnterMethod enterMethod5 = new EnterMethod("PINCH_ZOOM_OUT", 4, "pinch_zoom_out");
        PINCH_ZOOM_OUT = enterMethod5;
        EnterMethod enterMethod6 = new EnterMethod("HOMEPAGE_CONTROL", 5, "homepage_control");
        HOMEPAGE_CONTROL = enterMethod6;
        EnterMethod enterMethod7 = new EnterMethod("CLICK_INTERACTED_BUTTON", 6, "click_interacted_button");
        CLICK_INTERACTED_BUTTON = enterMethod7;
        EnterMethod enterMethod8 = new EnterMethod("IDLE_PRE_CREATE", 7, "idle_pre_create");
        IDLE_PRE_CREATE = enterMethod8;
        EnterMethod enterMethod9 = new EnterMethod("CLICK_HOMEPAGE_HOT_CONTAINER", 8, "click_homepage_hot_container");
        CLICK_HOMEPAGE_HOT_CONTAINER = enterMethod9;
        EnterMethod enterMethod10 = new EnterMethod("C2_RECOMMEND_SLIDE", 9, "slide");
        C2_RECOMMEND_SLIDE = enterMethod10;
        EnterMethod enterMethod11 = new EnterMethod("C2_RECOMMEND_CLICK_HOMEPAGE_HOME", 10, "click_homepage_home");
        C2_RECOMMEND_CLICK_HOMEPAGE_HOME = enterMethod11;
        EnterMethod enterMethod12 = new EnterMethod("C2_RECOMMEND_DEFAULT_LANDING", 11, "default_landing");
        C2_RECOMMEND_DEFAULT_LANDING = enterMethod12;
        EnterMethod enterMethod13 = new EnterMethod("MEMORY_LANDING", 12, "memory_landing");
        MEMORY_LANDING = enterMethod13;
        EnterMethod enterMethod14 = new EnterMethod("MINI_CONTROL", 13, "mini_control");
        MINI_CONTROL = enterMethod14;
        EnterMethod enterMethod15 = new EnterMethod("HANGOUT_CLICK", 14, "click");
        HANGOUT_CLICK = enterMethod15;
        EnterMethod enterMethod16 = new EnterMethod("HANGOUT_SLIDE", 15, "slide");
        HANGOUT_SLIDE = enterMethod16;
        EnterMethod enterMethod17 = new EnterMethod("HANGOUT_CLICK_HOMEPAGE_HOME", 16, "click_homepage_home");
        HANGOUT_CLICK_HOMEPAGE_HOME = enterMethod17;
        EnterMethod enterMethod18 = new EnterMethod("LEAVE_DETAIL_PAGE", 17, "leave_detail_page");
        LEAVE_DETAIL_PAGE = enterMethod18;
        EnterMethod enterMethod19 = new EnterMethod("TOKEN", 18, "token");
        TOKEN = enterMethod19;
        EnterMethod enterMethod20 = new EnterMethod("CLICK_TRANS_TAB", 19, "click_trans_tab");
        CLICK_TRANS_TAB = enterMethod20;
        EnterMethod enterMethod21 = new EnterMethod("PUBLISH_LANDING", 20, "publish_landing");
        PUBLISH_LANDING = enterMethod21;
        EnterMethod enterMethod22 = new EnterMethod("HOTSOON_CLICK", 21, "click");
        HOTSOON_CLICK = enterMethod22;
        EnterMethod enterMethod23 = new EnterMethod("HOTSOON_SLIDE", 22, "slide");
        HOTSOON_SLIDE = enterMethod23;
        EnterMethod enterMethod24 = new EnterMethod("HOTSOON_CLICK_HOMEPAGE_HOME", 23, "click_homepage_home");
        HOTSOON_CLICK_HOMEPAGE_HOME = enterMethod24;
        EnterMethod enterMethod25 = new EnterMethod("HOTSOON_DEFAULT_LANDING", 24, "default_landing");
        HOTSOON_DEFAULT_LANDING = enterMethod25;
        EnterMethod[] enterMethodArr = {enterMethod, enterMethod2, enterMethod3, enterMethod4, enterMethod5, enterMethod6, enterMethod7, enterMethod8, enterMethod9, enterMethod10, enterMethod11, enterMethod12, enterMethod13, enterMethod14, enterMethod15, enterMethod16, enterMethod17, enterMethod18, enterMethod19, enterMethod20, enterMethod21, enterMethod22, enterMethod23, enterMethod24, enterMethod25};
        $VALUES = enterMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterMethodArr);
    }

    public static EnterMethod valueOf(String str) {
        return (EnterMethod) Enum.valueOf(EnterMethod.class, str);
    }

    public EnterMethod(String str, int i, String str2) {
        this.method = str2;
    }
}
