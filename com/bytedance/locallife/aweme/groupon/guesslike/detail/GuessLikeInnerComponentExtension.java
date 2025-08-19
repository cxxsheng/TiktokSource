package com.bytedance.locallife.aweme.groupon.guesslike.detail;

import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;

/* loaded from: classes24.dex */
public final class GuessLikeInnerComponentExtension extends DetailFeedComponentExtension<GuessLikeInnerFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new GuessLikeInnerFeedComponent(getFeedContext(), getDetailFeedContext()));
        return feedComponentGroup;
    }
}
