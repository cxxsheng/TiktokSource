package com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchGuideConfig implements Serializable {

    @SerializedName("inner_related_recommend")
    public InnerRelatedRecommend innerRelatedRecommend;

    public final InnerRelatedRecommend getInnerRelatedRecommend() {
        return this.innerRelatedRecommend;
    }

    public final void setInnerRelatedRecommend(InnerRelatedRecommend innerRelatedRecommend) {
        this.innerRelatedRecommend = innerRelatedRecommend;
    }
}
