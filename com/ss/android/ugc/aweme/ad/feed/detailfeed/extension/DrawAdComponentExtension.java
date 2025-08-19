package com.ss.android.ugc.aweme.ad.feed.detailfeed.extension;

import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;

/* loaded from: classes24.dex */
public final class DrawAdComponentExtension extends DetailFeedComponentExtension<AdDetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new AdDetailFeedComponent(getFeedContext()));
        return feedComponentGroup;
    }
}
