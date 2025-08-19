package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide;

import X.C1025120cfr;
import X.C1093450eS4;
import X.C112J;
import X.C112K;
import X.C1397820mMz;
import X.C13E4;
import X.C19VK;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayOptExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoPlayEnableGuideComponent extends AbsFeedComponent {
    public String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9932m;
    public Pair<String, Integer> n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9933t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AutoPlayEnableGuideComponent";
    }

    public final AutoPlayViewModel LJL() {
        return C1093450eS4.LIZ(LJJLIIJ());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        QLiveData<Boolean> qLiveDataYk1;
        LJJZ();
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && (qLiveDataYk1 = autoPlayViewModelLJL.Yk1()) != null) {
            qLiveDataYk1.removeObserver((Observer) this.s.getValue());
        }
    }

    public final void LJLIL() {
        QLiveData<Boolean> qLiveDataYk1;
        this.l = true;
        if (AutoPlayOptExperiment.LIZ()) {
            this.a.feedPlayerContext().removeObserverForever((C1397820mMz) this.p.getValue());
        }
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && (qLiveDataYk1 = autoPlayViewModelLJL.Yk1()) != null) {
            qLiveDataYk1.observe(LJJLIIJ(), (Observer) this.s.getValue(), true);
        }
    }

    public final void LJJZ() {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).f10002m.removeObserver((Observer) this.q.getValue());
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && (qLiveData2 = autoPlayViewModelLJL.c) != null) {
            qLiveData2.removeObserver((Observer) this.f9933t.getValue());
        }
        AutoPlayViewModel autoPlayViewModelLJL2 = LJL();
        if (autoPlayViewModelLJL2 != null && (qLiveData = autoPlayViewModelLJL2.d) != null) {
            qLiveData.removeObserver((Observer) this.u.getValue());
        }
        LJLJI(false);
    }

    public final void LJLJJLL() {
        if (this.l && this.h) {
            DialogShowingManager dialogShowingManager = (DialogShowingManager) this.o.getValue();
            if (dialogShowingManager == null || !dialogShowingManager.isSharePanelShowing(true)) {
                DialogShowingManager dialogShowingManager2 = (DialogShowingManager) this.o.getValue();
                if (dialogShowingManager2 == null || !dialogShowingManager2.isCommentPanelShowing(true)) {
                    DialogShowingManager dialogShowingManager3 = (DialogShowingManager) this.o.getValue();
                    if ((dialogShowingManager3 == null || !dialogShowingManager3.isLongPressLayerShowing(true)) && !C19VK.LIZJ(LJJLIIJ()) && this.a.feedViewPagerContext().LJIILIIL() && !C13E4.LIZJ(getCurrentAweme(), getEventType())) {
                        this.j = "";
                        this.k = 0;
                        C112K c112k = C112J.LIZJ;
                        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                        FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
                        Intrinsics.checkNotNull(fragmentActivityLJJLIIJ2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                        PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJJLIIJ, fragmentActivityLJJLIIJ2), AutoPlayEnableGuideTrigger.LIZ);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.j = "";
        this.k = 0;
        AutoPlayViewModel autoPlayViewModelLJL = LJL();
        if (autoPlayViewModelLJL != null && !autoPlayViewModelLJL.Zk1() && this.l) {
            LJLJI(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayEnableGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "";
        this.o = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 355));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 324));
        this.q = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 354));
        this.r = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 356));
        this.s = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 353));
        this.f9933t = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(feedContext, 252));
        this.u = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 357));
    }

    public final void LJLJI(boolean z) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        FeedItemFragmentVM feedVM = null;
        this.n = null;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null) {
                feedVM = currentViewHolder2.getFeedVM();
            }
            if (z) {
                if (feedVM != null && (qLiveData2 = feedVM.P3) != null) {
                    qLiveData2.observe(c1025120cfr, (Observer) this.r.getValue());
                    return;
                }
                return;
            }
            if (feedVM == null || (qLiveData = feedVM.P3) == null) {
                return;
            }
            qLiveData.removeObserver((Observer) this.r.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (AutoPlayOptExperiment.LIZ()) {
            this.a.feedPlayerContext().observerForever((C1397820mMz) this.p.getValue());
        } else {
            LJLIL();
        }
    }
}
