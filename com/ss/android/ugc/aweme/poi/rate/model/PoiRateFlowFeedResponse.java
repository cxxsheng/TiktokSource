package com.ss.android.ugc.aweme.poi.rate.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class PoiRateFlowFeedResponse extends BaseResponse implements Serializable {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("next_cursor")
    public int nextCursor;

    @SerializedName("rates")
    public List<PoiTagRateStruct> rates;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getNextCursor() {
        return this.nextCursor;
    }

    public final List<PoiTagRateStruct> getRates() {
        return this.rates;
    }

    public PoiRateFlowFeedResponse() {
        this(false, 0, null);
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNextCursor(int i) {
        this.nextCursor = i;
    }

    public final void setRates(List<PoiTagRateStruct> list) {
        this.rates = list;
    }

    public PoiRateFlowFeedResponse(boolean z, int i, List<PoiTagRateStruct> list) {
        this.hasMore = z;
        this.nextCursor = i;
        this.rates = list;
    }
}
