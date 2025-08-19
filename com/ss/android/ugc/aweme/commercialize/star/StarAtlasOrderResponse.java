package com.ss.android.ugc.aweme.commercialize.star;

import X.C0UHO;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes38.dex */
public final class StarAtlasOrderResponse extends BaseResponse {

    @SerializedName("total_count")
    public int a;

    @SerializedName("show_toggle")
    public boolean b;

    @SerializedName("toast_info")
    public C0UHO c;

    public final int getTotalCount() {
        return this.a;
    }
}
