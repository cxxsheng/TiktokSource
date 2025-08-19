package com.ss.android.ugc.aweme.feedliveshare.api.callback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TrackingTouchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackingTouchStatus[] $VALUES;
    public static final TrackingTouchStatus Start;
    public static final TrackingTouchStatus Stop;
    public final int status;

    public static EnumEntries<TrackingTouchStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static TrackingTouchStatus[] values() {
        return (TrackingTouchStatus[]) $VALUES.clone();
    }

    static {
        TrackingTouchStatus trackingTouchStatus = new TrackingTouchStatus("Start", 0, 1);
        Start = trackingTouchStatus;
        TrackingTouchStatus trackingTouchStatus2 = new TrackingTouchStatus("Stop", 1, 2);
        Stop = trackingTouchStatus2;
        TrackingTouchStatus[] trackingTouchStatusArr = {trackingTouchStatus, trackingTouchStatus2};
        $VALUES = trackingTouchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackingTouchStatusArr);
    }

    public static TrackingTouchStatus valueOf(String str) {
        return (TrackingTouchStatus) Enum.valueOf(TrackingTouchStatus.class, str);
    }

    public TrackingTouchStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
