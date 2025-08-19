package com.ss.android.ugc.aweme.similarvideo.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes24.dex */
public class HasSimilarVideoResult extends BaseResponse {

    @SerializedName("display")
    public boolean a;

    @SerializedName("cover")
    public UrlModel b;

    public final boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public final UrlModel getCover() {
        return this.b;
    }
}
