package com.ss.android.ugc.aweme.follow.tetris.component.notice;

import X.InterfaceC1659530tB6;
import Y.AObjectS141S0100000_1;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FollowPlayProgressComponent extends AbsFeedComponent {
    public FeedItemFragmentVM j;
    public final AObjectS141S0100000_1 k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FollowPlayProgressComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowPlayProgressComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new AObjectS141S0100000_1(this, 41);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        FeedItemFragmentVM feedVM;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Pair<Float, String>> qLiveData;
        QLiveData<Pair<Float, String>> qLiveData2;
        super.onPageSelected(i);
        FeedItemFragmentVM feedItemFragmentVM2 = this.j;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.v2) != null) {
            qLiveData2.removeObserver(this.k);
        }
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            feedVM = currentViewHolder.getFeedVM();
        } else {
            feedVM = null;
        }
        this.j = feedVM;
        Fragment fragment = getFragment();
        if (fragment != null && (feedItemFragmentVM = this.j) != null && (qLiveData = feedItemFragmentVM.v2) != null) {
            qLiveData.observe(fragment, this.k);
        }
    }
}
