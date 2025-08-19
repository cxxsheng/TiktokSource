package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class DynamicInsertTriggerTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicInsertTriggerTiming[] $VALUES;
    public static final DynamicInsertTriggerTiming FIRST_REFRESH;
    public static final DynamicInsertTriggerTiming NEW_DATA_INSERT;
    public static final DynamicInsertTriggerTiming NEW_RESPONSE;
    public static final DynamicInsertTriggerTiming PAGE_RESUME;
    public static final DynamicInsertTriggerTiming REFRESH_FINISH;
    public static final DynamicInsertTriggerTiming SCROLL_FINISH;

    public static EnumEntries<DynamicInsertTriggerTiming> getEntries() {
        return $ENTRIES;
    }

    public static DynamicInsertTriggerTiming[] values() {
        return (DynamicInsertTriggerTiming[]) $VALUES.clone();
    }

    static {
        DynamicInsertTriggerTiming dynamicInsertTriggerTiming = new DynamicInsertTriggerTiming("PAGE_RESUME", 0);
        PAGE_RESUME = dynamicInsertTriggerTiming;
        DynamicInsertTriggerTiming dynamicInsertTriggerTiming2 = new DynamicInsertTriggerTiming("NEW_DATA_INSERT", 1);
        NEW_DATA_INSERT = dynamicInsertTriggerTiming2;
        DynamicInsertTriggerTiming dynamicInsertTriggerTiming3 = new DynamicInsertTriggerTiming("SCROLL_FINISH", 2);
        SCROLL_FINISH = dynamicInsertTriggerTiming3;
        DynamicInsertTriggerTiming dynamicInsertTriggerTiming4 = new DynamicInsertTriggerTiming("FIRST_REFRESH", 3);
        FIRST_REFRESH = dynamicInsertTriggerTiming4;
        DynamicInsertTriggerTiming dynamicInsertTriggerTiming5 = new DynamicInsertTriggerTiming("REFRESH_FINISH", 4);
        REFRESH_FINISH = dynamicInsertTriggerTiming5;
        DynamicInsertTriggerTiming dynamicInsertTriggerTiming6 = new DynamicInsertTriggerTiming("NEW_RESPONSE", 5);
        NEW_RESPONSE = dynamicInsertTriggerTiming6;
        DynamicInsertTriggerTiming[] dynamicInsertTriggerTimingArr = {dynamicInsertTriggerTiming, dynamicInsertTriggerTiming2, dynamicInsertTriggerTiming3, dynamicInsertTriggerTiming4, dynamicInsertTriggerTiming5, dynamicInsertTriggerTiming6};
        $VALUES = dynamicInsertTriggerTimingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicInsertTriggerTimingArr);
    }

    public static DynamicInsertTriggerTiming valueOf(String str) {
        return (DynamicInsertTriggerTiming) Enum.valueOf(DynamicInsertTriggerTiming.class, str);
    }

    public DynamicInsertTriggerTiming(String str, int i) {
    }
}
