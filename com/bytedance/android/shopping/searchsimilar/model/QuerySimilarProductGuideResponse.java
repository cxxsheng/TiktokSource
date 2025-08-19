package com.bytedance.android.shopping.searchsimilar.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class QuerySimilarProductGuideResponse extends CommerceBaseResponse {

    @SerializedName("toast_enable")
    public boolean enableShowGuide;

    public final boolean getEnableShowGuide() {
        return this.enableShowGuide;
    }

    public final void setEnableShowGuide(boolean z) {
        this.enableShowGuide = z;
    }
}
