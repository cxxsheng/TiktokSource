package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;

/* loaded from: classes6.dex */
public final class MusicChartFeedComponentExtension extends DetailFeedComponentExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getDetailFeedContext().getFeedContext());
        feedComponentGroup.LJJZ(new MusicChartLifecyclerComponent(getDetailFeedContext()));
        return feedComponentGroup;
    }
}
