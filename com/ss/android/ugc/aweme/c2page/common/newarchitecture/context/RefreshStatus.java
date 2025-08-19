package com.ss.android.ugc.aweme.c2page.common.newarchitecture.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class RefreshStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshStatus[] $VALUES;
    public static final RefreshStatus RefreshFailed;
    public static final RefreshStatus RefreshFinish;
    public static final RefreshStatus RefreshSuccess;
    public static final RefreshStatus Refreshing;

    public static EnumEntries<RefreshStatus> getEntries() {
        return $ENTRIES;
    }

    public static RefreshStatus[] values() {
        return (RefreshStatus[]) $VALUES.clone();
    }

    static {
        RefreshStatus refreshStatus = new RefreshStatus("Refreshing", 0);
        Refreshing = refreshStatus;
        RefreshStatus refreshStatus2 = new RefreshStatus("RefreshFinish", 1);
        RefreshFinish = refreshStatus2;
        RefreshStatus refreshStatus3 = new RefreshStatus("RefreshSuccess", 2);
        RefreshSuccess = refreshStatus3;
        RefreshStatus refreshStatus4 = new RefreshStatus("RefreshFailed", 3);
        RefreshFailed = refreshStatus4;
        RefreshStatus[] refreshStatusArr = {refreshStatus, refreshStatus2, refreshStatus3, refreshStatus4};
        $VALUES = refreshStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshStatusArr);
    }

    public static RefreshStatus valueOf(String str) {
        return (RefreshStatus) Enum.valueOf(RefreshStatus.class, str);
    }

    public RefreshStatus(String str, int i) {
    }
}
