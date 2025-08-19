package com.ss.android.ugc.aweme.interest.tab.detail;

import X.C0M2T;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public final class DetailTitleUiExtension extends DetailFeedUIExtension<FeedParam> {
    public static final C0M2T Companion = new Object() { // from class: X.0M2T
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        String str = getFeedParam().extra.get("detail_top_tile");
        if (str != null) {
            Boolean bool = Boolean.TRUE;
            detailUIConfig.setShowTitle(bool);
            detailUIConfig.LJ = str;
            detailUIConfig.LJFF = Float.valueOf(17.0f);
            detailUIConfig.LIZ = bool;
        }
        return detailUIConfig;
    }
}
