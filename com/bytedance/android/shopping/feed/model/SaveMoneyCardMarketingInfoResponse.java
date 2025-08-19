package com.bytedance.android.shopping.feed.model;

import X.C340100DEv;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class SaveMoneyCardMarketingInfoResponse extends CommerceBaseResponse {

    @SerializedName("marketing_info")
    public final C340100DEv marketingInfo;

    public final C340100DEv getMarketingInfo() {
        return this.marketingInfo;
    }
}
