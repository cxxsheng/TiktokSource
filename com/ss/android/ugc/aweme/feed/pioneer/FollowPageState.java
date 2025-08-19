package com.ss.android.ugc.aweme.feed.pioneer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class FollowPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowPageState[] $VALUES;
    public static final FollowPageState ON_CREATE;
    public static final FollowPageState ON_DESTROY;
    public static final FollowPageState ON_DESTROY_VIEW;
    public static final FollowPageState ON_HANDLE_PAGE_RESUME;
    public static final FollowPageState ON_HANDLE_PAGE_STOP;
    public static final FollowPageState ON_HANDLE_PAUSE_P;
    public static final FollowPageState ON_HANDLE_RESUME_P;
    public static final FollowPageState ON_PAUSE;
    public static final FollowPageState ON_RESUME;
    public static final FollowPageState ON_STOP;
    public static final FollowPageState ON_VIEW_CREATED;
    public static final FollowPageState USER_VISIBLE_HINT;

    public static EnumEntries<FollowPageState> getEntries() {
        return $ENTRIES;
    }

    public static FollowPageState[] values() {
        return (FollowPageState[]) $VALUES.clone();
    }

    static {
        FollowPageState followPageState = new FollowPageState("ON_CREATE", 0);
        ON_CREATE = followPageState;
        FollowPageState followPageState2 = new FollowPageState("ON_VIEW_CREATED", 1);
        ON_VIEW_CREATED = followPageState2;
        FollowPageState followPageState3 = new FollowPageState("ON_DESTROY", 2);
        ON_DESTROY = followPageState3;
        FollowPageState followPageState4 = new FollowPageState("ON_PAUSE", 3);
        ON_PAUSE = followPageState4;
        FollowPageState followPageState5 = new FollowPageState("ON_STOP", 4);
        ON_STOP = followPageState5;
        FollowPageState followPageState6 = new FollowPageState("ON_RESUME", 5);
        ON_RESUME = followPageState6;
        FollowPageState followPageState7 = new FollowPageState("USER_VISIBLE_HINT", 6);
        USER_VISIBLE_HINT = followPageState7;
        FollowPageState followPageState8 = new FollowPageState("ON_HANDLE_PAGE_RESUME", 7);
        ON_HANDLE_PAGE_RESUME = followPageState8;
        FollowPageState followPageState9 = new FollowPageState("ON_HANDLE_PAGE_STOP", 8);
        ON_HANDLE_PAGE_STOP = followPageState9;
        FollowPageState followPageState10 = new FollowPageState("ON_HANDLE_RESUME_P", 9);
        ON_HANDLE_RESUME_P = followPageState10;
        FollowPageState followPageState11 = new FollowPageState("ON_HANDLE_PAUSE_P", 10);
        ON_HANDLE_PAUSE_P = followPageState11;
        FollowPageState followPageState12 = new FollowPageState("ON_DESTROY_VIEW", 11);
        ON_DESTROY_VIEW = followPageState12;
        FollowPageState[] followPageStateArr = {followPageState, followPageState2, followPageState3, followPageState4, followPageState5, followPageState6, followPageState7, followPageState8, followPageState9, followPageState10, followPageState11, followPageState12};
        $VALUES = followPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followPageStateArr);
    }

    public static FollowPageState valueOf(String str) {
        return (FollowPageState) Enum.valueOf(FollowPageState.class, str);
    }

    public FollowPageState(String str, int i) {
    }
}
