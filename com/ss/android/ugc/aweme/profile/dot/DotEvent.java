package com.ss.android.ugc.aweme.profile.dot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class DotEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DotEvent[] $VALUES;
    public static final DotEvent ACCOUNT_LOGIN;
    public static final DotEvent ACCOUNT_LOGOUT;
    public static final DotEvent ACCOUNT_SWITCH;
    public static final DotEvent MF_ON_DESTROY_VIEW;
    public static final DotEvent MF_ON_RESUME;
    public static final DotEvent MF_ON_RESUME_DELAYED;
    public static final DotEvent NODE_DESTROY;
    public static final DotEvent NODE_INIT;
    public static final DotEvent ON_APP_BACKGROUND;
    public static final DotEvent ON_APP_FOREGROUND;
    public static final DotEvent ON_CONFIGURATION_CHANGED;
    public static final DotEvent ON_MY_PROFILE_PAGE_VISIBLE;
    public static final DotEvent ON_MY_PROFILE_PAGE_YELLOW_POINT;
    public static final DotEvent ON_SLIDE_SETTING_PAGE_BACK_MAIN_PAGE;
    public static final DotEvent ON_SLIDE_SETTING_PAGE_ON_RESUME;
    public static final DotEvent ON_SLIDE_SETTING_PAGE_ON_START;
    public static final DotEvent USER_UPDATE;
    public Object data;

    public DotEvent() {
        throw null;
    }

    public static EnumEntries<DotEvent> getEntries() {
        return $ENTRIES;
    }

    public final Object getData() {
        return this.data;
    }

    public static DotEvent[] values() {
        return (DotEvent[]) $VALUES.clone();
    }

    static {
        DotEvent dotEvent = new DotEvent("NODE_INIT", 0, null, 1, null);
        NODE_INIT = dotEvent;
        DotEvent dotEvent2 = new DotEvent("ACCOUNT_SWITCH", 1, null, 1, null);
        ACCOUNT_SWITCH = dotEvent2;
        DotEvent dotEvent3 = new DotEvent("ACCOUNT_LOGIN", 2, null, 1, null);
        ACCOUNT_LOGIN = dotEvent3;
        DotEvent dotEvent4 = new DotEvent("ACCOUNT_LOGOUT", 3, null, 1, null);
        ACCOUNT_LOGOUT = dotEvent4;
        DotEvent dotEvent5 = new DotEvent("USER_UPDATE", 4, null, 1, null);
        USER_UPDATE = dotEvent5;
        DotEvent dotEvent6 = new DotEvent("MF_ON_DESTROY_VIEW", 5, null, 1, null);
        MF_ON_DESTROY_VIEW = dotEvent6;
        DotEvent dotEvent7 = new DotEvent("MF_ON_RESUME", 6, null, 1, null);
        MF_ON_RESUME = dotEvent7;
        DotEvent dotEvent8 = new DotEvent("MF_ON_RESUME_DELAYED", 7, null, 1, null);
        MF_ON_RESUME_DELAYED = dotEvent8;
        DotEvent dotEvent9 = new DotEvent("ON_APP_FOREGROUND", 8, null, 1, null);
        ON_APP_FOREGROUND = dotEvent9;
        DotEvent dotEvent10 = new DotEvent("ON_APP_BACKGROUND", 9, null, 1, null);
        ON_APP_BACKGROUND = dotEvent10;
        DotEvent dotEvent11 = new DotEvent("ON_CONFIGURATION_CHANGED", 10, null, 1, null);
        ON_CONFIGURATION_CHANGED = dotEvent11;
        DotEvent dotEvent12 = new DotEvent("ON_MY_PROFILE_PAGE_VISIBLE", 11, null, 1, null);
        ON_MY_PROFILE_PAGE_VISIBLE = dotEvent12;
        DotEvent dotEvent13 = new DotEvent("ON_SLIDE_SETTING_PAGE_ON_START", 12, null, 1, null);
        ON_SLIDE_SETTING_PAGE_ON_START = dotEvent13;
        DotEvent dotEvent14 = new DotEvent("ON_SLIDE_SETTING_PAGE_ON_RESUME", 13, null, 1, null);
        ON_SLIDE_SETTING_PAGE_ON_RESUME = dotEvent14;
        DotEvent dotEvent15 = new DotEvent("ON_SLIDE_SETTING_PAGE_BACK_MAIN_PAGE", 14, null, 1, null);
        ON_SLIDE_SETTING_PAGE_BACK_MAIN_PAGE = dotEvent15;
        DotEvent dotEvent16 = new DotEvent("ON_MY_PROFILE_PAGE_YELLOW_POINT", 15, null, 1, null);
        ON_MY_PROFILE_PAGE_YELLOW_POINT = dotEvent16;
        DotEvent dotEvent17 = new DotEvent("NODE_DESTROY", 16, null, 1, null);
        NODE_DESTROY = dotEvent17;
        DotEvent[] dotEventArr = {dotEvent, dotEvent2, dotEvent3, dotEvent4, dotEvent5, dotEvent6, dotEvent7, dotEvent8, dotEvent9, dotEvent10, dotEvent11, dotEvent12, dotEvent13, dotEvent14, dotEvent15, dotEvent16, dotEvent17};
        $VALUES = dotEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dotEventArr);
    }

    public final DotEvent setData(Object obj) {
        this.data = obj;
        return this;
    }

    /* renamed from: setData, reason: collision with other method in class */
    public final void m948setData(Object obj) {
        this.data = obj;
    }

    public static DotEvent valueOf(String str) {
        return (DotEvent) Enum.valueOf(DotEvent.class, str);
    }

    public DotEvent(String str, int i, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this.data = (i2 & 1) != 0 ? null : obj;
    }
}
