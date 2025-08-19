package com.ss.android.ugc.aweme.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class PoiMonitorScenes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMonitorScenes[] $VALUES;
    public static final PoiMonitorScenes POI_DETAIL_CONTENT_LYNX_MONITOR;
    public static final PoiMonitorScenes POI_DETAIL_DITO_FPS;
    public static final PoiMonitorScenes POI_DETAIL_LYNX_UNLOAD;
    public static final PoiMonitorScenes POI_DETAIL_PAGE_MONITOR;
    public static final PoiMonitorScenes POI_DETAIL_RATE_FLOW_FPS;
    public static final PoiMonitorScenes POI_DETAIL_STAGGER_FPS;
    public static final PoiMonitorScenes POI_DETAIL_UGC_FLOW_FPS;
    public static final PoiMonitorScenes POI_DYNAMIC_PAGE;
    public static final PoiMonitorScenes POI_NET_API_RESPONSE;
    public final String sceneName;

    public static EnumEntries<PoiMonitorScenes> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static PoiMonitorScenes[] values() {
        return (PoiMonitorScenes[]) $VALUES.clone();
    }

    static {
        PoiMonitorScenes poiMonitorScenes = new PoiMonitorScenes("POI_DETAIL_PAGE_MONITOR", 0, "poi_detail_page_monitor");
        POI_DETAIL_PAGE_MONITOR = poiMonitorScenes;
        PoiMonitorScenes poiMonitorScenes2 = new PoiMonitorScenes("POI_DETAIL_CONTENT_LYNX_MONITOR", 1, "poi_detail_content_lynx_monitor");
        POI_DETAIL_CONTENT_LYNX_MONITOR = poiMonitorScenes2;
        PoiMonitorScenes poiMonitorScenes3 = new PoiMonitorScenes("POI_DETAIL_LYNX_UNLOAD", 2, "poi_detail_lynx_unload");
        POI_DETAIL_LYNX_UNLOAD = poiMonitorScenes3;
        PoiMonitorScenes poiMonitorScenes4 = new PoiMonitorScenes("POI_DETAIL_STAGGER_FPS", 3, "poi_detail_stagger_fms");
        POI_DETAIL_STAGGER_FPS = poiMonitorScenes4;
        PoiMonitorScenes poiMonitorScenes5 = new PoiMonitorScenes("POI_NET_API_RESPONSE", 4, "poi_net_api_response");
        POI_NET_API_RESPONSE = poiMonitorScenes5;
        PoiMonitorScenes poiMonitorScenes6 = new PoiMonitorScenes("POI_DETAIL_RATE_FLOW_FPS", 5, "poi_detail_rate_flow_fps");
        POI_DETAIL_RATE_FLOW_FPS = poiMonitorScenes6;
        PoiMonitorScenes poiMonitorScenes7 = new PoiMonitorScenes("POI_DETAIL_UGC_FLOW_FPS", 6, "poi_detail_ugc_flow_fps");
        POI_DETAIL_UGC_FLOW_FPS = poiMonitorScenes7;
        PoiMonitorScenes poiMonitorScenes8 = new PoiMonitorScenes("POI_DYNAMIC_PAGE", 7, "poi_dynamic_monitor");
        POI_DYNAMIC_PAGE = poiMonitorScenes8;
        PoiMonitorScenes poiMonitorScenes9 = new PoiMonitorScenes("POI_DETAIL_DITO_FPS", 8, "poi_detail_dito_fps");
        POI_DETAIL_DITO_FPS = poiMonitorScenes9;
        PoiMonitorScenes[] poiMonitorScenesArr = {poiMonitorScenes, poiMonitorScenes2, poiMonitorScenes3, poiMonitorScenes4, poiMonitorScenes5, poiMonitorScenes6, poiMonitorScenes7, poiMonitorScenes8, poiMonitorScenes9};
        $VALUES = poiMonitorScenesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMonitorScenesArr);
    }

    public static PoiMonitorScenes valueOf(String str) {
        return (PoiMonitorScenes) Enum.valueOf(PoiMonitorScenes.class, str);
    }

    public PoiMonitorScenes(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
