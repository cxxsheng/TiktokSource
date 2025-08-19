package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PendingVideoState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendingVideoState[] $VALUES;
    public static final PendingVideoState Deleting;
    public static final PendingVideoState Pending;

    public static EnumEntries<PendingVideoState> getEntries() {
        return $ENTRIES;
    }

    public static PendingVideoState[] values() {
        return (PendingVideoState[]) $VALUES.clone();
    }

    static {
        PendingVideoState pendingVideoState = new PendingVideoState("Pending", 0);
        Pending = pendingVideoState;
        PendingVideoState pendingVideoState2 = new PendingVideoState("Deleting", 1);
        Deleting = pendingVideoState2;
        PendingVideoState[] pendingVideoStateArr = {pendingVideoState, pendingVideoState2};
        $VALUES = pendingVideoStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendingVideoStateArr);
    }

    public static PendingVideoState valueOf(String str) {
        return (PendingVideoState) Enum.valueOf(PendingVideoState.class, str);
    }

    public PendingVideoState(String str, int i) {
    }
}
