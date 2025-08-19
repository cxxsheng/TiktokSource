package com.ss.android.ugc.aweme.basic.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyBaseMonitorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyBaseMonitorType[] $VALUES;
    public static final NearbyBaseMonitorType REPORT_ALL;
    public static final NearbyBaseMonitorType REPORT_SLARDAR;
    public static final NearbyBaseMonitorType REPORT_TEA;
    public final int type;

    public static EnumEntries<NearbyBaseMonitorType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static NearbyBaseMonitorType[] values() {
        return (NearbyBaseMonitorType[]) $VALUES.clone();
    }

    static {
        NearbyBaseMonitorType nearbyBaseMonitorType = new NearbyBaseMonitorType("REPORT_TEA", 0, 0);
        REPORT_TEA = nearbyBaseMonitorType;
        NearbyBaseMonitorType nearbyBaseMonitorType2 = new NearbyBaseMonitorType("REPORT_SLARDAR", 1, 1);
        REPORT_SLARDAR = nearbyBaseMonitorType2;
        NearbyBaseMonitorType nearbyBaseMonitorType3 = new NearbyBaseMonitorType("REPORT_ALL", 2, 2);
        REPORT_ALL = nearbyBaseMonitorType3;
        NearbyBaseMonitorType[] nearbyBaseMonitorTypeArr = {nearbyBaseMonitorType, nearbyBaseMonitorType2, nearbyBaseMonitorType3};
        $VALUES = nearbyBaseMonitorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyBaseMonitorTypeArr);
    }

    public static NearbyBaseMonitorType valueOf(String str) {
        return (NearbyBaseMonitorType) Enum.valueOf(NearbyBaseMonitorType.class, str);
    }

    public NearbyBaseMonitorType(String str, int i, int i2) {
        this.type = i2;
    }
}
