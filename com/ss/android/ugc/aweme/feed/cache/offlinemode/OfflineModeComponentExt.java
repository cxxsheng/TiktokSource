package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.C20187013s1;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public final class OfflineModeComponentExt extends DetailFeedComponentExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        detailFeedComponentGroup.addComponent(new C20187013s1(detailFeedComponentGroup.getDetailFeedContext()));
        return detailFeedComponentGroup;
    }
}
