package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;

/* loaded from: classes15.dex */
public final class OriginalPageFeedViewConfig extends FeedViewConfig {

    @SerializedName("container_bg_color")
    public int containerBgColor = R.color.BGPrimary;

    public final int getContainerBgColor() {
        return this.containerBgColor;
    }

    public final void setContainerBgColor(int i) {
        this.containerBgColor = i;
    }
}
