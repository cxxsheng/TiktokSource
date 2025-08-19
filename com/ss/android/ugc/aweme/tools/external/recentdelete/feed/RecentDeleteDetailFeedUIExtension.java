package com.ss.android.ugc.aweme.tools.external.recentdelete.feed;

import X.C0M2Q;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* loaded from: classes6.dex */
public final class RecentDeleteDetailFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        getDetailFeedContext().LJJIL().isDisableDoubleClick();
        return C0M2Q.LIZ(AFLambdaS367S0000000_13.get$arr$(207));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new RecentDeleteDetailFeedBottomModule(i, getDetailFeedContext());
    }
}
