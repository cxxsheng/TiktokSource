package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class DepositPresaleAppointResponse extends CommerceBaseResponse {

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }
}
