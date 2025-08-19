package com.ss.android.ugc.aweme.projectscreen_impl.inner.extension;

import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastInnerControlComponent;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastInnerPageControlComponent;

/* loaded from: classes24.dex */
public final class CastInnerComponentExtension extends DetailFeedComponentExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new CastInnerControlComponent(getFeedContext()));
        feedComponentGroup.LJJZ(new CastInnerPageControlComponent(getFeedContext()));
        return feedComponentGroup;
    }
}
