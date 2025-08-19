package com.bytedance.gamecp.cloudgame_impl.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XPlaySyncState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XPlaySyncState[] $VALUES;
    public static final XPlaySyncState BOOT;
    public static final XPlaySyncState RESTART;

    public static EnumEntries<XPlaySyncState> getEntries() {
        return $ENTRIES;
    }

    public static XPlaySyncState[] values() {
        return (XPlaySyncState[]) $VALUES.clone();
    }

    static {
        XPlaySyncState xPlaySyncState = new XPlaySyncState("BOOT", 0);
        BOOT = xPlaySyncState;
        XPlaySyncState xPlaySyncState2 = new XPlaySyncState("RESTART", 1);
        RESTART = xPlaySyncState2;
        XPlaySyncState[] xPlaySyncStateArr = {xPlaySyncState, xPlaySyncState2};
        $VALUES = xPlaySyncStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xPlaySyncStateArr);
    }

    public static XPlaySyncState valueOf(String str) {
        return (XPlaySyncState) Enum.valueOf(XPlaySyncState.class, str);
    }

    public XPlaySyncState(String str, int i) {
    }
}
