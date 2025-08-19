package com.ss.android.ugc.aweme.lvideo.theater.model;

import X.C09KN;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import java.util.List;

/* loaded from: classes45.dex */
public final class BlockListResp extends LVTBaseResponse {

    @SerializedName("background_theme")
    public final C09KN backgroundTheme;

    @SerializedName("block_list")
    public final List<BlockBeanInfo> blockList;

    @SerializedName("guide_config")
    public final GuideConfig guideConfig;

    @SerializedName("hasmore")
    public final boolean hasMore;

    @SerializedName("offset")
    public final int offset;

    public final C09KN getBackgroundTheme() {
        return this.backgroundTheme;
    }

    public final List<BlockBeanInfo> getBlockList() {
        return this.blockList;
    }

    public final GuideConfig getGuideConfig() {
        return this.guideConfig;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getOffset() {
        return this.offset;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse
    public int getDataCount() {
        List<BlockBeanInfo> list = this.blockList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
