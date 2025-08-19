package com.ss.android.ugc.aweme.search.entrance.detailpage;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class ECommodityFeedSearchBarConfig extends FeedSearchBarConfig {

    @SerializedName("search_camera_show")
    public int searchCameraShow = 1;

    public final int getSearchCameraShow() {
        return this.searchCameraShow;
    }

    public final void setSearchCameraShow(int i) {
        this.searchCameraShow = i;
    }
}
