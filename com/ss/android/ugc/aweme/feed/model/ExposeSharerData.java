package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes12.dex */
public final class ExposeSharerData extends BaseResponse {
    public String aid;

    @SerializedName("sharer_info")
    public ExposeSharer exposeSharer;
}
