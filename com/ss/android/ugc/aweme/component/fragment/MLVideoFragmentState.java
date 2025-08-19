package com.ss.android.ugc.aweme.component.fragment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MLVideoFragmentState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MLVideoFragmentState[] $VALUES;
    public static final MLVideoFragmentState ON_ACTIVITY_CREATED;
    public static final MLVideoFragmentState ON_AFTER_SELECTED_AWEME;
    public static final MLVideoFragmentState ON_ATTACH;
    public static final MLVideoFragmentState ON_BEFORE_CREATE_VIEW;
    public static final MLVideoFragmentState ON_BEFORE_SELECTED_AWEME;
    public static final MLVideoFragmentState ON_CONFIGURATION_CHANGED;
    public static final MLVideoFragmentState ON_CREATE;
    public static final MLVideoFragmentState ON_DESTROY;
    public static final MLVideoFragmentState ON_DESTROY_VIEW;
    public static final MLVideoFragmentState ON_DETACH;
    public static final MLVideoFragmentState ON_LIST_LOAD_FAILED;
    public static final MLVideoFragmentState ON_LIST_LOAD_SUCCESS;
    public static final MLVideoFragmentState ON_META_LOAD_FAILED;
    public static final MLVideoFragmentState ON_META_LOAD_SUCCESS;
    public static final MLVideoFragmentState ON_MULTI_WINDOW_MODE_CHANGED;
    public static final MLVideoFragmentState ON_PAGE_LOAD_FAILED;
    public static final MLVideoFragmentState ON_PAGE_LOAD_SUCCESS;
    public static final MLVideoFragmentState ON_PAUSE;
    public static final MLVideoFragmentState ON_RESUME;
    public static final MLVideoFragmentState ON_SELECTED_AWEME;
    public static final MLVideoFragmentState ON_START;
    public static final MLVideoFragmentState ON_STOP;
    public static final MLVideoFragmentState ON_USER_VISIBLE_HINT_COMPAT;
    public static final MLVideoFragmentState ON_VIDEO_PLAY_FAILED;
    public static final MLVideoFragmentState ON_VIDEO_PLAY_SUCCESS;
    public static final MLVideoFragmentState ON_VIEW_CREATED;
    public static final MLVideoFragmentState ON_VIEW_STATE_RESTORED;

    public static EnumEntries<MLVideoFragmentState> getEntries() {
        return $ENTRIES;
    }

    public static MLVideoFragmentState[] values() {
        return (MLVideoFragmentState[]) $VALUES.clone();
    }

    static {
        MLVideoFragmentState mLVideoFragmentState = new MLVideoFragmentState("ON_CREATE", 0);
        ON_CREATE = mLVideoFragmentState;
        MLVideoFragmentState mLVideoFragmentState2 = new MLVideoFragmentState("ON_START", 1);
        ON_START = mLVideoFragmentState2;
        MLVideoFragmentState mLVideoFragmentState3 = new MLVideoFragmentState("ON_RESUME", 2);
        ON_RESUME = mLVideoFragmentState3;
        MLVideoFragmentState mLVideoFragmentState4 = new MLVideoFragmentState("ON_PAUSE", 3);
        ON_PAUSE = mLVideoFragmentState4;
        MLVideoFragmentState mLVideoFragmentState5 = new MLVideoFragmentState("ON_STOP", 4);
        ON_STOP = mLVideoFragmentState5;
        MLVideoFragmentState mLVideoFragmentState6 = new MLVideoFragmentState("ON_DESTROY", 5);
        ON_DESTROY = mLVideoFragmentState6;
        MLVideoFragmentState mLVideoFragmentState7 = new MLVideoFragmentState("ON_ATTACH", 6);
        ON_ATTACH = mLVideoFragmentState7;
        MLVideoFragmentState mLVideoFragmentState8 = new MLVideoFragmentState("ON_DETACH", 7);
        ON_DETACH = mLVideoFragmentState8;
        MLVideoFragmentState mLVideoFragmentState9 = new MLVideoFragmentState("ON_BEFORE_CREATE_VIEW", 8);
        ON_BEFORE_CREATE_VIEW = mLVideoFragmentState9;
        MLVideoFragmentState mLVideoFragmentState10 = new MLVideoFragmentState("ON_VIEW_CREATED", 9);
        ON_VIEW_CREATED = mLVideoFragmentState10;
        MLVideoFragmentState mLVideoFragmentState11 = new MLVideoFragmentState("ON_DESTROY_VIEW", 10);
        ON_DESTROY_VIEW = mLVideoFragmentState11;
        MLVideoFragmentState mLVideoFragmentState12 = new MLVideoFragmentState("ON_VIEW_STATE_RESTORED", 11);
        ON_VIEW_STATE_RESTORED = mLVideoFragmentState12;
        MLVideoFragmentState mLVideoFragmentState13 = new MLVideoFragmentState("ON_USER_VISIBLE_HINT_COMPAT", 12);
        ON_USER_VISIBLE_HINT_COMPAT = mLVideoFragmentState13;
        MLVideoFragmentState mLVideoFragmentState14 = new MLVideoFragmentState("ON_ACTIVITY_CREATED", 13);
        ON_ACTIVITY_CREATED = mLVideoFragmentState14;
        MLVideoFragmentState mLVideoFragmentState15 = new MLVideoFragmentState("ON_MULTI_WINDOW_MODE_CHANGED", 14);
        ON_MULTI_WINDOW_MODE_CHANGED = mLVideoFragmentState15;
        MLVideoFragmentState mLVideoFragmentState16 = new MLVideoFragmentState("ON_CONFIGURATION_CHANGED", 15);
        ON_CONFIGURATION_CHANGED = mLVideoFragmentState16;
        MLVideoFragmentState mLVideoFragmentState17 = new MLVideoFragmentState("ON_BEFORE_SELECTED_AWEME", 16);
        ON_BEFORE_SELECTED_AWEME = mLVideoFragmentState17;
        MLVideoFragmentState mLVideoFragmentState18 = new MLVideoFragmentState("ON_SELECTED_AWEME", 17);
        ON_SELECTED_AWEME = mLVideoFragmentState18;
        MLVideoFragmentState mLVideoFragmentState19 = new MLVideoFragmentState("ON_AFTER_SELECTED_AWEME", 18);
        ON_AFTER_SELECTED_AWEME = mLVideoFragmentState19;
        MLVideoFragmentState mLVideoFragmentState20 = new MLVideoFragmentState("ON_PAGE_LOAD_SUCCESS", 19);
        ON_PAGE_LOAD_SUCCESS = mLVideoFragmentState20;
        MLVideoFragmentState mLVideoFragmentState21 = new MLVideoFragmentState("ON_PAGE_LOAD_FAILED", 20);
        ON_PAGE_LOAD_FAILED = mLVideoFragmentState21;
        MLVideoFragmentState mLVideoFragmentState22 = new MLVideoFragmentState("ON_LIST_LOAD_SUCCESS", 21);
        ON_LIST_LOAD_SUCCESS = mLVideoFragmentState22;
        MLVideoFragmentState mLVideoFragmentState23 = new MLVideoFragmentState("ON_LIST_LOAD_FAILED", 22);
        ON_LIST_LOAD_FAILED = mLVideoFragmentState23;
        MLVideoFragmentState mLVideoFragmentState24 = new MLVideoFragmentState("ON_META_LOAD_SUCCESS", 23);
        ON_META_LOAD_SUCCESS = mLVideoFragmentState24;
        MLVideoFragmentState mLVideoFragmentState25 = new MLVideoFragmentState("ON_META_LOAD_FAILED", 24);
        ON_META_LOAD_FAILED = mLVideoFragmentState25;
        MLVideoFragmentState mLVideoFragmentState26 = new MLVideoFragmentState("ON_VIDEO_PLAY_SUCCESS", 25);
        ON_VIDEO_PLAY_SUCCESS = mLVideoFragmentState26;
        MLVideoFragmentState mLVideoFragmentState27 = new MLVideoFragmentState("ON_VIDEO_PLAY_FAILED", 26);
        ON_VIDEO_PLAY_FAILED = mLVideoFragmentState27;
        MLVideoFragmentState[] mLVideoFragmentStateArr = {mLVideoFragmentState, mLVideoFragmentState2, mLVideoFragmentState3, mLVideoFragmentState4, mLVideoFragmentState5, mLVideoFragmentState6, mLVideoFragmentState7, mLVideoFragmentState8, mLVideoFragmentState9, mLVideoFragmentState10, mLVideoFragmentState11, mLVideoFragmentState12, mLVideoFragmentState13, mLVideoFragmentState14, mLVideoFragmentState15, mLVideoFragmentState16, mLVideoFragmentState17, mLVideoFragmentState18, mLVideoFragmentState19, mLVideoFragmentState20, mLVideoFragmentState21, mLVideoFragmentState22, mLVideoFragmentState23, mLVideoFragmentState24, mLVideoFragmentState25, mLVideoFragmentState26, mLVideoFragmentState27};
        $VALUES = mLVideoFragmentStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mLVideoFragmentStateArr);
    }

    public static MLVideoFragmentState valueOf(String str) {
        return (MLVideoFragmentState) Enum.valueOf(MLVideoFragmentState.class, str);
    }

    public MLVideoFragmentState(String str, int i) {
    }
}
