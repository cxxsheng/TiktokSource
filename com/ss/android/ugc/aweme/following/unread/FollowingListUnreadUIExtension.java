package com.ss.android.ugc.aweme.following.unread;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes6.dex */
public final class FollowingListUnreadUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.TRUE;
        detailUIConfig.LJIIIIZZ = bool;
        detailUIConfig.setEnablePullUp2Leave(Boolean.FALSE);
        detailUIConfig.LJIIJ = "暂时没有更多了～";
        detailUIConfig.setEnableAutoPlay(bool);
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule frontLayerUIModule(int i) {
        return new FollowingListUnreadIndicatorModule(i, getDetailFeedContext());
    }
}
