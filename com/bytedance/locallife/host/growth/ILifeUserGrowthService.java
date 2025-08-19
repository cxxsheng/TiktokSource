package com.bytedance.locallife.host.growth;

import java.util.Map;

/* loaded from: classes48.dex */
public interface ILifeUserGrowthService {
    Map<String, String> LIZ(SaaSTraceBizTag saaSTraceBizTag);

    public enum SaaSTraceBizTag {
        POI_DETAIL("poi_detail"),
        PRODUCT_DETAIL("product_detail"),
        LIVE_SHELF("live_shelf"),
        LIVE_EXPLAIN_CARD("live_explanation_card"),
        LIVE_SHARE("live_share_get"),
        LIVE_COLLECT("live_collect_return"),
        LIVE_AUTO_DRAW("live_auto_draw"),
        MALL_DIAMOND("mall_diamond_position"),
        MALL_FEED("mall_feed"),
        NEARBY_FEED("nearby_feed"),
        MALL_HOME_PAGE("mall_home_page");

        public final String v;

        public final String getV() {
            return this.v;
        }

        SaaSTraceBizTag(String str) {
            this.v = str;
        }
    }
}
