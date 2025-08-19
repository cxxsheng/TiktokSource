package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public final class C2DetailFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.setShowTitle(bool);
        detailUIConfig.LIZIZ = bool;
        Boolean bool2 = Boolean.TRUE;
        detailUIConfig.LIZJ = bool2;
        detailUIConfig.LIZ = bool2;
        return detailUIConfig;
    }
}
