package com.ss.android.ugc.aweme.localize.core.sync;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SyncQuantityMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncQuantityMode[] $VALUES;
    public static final SyncQuantityMode FULL;
    public static final SyncQuantityMode INCREASE;
    public static final SyncQuantityMode UNKNOWN;

    public static EnumEntries<SyncQuantityMode> getEntries() {
        return $ENTRIES;
    }

    public static SyncQuantityMode[] values() {
        return (SyncQuantityMode[]) $VALUES.clone();
    }

    static {
        SyncQuantityMode syncQuantityMode = new SyncQuantityMode("FULL", 0);
        FULL = syncQuantityMode;
        SyncQuantityMode syncQuantityMode2 = new SyncQuantityMode("INCREASE", 1);
        INCREASE = syncQuantityMode2;
        SyncQuantityMode syncQuantityMode3 = new SyncQuantityMode("UNKNOWN", 2);
        UNKNOWN = syncQuantityMode3;
        SyncQuantityMode[] syncQuantityModeArr = {syncQuantityMode, syncQuantityMode2, syncQuantityMode3};
        $VALUES = syncQuantityModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncQuantityModeArr);
    }

    public static SyncQuantityMode valueOf(String str) {
        return (SyncQuantityMode) Enum.valueOf(SyncQuantityMode.class, str);
    }

    public SyncQuantityMode(String str, int i) {
    }
}
