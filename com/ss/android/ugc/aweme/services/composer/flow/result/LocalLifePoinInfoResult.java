package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;

/* loaded from: classes5.dex */
public final class LocalLifePoinInfoResult implements ComposerPassData {
    public String poiInfo;
    public String productInfo;
    public String trackInfo;

    public final String getPoiInfo() {
        return this.poiInfo;
    }

    public final String getProductInfo() {
        return this.productInfo;
    }

    public final String getTrackInfo() {
        return this.trackInfo;
    }

    public final void setPoiInfo(String str) {
        this.poiInfo = str;
    }

    public final void setProductInfo(String str) {
        this.productInfo = str;
    }

    public final void setTrackInfo(String str) {
        this.trackInfo = str;
    }
}
