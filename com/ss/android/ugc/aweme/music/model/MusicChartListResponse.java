package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes5.dex */
public final class MusicChartListResponse extends BaseResponse {

    @SerializedName("chart_detail_list")
    public final List<ChartDetail> chartDetailLists;

    @SerializedName("cursor")
    public final String cursor;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("has_more")
    public final Integer hasMore;

    @SerializedName("release_date")
    public final String releaseDate;

    @SerializedName("version")
    public final String version;

    public final List<ChartDetail> LJJLIIIJLJLI() {
        return this.chartDetailLists;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.cursor;
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final String getVersion() {
        return this.version;
    }
}
