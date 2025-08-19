package com.ss.android.ugc.aweme.search.common.result;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class RefreshTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshTrigger[] $VALUES;
    public static final RefreshTrigger CorrectInfoClick;
    public static final RefreshTrigger RefreshErrorBtnClick;
    public static final RefreshTrigger RefreshOthers;
    public static final RefreshTrigger SearchBtnClick;
    public static final RefreshTrigger SearchPullRefresh;

    public static EnumEntries<RefreshTrigger> getEntries() {
        return $ENTRIES;
    }

    public static RefreshTrigger[] values() {
        return (RefreshTrigger[]) $VALUES.clone();
    }

    static {
        RefreshTrigger refreshTrigger = new RefreshTrigger("RefreshErrorBtnClick", 0);
        RefreshErrorBtnClick = refreshTrigger;
        RefreshTrigger refreshTrigger2 = new RefreshTrigger("SearchBtnClick", 1);
        SearchBtnClick = refreshTrigger2;
        RefreshTrigger refreshTrigger3 = new RefreshTrigger("CorrectInfoClick", 2);
        CorrectInfoClick = refreshTrigger3;
        RefreshTrigger refreshTrigger4 = new RefreshTrigger("SearchPullRefresh", 3);
        SearchPullRefresh = refreshTrigger4;
        RefreshTrigger refreshTrigger5 = new RefreshTrigger("RefreshOthers", 4);
        RefreshOthers = refreshTrigger5;
        RefreshTrigger[] refreshTriggerArr = {refreshTrigger, refreshTrigger2, refreshTrigger3, refreshTrigger4, refreshTrigger5};
        $VALUES = refreshTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTriggerArr);
    }

    public static RefreshTrigger valueOf(String str) {
        return (RefreshTrigger) Enum.valueOf(RefreshTrigger.class, str);
    }

    public RefreshTrigger(String str, int i) {
    }
}
