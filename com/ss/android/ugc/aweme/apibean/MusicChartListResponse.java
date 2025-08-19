package com.ss.android.ugc.aweme.apibean;

import X.C13K7;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes5.dex */
public final class MusicChartListResponse extends BaseResponse {

    @SerializedName("cursor")
    public final String a;

    @SerializedName("has_more")
    public final Integer b;

    @SerializedName("release_date")
    public final String c;

    @SerializedName("detail_url")
    public final String d;

    @SerializedName("chart_detail_list")
    public final List<C13K7> e;

    @SerializedName("version")
    public final String f;

    public final List<C13K7> LJJLIIIJLJLI() {
        return this.e;
    }

    public final String getVersion() {
        return this.f;
    }
}
