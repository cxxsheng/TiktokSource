package com.bytedance.ies.ugc.aweme.hangout.detail.extension;

import X.C0M2Q;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchLFeedInnerTopConfig;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* loaded from: classes6.dex */
public final class LFeedInnerUIExtension extends DetailFeedUIExtension<DetailFeedParam> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        if (!SearchLFeedInnerTopConfig.LIZJ.LIZIZ(getFeedParam())) {
            return null;
        }
        return C0M2Q.LIZ(AFLambdaS367S0000000_13.get$arr$(31));
    }
}
