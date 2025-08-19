package com.ss.android.ugc.aweme.feed.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyDotRemoveEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyDotRemoveEvent[] $VALUES;
    public static final NearbyDotRemoveEvent ENTER_HOMEPAGE_FRESH;
    public static final NearbyDotRemoveEvent GENERAL_MESSAGE;
    public static final NearbyDotRemoveEvent GENERAL_TIME_TASK;
    public static final NearbyDotRemoveEvent LEAVE_MALL_SHOP;
    public static final NearbyDotRemoveEvent NEW_BUBBLE;
    public static final NearbyDotRemoveEvent UNKNOWN;
    public final int value;

    public static EnumEntries<NearbyDotRemoveEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyDotRemoveEvent[] values() {
        return (NearbyDotRemoveEvent[]) $VALUES.clone();
    }

    static {
        NearbyDotRemoveEvent nearbyDotRemoveEvent = new NearbyDotRemoveEvent("UNKNOWN", 0, 0);
        UNKNOWN = nearbyDotRemoveEvent;
        NearbyDotRemoveEvent nearbyDotRemoveEvent2 = new NearbyDotRemoveEvent("ENTER_HOMEPAGE_FRESH", 1, 1);
        ENTER_HOMEPAGE_FRESH = nearbyDotRemoveEvent2;
        NearbyDotRemoveEvent nearbyDotRemoveEvent3 = new NearbyDotRemoveEvent("NEW_BUBBLE", 2, 2);
        NEW_BUBBLE = nearbyDotRemoveEvent3;
        NearbyDotRemoveEvent nearbyDotRemoveEvent4 = new NearbyDotRemoveEvent("GENERAL_MESSAGE", 3, 3);
        GENERAL_MESSAGE = nearbyDotRemoveEvent4;
        NearbyDotRemoveEvent nearbyDotRemoveEvent5 = new NearbyDotRemoveEvent("GENERAL_TIME_TASK", 4, 4);
        GENERAL_TIME_TASK = nearbyDotRemoveEvent5;
        NearbyDotRemoveEvent nearbyDotRemoveEvent6 = new NearbyDotRemoveEvent("LEAVE_MALL_SHOP", 5, 5);
        LEAVE_MALL_SHOP = nearbyDotRemoveEvent6;
        NearbyDotRemoveEvent[] nearbyDotRemoveEventArr = {nearbyDotRemoveEvent, nearbyDotRemoveEvent2, nearbyDotRemoveEvent3, nearbyDotRemoveEvent4, nearbyDotRemoveEvent5, nearbyDotRemoveEvent6};
        $VALUES = nearbyDotRemoveEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyDotRemoveEventArr);
    }

    public static NearbyDotRemoveEvent valueOf(String str) {
        return (NearbyDotRemoveEvent) Enum.valueOf(NearbyDotRemoveEvent.class, str);
    }

    public NearbyDotRemoveEvent(String str, int i, int i2) {
        this.value = i2;
    }
}
