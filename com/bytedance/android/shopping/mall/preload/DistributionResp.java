package com.bytedance.android.shopping.mall.preload;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class DistributionResp {

    @SerializedName("data")
    public DistributionData data;

    public final DistributionData getData() {
        return this.data;
    }

    public final void setData(DistributionData distributionData) {
        this.data = distributionData;
    }
}
