package com.ss.android.ugc.aweme.following.recent;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class RecentUpdateUnreadUIExtension extends DetailFeedUIExtension<RecentUpdateFeedParam> {
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        detailUIConfig.LJIIIIZZ = Boolean.TRUE;
        detailUIConfig.setEnablePullUp2Leave(Boolean.FALSE);
        detailUIConfig.LJIIJ = "暂时没有更多了～";
        detailUIConfig.setEnableAutoPlay(Boolean.valueOf(!Intrinsics.areEqual(getFeedParam().extra.get("is_special_follow"), ProfileManager.VERSION)));
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule frontLayerUIModule(int i) {
        return new RecentUpdateUnreadIndicatorModule(i, getDetailFeedContext());
    }
}
