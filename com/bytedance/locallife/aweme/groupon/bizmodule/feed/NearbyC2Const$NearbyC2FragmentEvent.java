package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class NearbyC2Const$NearbyC2FragmentEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyC2Const$NearbyC2FragmentEvent[] $VALUES;
    public static final NearbyC2Const$NearbyC2FragmentEvent ON_PAUSE_EVENT;
    public static final NearbyC2Const$NearbyC2FragmentEvent ON_RESUME_EVENT;
    public static final NearbyC2Const$NearbyC2FragmentEvent TOUCH_EVENT;

    public static EnumEntries<NearbyC2Const$NearbyC2FragmentEvent> getEntries() {
        return $ENTRIES;
    }

    public static NearbyC2Const$NearbyC2FragmentEvent[] values() {
        return (NearbyC2Const$NearbyC2FragmentEvent[]) $VALUES.clone();
    }

    static {
        NearbyC2Const$NearbyC2FragmentEvent nearbyC2Const$NearbyC2FragmentEvent = new NearbyC2Const$NearbyC2FragmentEvent("TOUCH_EVENT", 0);
        TOUCH_EVENT = nearbyC2Const$NearbyC2FragmentEvent;
        NearbyC2Const$NearbyC2FragmentEvent nearbyC2Const$NearbyC2FragmentEvent2 = new NearbyC2Const$NearbyC2FragmentEvent("ON_PAUSE_EVENT", 1);
        ON_PAUSE_EVENT = nearbyC2Const$NearbyC2FragmentEvent2;
        NearbyC2Const$NearbyC2FragmentEvent nearbyC2Const$NearbyC2FragmentEvent3 = new NearbyC2Const$NearbyC2FragmentEvent("ON_RESUME_EVENT", 2);
        ON_RESUME_EVENT = nearbyC2Const$NearbyC2FragmentEvent3;
        NearbyC2Const$NearbyC2FragmentEvent[] nearbyC2Const$NearbyC2FragmentEventArr = {nearbyC2Const$NearbyC2FragmentEvent, nearbyC2Const$NearbyC2FragmentEvent2, nearbyC2Const$NearbyC2FragmentEvent3};
        $VALUES = nearbyC2Const$NearbyC2FragmentEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyC2Const$NearbyC2FragmentEventArr);
    }

    public static NearbyC2Const$NearbyC2FragmentEvent valueOf(String str) {
        return (NearbyC2Const$NearbyC2FragmentEvent) Enum.valueOf(NearbyC2Const$NearbyC2FragmentEvent.class, str);
    }

    public NearbyC2Const$NearbyC2FragmentEvent(String str, int i) {
    }
}
