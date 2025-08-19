package com.ss.android.ugc.aweme.basic.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NearbyMonitorEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyMonitorEventType[] $VALUES;
    public static final NearbyMonitorEventType PAGE_MONITOR_EVENT;
    public static final NearbyMonitorEventType REQUEST_MONITOR_EVENT;
    public final int type;

    public static EnumEntries<NearbyMonitorEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static NearbyMonitorEventType[] values() {
        return (NearbyMonitorEventType[]) $VALUES.clone();
    }

    static {
        NearbyMonitorEventType nearbyMonitorEventType = new NearbyMonitorEventType("PAGE_MONITOR_EVENT", 0, 1);
        PAGE_MONITOR_EVENT = nearbyMonitorEventType;
        NearbyMonitorEventType nearbyMonitorEventType2 = new NearbyMonitorEventType("REQUEST_MONITOR_EVENT", 1, 2);
        REQUEST_MONITOR_EVENT = nearbyMonitorEventType2;
        NearbyMonitorEventType[] nearbyMonitorEventTypeArr = {nearbyMonitorEventType, nearbyMonitorEventType2};
        $VALUES = nearbyMonitorEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyMonitorEventTypeArr);
    }

    public static NearbyMonitorEventType valueOf(String str) {
        return (NearbyMonitorEventType) Enum.valueOf(NearbyMonitorEventType.class, str);
    }

    public NearbyMonitorEventType(String str, int i, int i2) {
        this.type = i2;
    }
}
