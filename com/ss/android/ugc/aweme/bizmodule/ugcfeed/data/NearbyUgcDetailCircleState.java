package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class NearbyUgcDetailCircleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUgcDetailCircleState[] $VALUES;
    public static final NearbyUgcDetailCircleState A_STATE;
    public static final NearbyUgcDetailCircleState C_STATE;
    public static final NearbyUgcDetailCircleState INIT_STATE;
    public final String str;

    public static EnumEntries<NearbyUgcDetailCircleState> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static NearbyUgcDetailCircleState[] values() {
        return (NearbyUgcDetailCircleState[]) $VALUES.clone();
    }

    static {
        NearbyUgcDetailCircleState nearbyUgcDetailCircleState = new NearbyUgcDetailCircleState("INIT_STATE", 0, "init_state");
        INIT_STATE = nearbyUgcDetailCircleState;
        NearbyUgcDetailCircleState nearbyUgcDetailCircleState2 = new NearbyUgcDetailCircleState("C_STATE", 1, "c_state");
        C_STATE = nearbyUgcDetailCircleState2;
        NearbyUgcDetailCircleState nearbyUgcDetailCircleState3 = new NearbyUgcDetailCircleState("A_STATE", 2, "a_state");
        A_STATE = nearbyUgcDetailCircleState3;
        NearbyUgcDetailCircleState[] nearbyUgcDetailCircleStateArr = {nearbyUgcDetailCircleState, nearbyUgcDetailCircleState2, nearbyUgcDetailCircleState3};
        $VALUES = nearbyUgcDetailCircleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUgcDetailCircleStateArr);
    }

    public static NearbyUgcDetailCircleState valueOf(String str) {
        return (NearbyUgcDetailCircleState) Enum.valueOf(NearbyUgcDetailCircleState.class, str);
    }

    public NearbyUgcDetailCircleState(String str, int i, String str2) {
        this.str = str2;
    }
}
