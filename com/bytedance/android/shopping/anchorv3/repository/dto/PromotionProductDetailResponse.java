package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class PromotionProductDetailResponse extends CommerceBaseResponse {

    @SerializedName("detail_info")
    public PromotionProductDetailStruct detailStruct;

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    public final PromotionProductDetailStruct getDetailStruct() {
        return this.detailStruct;
    }

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final boolean isValid() {
        if (getStatusCode() == 0 && this.detailStruct != null) {
            return true;
        }
        return false;
    }

    public final void setDetailStruct(PromotionProductDetailStruct promotionProductDetailStruct) {
        this.detailStruct = promotionProductDetailStruct;
    }
}
