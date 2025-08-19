package com.ss.android.ugc.aweme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class RefreshTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshTrigger[] $VALUES;
    public static final RefreshTrigger AFTER_VCD_AUTHORIZE;
    public static final RefreshTrigger BY_AID_UI_OPT;
    public static final RefreshTrigger BY_FEED_BTN;
    public static final RefreshTrigger BY_FINISH_RECOMMEND_USER_CARD;
    public static final RefreshTrigger BY_LIVE_NOTICE;
    public static final RefreshTrigger BY_NAV;
    public static final RefreshTrigger BY_OTHER_GROUP;
    public static final RefreshTrigger BY_PULL_DOWN;
    public static final RefreshTrigger BY_PUSH;
    public static final RefreshTrigger BY_WIDGET;
    public static final RefreshTrigger DEFAULT;

    public static EnumEntries<RefreshTrigger> getEntries() {
        return $ENTRIES;
    }

    public static RefreshTrigger[] values() {
        return (RefreshTrigger[]) $VALUES.clone();
    }

    static {
        RefreshTrigger refreshTrigger = new RefreshTrigger("DEFAULT", 0);
        DEFAULT = refreshTrigger;
        RefreshTrigger refreshTrigger2 = new RefreshTrigger("BY_OTHER_GROUP", 1);
        BY_OTHER_GROUP = refreshTrigger2;
        RefreshTrigger refreshTrigger3 = new RefreshTrigger("AFTER_VCD_AUTHORIZE", 2);
        AFTER_VCD_AUTHORIZE = refreshTrigger3;
        RefreshTrigger refreshTrigger4 = new RefreshTrigger("BY_LIVE_NOTICE", 3);
        BY_LIVE_NOTICE = refreshTrigger4;
        RefreshTrigger refreshTrigger5 = new RefreshTrigger("BY_NAV", 4);
        BY_NAV = refreshTrigger5;
        RefreshTrigger refreshTrigger6 = new RefreshTrigger("BY_PULL_DOWN", 5);
        BY_PULL_DOWN = refreshTrigger6;
        RefreshTrigger refreshTrigger7 = new RefreshTrigger("BY_PUSH", 6);
        BY_PUSH = refreshTrigger7;
        RefreshTrigger refreshTrigger8 = new RefreshTrigger("BY_FINISH_RECOMMEND_USER_CARD", 7);
        BY_FINISH_RECOMMEND_USER_CARD = refreshTrigger8;
        RefreshTrigger refreshTrigger9 = new RefreshTrigger("BY_WIDGET", 8);
        BY_WIDGET = refreshTrigger9;
        RefreshTrigger refreshTrigger10 = new RefreshTrigger("BY_FEED_BTN", 9);
        BY_FEED_BTN = refreshTrigger10;
        RefreshTrigger refreshTrigger11 = new RefreshTrigger("BY_AID_UI_OPT", 10);
        BY_AID_UI_OPT = refreshTrigger11;
        RefreshTrigger[] refreshTriggerArr = {refreshTrigger, refreshTrigger2, refreshTrigger3, refreshTrigger4, refreshTrigger5, refreshTrigger6, refreshTrigger7, refreshTrigger8, refreshTrigger9, refreshTrigger10, refreshTrigger11};
        $VALUES = refreshTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTriggerArr);
    }

    public static RefreshTrigger valueOf(String str) {
        return (RefreshTrigger) Enum.valueOf(RefreshTrigger.class, str);
    }

    public RefreshTrigger(String str, int i) {
    }
}
