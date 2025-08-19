package com.ss.android.ugc.aweme.poi.dou.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiDouDiscountResponse extends BaseResponse implements Serializable {

    @SerializedName("items")
    public final List<Aweme> awemeList;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("layer_url")
    public final String layerUrl;

    public final PoiDouDiscountResponse copy(List<? extends Aweme> list, int i, long j, String layerUrl) {
        Intrinsics.checkNotNullParameter(layerUrl, "layerUrl");
        return new PoiDouDiscountResponse(list, i, j, layerUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDouDiscountResponse)) {
            return false;
        }
        PoiDouDiscountResponse poiDouDiscountResponse = (PoiDouDiscountResponse) obj;
        return Intrinsics.areEqual(this.awemeList, poiDouDiscountResponse.awemeList) && this.hasMore == poiDouDiscountResponse.hasMore && this.cursor == poiDouDiscountResponse.cursor && Intrinsics.areEqual(this.layerUrl, poiDouDiscountResponse.layerUrl);
    }

    public int hashCode() {
        List<Aweme> list = this.awemeList;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.hasMore) * 31;
        long j = this.cursor;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.layerUrl.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDouDiscountResponse(awemeList=");
        sb.append(this.awemeList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", layerUrl=");
        sb.append(this.layerUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final String getLayerUrl() {
        return this.layerUrl;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiDouDiscountResponse(List<? extends Aweme> list, int i, long j, String layerUrl) {
        Intrinsics.checkNotNullParameter(layerUrl, "layerUrl");
        this.awemeList = list;
        this.hasMore = i;
        this.cursor = j;
        this.layerUrl = layerUrl;
    }
}
