package com.ss.android.ugc.aweme.bigcard.viewholder;

import X.C028G;
import X.C02Q0;
import X.C0G0D;
import X.C1025120cfr;
import X.C1025410cgK;
import X.C1690660tzJ;
import X.C1BXO;
import X.C788130Up6;
import X.InterfaceC1005800cAh;
import X.InterfaceC1659530tB6;
import X.InterfaceC1675930tbY;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedCardPagerHolder extends MusicViewHolder {
    public final VideoViewHolderProducerParams k;
    public final InterfaceC1675930tbY l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f8708m;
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
        return this.f8708m;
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
        Intent intent;
        BaseListFragmentPanel baseListFragmentPanel;
        super.onViewHolderUnSelected();
        InterfaceC1675930tbY interfaceC1675930tbY = this.l;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.k.LIZLLL;
        Boolean boolValueOf = null;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
            boolValueOf = Boolean.valueOf(baseListFragmentPanel.isPageChangeDown());
        }
        interfaceC1675930tbY.Z0(boolValueOf);
        FragmentActivity activity = this.k.LJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("original_url", "");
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null) {
            this.l.W0(c1690660tzJ.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCardPagerHolder(VideoViewHolderProducerParams params) {
        super(params.LIZ);
        Intrinsics.checkNotNullParameter(params, "params");
        this.k = params;
        KeyEvent.Callback callback = params.LIZ;
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bigcard.IFeedCardPagerView");
        InterfaceC1675930tbY interfaceC1675930tbY = (InterfaceC1675930tbY) callback;
        this.l = interfaceC1675930tbY;
        C1025120cfr c1025120cfr = new C1025120cfr();
        FragmentManager childFragmentManager = params.LJ.getChildFragmentManager();
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c1025120cfr, interfaceC1675930tbY.getTag());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(c1025120cfr, interfaceC1675930tbY.getTag());
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, new C1025410cgK()).get(FeedItemFragmentVM.class)).S4.observe(c1025120cfr, new AObserverS263S0100000_33(this, 173));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        Boolean boolValueOf;
        Intent intent;
        String str = this.k.LJIIIIZZ;
        if (Intrinsics.areEqual(str, "homepage_familiar")) {
            Fragment fragment = this.k.LJ;
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                if (C0G0D.LIZLLL(Boolean.valueOf(familiarTabService.baseService().LLIIL(activity))) && C0G0D.LIZLLL(Boolean.valueOf(familiarTabService.baseService().LLJI(activity)))) {
                    ActivityResultCaller parentFragment = fragment.getParentFragment();
                    if (!(parentFragment instanceof C1BXO) || Intrinsics.areEqual(((C1BXO) parentFragment).Gv(), "friend_moment")) {
                        super.onViewHolderSelected(i);
                        this.l.onViewHolderSelected(i);
                    }
                }
            }
            this.n = true;
            this.o = i;
        } else {
            if (Intrinsics.areEqual(str, "homepage_hot")) {
                FragmentActivity activity2 = this.k.LJ.getActivity();
                if (activity2 != null) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity2);
                    if (interfaceC1005800cAh != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1005800cAh.isUnderRecommendFeed());
                    } else {
                        boolValueOf = null;
                    }
                    if (!C0G0D.LIZLLL(boolValueOf)) {
                    }
                }
                this.n = true;
                this.o = i;
            }
            super.onViewHolderSelected(i);
            this.l.onViewHolderSelected(i);
        }
        Aweme aweme = this.f8708m;
        if (aweme != null && aweme.getAwemeType() == 4020) {
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("TPSA_version", ProfileManager.VERSION), TuplesKt.to("TPSA_biz_scene", "story_social"), TuplesKt.to(ProfileSchemaKey.FROM_SOCIAL_SCENE.getKeyStr(), "true"));
            FragmentActivity activity3 = this.k.LJ.getActivity();
            if (activity3 != null && (intent = activity3.getIntent()) != null) {
                intent.putExtra("original_url", C028G.LIZ(mapMapOf));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        bind(aweme);
        this.f8708m = aweme;
        this.l.bind(aweme);
    }
}
