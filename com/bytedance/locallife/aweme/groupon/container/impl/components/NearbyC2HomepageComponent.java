package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1002590c5W;
import X.C1166904ae;
import X.C671202ct;
import X.C972830bJW;
import X.C976240bP1;
import X.C976970bQC;
import X.C979260bTt;
import X.C979270bTu;
import X.C979890bUu;
import X.C980510bVu;
import X.C980760bWJ;
import X.C981220bX3;
import X.C981500bXV;
import X.C981510bXW;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.InterfaceC987450bh6;
import Y.ASListenerS6S0000000_23;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent.GrouponUIComponentStateManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2HomepageComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.SwitchType;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2HomepageComponent extends AbstractC981210bX2 {
    public FrameLayout i;
    public C976970bQC j;
    public boolean k;
    public C980510bVu l;

    /* renamed from: m, reason: collision with root package name */
    public NearbyDiamondVM f7946m;
    public final ASListenerS6S0000000_23 n;
    public final C981510bXW o;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onPause() {
        super.onPause();
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJFF();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        super.onResume();
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJ();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        MutableLiveData<Bundle> onActivityCreated;
        MutableLiveData<Pair<String, String>> onEnter;
        C976970bQC c976970bQC = new C976970bQC(this.e);
        AccountProxyService.get().userService().addUserChangeListener(c976970bQC);
        this.j = c976970bQC;
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (onEnter = nearbyContainerViewModelLJII.getOnEnter()) != null) {
            onEnter.observe(this.c, new C1166904ae(new ALambdaS907S0100000_23(this, 124)));
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII2 = this.a.LJII();
        if (nearbyContainerViewModelLJII2 != null && (onActivityCreated = nearbyContainerViewModelLJII2.getOnActivityCreated()) != null) {
            onActivityCreated.observe(this.c, new C1166904ae(new ALambdaS907S0100000_23(this, 125)));
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        InterfaceC980900bWX interfaceC980900bWXQy;
        C976970bQC c976970bQC = this.j;
        if (c976970bQC != null) {
            AccountProxyService.get().userService().removeUserChangeListener(c976970bQC);
        }
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LIZIZ = null;
            nearbyFeedDurationMgrLIZ.LIZJ = null;
        }
        C972830bJW<GrouponUIComponentStateManager> c972830bJW2 = GrouponUIComponentStateManager.LJII;
        GrouponUIComponentStateManager grouponUIComponentStateManagerLIZ = C979270bTu.LIZ(this.e);
        if (grouponUIComponentStateManagerLIZ != null) {
            C979260bTt c979260bTt = grouponUIComponentStateManagerLIZ.LJI;
            C1002590c5W.LIZ(c979260bTt.LIZ.LJ).unregister(c979260bTt);
        }
        InterfaceC980940bWb interfaceC980940bWb = this.b;
        if (interfaceC980940bWb != null && (interfaceC980900bWXQy = interfaceC980940bWb.Qy()) != null) {
            interfaceC980900bWXQy.removeScrollListener(this.n);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LIZ(this.o);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        if (params.LIZ == NearbyPageLifecycleType.NORMAL) {
            C981500bXV.LIZ(this.e, SwitchType.PAGE);
        }
        C671202ct.LIZIZ("preload_life_group");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePageResume(boolean z) {
        this.f = true;
        C981500bXV.LIZ(this.e, SwitchType.TAB);
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJ();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePageStop(boolean z) {
        this.f = false;
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJFF();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        InterfaceC980900bWX interfaceC980900bWXQy;
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LIZJ = this.b.Qy();
        }
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ2 = C979890bUu.LIZ(this.e);
        if (nearbyFeedDurationMgrLIZ2 != null) {
            nearbyFeedDurationMgrLIZ2.LIZIZ = (C980760bWJ) this.a.LIZJ(C980760bWJ.class);
        }
        InterfaceC980940bWb interfaceC980940bWb = this.b;
        if (interfaceC980940bWb != null && (interfaceC980900bWXQy = interfaceC980940bWb.Qy()) != null) {
            interfaceC980900bWXQy.LJLZ(this.n);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0bXW] */
    public NearbyC2HomepageComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.n = new ASListenerS6S0000000_23(0);
        this.o = new AppBarStateChangeListener() { // from class: X.0bXW
            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
            public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) {
                Intrinsics.checkNotNullParameter(state, "state");
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener, com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                int paddingTop;
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                super.onOffsetChanged(appBarLayout, i);
                NearbyC2HomepageComponent nearbyC2HomepageComponent = this.b;
                Math.abs(i);
                nearbyC2HomepageComponent.getClass();
                if (!this.b.k && Math.abs(i) > 0) {
                    NearbyC2HomepageComponent nearbyC2HomepageComponent2 = this.b;
                    nearbyC2HomepageComponent2.k = true;
                    C1B2O c1b2o = nearbyC2HomepageComponent2.c;
                    if (c1b2o != null && c1b2o.getActivity() != null) {
                        paddingTop = nearbyC2HomepageComponent2.a.getPaddingTop();
                    } else {
                        paddingTop = 0;
                    }
                    FrameLayout frameLayout = nearbyC2HomepageComponent2.i;
                    if (frameLayout != null) {
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), paddingTop);
                        valueAnimatorOfInt.setDuration(250L);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) frameLayout, 84));
                        valueAnimatorOfInt.start();
                    }
                }
            }
        };
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        InterfaceC987450bh6 interfaceC987450bh6LJ;
        MutableLiveData<String> mutableLiveDataLJII;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i27);
        int paddingTop = this.a.getPaddingTop();
        FrameLayout frameLayout = this.i;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = paddingTop;
            }
        } else {
            layoutParams = null;
        }
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (interfaceC987450bh6LJ = interfaceC973680bKt.LJ()) != null && (mutableLiveDataLJII = interfaceC987450bh6LJ.LJII()) != null) {
            mutableLiveDataLJII.observe(this.d, new C1166904ae(AFLambdaS381S0000000_23.get$arr$(74)));
        }
        this.f7946m = C976240bP1.LIZ(this.c);
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LJIIIIZZ(this.o);
        }
    }
}
