package com.ss.android.ugc.aweme.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class PoiMetricNames {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMetricNames[] $VALUES;
    public static final PoiMetricNames DYNAMIC_API_DURATION;
    public static final PoiMetricNames DYNAMIC_DATA_ANALYSIS_DURATION;
    public static final PoiMetricNames DYNAMIC_DATA_RENDER_DURATION;
    public static final PoiMetricNames DYNAMIC_PAGE_INIT;
    public static final PoiMetricNames FMP_DURATION;
    public static final PoiMetricNames LAUNCH_DURATION;
    public static final PoiMetricNames OLD_FMP_DURATION;
    public static final PoiMetricNames POI_DETAIL_ACT_INIT_DURATION;
    public static final PoiMetricNames POI_DETAIL_API_DURATION;
    public static final PoiMetricNames POI_FEED_API_DURATION;
    public static final PoiMetricNames POI_FILL_CONTENT_DURATION;
    public static final PoiMetricNames POI_FILL_FEED_DURATION;
    public static final PoiMetricNames REUSE_OR_DIRECT;
    public final String metricNames;

    public static EnumEntries<PoiMetricNames> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricNames() {
        return this.metricNames;
    }

    public static PoiMetricNames[] values() {
        return (PoiMetricNames[]) $VALUES.clone();
    }

    static {
        PoiMetricNames poiMetricNames = new PoiMetricNames("FMP_DURATION", 0, "fmp_duration");
        FMP_DURATION = poiMetricNames;
        PoiMetricNames poiMetricNames2 = new PoiMetricNames("OLD_FMP_DURATION", 1, "old_fmp_duration");
        OLD_FMP_DURATION = poiMetricNames2;
        PoiMetricNames poiMetricNames3 = new PoiMetricNames("LAUNCH_DURATION", 2, "launch_duration");
        LAUNCH_DURATION = poiMetricNames3;
        PoiMetricNames poiMetricNames4 = new PoiMetricNames("POI_DETAIL_API_DURATION", 3, "detail_request_duration");
        POI_DETAIL_API_DURATION = poiMetricNames4;
        PoiMetricNames poiMetricNames5 = new PoiMetricNames("POI_FEED_API_DURATION", 4, "feed_request_duration");
        POI_FEED_API_DURATION = poiMetricNames5;
        PoiMetricNames poiMetricNames6 = new PoiMetricNames("POI_FILL_CONTENT_DURATION", 5, "fill_content_duration");
        POI_FILL_CONTENT_DURATION = poiMetricNames6;
        PoiMetricNames poiMetricNames7 = new PoiMetricNames("POI_FILL_FEED_DURATION", 6, "fill_feed_duration");
        POI_FILL_FEED_DURATION = poiMetricNames7;
        PoiMetricNames poiMetricNames8 = new PoiMetricNames("REUSE_OR_DIRECT", 7, "reuse_or_direct");
        REUSE_OR_DIRECT = poiMetricNames8;
        PoiMetricNames poiMetricNames9 = new PoiMetricNames("POI_DETAIL_ACT_INIT_DURATION", 8, "detail_act_init_duration");
        POI_DETAIL_ACT_INIT_DURATION = poiMetricNames9;
        PoiMetricNames poiMetricNames10 = new PoiMetricNames("DYNAMIC_PAGE_INIT", 9, "dynamic_page_init_duration");
        DYNAMIC_PAGE_INIT = poiMetricNames10;
        PoiMetricNames poiMetricNames11 = new PoiMetricNames("DYNAMIC_API_DURATION", 10, "dynamic_request_duration");
        DYNAMIC_API_DURATION = poiMetricNames11;
        PoiMetricNames poiMetricNames12 = new PoiMetricNames("DYNAMIC_DATA_ANALYSIS_DURATION", 11, "dynamic_data_analysis_duration");
        DYNAMIC_DATA_ANALYSIS_DURATION = poiMetricNames12;
        PoiMetricNames poiMetricNames13 = new PoiMetricNames("DYNAMIC_DATA_RENDER_DURATION", 12, "dynamic_data_render_duration");
        DYNAMIC_DATA_RENDER_DURATION = poiMetricNames13;
        PoiMetricNames[] poiMetricNamesArr = {poiMetricNames, poiMetricNames2, poiMetricNames3, poiMetricNames4, poiMetricNames5, poiMetricNames6, poiMetricNames7, poiMetricNames8, poiMetricNames9, poiMetricNames10, poiMetricNames11, poiMetricNames12, poiMetricNames13};
        $VALUES = poiMetricNamesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMetricNamesArr);
    }

    public static PoiMetricNames valueOf(String str) {
        return (PoiMetricNames) Enum.valueOf(PoiMetricNames.class, str);
    }

    public PoiMetricNames(String str, int i, String str2) {
        this.metricNames = str2;
    }
}
