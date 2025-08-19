package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh;

import X.C02Q0;
import X.C1011600cK3;
import X.C1025120cfr;
import X.C992520bpH;
import X.C999310c0E;
import X.InterfaceC999960c1H;
import Y.AObserverS253S0100000_23;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyCommonCardViewHolderRootModule;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.MusicPlayerDelegate;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes17.dex */
public abstract class NearbyCommonCardViewHolder extends MusicViewHolder implements InterfaceC999960c1H {
    public final VideoViewHolderProducerParams k;
    public final NearbyFeedCardVM l;

    /* renamed from: m, reason: collision with root package name */
    public final C999310c0E f8739m;
    public final QUIManager n;
    public final C1011600cK3 o;
    public boolean p;

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    public String getMusicURL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.o.b;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIIZILJ() {
        QLiveData<Boolean> qLiveData;
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.b) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.k.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        this.n.unbind(NearbyCommonCardViewHolderRootModule.class);
    }

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
        QLiveData<Integer> qLiveData;
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.c) != null) {
            qLiveData.postValue(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        QLiveData<Boolean> qLiveData;
        MusicPlayerDelegate musicPlayerDelegateLJIILJJIL = LJIILJJIL();
        musicPlayerDelegateLJIILJJIL.LIZLLL = false;
        musicPlayerDelegateLJIILJJIL.LIZIZ(2);
        LJIIZILJ();
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.f) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        super.onResume();
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData2 = nearbyFeedCardVM.b) != null) {
            qLiveData2.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM2 = this.l;
        if (nearbyFeedCardVM2 != null && (qLiveData = nearbyFeedCardVM2.f) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        Fragment fragment = this.k.LJ;
        if (fragment.getActivity() != null) {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.n.unbind(NearbyCommonCardViewHolderRootModule.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPanelHandlePageResume() {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<Boolean> qLiveData;
        super.onPanelHandlePageResume();
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.b) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        this.p = true;
        NearbyFeedCardVM nearbyFeedCardVM2 = this.l;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.d) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM3 = this.l;
        if (nearbyFeedCardVM3 != null && (mutableLiveData = nearbyFeedCardVM3.h) != null) {
            mutableLiveData.setValue(NearbyFeedCardVM.ResumePauseReason.RESUME_BY_OTHERS);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<Boolean> qLiveData2;
        super.onViewHolderUnSelected();
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData2 = nearbyFeedCardVM.a) != null) {
            qLiveData2.setValue(Boolean.FALSE);
        }
        NearbyFeedCardVM nearbyFeedCardVM2 = this.l;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.d) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        NearbyFeedCardVM nearbyFeedCardVM3 = this.l;
        if (nearbyFeedCardVM3 != null && (qLiveData = nearbyFeedCardVM3.f) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        NearbyFeedCardVM nearbyFeedCardVM4 = this.l;
        if (nearbyFeedCardVM4 != null && (mutableLiveData = nearbyFeedCardVM4.h) != null) {
            mutableLiveData.setValue(NearbyFeedCardVM.ResumePauseReason.PAUSE_BY_UNSELECT);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC999960c1H
    public final void LIZJ(boolean z) {
        QLiveData<Boolean> qLiveData;
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.e) != null) {
            qLiveData.postValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        NearbyFeedCardVM nearbyFeedCardVM;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData2;
        super.onHolderResume(i);
        if ((i == 1 || i == 2) && this.p && (nearbyFeedCardVM = this.l) != null && (mutableLiveData = nearbyFeedCardVM.d) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM2 = this.l;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.h) != null) {
            mutableLiveData2.setValue(NearbyFeedCardVM.ResumePauseReason.RESUME_BY_OTHERS);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<Boolean> qLiveData2;
        super.onViewHolderSelected(i);
        NearbyFeedCardVM nearbyFeedCardVM = this.l;
        if (nearbyFeedCardVM != null && (qLiveData2 = nearbyFeedCardVM.a) != null) {
            qLiveData2.setValue(Boolean.TRUE);
        }
        this.p = true;
        NearbyFeedCardVM nearbyFeedCardVM2 = this.l;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.d) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM3 = this.l;
        if (nearbyFeedCardVM3 != null && (qLiveData = nearbyFeedCardVM3.f) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM4 = this.l;
        if (nearbyFeedCardVM4 != null && (mutableLiveData = nearbyFeedCardVM4.h) != null) {
            mutableLiveData.setValue(NearbyFeedCardVM.ResumePauseReason.RESUME_BY_SELECT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHolderPause(int r3) {
        /*
            r2 = this;
            super.onHolderPause(r3)
            r0 = 1
            if (r3 == r0) goto L31
            r0 = 2
            if (r3 == r0) goto L31
            r0 = 4
            if (r3 == r0) goto L20
            r0 = 5
            if (r3 == r0) goto L20
            r0 = 6
            if (r3 == r0) goto L31
        L12:
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM r0 = r2.l
            if (r0 == 0) goto L1f
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM$ResumePauseReason> r1 = r0.h
            if (r1 == 0) goto L1f
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM$ResumePauseReason r0 = com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM.ResumePauseReason.PAUSE_BY_OTHERS
            r1.setValue(r0)
        L1f:
            return
        L20:
            r0 = 0
            r2.p = r0
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM r0 = r2.l
            if (r0 == 0) goto L12
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.d
            if (r1 == 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            goto L12
        L31:
            boolean r0 = r2.p
            if (r0 == 0) goto L12
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM r0 = r2.l
            if (r0 == 0) goto L12
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.d
            if (r1 == 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyCommonCardViewHolder.onHolderPause(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyCommonCardViewHolder(VideoViewHolderProducerParams viewHolderParams) {
        QLiveData<Boolean> qLiveData;
        super(viewHolderParams.LIZ);
        Intrinsics.checkNotNullParameter(viewHolderParams, "viewHolderParams");
        this.k = viewHolderParams;
        QUIManager qUIManager = new QUIManager();
        this.n = qUIManager;
        qUIManager.init(new NearbyCommonCardViewHolderRootModule(viewHolderParams.LIZ, viewHolderParams), getContext());
        this.c = new C1025120cfr();
        FragmentManager childFragmentManager = viewHolderParams.LJ.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.c, "NearbyCommonCardVH");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(this.c, "NearbyCommonCardVH");
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        C1025120cfr mFeedItemFragment = this.c;
        Intrinsics.checkNotNullExpressionValue(mFeedItemFragment, "mFeedItemFragment");
        this.o = new C1011600cK3(mFeedItemFragment);
        this.f8739m = C992520bpH.LIZ(viewHolderParams.LJ);
        C1025120cfr c1025120cfr = this.c;
        Intrinsics.checkNotNull(c1025120cfr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(NearbyFeedCardVM.class);
        this.l = nearbyFeedCardVM;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.g) != null) {
            C1025120cfr mFeedItemFragment2 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment2, "mFeedItemFragment");
            qLiveData.observe(mFeedItemFragment2, new AObserverS253S0100000_23(this, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        bind(aweme);
        C1011600cK3 c1011600cK3 = this.o;
        c1011600cK3.b = aweme;
        c1011600cK3.c = i;
        this.n.bind(NearbyCommonCardViewHolderRootModule.class, c1011600cK3);
    }
}
