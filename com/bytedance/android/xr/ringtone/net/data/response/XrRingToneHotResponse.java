package com.bytedance.android.xr.ringtone.net.data.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.ChartDetail;
import java.util.List;

/* loaded from: classes5.dex */
public final class XrRingToneHotResponse extends XrRingToneBaseResponse {

    @SerializedName("cursor")
    public final String c;

    @SerializedName("has_more")
    public final Integer d;

    @SerializedName("release_date")
    public final String e;

    @SerializedName("detail_url")
    public final String f;

    @SerializedName("chart_detail_list")
    public final List<ChartDetail> g;

    @SerializedName("version")
    public final String h;
}
