package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.C02Q0;
import X.C1025120cfr;
import X.C1025410cgK;
import X.C1682500tm9;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1675940tbZ;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedIMGreetCardPagerViewHolder extends MusicViewHolder {
    public final VideoViewHolderProducerParams k;
    public final InterfaceC1675940tbZ l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f10686m;
    public boolean n;
    public int o;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.f10686m;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIIZILJ() {
        this.l.Y0();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return this.l.getAwemeType();
    }

    @Override // X.InterfaceC1114450ezw
    public final String getMusicURL() {
        return this.l.getMusicURL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return this.l.getViewHolderType();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.k.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        super.unBind();
        this.l.unBind();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIJJLI() {
        if (this.n) {
            this.n = false;
            super.onViewHolderSelected(this.o);
            this.l.onViewHolderSelected(this.o);
            return;
        }
        this.l.X0();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        BaseListFragmentPanel baseListFragmentPanel;
        super.onViewHolderUnSelected();
        InterfaceC1675940tbZ interfaceC1675940tbZ = this.l;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.k.LIZLLL;
        Boolean boolValueOf = null;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
            boolValueOf = Boolean.valueOf(baseListFragmentPanel.isPageChangeDown());
        }
        interfaceC1675940tbZ.Z0(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null) {
            this.l.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        this.l.LIZIZ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedIMGreetCardPagerViewHolder(VideoViewHolderProducerParams params) {
        FragmentActivity activity;
        super(params.LIZ);
        Intrinsics.checkNotNullParameter(params, "params");
        this.k = params;
        KeyEvent.Callback callback = params.LIZ;
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.greet.familiarfeed.IFeedCardPagerView");
        InterfaceC1675940tbZ interfaceC1675940tbZ = (InterfaceC1675940tbZ) callback;
        this.l = interfaceC1675940tbZ;
        C1025120cfr c1025120cfr = new C1025120cfr();
        FragmentManager childFragmentManager = params.LJ.getChildFragmentManager();
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c1025120cfr, interfaceC1675940tbZ.getTag());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(c1025120cfr, interfaceC1675940tbZ.getTag());
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        if (c1025120cfr.getActivity() != null && (activity = c1025120cfr.getActivity()) != null && activity.getApplication() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, new C1025410cgK()).get(FeedItemFragmentVM.class)).S4.observe(c1025120cfr, new AObserverS263S0100000_33(this, 130));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((X.C1BXO) r1).Gv(), "friend_moment") == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
    
        if (X.C0G0D.LIZLLL(r0) == false) goto L14;
     */
    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewHolderSelected(int r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r5.k
            java.lang.String r1 = r0.LJIIIIZZ
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 1
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r5.k
            androidx.fragment.app.Fragment r4 = r0.LJ
            androidx.fragment.app.FragmentActivity r2 = r4.getActivity()
            if (r2 == 0) goto L53
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r1 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r1.baseService()
            boolean r0 = r0.LLIIL(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r1.baseService()
            boolean r0 = r0.LLJI(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L53
            androidx.fragment.app.Fragment r1 = r4.getParentFragment()
            boolean r0 = r1 instanceof X.C1BXO
            if (r0 == 0) goto L8a
            X.1BXO r1 = (X.C1BXO) r1
            java.lang.String r1 = r1.Gv()
            java.lang.String r0 = "friend_moment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8a
        L53:
            r5.n = r3
            r5.o = r6
            return
        L58:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r5.k
            androidx.fragment.app.Fragment r0 = r0.LJ
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
            if (r2 == 0) goto L53
            X.0Up6 r1 = X.C788130Up6.LIZ
            java.lang.Class<X.0cAh> r0 = X.InterfaceC1005800cAh.class
            r1.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r0, r2)
            X.0cAh r0 = (X.InterfaceC1005800cAh) r0
            if (r0 == 0) goto L88
            boolean r0 = r0.isUnderRecommendFeed()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L81:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 != 0) goto L8a
            goto L53
        L88:
            r0 = 0
            goto L81
        L8a:
            super.onViewHolderSelected(r6)
            X.0tbZ r0 = r5.l
            r0.onViewHolderSelected(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardPagerViewHolder.onViewHolderSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        bind(aweme);
        this.f10686m = aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme = ");
        sb.append(aweme);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        this.l.bind(aweme);
    }
}
