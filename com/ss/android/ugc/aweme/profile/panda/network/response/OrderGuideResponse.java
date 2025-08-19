package com.ss.android.ugc.aweme.profile.panda.network.response;

import X.C1920040zxH;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes33.dex */
public final class OrderGuideResponse extends BaseResponse {

    @SerializedName("data")
    public C1920040zxH orderGuideInfo;

    public final C1920040zxH getOrderGuideInfo() {
        return this.orderGuideInfo;
    }

    public final void setOrderGuideInfo(C1920040zxH c1920040zxH) {
        this.orderGuideInfo = c1920040zxH;
    }
}
