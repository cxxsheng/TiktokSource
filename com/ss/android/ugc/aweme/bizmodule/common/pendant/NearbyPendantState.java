package com.ss.android.ugc.aweme.bizmodule.common.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyPendantState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyPendantState[] $VALUES;
    public static final NearbyPendantState CLOSED;
    public static final NearbyPendantState HIDE_EXPAND;
    public static final NearbyPendantState HIDE_FOLD;
    public static final NearbyPendantState SHOW_EXPAND;
    public static final NearbyPendantState SHOW_FOLD;
    public static final NearbyPendantState UNDEFINED;

    public static EnumEntries<NearbyPendantState> getEntries() {
        return $ENTRIES;
    }

    public static NearbyPendantState[] values() {
        return (NearbyPendantState[]) $VALUES.clone();
    }

    static {
        NearbyPendantState nearbyPendantState = new NearbyPendantState("UNDEFINED", 0);
        UNDEFINED = nearbyPendantState;
        NearbyPendantState nearbyPendantState2 = new NearbyPendantState("SHOW_EXPAND", 1);
        SHOW_EXPAND = nearbyPendantState2;
        NearbyPendantState nearbyPendantState3 = new NearbyPendantState("SHOW_FOLD", 2);
        SHOW_FOLD = nearbyPendantState3;
        NearbyPendantState nearbyPendantState4 = new NearbyPendantState("HIDE_EXPAND", 3);
        HIDE_EXPAND = nearbyPendantState4;
        NearbyPendantState nearbyPendantState5 = new NearbyPendantState("HIDE_FOLD", 4);
        HIDE_FOLD = nearbyPendantState5;
        NearbyPendantState nearbyPendantState6 = new NearbyPendantState("CLOSED", 5);
        CLOSED = nearbyPendantState6;
        NearbyPendantState[] nearbyPendantStateArr = {nearbyPendantState, nearbyPendantState2, nearbyPendantState3, nearbyPendantState4, nearbyPendantState5, nearbyPendantState6};
        $VALUES = nearbyPendantStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyPendantStateArr);
    }

    public static NearbyPendantState valueOf(String str) {
        return (NearbyPendantState) Enum.valueOf(NearbyPendantState.class, str);
    }

    public NearbyPendantState(String str, int i) {
    }
}
