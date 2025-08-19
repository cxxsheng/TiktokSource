package com.bytedance.android.shopping.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class GuessULikeItemProductStruct implements Serializable {

    @SerializedName("recommend_info")
    public final String recommendInfo;

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }
}
