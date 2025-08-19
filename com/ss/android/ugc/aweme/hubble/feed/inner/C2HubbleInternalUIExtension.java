package com.ss.android.ugc.aweme.hubble.feed.inner;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public final class C2HubbleInternalUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.TRUE;
        detailUIConfig.setShowTitle(bool);
        detailUIConfig.LIZ = bool;
        detailUIConfig.LIZIZ = bool;
        detailUIConfig.LIZJ = bool;
        return detailUIConfig;
    }
}
