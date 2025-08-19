package com.bytedance.locallife.biz.common.monitor;

/* loaded from: classes50.dex */
public enum PoiMonitorScenes {
    POI_DETAIL_PAGE_MONITOR("poi_detail_page_monitor"),
    POI_DETAIL_CONTENT_LYNX_MONITOR("poi_detail_content_lynx_monitor"),
    POI_DETAIL_LYNX_UNLOAD("poi_detail_lynx_unload"),
    POI_DETAIL_STAGGER_FPS("poi_detail_stagger_fms"),
    POI_NET_API_RESPONSE("poi_net_api_response"),
    POI_DETAIL_RATE_FLOW_FPS("poi_detail_rate_flow_fps"),
    POI_DETAIL_UGC_FLOW_FPS("poi_detail_ugc_flow_fps"),
    POI_DYNAMIC_PAGE("poi_dynamic_monitor"),
    POI_DETAIL_DITO_FPS("poi_detail_dito_fps");

    public final String sceneName;

    public final String getSceneName() {
        return this.sceneName;
    }

    PoiMonitorScenes(String str) {
        this.sceneName = str;
    }
}
