package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public final class MallCoinFeed implements Serializable {

    @SerializedName("feed")
    public List<MallCoinFeedItem> feedList;

    @SerializedName("page_response")
    public PageResponse pageResponse;

    public final List<MallCoinFeedItem> getFeedList() {
        return this.feedList;
    }

    public final PageResponse getPageResponse() {
        return this.pageResponse;
    }

    public final void setFeedList(List<MallCoinFeedItem> list) {
        this.feedList = list;
    }

    public final void setPageResponse(PageResponse pageResponse) {
        this.pageResponse = pageResponse;
    }
}
