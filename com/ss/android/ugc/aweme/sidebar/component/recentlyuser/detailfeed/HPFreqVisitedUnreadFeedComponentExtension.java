package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import X.C566350M3a;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;

/* loaded from: classes6.dex */
public final class HPFreqVisitedUnreadFeedComponentExtension extends DetailFeedComponentExtension<HPFreqVisitedFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<HPFreqVisitedFeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<HPFreqVisitedFeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        detailFeedComponentGroup.addComponent(new C566350M3a(detailFeedComponentGroup.getDetailFeedContext()));
        return detailFeedComponentGroup;
    }
}
