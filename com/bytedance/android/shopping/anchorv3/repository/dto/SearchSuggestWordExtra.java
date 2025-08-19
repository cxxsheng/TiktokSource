package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SearchSuggestWordExtra implements Serializable {

    @SerializedName("call_per_refresh")
    public final String callPerRefresh;

    public final String getCallPerRefresh() {
        return this.callPerRefresh;
    }
}
