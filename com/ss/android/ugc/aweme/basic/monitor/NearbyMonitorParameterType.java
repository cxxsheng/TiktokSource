package com.ss.android.ugc.aweme.basic.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyMonitorParameterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyMonitorParameterType[] $VALUES;
    public static final NearbyMonitorParameterType CATEGORY;
    public static final NearbyMonitorParameterType EXTRA;
    public static final NearbyMonitorParameterType METRIC;
    public final int type;

    public static EnumEntries<NearbyMonitorParameterType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static NearbyMonitorParameterType[] values() {
        return (NearbyMonitorParameterType[]) $VALUES.clone();
    }

    static {
        NearbyMonitorParameterType nearbyMonitorParameterType = new NearbyMonitorParameterType("METRIC", 0, 0);
        METRIC = nearbyMonitorParameterType;
        NearbyMonitorParameterType nearbyMonitorParameterType2 = new NearbyMonitorParameterType("CATEGORY", 1, 1);
        CATEGORY = nearbyMonitorParameterType2;
        NearbyMonitorParameterType nearbyMonitorParameterType3 = new NearbyMonitorParameterType("EXTRA", 2, 2);
        EXTRA = nearbyMonitorParameterType3;
        NearbyMonitorParameterType[] nearbyMonitorParameterTypeArr = {nearbyMonitorParameterType, nearbyMonitorParameterType2, nearbyMonitorParameterType3};
        $VALUES = nearbyMonitorParameterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyMonitorParameterTypeArr);
    }

    public static NearbyMonitorParameterType valueOf(String str) {
        return (NearbyMonitorParameterType) Enum.valueOf(NearbyMonitorParameterType.class, str);
    }

    public NearbyMonitorParameterType(String str, int i, int i2) {
        this.type = i2;
    }
}
