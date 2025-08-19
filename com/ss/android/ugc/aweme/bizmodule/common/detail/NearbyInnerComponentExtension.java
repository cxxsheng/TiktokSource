package com.ss.android.ugc.aweme.bizmodule.common.detail;

import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;

/* loaded from: classes24.dex */
public final class NearbyInnerComponentExtension extends DetailFeedComponentExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new NearbyInnerFeedComponent(getFeedContext(), getDetailFeedContext()));
        return feedComponentGroup;
    }
}
