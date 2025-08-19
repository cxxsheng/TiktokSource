package com.ss.android.ugc.aweme.localize.service.tabledefine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SyncMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncMode[] $VALUES;
    public static final SyncMode Mix;
    public static final SyncMode Single;

    public static EnumEntries<SyncMode> getEntries() {
        return $ENTRIES;
    }

    public final boolean isSingleMode() {
        if (this == Single) {
            return true;
        }
        return false;
    }

    public static SyncMode[] values() {
        return (SyncMode[]) $VALUES.clone();
    }

    static {
        SyncMode syncMode = new SyncMode("Single", 0);
        Single = syncMode;
        SyncMode syncMode2 = new SyncMode("Mix", 1);
        Mix = syncMode2;
        SyncMode[] syncModeArr = {syncMode, syncMode2};
        $VALUES = syncModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncModeArr);
    }

    public static SyncMode valueOf(String str) {
        return (SyncMode) Enum.valueOf(SyncMode.class, str);
    }

    public SyncMode(String str, int i) {
    }
}
