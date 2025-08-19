package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NearbyPinDelegateLifeCycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyPinDelegateLifeCycle[] $VALUES;
    public static final NearbyPinDelegateLifeCycle CREATED;
    public static final NearbyPinDelegateLifeCycle DESTROY;
    public static final NearbyPinDelegateLifeCycle PAUSE;
    public static final NearbyPinDelegateLifeCycle PAUSEP;
    public static final NearbyPinDelegateLifeCycle RESUME;

    public static EnumEntries<NearbyPinDelegateLifeCycle> getEntries() {
        return $ENTRIES;
    }

    public static NearbyPinDelegateLifeCycle[] values() {
        return (NearbyPinDelegateLifeCycle[]) $VALUES.clone();
    }

    static {
        NearbyPinDelegateLifeCycle nearbyPinDelegateLifeCycle = new NearbyPinDelegateLifeCycle("CREATED", 0);
        CREATED = nearbyPinDelegateLifeCycle;
        NearbyPinDelegateLifeCycle nearbyPinDelegateLifeCycle2 = new NearbyPinDelegateLifeCycle("RESUME", 1);
        RESUME = nearbyPinDelegateLifeCycle2;
        NearbyPinDelegateLifeCycle nearbyPinDelegateLifeCycle3 = new NearbyPinDelegateLifeCycle("PAUSE", 2);
        PAUSE = nearbyPinDelegateLifeCycle3;
        NearbyPinDelegateLifeCycle nearbyPinDelegateLifeCycle4 = new NearbyPinDelegateLifeCycle("PAUSEP", 3);
        PAUSEP = nearbyPinDelegateLifeCycle4;
        NearbyPinDelegateLifeCycle nearbyPinDelegateLifeCycle5 = new NearbyPinDelegateLifeCycle("DESTROY", 4);
        DESTROY = nearbyPinDelegateLifeCycle5;
        NearbyPinDelegateLifeCycle[] nearbyPinDelegateLifeCycleArr = {nearbyPinDelegateLifeCycle, nearbyPinDelegateLifeCycle2, nearbyPinDelegateLifeCycle3, nearbyPinDelegateLifeCycle4, nearbyPinDelegateLifeCycle5};
        $VALUES = nearbyPinDelegateLifeCycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyPinDelegateLifeCycleArr);
    }

    public static NearbyPinDelegateLifeCycle valueOf(String str) {
        return (NearbyPinDelegateLifeCycle) Enum.valueOf(NearbyPinDelegateLifeCycle.class, str);
    }

    public NearbyPinDelegateLifeCycle(String str, int i) {
    }
}
