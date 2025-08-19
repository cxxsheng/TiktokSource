package com.ss.android.ugc.aweme.feed.utils.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveExternalState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveExternalState[] $VALUES;
    public static final LiveExternalState BUSY;
    public static final LiveExternalState IDLE;

    public static EnumEntries<LiveExternalState> getEntries() {
        return $ENTRIES;
    }

    public static LiveExternalState[] values() {
        return (LiveExternalState[]) $VALUES.clone();
    }

    static {
        LiveExternalState liveExternalState = new LiveExternalState("IDLE", 0);
        IDLE = liveExternalState;
        LiveExternalState liveExternalState2 = new LiveExternalState("BUSY", 1);
        BUSY = liveExternalState2;
        LiveExternalState[] liveExternalStateArr = {liveExternalState, liveExternalState2};
        $VALUES = liveExternalStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveExternalStateArr);
    }

    public static LiveExternalState valueOf(String str) {
        return (LiveExternalState) Enum.valueOf(LiveExternalState.class, str);
    }

    public LiveExternalState(String str, int i) {
    }
}
