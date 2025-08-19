package com.ss.android.ugc.aweme.feed.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyFragmentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyFragmentType[] $VALUES;
    public static final NearbyFragmentType FullScreen;
    public static final NearbyFragmentType LifeDual;
    public static final NearbyFragmentType None;
    public static final NearbyFragmentType SecondTab;
    public static final NearbyFragmentType Staggered;

    public static EnumEntries<NearbyFragmentType> getEntries() {
        return $ENTRIES;
    }

    public static NearbyFragmentType[] values() {
        return (NearbyFragmentType[]) $VALUES.clone();
    }

    static {
        NearbyFragmentType nearbyFragmentType = new NearbyFragmentType("Staggered", 0);
        Staggered = nearbyFragmentType;
        NearbyFragmentType nearbyFragmentType2 = new NearbyFragmentType("FullScreen", 1);
        FullScreen = nearbyFragmentType2;
        NearbyFragmentType nearbyFragmentType3 = new NearbyFragmentType("LifeDual", 2);
        LifeDual = nearbyFragmentType3;
        NearbyFragmentType nearbyFragmentType4 = new NearbyFragmentType("SecondTab", 3);
        SecondTab = nearbyFragmentType4;
        NearbyFragmentType nearbyFragmentType5 = new NearbyFragmentType("None", 4);
        None = nearbyFragmentType5;
        NearbyFragmentType[] nearbyFragmentTypeArr = {nearbyFragmentType, nearbyFragmentType2, nearbyFragmentType3, nearbyFragmentType4, nearbyFragmentType5};
        $VALUES = nearbyFragmentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyFragmentTypeArr);
    }

    public static NearbyFragmentType valueOf(String str) {
        return (NearbyFragmentType) Enum.valueOf(NearbyFragmentType.class, str);
    }

    public NearbyFragmentType(String str, int i) {
    }
}
