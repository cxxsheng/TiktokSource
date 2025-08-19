package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public final class DPPC2FeedDetailFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        String str = getFeedParam().extra.get("dpp_detail_title");
        if (str != null) {
            detailUIConfig.setShowTitle(Boolean.TRUE);
            detailUIConfig.LJ = str;
            detailUIConfig.LJFF = Float.valueOf(17.0f);
        }
        detailUIConfig.LIZ = Boolean.TRUE;
        return detailUIConfig;
    }
}
