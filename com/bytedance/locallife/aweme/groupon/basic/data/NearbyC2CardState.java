package com.bytedance.locallife.aweme.groupon.basic.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyC2CardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyC2CardState[] $VALUES;
    public static final NearbyC2CardState BACKGROUND;
    public static final NearbyC2CardState DETACH;
    public static final NearbyC2CardState HANDLE_PAGE;
    public static final NearbyC2CardState INIT;
    public static final NearbyC2CardState ON_PAUSE;
    public static final NearbyC2CardState ON_RESUME;
    public static final NearbyC2CardState SCROLL;

    public static EnumEntries<NearbyC2CardState> getEntries() {
        return $ENTRIES;
    }

    public static NearbyC2CardState[] values() {
        return (NearbyC2CardState[]) $VALUES.clone();
    }

    static {
        NearbyC2CardState nearbyC2CardState = new NearbyC2CardState("INIT", 0);
        INIT = nearbyC2CardState;
        NearbyC2CardState nearbyC2CardState2 = new NearbyC2CardState("SCROLL", 1);
        SCROLL = nearbyC2CardState2;
        NearbyC2CardState nearbyC2CardState3 = new NearbyC2CardState("BACKGROUND", 2);
        BACKGROUND = nearbyC2CardState3;
        NearbyC2CardState nearbyC2CardState4 = new NearbyC2CardState("HANDLE_PAGE", 3);
        HANDLE_PAGE = nearbyC2CardState4;
        NearbyC2CardState nearbyC2CardState5 = new NearbyC2CardState("ON_PAUSE", 4);
        ON_PAUSE = nearbyC2CardState5;
        NearbyC2CardState nearbyC2CardState6 = new NearbyC2CardState("DETACH", 5);
        DETACH = nearbyC2CardState6;
        NearbyC2CardState nearbyC2CardState7 = new NearbyC2CardState("ON_RESUME", 6);
        ON_RESUME = nearbyC2CardState7;
        NearbyC2CardState[] nearbyC2CardStateArr = {nearbyC2CardState, nearbyC2CardState2, nearbyC2CardState3, nearbyC2CardState4, nearbyC2CardState5, nearbyC2CardState6, nearbyC2CardState7};
        $VALUES = nearbyC2CardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyC2CardStateArr);
    }

    public static NearbyC2CardState valueOf(String str) {
        return (NearbyC2CardState) Enum.valueOf(NearbyC2CardState.class, str);
    }

    public NearbyC2CardState(String str, int i) {
    }
}
