package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class RecommendAIDoubleListResponse implements Serializable {

    @SerializedName("data")
    public final RecommendAIDoubleInfo aidouble_list;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final RecommendAIDoubleInfo getAidouble_list() {
        return this.aidouble_list;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }
}
