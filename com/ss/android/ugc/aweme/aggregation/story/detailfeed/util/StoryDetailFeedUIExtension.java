package com.ss.android.ugc.aweme.aggregation.story.detailfeed.util;

import X.C0M2Q;
import com.ss.android.ugc.aweme.aggregation.story.module.StoryMomentDetailTopUIModule;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* loaded from: classes6.dex */
public final class StoryDetailFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        return C0M2Q.LIZ(AFLambdaS367S0000000_13.get$arr$(40));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new StoryMomentDetailTopUIModule(i, getDetailFeedContext());
    }
}
