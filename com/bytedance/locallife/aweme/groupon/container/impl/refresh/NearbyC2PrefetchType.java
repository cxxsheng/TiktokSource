package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyC2PrefetchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyC2PrefetchType[] $VALUES;
    public static final NearbyC2PrefetchType CHECK;
    public static final NearbyC2PrefetchType DIRECT;
    public static final NearbyC2PrefetchType PREFETCH;

    public static EnumEntries<NearbyC2PrefetchType> getEntries() {
        return $ENTRIES;
    }

    public static NearbyC2PrefetchType[] values() {
        return (NearbyC2PrefetchType[]) $VALUES.clone();
    }

    static {
        NearbyC2PrefetchType nearbyC2PrefetchType = new NearbyC2PrefetchType("PREFETCH", 0);
        PREFETCH = nearbyC2PrefetchType;
        NearbyC2PrefetchType nearbyC2PrefetchType2 = new NearbyC2PrefetchType("CHECK", 1);
        CHECK = nearbyC2PrefetchType2;
        NearbyC2PrefetchType nearbyC2PrefetchType3 = new NearbyC2PrefetchType("DIRECT", 2);
        DIRECT = nearbyC2PrefetchType3;
        NearbyC2PrefetchType[] nearbyC2PrefetchTypeArr = {nearbyC2PrefetchType, nearbyC2PrefetchType2, nearbyC2PrefetchType3};
        $VALUES = nearbyC2PrefetchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyC2PrefetchTypeArr);
    }

    public static NearbyC2PrefetchType valueOf(String str) {
        return (NearbyC2PrefetchType) Enum.valueOf(NearbyC2PrefetchType.class, str);
    }

    public NearbyC2PrefetchType(String str, int i) {
    }
}
