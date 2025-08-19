package com.ss.android.ugc.aweme.bizmodule.common.detail;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* loaded from: classes17.dex */
public class NearbyInnerFeedParam extends DetailFeedParam {
    public Integer feedTabId;
    public NearbyPageType nearbyPageType;
    public NearbyInnerReqParam nearbyReqParam;
    public String outRecommendInfo;
    public String schema;
    public String sessionId;
    public Integer source;

    public final Integer getFeedTabId() {
        return this.feedTabId;
    }

    public final NearbyPageType getNearbyPageType() {
        return this.nearbyPageType;
    }

    public final NearbyInnerReqParam getNearbyReqParam() {
        return this.nearbyReqParam;
    }

    public final String getOutRecommendInfo() {
        return this.outRecommendInfo;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final void setFeedTabId(Integer num) {
        this.feedTabId = num;
    }

    public final void setNearbyPageType(NearbyPageType nearbyPageType) {
        this.nearbyPageType = nearbyPageType;
    }

    public final void setNearbyReqParam(NearbyInnerReqParam nearbyInnerReqParam) {
        this.nearbyReqParam = nearbyInnerReqParam;
    }

    public final void setOutRecommendInfo(String str) {
        this.outRecommendInfo = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }
}
