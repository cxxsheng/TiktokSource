package com.ss.android.ugc.aweme.search.tasks;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class When {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ When[] $VALUES;
    public static final When IDLE;
    public static final When SEARCH_PAGE_BOOT_BULLET_VIEW_ON_CREATE;
    public static final When SEARCH_PAGE_BOOT_FINISH;
    public static final When SEARCH_PAGE_BOOT_KEYBOARD_ON_FOCUS;
    public static final When SEARCH_PAGE_BOOT_START;
    public static final When SEARCH_PAGE_BOOT_START_AFTER_HANDLE_INTENT;
    public static final When SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
    public static final When SEARCH_RESULT_PAGE_HIDE;
    public static final When SEARCH_RESULT_PAGE_REFRESH_FINISH;
    public static final When SEARCH_RESULT_PAGE_REFRESH_LOADING;
    public static final When SEARCH_RESULT_PAGE_SHOW;

    public static EnumEntries<When> getEntries() {
        return $ENTRIES;
    }

    public static When[] values() {
        return (When[]) $VALUES.clone();
    }

    static {
        When when = new When("SEARCH_PAGE_LAUNCH_BUTTON_CLICK", 0);
        SEARCH_PAGE_LAUNCH_BUTTON_CLICK = when;
        When when2 = new When("SEARCH_PAGE_BOOT_START", 1);
        SEARCH_PAGE_BOOT_START = when2;
        When when3 = new When("SEARCH_PAGE_BOOT_START_AFTER_HANDLE_INTENT", 2);
        SEARCH_PAGE_BOOT_START_AFTER_HANDLE_INTENT = when3;
        When when4 = new When("SEARCH_PAGE_BOOT_KEYBOARD_ON_FOCUS", 3);
        SEARCH_PAGE_BOOT_KEYBOARD_ON_FOCUS = when4;
        When when5 = new When("SEARCH_PAGE_BOOT_BULLET_VIEW_ON_CREATE", 4);
        SEARCH_PAGE_BOOT_BULLET_VIEW_ON_CREATE = when5;
        When when6 = new When("SEARCH_PAGE_BOOT_FINISH", 5);
        SEARCH_PAGE_BOOT_FINISH = when6;
        When when7 = new When("SEARCH_RESULT_PAGE_SHOW", 6);
        SEARCH_RESULT_PAGE_SHOW = when7;
        When when8 = new When("SEARCH_RESULT_PAGE_REFRESH_LOADING", 7);
        SEARCH_RESULT_PAGE_REFRESH_LOADING = when8;
        When when9 = new When("SEARCH_RESULT_PAGE_REFRESH_FINISH", 8);
        SEARCH_RESULT_PAGE_REFRESH_FINISH = when9;
        When when10 = new When("SEARCH_RESULT_PAGE_HIDE", 9);
        SEARCH_RESULT_PAGE_HIDE = when10;
        When when11 = new When("IDLE", 10);
        IDLE = when11;
        When[] whenArr = {when, when2, when3, when4, when5, when6, when7, when8, when9, when10, when11};
        $VALUES = whenArr;
        $ENTRIES = EnumEntriesKt.enumEntries(whenArr);
    }

    public static When valueOf(String str) {
        return (When) Enum.valueOf(When.class, str);
    }

    public When(String str, int i) {
    }
}
