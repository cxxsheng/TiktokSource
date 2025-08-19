package com.bytedance.locallife.aweme.groupon.container.impl.components;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyPageLifecycleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyPageLifecycleType[] $VALUES;
    public static final NearbyPageLifecycleType BOTTOM_TAB;
    public static final NearbyPageLifecycleType FRAGMENT_VISIBILITY;
    public static final NearbyPageLifecycleType NORMAL;
    public static final NearbyPageLifecycleType SIDE_BAR;
    public static final NearbyPageLifecycleType TOP_TAB;
    public static final NearbyPageLifecycleType UNKNOWN;

    public static EnumEntries<NearbyPageLifecycleType> getEntries() {
        return $ENTRIES;
    }

    public static NearbyPageLifecycleType[] values() {
        return (NearbyPageLifecycleType[]) $VALUES.clone();
    }

    static {
        NearbyPageLifecycleType nearbyPageLifecycleType = new NearbyPageLifecycleType("UNKNOWN", 0);
        UNKNOWN = nearbyPageLifecycleType;
        NearbyPageLifecycleType nearbyPageLifecycleType2 = new NearbyPageLifecycleType("NORMAL", 1);
        NORMAL = nearbyPageLifecycleType2;
        NearbyPageLifecycleType nearbyPageLifecycleType3 = new NearbyPageLifecycleType("TOP_TAB", 2);
        TOP_TAB = nearbyPageLifecycleType3;
        NearbyPageLifecycleType nearbyPageLifecycleType4 = new NearbyPageLifecycleType("BOTTOM_TAB", 3);
        BOTTOM_TAB = nearbyPageLifecycleType4;
        NearbyPageLifecycleType nearbyPageLifecycleType5 = new NearbyPageLifecycleType("SIDE_BAR", 4);
        SIDE_BAR = nearbyPageLifecycleType5;
        NearbyPageLifecycleType nearbyPageLifecycleType6 = new NearbyPageLifecycleType("FRAGMENT_VISIBILITY", 5);
        FRAGMENT_VISIBILITY = nearbyPageLifecycleType6;
        NearbyPageLifecycleType[] nearbyPageLifecycleTypeArr = {nearbyPageLifecycleType, nearbyPageLifecycleType2, nearbyPageLifecycleType3, nearbyPageLifecycleType4, nearbyPageLifecycleType5, nearbyPageLifecycleType6};
        $VALUES = nearbyPageLifecycleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyPageLifecycleTypeArr);
    }

    public static NearbyPageLifecycleType valueOf(String str) {
        return (NearbyPageLifecycleType) Enum.valueOf(NearbyPageLifecycleType.class, str);
    }

    public NearbyPageLifecycleType(String str, int i) {
    }
}
