package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class C2CardMonitorAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2CardMonitorAction[] $VALUES;
    public static final C2CardMonitorAction BIND_DATA;
    public static final C2CardMonitorAction COVER_LOAD_FAIL;
    public static final C2CardMonitorAction COVER_LOAD_START;
    public static final C2CardMonitorAction COVER_LOAD_SUCCESS;
    public static final C2CardMonitorAction ON_CREATE_VIEW;
    public static final C2CardMonitorAction ON_VIEW_ATTACHED;
    public static final C2CardMonitorAction ON_VIEW_CREATED;
    public static final C2CardMonitorAction ON_VIEW_DETACHED;
    public static final C2CardMonitorAction ON_VIEW_RECYCLED;
    public final String value;

    public static EnumEntries<C2CardMonitorAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static C2CardMonitorAction[] values() {
        return (C2CardMonitorAction[]) $VALUES.clone();
    }

    static {
        C2CardMonitorAction c2CardMonitorAction = new C2CardMonitorAction("ON_CREATE_VIEW", 0, "card_create_view");
        ON_CREATE_VIEW = c2CardMonitorAction;
        C2CardMonitorAction c2CardMonitorAction2 = new C2CardMonitorAction("ON_VIEW_CREATED", 1, "card_view_created");
        ON_VIEW_CREATED = c2CardMonitorAction2;
        C2CardMonitorAction c2CardMonitorAction3 = new C2CardMonitorAction("ON_VIEW_ATTACHED", 2, "card_view_attached");
        ON_VIEW_ATTACHED = c2CardMonitorAction3;
        C2CardMonitorAction c2CardMonitorAction4 = new C2CardMonitorAction("BIND_DATA", 3, "card_bind_data");
        BIND_DATA = c2CardMonitorAction4;
        C2CardMonitorAction c2CardMonitorAction5 = new C2CardMonitorAction("COVER_LOAD_START", 4, "cover_load_start");
        COVER_LOAD_START = c2CardMonitorAction5;
        C2CardMonitorAction c2CardMonitorAction6 = new C2CardMonitorAction("COVER_LOAD_SUCCESS", 5, "cover_load_success");
        COVER_LOAD_SUCCESS = c2CardMonitorAction6;
        C2CardMonitorAction c2CardMonitorAction7 = new C2CardMonitorAction("COVER_LOAD_FAIL", 6, "cover_load_fail");
        COVER_LOAD_FAIL = c2CardMonitorAction7;
        C2CardMonitorAction c2CardMonitorAction8 = new C2CardMonitorAction("ON_VIEW_DETACHED", 7, "card_view_detached");
        ON_VIEW_DETACHED = c2CardMonitorAction8;
        C2CardMonitorAction c2CardMonitorAction9 = new C2CardMonitorAction("ON_VIEW_RECYCLED", 8, "card_view_recycled");
        ON_VIEW_RECYCLED = c2CardMonitorAction9;
        C2CardMonitorAction[] c2CardMonitorActionArr = {c2CardMonitorAction, c2CardMonitorAction2, c2CardMonitorAction3, c2CardMonitorAction4, c2CardMonitorAction5, c2CardMonitorAction6, c2CardMonitorAction7, c2CardMonitorAction8, c2CardMonitorAction9};
        $VALUES = c2CardMonitorActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2CardMonitorActionArr);
    }

    public static C2CardMonitorAction valueOf(String str) {
        return (C2CardMonitorAction) Enum.valueOf(C2CardMonitorAction.class, str);
    }

    public C2CardMonitorAction(String str, int i, String str2) {
        this.value = str2;
    }
}
