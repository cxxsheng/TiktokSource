package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C02Q0;
import X.C057X;
import X.C1025120cfr;
import X.C1025410cgK;
import X.C1676000tbf;
import X.C2247371Cqy;
import X.InterfaceC1676010tbg;
import X.InterfaceC19325910cQ;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarFeedIMGreetViewHolder extends MusicViewHolder implements C057X {
    public final VideoViewHolderProducerParams k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public String f10684m;
    public final C1676000tbf n;
    public final FrameLayout o;
    public boolean p;
    public int q;
    public boolean r;

    @Override // X.C057X
    public final void LIZ() {
        this.r = true;
    }

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 6099;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 40;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.k.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC1114450ezw
    public final String getMusicURL() {
        String str;
        HashMap<String, String> mobParams;
        InterfaceC19325910cQ interfaceC19325910cQAbService = RelationService.INSTANCE.abService();
        Aweme aweme = this.l;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null) {
            str = mobParams.get("im_greet_single_card_unique_key");
        } else {
            str = null;
        }
        return interfaceC19325910cQAbService.LJIILLIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        InterfaceC1676010tbg interfaceC1676010tbg;
        super.onDestroyView();
        ViewParent viewParent = this.o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.onDestroyView();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        InterfaceC1676010tbg interfaceC1676010tbg;
        super.unBind();
        ViewParent viewParent = this.o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIIZILJ() {
        InterfaceC1676010tbg interfaceC1676010tbg;
        C1676000tbf c1676000tbf = this.n;
        if (c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = false;
            c1676000tbf.LIZJ += System.currentTimeMillis() - c1676000tbf.LIZLLL;
        }
        ViewParent viewParent = this.o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.LIZIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder
    public final void LJIJJLI() {
        InterfaceC1676010tbg interfaceC1676010tbg;
        if (this.p) {
            this.p = false;
            LJIL(this.q);
            return;
        }
        C1676000tbf c1676000tbf = this.n;
        if (!c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = true;
            c1676000tbf.LIZLLL = System.currentTimeMillis();
        }
        ViewParent viewParent = this.o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.LIZIZ(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        String aid;
        boolean z;
        String str;
        User author;
        String secUid;
        Boolean first;
        User author2;
        InterfaceC1676010tbg interfaceC1676010tbg;
        super.onViewHolderUnSelected();
        ViewParent viewParent = this.o;
        String uid = null;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.LIZJ();
        }
        C1676000tbf c1676000tbf = this.n;
        if (c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = false;
            c1676000tbf.LIZJ += System.currentTimeMillis() - c1676000tbf.LIZLLL;
            if (!c1676000tbf.LIZ) {
                c1676000tbf.LIZ = true;
            }
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        String str2 = this.k.LJIIIIZZ;
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
            uid = author2.getUid();
        }
        if (this.n.LIZ() && !this.r) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme3 = this.l;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null && (secUid = author.getSecUid()) != null && (first = UserActiveStatusManager.LJIILJJIL(secUid).getFirst()) != null && first.booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c2247371Cqy.LJIL(3, str2, aid, uid, str, z);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    public final void LJIL(int i) {
        InterfaceC1676010tbg interfaceC1676010tbg;
        super.onViewHolderSelected(i);
        ViewParent viewParent = this.o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.onViewHolderSelected(i);
        }
        String str = this.k.LJIIIIZZ;
        if (Intrinsics.areEqual(str, "homepage_familiar")) {
            C2247371Cqy.LIZ.LJJIIJ(this.f10684m, new ALambdaS209S1100000_33(str, this, 25));
        } else if (Intrinsics.areEqual(str, "homepage_hot")) {
            C2247371Cqy.LIZ.LJJIIJZLJL(this.f10684m, new ALambdaS209S1100000_33(str, this, 26));
        }
        this.r = false;
        C1676000tbf c1676000tbf = this.n;
        if (!c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = true;
            c1676000tbf.LIZJ = 0L;
            c1676000tbf.LIZLLL = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((X.C1BXO) r1).Gv(), "friend_moment") == false) goto L14;
     */
    @Override // com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewHolderSelected(int r6) {
        /*
            r5 = this;
            super.onViewHolderSelected(r6)
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r5.k
            java.lang.String r1 = r0.LJIIIIZZ
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r5.k
            androidx.fragment.app.Fragment r4 = r0.LJ
            androidx.fragment.app.FragmentActivity r3 = r4.getActivity()
            if (r3 == 0) goto L56
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r1 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r1.baseService()
            boolean r0 = r0.LLIIL(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r1.baseService()
            boolean r0 = r0.LLJI(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L56
            androidx.fragment.app.Fragment r1 = r4.getParentFragment()
            boolean r0 = r1 instanceof X.C1BXO
            if (r0 == 0) goto L5b
            X.1BXO r1 = (X.C1BXO) r1
            java.lang.String r1 = r1.Gv()
            java.lang.String r0 = "friend_moment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5b
        L56:
            r5.p = r2
            r5.q = r6
            return
        L5b:
            r5.LJIL(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FamiliarFeedIMGreetViewHolder.onViewHolderSelected(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FamiliarFeedIMGreetViewHolder(VideoViewHolderProducerParams params) {
        FragmentActivity activity;
        InterfaceC1676010tbg interfaceC1676010tbg;
        super(params.LIZ);
        Intrinsics.checkNotNullParameter(params, "params");
        this.k = params;
        this.n = new C1676000tbf(params.LJIIIIZZ);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(params.LIZ, R.id.k8j);
        if ((frameLayout instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) frameLayout) != null) {
            interfaceC1676010tbg.LIZLLL(params.LJIIIIZZ, params.LIZLLL, this);
        }
        this.o = frameLayout;
        C1025120cfr c1025120cfr = new C1025120cfr();
        FragmentManager childFragmentManager = params.LJ.getChildFragmentManager();
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c1025120cfr, "FeedFamiliarIMGreetViewHolder");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(c1025120cfr, "FeedFamiliarIMGreetViewHolder");
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        if (c1025120cfr.getActivity() != null && (activity = c1025120cfr.getActivity()) != null && activity.getApplication() != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, new C1025410cgK()).get(FeedItemFragmentVM.class)).S4.observe(c1025120cfr, new AObserverS263S0100000_33(this, 129));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        InterfaceC1676010tbg interfaceC1676010tbg;
        HashMap<String, String> mobParams;
        bind(aweme);
        this.l = aweme;
        String str = null;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null) {
            str = mobParams.get("im_greet_single_card_unique_key");
        }
        this.f10684m = str;
        ViewParent viewParent = this.o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.bind(aweme, i);
        }
    }
}
