package com.bytedance.android.shopping.store.tabkit.drainageprefetch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECMallDrainagePrefetchTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECMallDrainagePrefetchTiming[] $VALUES;
    public final String value;
    public static final ECMallDrainagePrefetchTiming NA_PREFETCH_STRATEGY = new ECMallDrainagePrefetchTiming("NA_PREFETCH_STRATEGY", 0, "na_prefetch_strategy");
    public static final ECMallDrainagePrefetchTiming REQUEST_FROM = new ECMallDrainagePrefetchTiming("REQUEST_FROM", 1, "request_from");
    public static final ECMallDrainagePrefetchTiming PREFETCH_REQUEST_STATE = new ECMallDrainagePrefetchTiming("PREFETCH_REQUEST_STATE", 2, "prefetch_request_state");
    public static final ECMallDrainagePrefetchTiming TASK_START_TIME = new ECMallDrainagePrefetchTiming("TASK_START_TIME", 3, "task_start_time");
    public static final ECMallDrainagePrefetchTiming REDIRECT_URL_START = new ECMallDrainagePrefetchTiming("REDIRECT_URL_START", 4, "redirect_url_start");
    public static final ECMallDrainagePrefetchTiming REDIRECT_URL_END = new ECMallDrainagePrefetchTiming("REDIRECT_URL_END", 5, "redirect_url_end");
    public static final ECMallDrainagePrefetchTiming PRELOAD_GECKO_START = new ECMallDrainagePrefetchTiming("PRELOAD_GECKO_START", 6, "preload_gecko_start");
    public static final ECMallDrainagePrefetchTiming PRELOAD_GECKO_END = new ECMallDrainagePrefetchTiming("PRELOAD_GECKO_END", 7, "preload_gecko_end");
    public static final ECMallDrainagePrefetchTiming PREFETCH_API_START = new ECMallDrainagePrefetchTiming("PREFETCH_API_START", 8, "prefetch_api_start");
    public static final ECMallDrainagePrefetchTiming PREFETCH_API_END = new ECMallDrainagePrefetchTiming("PREFETCH_API_END", 9, "prefetch_api_end");
    public static final ECMallDrainagePrefetchTiming TASK_END_TIME = new ECMallDrainagePrefetchTiming("TASK_END_TIME", 10, "task_end_time");

    public static final /* synthetic */ ECMallDrainagePrefetchTiming[] $values() {
        return new ECMallDrainagePrefetchTiming[]{NA_PREFETCH_STRATEGY, REQUEST_FROM, PREFETCH_REQUEST_STATE, TASK_START_TIME, REDIRECT_URL_START, REDIRECT_URL_END, PRELOAD_GECKO_START, PRELOAD_GECKO_END, PREFETCH_API_START, PREFETCH_API_END, TASK_END_TIME};
    }

    public static EnumEntries<ECMallDrainagePrefetchTiming> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ECMallDrainagePrefetchTiming[] values() {
        return (ECMallDrainagePrefetchTiming[]) $VALUES.clone();
    }

    static {
        ECMallDrainagePrefetchTiming[] eCMallDrainagePrefetchTimingArr$values = $values();
        $VALUES = eCMallDrainagePrefetchTimingArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eCMallDrainagePrefetchTimingArr$values);
    }

    public static ECMallDrainagePrefetchTiming valueOf(String str) {
        return (ECMallDrainagePrefetchTiming) Enum.valueOf(ECMallDrainagePrefetchTiming.class, str);
    }

    public ECMallDrainagePrefetchTiming(String str, int i, String str2) {
        this.value = str2;
    }
}
