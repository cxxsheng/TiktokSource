package com.ss.android.ugc.aweme.closefriends.moment3.base;

import X.C02Q0;
import X.C1025120cfr;
import X.C1278390jGM;
import X.C1301480jrb;
import X.C1318760kJT;
import X.C1401650mTA;
import X.C1402880mV9;
import X.C1403110mVW;
import X.C1655810t56;
import X.C1669240tQl;
import X.C927780a8r;
import X.InterfaceC1400690mRc;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseMomentFeedHolder<T extends InterfaceC1400690mRc> extends BaseFeedViewHolder {
    public final VideoViewHolderProducerParams h;
    public final View i;
    public T j;
    public C1655810t56 k;
    public FeedItemFragmentVM l;

    /* renamed from: m, reason: collision with root package name */
    public final C1402880mV9 f8924m;
    public final Fragment n;
    public final VideoItemParams o;

    public abstract String LJIILIIL();

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final VideoItemParams getVideoItemParams() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        T t2 = this.j;
        if (t2 != null) {
            return t2.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.i.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        Aweme awemeLJII;
        T t2 = this.j;
        if (t2 != null && (awemeLJII = t2.LJII()) != null) {
            return awemeLJII.getAwemeType();
        }
        return 122;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        if (this.n.getActivity() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.n.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        unBind();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageSelected() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.s) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        this.a.bl1(null, "on_viewpager_page_selected");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        QLiveData<Boolean> qLiveData;
        C1318760kJT c1318760kJT = this.a;
        Boolean bool = Boolean.TRUE;
        c1318760kJT.bl1(bool, "holder_on_unbind");
        C1655810t56 c1655810t56 = this.k;
        if (c1655810t56 != null && (qLiveData = c1655810t56.h) != null) {
            qLiveData.setValue(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        QLiveData<Boolean> qLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        this.a.bl1(Boolean.TRUE, "on_page_unselected");
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.C3) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.l;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onRecycle() {
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        if (ViewLeakFixV3.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVM = this.l;
            if (feedItemFragmentVM != null && (mutableLiveDataYk1 = feedItemFragmentVM.Yk1()) != null) {
                mutableLiveDataYk1.setValue(Boolean.TRUE);
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.l;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.H0) != null && (value = qLiveData.getValue()) != null) {
                value.LJJLIIIIJ();
            }
            this.o.LJJLIIIIJ();
            this.a.dl1(this);
            getViewModelStore().clear();
            C1025120cfr c1025120cfr = this.c;
            if (c1025120cfr != null && c1025120cfr.getActivity() != null) {
                FragmentManager childFragmentManager = this.n.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(this.c);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecycle: destroy mFeedItemFragment now getFragmentManager: ");
                sb.append(this.c.getFragmentManager());
                StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRecycle: destroy mFeedItemFragment error getFragmentManager: ");
                sb2.append(this.c.getFragmentManager());
                StringBuilderCache.release(sb2);
            }
            C927780a8r.LIZ(this.b, this.n);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onRecycle: ");
            sb3.append(hashCode());
            C1278390jGM.LIZJ("MomentFeedHolder", StringBuilderCache.release(sb3));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder
    public final void LJIIL(boolean z) {
        QLiveData<Boolean> qLiveData;
        C1655810t56 c1655810t56 = this.k;
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3556m) != null) {
            qLiveData.setValue(Boolean.valueOf(z));
        }
        this.a.bl1(Boolean.valueOf(z), "key_on_refresh");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        QLiveData<Integer> qLiveData;
        this.a.bl1(Integer.valueOf(i), "holder_on_pause");
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        QLiveData<Integer> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.e) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
        this.a.bl1(Integer.valueOf(i), "holder_on_resume");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0mRc] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        String aid;
        LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: aweme ");
        T t2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        if (aweme == null) {
            return;
        }
        ?? Yk1 = this.f8924m.Yk1(aweme);
        if (Yk1 instanceof InterfaceC1400690mRc) {
            t2 = Yk1;
        }
        this.j = t2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        this.i.setVisibility(0);
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.l;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.C3) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        this.a.bl1(Boolean.TRUE, "on_page_selected");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.c.getActivity() != null && !this.c.isDetached()) {
            VideoItemParams videoItemParams = this.o;
            videoItemParams.mDataCenter = this.a;
            videoItemParams.LJJLIIIJJI(aweme);
            videoItemParams.LLI(45);
            videoItemParams.feedItemFragment = this.c;
            videoItemParams.selectPosition = i;
            videoItemParams.LJJZ(i);
            videoItemParams.LJLILLLLZI(this.h.LJI.LJ());
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this.c);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
            this.l = (FeedItemFragmentVM) viewModelProviderOf.get(FeedItemFragmentVM.class);
            this.k = (C1655810t56) viewModelProviderOf.get(C1655810t56.class);
            viewModelProviderOf.get(C1401650mTA.class);
            bind(aweme);
            C1025120cfr mFeedItemFragment = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment, "mFeedItemFragment");
        }
    }

    public BaseMomentFeedHolder(View rootView, VideoViewHolderProducerParams vhParams) {
        C1318760kJT c1318760kJTYk1;
        Intrinsics.checkNotNullParameter(vhParams, "vhParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.h = vhParams;
        this.i = rootView;
        Fragment fragment = vhParams.LJ;
        this.n = fragment;
        this.c = new C1025120cfr();
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.c, LJIILIIL());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(this.c, LJIILIIL());
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        if (ViewLeakFixV3.LIZ()) {
            c1318760kJTYk1 = C1318760kJT.Yk1(C1669240tQl.LIZ(this.c, this), this.c);
            c1318760kJTYk1.f = true;
        } else {
            c1318760kJTYk1 = C1318760kJT.Yk1(C1669240tQl.LIZ(fragment, this), fragment);
        }
        this.a = c1318760kJTYk1;
        WidgetManager widgetManagerOf = WidgetManager.of(fragment, rootView);
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(this.a);
        } else {
            widgetManagerOf = null;
        }
        this.b = widgetManagerOf;
        this.f8924m = C1301480jrb.LIZ(fragment);
        new C1403110mVW(new ALambdaS832S0100000_1(this, (BaseMomentFeedHolder<InterfaceC1400690mRc>) 123));
        VideoItemParams videoItemParamsLJJLI = VideoItemParams.LJJLI(vhParams.LJI, vhParams.LJ, this.d);
        videoItemParamsLJJLI.mFeedContext = vhParams.LIZLLL;
        videoItemParamsLJJLI.feedItemFragment = this.c;
        this.o = videoItemParamsLJJLI;
    }
}
