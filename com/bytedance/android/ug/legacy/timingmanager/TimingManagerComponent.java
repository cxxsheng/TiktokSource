package com.bytedance.android.ug.legacy.timingmanager;

import X.InterfaceC1659530tB6;
import Y.AObserverS271S0100000_42;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TimingManagerComponent extends AbsFeedComponent {
    public int j;
    public final AObserverS271S0100000_42 k;
    public final AObserverS271S0100000_42 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObserverS271S0100000_42 f7308m;
    public final AObserverS271S0100000_42 n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "TimingManagerComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimingManagerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1;
        this.k = new AObserverS271S0100000_42(this, 3);
        this.l = new AObserverS271S0100000_42(this, 1);
        this.f7308m = new AObserverS271S0100000_42(this, 2);
        this.n = new AObserverS271S0100000_42(this, 0);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        FeedItemFragmentVM feedVM;
        super.onPageSelected(i);
        this.j = i;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        FeedItemFragmentVM feedVM2 = null;
        if (currentViewHolder != null) {
            feedVM = currentViewHolder.getFeedVM();
        } else {
            feedVM = null;
        }
        if (getFragment() != null && feedVM != null) {
            QLiveData<String> qLiveData = feedVM.k;
            if (qLiveData != null) {
                qLiveData.removeObserver(this.k);
            }
            QLiveData<String> qLiveData2 = feedVM.i;
            if (qLiveData2 != null) {
                qLiveData2.removeObserver(this.l);
            }
            QLiveData<String> qLiveData3 = feedVM.h;
            if (qLiveData3 != null) {
                qLiveData3.removeObserver(this.f7308m);
            }
            QLiveData<String> qLiveData4 = feedVM.p;
            if (qLiveData4 != null) {
                qLiveData4.removeObserver(this.n);
            }
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (currentViewHolder2 != null) {
            feedVM2 = currentViewHolder2.getFeedVM();
        }
        Fragment fragment = getFragment();
        if (fragment != null && feedVM2 != null) {
            QLiveData<String> qLiveData5 = feedVM2.k;
            if (qLiveData5 != null) {
                qLiveData5.observe(fragment, this.k);
            }
            QLiveData<String> qLiveData6 = feedVM2.i;
            if (qLiveData6 != null) {
                qLiveData6.observe(fragment, this.l);
            }
            QLiveData<String> qLiveData7 = feedVM2.h;
            if (qLiveData7 != null) {
                qLiveData7.observe(fragment, this.f7308m);
            }
            QLiveData<String> qLiveData8 = feedVM2.p;
            if (qLiveData8 != null) {
                qLiveData8.observe(fragment, this.n);
            }
            QLiveData<String> qLiveData9 = feedVM2.p;
            if (qLiveData9 != null) {
                qLiveData9.observe(fragment, this.n);
            }
        }
    }
}
