package com.ss.android.ugc.aweme.apibean;

import X.C13K7;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes46.dex */
public final class MusicChartDetailResponse extends BaseResponse {

    @SerializedName("cursor")
    public final String a;

    @SerializedName("has_more")
    public final Boolean b;

    @SerializedName("chart_detail_list")
    public final C13K7 c;

    @SerializedName("version")
    public final String d;

    @SerializedName("start_cursor")
    public final String e;

    public final C13K7 LJJLIIIJLJLI() {
        return this.c;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final String LJJLIIJ() {
        return this.e;
    }

    public final Boolean getHasMore() {
        return this.b;
    }

    public final String getVersion() {
        return this.d;
    }
}
