package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;

/* loaded from: classes17.dex */
public final class NearbyC2InnerPushResponse extends BaseResponse {

    @SerializedName("biz_data")
    public GrouponInnerPushStruct a;

    public final GrouponInnerPushStruct LJJLIIIJLJLI() {
        return this.a;
    }
}
