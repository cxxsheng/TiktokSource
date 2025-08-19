package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class AdditionalInfoStruct implements Serializable {

    @SerializedName("recommend_log_info")
    public final RecommendLogInfo recommendLogInfo;

    public final RecommendLogInfo getRecommendLogInfo() {
        return this.recommendLogInfo;
    }
}
