package com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class C2MonitorAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2MonitorAction[] $VALUES;
    public static final C2MonitorAction BEFORE_INITIALIZE;
    public static final C2MonitorAction INITIALIZE;
    public static final C2MonitorAction INIT_FEED;
    public static final C2MonitorAction ON_CREATE;
    public static final C2MonitorAction ON_CREATE_VIEW;
    public static final C2MonitorAction ON_DESTROY;
    public static final C2MonitorAction ON_DESTROY_VIEW;
    public static final C2MonitorAction ON_PAUSE;
    public static final C2MonitorAction ON_RESUME;
    public static final C2MonitorAction ON_START;
    public static final C2MonitorAction ON_STOP;
    public static final C2MonitorAction ON_VIEW_CREATED;
    public static final C2MonitorAction ON_VISIBILITY_CHANGED;
    public final String value;

    public static EnumEntries<C2MonitorAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static C2MonitorAction[] values() {
        return (C2MonitorAction[]) $VALUES.clone();
    }

    static {
        C2MonitorAction c2MonitorAction = new C2MonitorAction("BEFORE_INITIALIZE", 0, "before_initialize");
        BEFORE_INITIALIZE = c2MonitorAction;
        C2MonitorAction c2MonitorAction2 = new C2MonitorAction("INITIALIZE", 1, "initialize");
        INITIALIZE = c2MonitorAction2;
        C2MonitorAction c2MonitorAction3 = new C2MonitorAction("ON_CREATE", 2, "on_create");
        ON_CREATE = c2MonitorAction3;
        C2MonitorAction c2MonitorAction4 = new C2MonitorAction("ON_CREATE_VIEW", 3, "on_create_view");
        ON_CREATE_VIEW = c2MonitorAction4;
        C2MonitorAction c2MonitorAction5 = new C2MonitorAction("INIT_FEED", 4, "init_feed");
        INIT_FEED = c2MonitorAction5;
        C2MonitorAction c2MonitorAction6 = new C2MonitorAction("ON_VIEW_CREATED", 5, "on_view_created");
        ON_VIEW_CREATED = c2MonitorAction6;
        C2MonitorAction c2MonitorAction7 = new C2MonitorAction("ON_START", 6, "on_start");
        ON_START = c2MonitorAction7;
        C2MonitorAction c2MonitorAction8 = new C2MonitorAction("ON_RESUME", 7, "on_resume");
        ON_RESUME = c2MonitorAction8;
        C2MonitorAction c2MonitorAction9 = new C2MonitorAction("ON_PAUSE", 8, "on_pause");
        ON_PAUSE = c2MonitorAction9;
        C2MonitorAction c2MonitorAction10 = new C2MonitorAction("ON_STOP", 9, "on_stop");
        ON_STOP = c2MonitorAction10;
        C2MonitorAction c2MonitorAction11 = new C2MonitorAction("ON_DESTROY_VIEW", 10, "on_destroy_view");
        ON_DESTROY_VIEW = c2MonitorAction11;
        C2MonitorAction c2MonitorAction12 = new C2MonitorAction("ON_DESTROY", 11, "on_destroy");
        ON_DESTROY = c2MonitorAction12;
        C2MonitorAction c2MonitorAction13 = new C2MonitorAction("ON_VISIBILITY_CHANGED", 12, "on_visibility_changed");
        ON_VISIBILITY_CHANGED = c2MonitorAction13;
        C2MonitorAction[] c2MonitorActionArr = {c2MonitorAction, c2MonitorAction2, c2MonitorAction3, c2MonitorAction4, c2MonitorAction5, c2MonitorAction6, c2MonitorAction7, c2MonitorAction8, c2MonitorAction9, c2MonitorAction10, c2MonitorAction11, c2MonitorAction12, c2MonitorAction13};
        $VALUES = c2MonitorActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2MonitorActionArr);
    }

    public static C2MonitorAction valueOf(String str) {
        return (C2MonitorAction) Enum.valueOf(C2MonitorAction.class, str);
    }

    public C2MonitorAction(String str, int i, String str2) {
        this.value = str2;
    }
}
