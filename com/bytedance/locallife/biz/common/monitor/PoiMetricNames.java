package com.bytedance.locallife.biz.common.monitor;

/* loaded from: classes50.dex */
public enum PoiMetricNames {
    FMP_DURATION("fmp_duration"),
    OLD_FMP_DURATION("old_fmp_duration"),
    LAUNCH_DURATION("launch_duration"),
    POI_DETAIL_API_DURATION("detail_request_duration"),
    POI_FEED_API_DURATION("feed_request_duration"),
    POI_FILL_CONTENT_DURATION("fill_content_duration"),
    POI_FILL_FEED_DURATION("fill_feed_duration"),
    REUSE_OR_DIRECT("reuse_or_direct"),
    POI_DETAIL_ACT_INIT_DURATION("detail_act_init_duration"),
    DYNAMIC_PAGE_INIT("dynamic_page_init_duration"),
    DYNAMIC_API_DURATION("dynamic_request_duration"),
    DYNAMIC_DATA_ANALYSIS_DURATION("dynamic_data_analysis_duration"),
    DYNAMIC_DATA_RENDER_DURATION("dynamic_data_render_duration");

    public final String metricNames;

    public final String getMetricNames() {
        return this.metricNames;
    }

    PoiMetricNames(String str) {
        this.metricNames = str;
    }
}
