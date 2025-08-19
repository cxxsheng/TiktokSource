package com.bytedance.android.shopping.mall.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECMallSubsidyBootTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECMallSubsidyBootTiming[] $VALUES;
    public final String value;
    public static final ECMallSubsidyBootTiming LINK_TYPE = new ECMallSubsidyBootTiming("LINK_TYPE", 0, "link_type");
    public static final ECMallSubsidyBootTiming SHORT_LINK = new ECMallSubsidyBootTiming("SHORT_LINK", 1, "ec_mall_cf_short_link");
    public static final ECMallSubsidyBootTiming BOOT_TYPE = new ECMallSubsidyBootTiming("BOOT_TYPE", 2, "boot_type");
    public static final ECMallSubsidyBootTiming BOOT_TIME = new ECMallSubsidyBootTiming("BOOT_TIME", 3, "boot_time");
    public static final ECMallSubsidyBootTiming TASK_START_TIME = new ECMallSubsidyBootTiming("TASK_START_TIME", 4, "task_start_time");
    public static final ECMallSubsidyBootTiming GET_TABKIT_URL_START = new ECMallSubsidyBootTiming("GET_TABKIT_URL_START", 5, "get_tabkit_url_start");
    public static final ECMallSubsidyBootTiming GET_TABKIT_URL_END = new ECMallSubsidyBootTiming("GET_TABKIT_URL_END", 6, "get_tabkit_url_end");
    public static final ECMallSubsidyBootTiming PRELOAD_GECKO_START = new ECMallSubsidyBootTiming("PRELOAD_GECKO_START", 7, "preload_gecko_start");
    public static final ECMallSubsidyBootTiming PRELOAD_GECKO_END = new ECMallSubsidyBootTiming("PRELOAD_GECKO_END", 8, "preload_gecko_end");
    public static final ECMallSubsidyBootTiming PREFETCH_API_START = new ECMallSubsidyBootTiming("PREFETCH_API_START", 9, "prefetch_api_start");
    public static final ECMallSubsidyBootTiming PREFETCH_API_END = new ECMallSubsidyBootTiming("PREFETCH_API_END", 10, "prefetch_api_end");
    public static final ECMallSubsidyBootTiming TASK_END_TIME = new ECMallSubsidyBootTiming("TASK_END_TIME", 11, "task_end_time");
    public static final ECMallSubsidyBootTiming PRELOAD_SHORT_GECKO_START = new ECMallSubsidyBootTiming("PRELOAD_SHORT_GECKO_START", 12, "preload_short_gecko_start");
    public static final ECMallSubsidyBootTiming PRELOAD_SHORT_GECKO_END = new ECMallSubsidyBootTiming("PRELOAD_SHORT_GECKO_END", 13, "preload_short_gecko_end");
    public static final ECMallSubsidyBootTiming REQUEST_FROM = new ECMallSubsidyBootTiming("REQUEST_FROM", 14, "request_from");

    public static final /* synthetic */ ECMallSubsidyBootTiming[] $values() {
        return new ECMallSubsidyBootTiming[]{LINK_TYPE, SHORT_LINK, BOOT_TYPE, BOOT_TIME, TASK_START_TIME, GET_TABKIT_URL_START, GET_TABKIT_URL_END, PRELOAD_GECKO_START, PRELOAD_GECKO_END, PREFETCH_API_START, PREFETCH_API_END, TASK_END_TIME, PRELOAD_SHORT_GECKO_START, PRELOAD_SHORT_GECKO_END, REQUEST_FROM};
    }

    public static EnumEntries<ECMallSubsidyBootTiming> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ECMallSubsidyBootTiming[] values() {
        return (ECMallSubsidyBootTiming[]) $VALUES.clone();
    }

    static {
        ECMallSubsidyBootTiming[] eCMallSubsidyBootTimingArr$values = $values();
        $VALUES = eCMallSubsidyBootTimingArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eCMallSubsidyBootTimingArr$values);
    }

    public static ECMallSubsidyBootTiming valueOf(String str) {
        return (ECMallSubsidyBootTiming) Enum.valueOf(ECMallSubsidyBootTiming.class, str);
    }

    public ECMallSubsidyBootTiming(String str, int i, String str2) {
        this.value = str2;
    }
}
