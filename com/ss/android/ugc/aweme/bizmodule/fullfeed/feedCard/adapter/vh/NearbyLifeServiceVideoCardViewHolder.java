package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh;

import X.C1011600cK3;
import X.C1025120cfr;
import X.C992520bpH;
import X.C999310c0E;
import X.InterfaceC999960c1H;
import Y.AObserverS253S0100000_23;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyCommonCardViewHolderRootModule;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes17.dex */
public final class NearbyLifeServiceVideoCardViewHolder extends DynamicVideoViewHolder implements InterfaceC999960c1H {
    public final NearbyFeedCardVM o4;
    public final C999310c0E p4;
    public final QUIManager q4;
    public final C1011600cK3 r4;
    public boolean s4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.q4.unbind(NearbyCommonCardViewHolderRootModule.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        this.q4.unbind(NearbyCommonCardViewHolderRootModule.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, X.InterfaceC1654930t3g
    public final void doAdaptation() {
        QLiveData<Integer> qLiveData;
        NearbyFeedCardVM nearbyFeedCardVM = this.o4;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.c) != null) {
            qLiveData.postValue(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        QLiveData<Boolean> qLiveData;
        super.onResume();
        NearbyFeedCardVM nearbyFeedCardVM = this.o4;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.b) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPanelHandlePageResume() {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<Boolean> qLiveData;
        super.onPanelHandlePageResume();
        NearbyFeedCardVM nearbyFeedCardVM = this.o4;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.b) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        this.s4 = true;
        NearbyFeedCardVM nearbyFeedCardVM2 = this.o4;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.d) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM3 = this.o4;
        if (nearbyFeedCardVM3 != null && (mutableLiveData = nearbyFeedCardVM3.h) != null) {
            mutableLiveData.setValue(NearbyFeedCardVM.ResumePauseReason.RESUME_BY_OTHERS);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<Boolean> qLiveData;
        super.onViewHolderUnSelected();
        NearbyFeedCardVM nearbyFeedCardVM = this.o4;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.a) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        NearbyFeedCardVM nearbyFeedCardVM2 = this.o4;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.d) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        NearbyFeedCardVM nearbyFeedCardVM3 = this.o4;
        if (nearbyFeedCardVM3 != null && (mutableLiveData = nearbyFeedCardVM3.h) != null) {
            mutableLiveData.setValue(NearbyFeedCardVM.ResumePauseReason.PAUSE_BY_UNSELECT);
        }
    }

    @Override // X.InterfaceC999960c1H
    public final void LIZJ(boolean z) {
        QLiveData<Boolean> qLiveData;
        NearbyFeedCardVM nearbyFeedCardVM = this.o4;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.e) != null) {
            qLiveData.postValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        this.r4.c = this.N;
        FrameLayout frameLayout = this.k4;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        C1011600cK3 c1011600cK3 = this.r4;
        c1011600cK3.b = aweme;
        this.q4.bind(NearbyCommonCardViewHolderRootModule.class, c1011600cK3);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        NearbyFeedCardVM nearbyFeedCardVM;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData2;
        super.onHolderResume(i);
        if ((i == 1 || i == 2) && this.s4 && (nearbyFeedCardVM = this.o4) != null && (mutableLiveData = nearbyFeedCardVM.d) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM2 = this.o4;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.h) != null) {
            mutableLiveData2.setValue(NearbyFeedCardVM.ResumePauseReason.RESUME_BY_OTHERS);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<Boolean> qLiveData;
        super.onViewHolderSelected(i);
        NearbyFeedCardVM nearbyFeedCardVM = this.o4;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.a) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        this.s4 = true;
        NearbyFeedCardVM nearbyFeedCardVM2 = this.o4;
        if (nearbyFeedCardVM2 != null && (mutableLiveData2 = nearbyFeedCardVM2.d) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        NearbyFeedCardVM nearbyFeedCardVM3 = this.o4;
        if (nearbyFeedCardVM3 != null && (mutableLiveData = nearbyFeedCardVM3.h) != null) {
            mutableLiveData.setValue(NearbyFeedCardVM.ResumePauseReason.RESUME_BY_SELECT);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLifeServiceVideoCardViewHolder(VideoViewHolderProducerParams viewHolderParams) {
        QLiveData<Boolean> qLiveData;
        super(viewHolderParams);
        Intrinsics.checkNotNullParameter(viewHolderParams, "viewHolderParams");
        QUIManager qUIManager = new QUIManager();
        this.q4 = qUIManager;
        NearbyCommonCardViewHolderRootModule nearbyCommonCardViewHolderRootModule = new NearbyCommonCardViewHolderRootModule(viewHolderParams.LIZ, viewHolderParams);
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(nearbyCommonCardViewHolderRootModule, context);
        C1025120cfr mFeedItemFragment = this.c;
        Intrinsics.checkNotNullExpressionValue(mFeedItemFragment, "mFeedItemFragment");
        this.r4 = new C1011600cK3(mFeedItemFragment);
        this.p4 = C992520bpH.LIZ(viewHolderParams.LJ);
        C1025120cfr c1025120cfr = this.c;
        Intrinsics.checkNotNull(c1025120cfr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(NearbyFeedCardVM.class);
        this.o4 = nearbyFeedCardVM;
        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.g) != null) {
            C1025120cfr mFeedItemFragment2 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment2, "mFeedItemFragment");
            qLiveData.observe(mFeedItemFragment2, new AObserverS253S0100000_23(this, 7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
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
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM r0 = r2.o4
            if (r0 == 0) goto L1f
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM$ResumePauseReason> r1 = r0.h
            if (r1 == 0) goto L1f
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM$ResumePauseReason r0 = com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM.ResumePauseReason.PAUSE_BY_OTHERS
            r1.setValue(r0)
        L1f:
            return
        L20:
            r0 = 0
            r2.s4 = r0
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM r0 = r2.o4
            if (r0 == 0) goto L12
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.d
            if (r1 == 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            goto L12
        L31:
            boolean r0 = r2.s4
            if (r0 == 0) goto L12
            com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM r0 = r2.o4
            if (r0 == 0) goto L12
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.d
            if (r1 == 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyLifeServiceVideoCardViewHolder.onHolderPause(int):void");
    }
}
