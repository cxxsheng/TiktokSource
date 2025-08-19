package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes18.dex */
public final class CommerceHybridResponse extends CommerceBaseResponse {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HybridRespExtra extra;

    @SerializedName("feed")
    public final List<FeedHybridListData> feedList = new ArrayList();

    @SerializedName("page")
    public HybridRespPageData pageData;

    public final HybridRespExtra getExtra() {
        return this.extra;
    }

    public final List<FeedHybridListData> getFeedList() {
        return this.feedList;
    }

    public final HybridRespPageData getPageData() {
        return this.pageData;
    }

    public final void setPageData(HybridRespPageData hybridRespPageData) {
        this.pageData = hybridRespPageData;
    }
}
