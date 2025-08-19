package com.ss.android.ugc.aweme.feed.plato.core.components;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FeedState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedState[] $VALUES;
    public static final FeedState HANDLE_PAUSE;
    public static final FeedState HANDLE_RESUME;
    public static final FeedState HANDLE_SINGLE_CLICK;
    public static final FeedState NULL;
    public static final FeedState ON_ACTIVITY_CREATED;
    public static final FeedState ON_ATTACH;
    public static final FeedState ON_CONFIGURATION_CHANGED;
    public static final FeedState ON_CREATE;
    public static final FeedState ON_CREATE_VIEW;
    public static final FeedState ON_DESTROY;
    public static final FeedState ON_DESTROY_VIEW;
    public static final FeedState ON_DETACH;
    public static final FeedState ON_INTERNAL_EVENT;
    public static final FeedState ON_PAGE_SCROLLED;
    public static final FeedState ON_PAGE_SCROLL_STATE_CHANGE;
    public static final FeedState ON_PAGE_SELECTED;
    public static final FeedState ON_PAUSE;
    public static final FeedState ON_RESUME;
    public static final FeedState ON_SAVE_INSTANCE_STATE;
    public static final FeedState ON_START;
    public static final FeedState ON_STOP;
    public static final FeedState ON_VIEW_CREATED;
    public static final FeedState ON_VIEW_STATE_RESTORED;
    public static final FeedState STRING_STATE_NULL;

    public static EnumEntries<FeedState> getEntries() {
        return $ENTRIES;
    }

    public static FeedState[] values() {
        return (FeedState[]) $VALUES.clone();
    }

    static {
        FeedState feedState = new FeedState("ON_CREATE", 0);
        ON_CREATE = feedState;
        FeedState feedState2 = new FeedState("ON_START", 1);
        ON_START = feedState2;
        FeedState feedState3 = new FeedState("ON_RESUME", 2);
        ON_RESUME = feedState3;
        FeedState feedState4 = new FeedState("ON_PAUSE", 3);
        ON_PAUSE = feedState4;
        FeedState feedState5 = new FeedState("HANDLE_PAUSE", 4);
        HANDLE_PAUSE = feedState5;
        FeedState feedState6 = new FeedState("HANDLE_RESUME", 5);
        HANDLE_RESUME = feedState6;
        FeedState feedState7 = new FeedState("ON_STOP", 6);
        ON_STOP = feedState7;
        FeedState feedState8 = new FeedState("ON_DESTROY", 7);
        ON_DESTROY = feedState8;
        FeedState feedState9 = new FeedState("ON_ATTACH", 8);
        ON_ATTACH = feedState9;
        FeedState feedState10 = new FeedState("ON_DETACH", 9);
        ON_DETACH = feedState10;
        FeedState feedState11 = new FeedState("ON_CREATE_VIEW", 10);
        ON_CREATE_VIEW = feedState11;
        FeedState feedState12 = new FeedState("ON_VIEW_CREATED", 11);
        ON_VIEW_CREATED = feedState12;
        FeedState feedState13 = new FeedState("ON_DESTROY_VIEW", 12);
        ON_DESTROY_VIEW = feedState13;
        FeedState feedState14 = new FeedState("ON_SAVE_INSTANCE_STATE", 13);
        ON_SAVE_INSTANCE_STATE = feedState14;
        FeedState feedState15 = new FeedState("ON_VIEW_STATE_RESTORED", 14);
        ON_VIEW_STATE_RESTORED = feedState15;
        FeedState feedState16 = new FeedState("ON_ACTIVITY_CREATED", 15);
        ON_ACTIVITY_CREATED = feedState16;
        FeedState feedState17 = new FeedState("ON_INTERNAL_EVENT", 16);
        ON_INTERNAL_EVENT = feedState17;
        FeedState feedState18 = new FeedState("ON_CONFIGURATION_CHANGED", 17);
        ON_CONFIGURATION_CHANGED = feedState18;
        FeedState feedState19 = new FeedState("HANDLE_SINGLE_CLICK", 18);
        HANDLE_SINGLE_CLICK = feedState19;
        FeedState feedState20 = new FeedState("ON_PAGE_SELECTED", 19);
        ON_PAGE_SELECTED = feedState20;
        FeedState feedState21 = new FeedState("ON_PAGE_SCROLL_STATE_CHANGE", 20);
        ON_PAGE_SCROLL_STATE_CHANGE = feedState21;
        FeedState feedState22 = new FeedState("ON_PAGE_SCROLLED", 21);
        ON_PAGE_SCROLLED = feedState22;
        FeedState feedState23 = new FeedState("STRING_STATE_NULL", 22);
        STRING_STATE_NULL = feedState23;
        FeedState feedState24 = new FeedState("NULL", 23);
        NULL = feedState24;
        FeedState[] feedStateArr = {feedState, feedState2, feedState3, feedState4, feedState5, feedState6, feedState7, feedState8, feedState9, feedState10, feedState11, feedState12, feedState13, feedState14, feedState15, feedState16, feedState17, feedState18, feedState19, feedState20, feedState21, feedState22, feedState23, feedState24};
        $VALUES = feedStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedStateArr);
    }

    public static FeedState valueOf(String str) {
        return (FeedState) Enum.valueOf(FeedState.class, str);
    }

    public FeedState(String str, int i) {
    }
}
