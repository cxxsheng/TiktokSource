package com.ss.android.ugc.aweme.tools.external.recentdelete.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RecentDeleteManagementMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecentDeleteManagementMode[] $VALUES;
    public static final RecentDeleteManagementMode MANAGE;
    public static final RecentDeleteManagementMode PREVIEW;
    public final int mode;

    public static EnumEntries<RecentDeleteManagementMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static RecentDeleteManagementMode[] values() {
        return (RecentDeleteManagementMode[]) $VALUES.clone();
    }

    static {
        RecentDeleteManagementMode recentDeleteManagementMode = new RecentDeleteManagementMode("PREVIEW", 0, 0);
        PREVIEW = recentDeleteManagementMode;
        RecentDeleteManagementMode recentDeleteManagementMode2 = new RecentDeleteManagementMode("MANAGE", 1, 1);
        MANAGE = recentDeleteManagementMode2;
        RecentDeleteManagementMode[] recentDeleteManagementModeArr = {recentDeleteManagementMode, recentDeleteManagementMode2};
        $VALUES = recentDeleteManagementModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recentDeleteManagementModeArr);
    }

    public static RecentDeleteManagementMode valueOf(String str) {
        return (RecentDeleteManagementMode) Enum.valueOf(RecentDeleteManagementMode.class, str);
    }

    public RecentDeleteManagementMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
