package com.ss.android.ugc.aweme.interaction.mention.feed.model;

import X.C413050G1k;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.presenter.MentionFeedPresenter;

/* loaded from: classes36.dex */
public final class MentionFeedDataExtension extends MVPDataExtension<FeedParam, C413050G1k> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension
    public C413050G1k createModel() {
        return new C413050G1k();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension
    public BaseListPresenter<C413050G1k> createPresenter() {
        return new MentionFeedPresenter(getDetailFeedContext(), true);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return getMModel().LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return getMModel().isHasMore();
    }
}
