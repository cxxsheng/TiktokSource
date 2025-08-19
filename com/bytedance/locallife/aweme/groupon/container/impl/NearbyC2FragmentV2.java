package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C012K;
import X.C08DE;
import X.C1000600c2J;
import X.C1000780c2b;
import X.C1002580c5V;
import X.C1002590c5W;
import X.C1003890c7c;
import X.C1006140cBF;
import X.C1007090cCm;
import X.C1009660cGv;
import X.C1013880cNj;
import X.C1022420cbV;
import X.C1690660tzJ;
import X.C1690690tzM;
import X.C19787112Ne;
import X.C2236081CXb;
import X.C460860HvV;
import X.C507120Jnv;
import X.C547560LSt;
import X.C788130Up6;
import X.C972280bId;
import X.C972400bIp;
import X.C972410bIq;
import X.C972440bIt;
import X.C972460bIv;
import X.C972480bIx;
import X.C972550bJ4;
import X.C972830bJW;
import X.C973550bKg;
import X.C973600bKl;
import X.C975750bOE;
import X.C976320bP9;
import X.C976360bPD;
import X.C976490bPQ;
import X.C978710bT0;
import X.C979050bTY;
import X.C979170bTk;
import X.C979490bUG;
import X.C979700bUb;
import X.C979890bUu;
import X.C980760bWJ;
import X.C981140bWv;
import X.C981160bWx;
import X.C981220bX3;
import X.C981570bXc;
import X.C981660bXl;
import X.C981940bYD;
import X.C982170bYa;
import X.C982200bYd;
import X.C983220baH;
import X.C983940bbR;
import X.C984700bcf;
import X.C985260bdZ;
import X.C987510bhC;
import X.C987560bhH;
import X.C988300biT;
import X.C988310biU;
import X.C988360biZ;
import X.C988380bib;
import X.C988440bih;
import X.C988480bil;
import X.C988970bjY;
import X.C989040bjf;
import X.C989080bjj;
import X.C989090bjk;
import X.C989210bjw;
import X.C989320bk7;
import X.C989870bl0;
import X.C989900bl3;
import X.C990090blM;
import X.C990330blk;
import X.C990460blx;
import X.C993790brK;
import X.C994330bsC;
import X.C994460bsP;
import X.C995370bts;
import X.C995390btu;
import X.C997040bwZ;
import X.C998170byO;
import X.C998990bzi;
import X.C999050bzo;
import X.InterfaceC1002600c5X;
import X.InterfaceC202449143g;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC972490bIy;
import X.InterfaceC972510bJ0;
import X.InterfaceC972900bJd;
import X.InterfaceC975600bNz;
import X.InterfaceC978810bTA;
import X.InterfaceC980900bWX;
import X.InterfaceC981300bXB;
import X.InterfaceC981650bXk;
import X.InterfaceC988370bia;
import X.InterfaceC988490bim;
import X.InterfaceC989510bkQ;
import X.RunnableC1916820zs5;
import X.RunnableC985350bdi;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUnderTakeStatus;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUndertakeState;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponFeedAnniexLifecycleOpt;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyUndertakeScene;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerOptExperiment;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedJatoBoostExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.PreloadDiamondTask;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS234S1100000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2FragmentV2 extends NearbyC2BaseFragment {
    public static final /* synthetic */ int W = 0;
    public FeedSwipeRefreshLayout A;
    public C981160bWx B;
    public C981140bWv C;
    public C988300biT D;
    public InterfaceC202449143g N;
    public final C982200bYd S;
    public final Lazy T;
    public final Lazy U;
    public NearbyTabPinTopDelegate V;
    public View y;
    public C987510bhC z;
    public boolean E = true;
    public boolean F = true;
    public final C981570bXc G = new C981570bXc();
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 103));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 98));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f7940J = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 102));
    public final Lazy K = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 101));
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 105));
    public final Lazy M = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 99));

    /* renamed from: O, reason: collision with root package name */
    public final C989040bjf f7941O = new InterfaceC565180LzN() { // from class: X.0bjf
        @Override // X.InterfaceC565180LzN
        public final void onClose() {
            this.a.TV(new C981220bX3(NearbyPageLifecycleType.SIDE_BAR));
        }

        @Override // X.InterfaceC565180LzN
        public final void onOpen() {
            this.a.SV(new C981220bX3(NearbyPageLifecycleType.SIDE_BAR));
        }
    };
    public final CopyOnWriteArrayList<AppBarStateChangeListener> P = new CopyOnWriteArrayList<>();
    public final C981660bXl Q = new AppBarStateChangeListener() { // from class: X.0bXl
        @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener, com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            super.onOffsetChanged(appBarLayout, i);
            Iterator<AppBarStateChangeListener> it = this.b.P.iterator();
            while (it.hasNext()) {
                it.next().onOffsetChanged(appBarLayout, i);
            }
        }

        @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
        public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) {
            Intrinsics.checkNotNullParameter(state, "state");
            Iterator<AppBarStateChangeListener> it = this.b.P.iterator();
            while (it.hasNext()) {
                it.next().LIZ(appBarLayout, state, i);
            }
        }
    };
    public final C988380bib R = new InterfaceC989510bkQ() { // from class: X.0bib
        @Override // X.InterfaceC989510bkQ
        public final void LIZ(String pageUniqueId) {
            Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
            if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && !this.a.CV().a) {
                this.a.CV().LIZ(pageUniqueId);
                CrashlyticsWrapper.log("NearbyC2FragmentV2", "AnnieXLiteFragment onStart");
            }
        }

        @Override // X.InterfaceC989510bkQ
        public final void LIZIZ(String pageUniqueId) {
            Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieXLiteFragment onDismiss state: currentState ");
            Lifecycle.State currentState = this.a.getLifecycle().getCurrentState();
            Lifecycle.State state = Lifecycle.State.CREATED;
            sb.append(currentState.isAtLeast(state));
            sb.append("isAnnieXLiteShow ");
            sb.append(this.a.CV().a);
            sb.append(" isSameFragment ");
            C988440bih c988440bihCV = this.a.CV();
            c988440bihCV.getClass();
            sb.append(TextUtils.equals(pageUniqueId, c988440bihCV.b));
            CrashlyticsWrapper.log("NearbyC2FragmentV2", StringBuilderCache.release(sb));
            if (this.a.getLifecycle().getCurrentState().isAtLeast(state) && this.a.CV().a) {
                C988440bih c988440bihCV2 = this.a.CV();
                c988440bihCV2.getClass();
                if (TextUtils.equals(pageUniqueId, c988440bihCV2.b)) {
                    this.a.CV().LIZIZ(pageUniqueId);
                    CrashlyticsWrapper.log("NearbyC2FragmentV2", "AnnieXLiteFragment onDismiss");
                }
            }
        }
    };

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/aweme/groupon/container/impl/NearbyC2FragmentV2";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NearbyC2FragmentV2";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_tab_location_refresh_real_time", "sktk");
        try {
            NV(view, bundle);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment
    public final C981140bWv IV() {
        C981140bWv c981140bWv = this.C;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            return null;
        }
        return c981140bWv;
    }

    public final C972280bId RV() {
        return (C972280bId) this.L.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC994480bsR
    public final String f1() {
        NearbyPageType nearbyPageType = this.f7938m;
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY && nearbyPageType != NearbyPageType.PAGE_GROUP_BUY) {
            return "NearByFragment";
        }
        return "NearByFragmentGroupBuy";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final InterfaceC978810bTA uj() {
        return (C978710bT0) this.T.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final InterfaceC980900bWX Qy() {
        C984700bcf c984700bcf = C984700bcf.LIZIZ;
        C981140bWv c981140bWv = this.C;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv = null;
        }
        return c984700bcf.LIZ(c981140bWv);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.onDestroyView();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final InterfaceC988490bim rt() {
        C988970bjY c988970bjY = C988970bjY.LIZIZ;
        C981140bWv c981140bWv = this.C;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv = null;
        }
        return c988970bjY.LIZ(c981140bWv);
    }

    public final NearbyTabPinTopDelegate PV() {
        NearbyTabPinTopDelegate nearbyTabPinTopDelegate;
        NearbyTabPinTopDelegate nearbyTabPinTopDelegate2 = this.V;
        if (nearbyTabPinTopDelegate2 != null) {
            return nearbyTabPinTopDelegate2;
        }
        if (!C982170bYa.LIZ() && isAdded() && !isDetached() && C1002580c5V.LIZIZ.LIZ(this.f7938m).LIZIZ()) {
            nearbyTabPinTopDelegate = new NearbyTabPinTopDelegate(this.f7938m, this, HV());
        } else {
            nearbyTabPinTopDelegate = null;
        }
        this.V = nearbyTabPinTopDelegate;
        return nearbyTabPinTopDelegate;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C988440bih c988440bihCV = CV();
        if (c988440bihCV != null && c988440bihCV.a) {
            CrashlyticsWrapper.log("NearbyC2FragmentV2", "AnnieXLiteFragment show, onPause skip");
            return;
        }
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.onPause();
        if (!GrouponContainerOptExperiment.LIZ() || !C012K.LIZ) {
            return;
        }
        C1000780c2b c1000780c2b = C1000780c2b.LIZ;
        C1000780c2b.LIZLLL(this.f7938m, false);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C988440bih c988440bihCV = CV();
        if (c988440bihCV != null && c988440bihCV.a) {
            CrashlyticsWrapper.log("NearbyC2FragmentV2", "AnnieXLiteFragment show, onStart skip");
            return;
        }
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.onStart();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C988440bih c988440bihCV = CV();
        if (c988440bihCV != null && c988440bihCV.a) {
            CrashlyticsWrapper.log("NearbyC2FragmentV2", "AnnieXLiteFragment show, onStop skip");
            return;
        }
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.onStop();
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().getConfigSetter().unmute();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989490bkO
    public final void wU() {
        C999050bzo c999050bzo;
        Integer triggerType;
        String str;
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.f7938m);
        if (nearbyUndertakePerfOptManagerLIZ != null) {
            C981140bWv c981140bWv = this.C;
            if (c981140bWv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                c981140bWv = null;
            }
            nearbyUndertakePerfOptManagerLIZ.LJFF(c981140bWv);
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
        if (c993790brKLJIIL != null && (str = c993790brKLJIIL.LJJJJL) != null) {
            C979050bTY c979050bTYLIZ = C979170bTk.LIZ(this.f7938m.getEnterFrom());
            if (c979050bTYLIZ != null) {
                c979050bTYLIZ.bl1(str);
            }
            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(this.f7938m);
            if (c993790brKLJIIL2 != null) {
                c993790brKLJIIL2.LJJJJL = null;
            }
        }
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.f7938m);
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            nearbyOpenSubPageHandlerLJIIJ.LJ(this.f7938m, true, false);
        }
        C993790brK c993790brKLJIIL3 = C989900bl3.LJIIL(this.f7938m);
        if (c993790brKLJIIL3 != null && (c999050bzo = c993790brKLJIIL3.LJIJJ) != null && ((triggerType = c999050bzo.LIZ.getTriggerType()) == null || triggerType.intValue() != 4)) {
            c999050bzo.LIZ();
        }
        HV().getOnEnterNearby().setValue(Boolean.TRUE);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0bjf] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0bXl] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0bib] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0bYd] */
    public NearbyC2FragmentV2() {
        if (NearbyC2FeedJatoBoostExp.LIZ()) {
            ThreadPoolHelper.getDefaultExecutor().execute(RunnableC1916820zs5.a);
        }
        C460860HvV.LIZ.LIZJ(getContext());
        C1013880cNj.LIZ.LIZIZ();
        C990330blk.LJ(PreloadDiamondTask.a);
        this.S = new InterfaceC981650bXk() { // from class: X.0bYd
            public final C982210bYe LIZ;

            @Override // X.InterfaceC981650bXk
            public final InterfaceC982050bYO LJI() {
                return this.LIZ;
            }

            @Override // X.InterfaceC981650bXk
            public final boolean LIZJ() {
                return this.LIZIZ.E;
            }

            @Override // X.InterfaceC981650bXk
            public final C981570bXc LJFF() {
                return this.LIZIZ.G;
            }

            @Override // X.InterfaceC981650bXk
            public final AppBarStateChangeListener LJII() {
                return this.LIZIZ.Q;
            }

            @Override // X.InterfaceC981650bXk
            public final InterfaceC981130bWu LJ() {
                C987510bhC c987510bhC = this.LIZIZ.z;
                if (c987510bhC == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("c2Container");
                    return null;
                }
                return c987510bhC;
            }

            @Override // X.InterfaceC981650bXk
            public final NearbyC2DialogHelper LJIIIZ() {
                return (NearbyC2DialogHelper) this.LIZIZ.H.getValue();
            }

            @Override // X.InterfaceC981650bXk
            public void onRefreshEvent(C973600bKl c973600bKl) {
                if (c973600bKl != null) {
                    this.LIZIZ.onRefresh(c973600bKl);
                }
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0bYe] */
            {
                this.LIZ = new InterfaceC982050bYO() { // from class: X.0bYe
                    @Override // X.InterfaceC982050bYO
                    public final C982080bYR LIZ() {
                        return (C982080bYR) nearbyC2FragmentV2.K.getValue();
                    }
                };
            }

            @Override // X.InterfaceC981650bXk
            public final void LIZ(AppBarStateChangeListener appBarStateChangeListener) {
                if (appBarStateChangeListener != null) {
                    this.LIZIZ.P.remove(appBarStateChangeListener);
                }
            }

            @Override // X.InterfaceC981650bXk
            public final void LJIIIIZZ(AppBarStateChangeListener appBarStateChangeListener) {
                if (appBarStateChangeListener != null) {
                    this.LIZIZ.P.addIfAbsent(appBarStateChangeListener);
                }
            }

            @Override // X.InterfaceC981650bXk
            public final void LIZIZ(C981620bXh listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                InterfaceC980900bWX interfaceC980900bWXQy = this.LIZIZ.Qy();
                if (interfaceC980900bWXQy != null) {
                    interfaceC980900bWXQy.removeScrollListener(listener);
                }
            }

            @Override // X.InterfaceC981650bXk
            public final void LIZLLL(C981620bXh listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                InterfaceC980900bWX interfaceC980900bWXQy = this.LIZIZ.Qy();
                if (interfaceC980900bWXQy != null) {
                    interfaceC980900bWXQy.LJLZ(listener);
                }
            }
        };
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 100));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(91));
    }

    public final void OV() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        C993790brK undertakeParams;
        if (!GrouponContainerOptExperiment.LIZ() || !getUserVisibleHint()) {
            return;
        }
        C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
        NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(this.f7938m);
        if (nearbyLifecycleLIZ != null) {
            nearbyLifecycleLIZ.LIZ();
        }
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType nearbyPageType = this.f7938m;
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        Boolean boolValueOf4 = null;
        if (newNearbyUndertakeManagerLIZ != null) {
            boolValueOf = Boolean.valueOf(newNearbyUndertakeManagerLIZ.getUndertakeFromEnterNearby());
        } else {
            boolValueOf = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf, false)) {
            return;
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(this.f7938m);
        if (newNearbyUndertakeManagerLIZ2 != null) {
            newNearbyUndertakeManagerLIZ2.setUndertakeFromEnterNearby(false);
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(this.f7938m);
        if (newNearbyUndertakeManagerLIZ3 != null) {
            boolValueOf2 = Boolean.valueOf(newNearbyUndertakeManagerLIZ3.isUndertakeState());
        } else {
            boolValueOf2 = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf2, false)) {
            return;
        }
        HV().updateEnableSwitchPullType(false);
        if (GrouponContainerOptExperiment.LIZ()) {
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ4 = C972480bIx.LIZ(this.f7938m);
            if (newNearbyUndertakeManagerLIZ4 != null) {
                boolValueOf3 = Boolean.valueOf(newNearbyUndertakeManagerLIZ4.isDualFirstResultGet());
            } else {
                boolValueOf3 = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf3, false)) {
                NearbyUndertakeScene nearbyUndertakeScene = NearbyUndertakeScene.DUAL;
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ5 = C972480bIx.LIZ(this.f7938m);
                if (newNearbyUndertakeManagerLIZ5 != null && (undertakeParams = newNearbyUndertakeManagerLIZ5.getUndertakeParams()) != null) {
                    boolValueOf4 = Boolean.valueOf(undertakeParams.LJIILJJIL);
                }
                if (C547560LSt.LIZLLL(boolValueOf4, false)) {
                    CrashlyticsWrapper.log(4, "NearbyForceSwitchCity", "not cold start clearForceCity, under take without force city, change to current\"");
                    C1009660cGv.LIZ(new C995390btu(C1006140cBF.LIZIZ(this.f7938m), true, this.f7938m, true));
                } else {
                    CrashlyticsWrapper.log(4, "NearbyForceSwitchCity", "not cold start, no need clear");
                    C1009660cGv.LIZ(new C994460bsP(false, nearbyUndertakeScene, this.f7938m, 39));
                }
            }
        }
    }

    public final void VV() {
        Boolean boolValueOf;
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ;
        NearbyBottomDialogStruct guideContext;
        C993790brK undertakeParams;
        String str;
        if (!GrouponContainerOptExperiment.LIZ() || !getUserVisibleHint()) {
            return;
        }
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType nearbyPageType = this.f7938m;
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(nearbyPageType);
        Boolean boolValueOf2 = null;
        if (newNearbyUndertakeManagerLIZ2 != null) {
            boolValueOf = Boolean.valueOf(newNearbyUndertakeManagerLIZ2.getUndertakeFromResumeNearby());
        } else {
            boolValueOf = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf, false)) {
            return;
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(this.f7938m);
        if (newNearbyUndertakeManagerLIZ3 != null) {
            boolValueOf2 = Boolean.valueOf(newNearbyUndertakeManagerLIZ3.isUndertakeState());
        }
        if (!C547560LSt.LIZLLL(boolValueOf2, false)) {
            return;
        }
        C1022420cbV c1022420cbV = C1022420cbV.LIZ;
        C1022420cbV.LIZ.LIZ(RSState.JUMP_FINISH, "resumeNearbyWitchUndertake", MapsKt__MapsKt.emptyMap());
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ4 = C972480bIx.LIZ(this.f7938m);
        if (newNearbyUndertakeManagerLIZ4 != null && (undertakeParams = newNearbyUndertakeManagerLIZ4.getUndertakeParams()) != null && (str = undertakeParams.LJJJJL) != null) {
            C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this);
            if (c979050bTYLIZ != null) {
                c979050bTYLIZ.bl1(str);
            }
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ5 = C972480bIx.LIZ(this.f7938m);
            if (newNearbyUndertakeManagerLIZ5 != null) {
                newNearbyUndertakeManagerLIZ5.clearAtomicTask();
            }
        }
        if (GrouponContainerOptExperiment.LIZ() && (newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(this.f7938m)) != null && (guideContext = newNearbyUndertakeManagerLIZ.getGuideContext()) != null && guideContext.getHalfScreen() != null) {
            fj().LIZJ();
            InterfaceC981300bXB interfaceC981300bXB = (InterfaceC981300bXB) nM(InterfaceC981300bXB.class);
            if (interfaceC981300bXB != null) {
                interfaceC981300bXB.ND0(true);
            }
        }
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ6 = C972480bIx.LIZ(this.f7938m);
        if (newNearbyUndertakeManagerLIZ6 != null) {
            newNearbyUndertakeManagerLIZ6.setUndertakeFromResumeNearby(false);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.onDestroy();
        C1002590c5W.LIZ(this.f7938m).unregister(this);
        C972830bJW<GrouponHomePageRepository> c972830bJW = GrouponHomePageRepository.LJIIIZ;
        NearbyPageType pageType = this.f7938m;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C972830bJW<GrouponHomePageRepository> c972830bJW2 = GrouponHomePageRepository.LJIIIZ;
        synchronized (c972830bJW2) {
            c972830bJW2.LIZIZ.remove(pageType);
        }
        C976320bP9 c976320bP9LIZ = C981940bYD.LIZ(getActivity(), this.f7938m);
        if (c976320bP9LIZ != null) {
            c976320bP9LIZ.a.setValue(null);
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx c990460blxGV = GV();
        c788130Up6.getClass();
        C788130Up6.LJIIJJI(c990460blxGV);
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJJJZ(this.f7941O);
        }
        C981160bWx c981160bWx = this.B;
        if (c981160bWx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2Context");
            c981160bWx = null;
        }
        C981160bWx.LJI.remove(c981160bWx.LIZ.getServerCode());
        if (GrouponContainerOptExperiment.LIZ()) {
            NearbyTabPinTopDelegate nearbyTabPinTopDelegatePV = PV();
            if (nearbyTabPinTopDelegatePV != null) {
                nearbyTabPinTopDelegatePV.LJ();
            }
            C988360biZ.LIZIZ(this.f7938m);
            C972830bJW<NearbyLifecycle> c972830bJW3 = NearbyLifecycle.LIZJ;
            NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(this.f7938m);
            if (nearbyLifecycleLIZ != null) {
                nearbyLifecycleLIZ.LIZIZ(null);
            }
            NearbyLifecycle nearbyLifecycleLIZ2 = C989090bjk.LIZ(this.f7938m);
            if (nearbyLifecycleLIZ2 != null) {
                ((ArrayList) nearbyLifecycleLIZ2.LIZIZ).remove(this);
            }
            C998170byO.LIZ.clear();
            ((LinkedHashMap) C998170byO.LIZIZ).clear();
        }
        if (this.f7938m == NearbyPageType.TAB_GROUP_BUY && GrouponFeedAnniexLifecycleOpt.LIZ()) {
            String enterFrom = this.f7938m.getEnterFrom();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Map<String, InterfaceC989510bkQ> map = C989210bjw.LIZ;
            if (map.containsKey(enterFrom)) {
                map.remove(enterFrom);
            }
        }
        NearbyPageType pageType2 = this.f7938m;
        Intrinsics.checkNotNullParameter(pageType2, "pageType");
        C1003890c7c.LIZ.put(pageType2, Boolean.FALSE);
        Nita.INSTANCE.getClass();
        Nita.LJIIZILJ("groupon_container_view_groupon_tag");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        NearbyUndertakeState state;
        NearbyPageType nearbyPageType;
        C993790brK undertakeParams;
        String str;
        String str2;
        NearbyUnderTakeStatus undertakeStatus;
        super.onResume();
        C988440bih c988440bihCV = CV();
        if (c988440bihCV != null && c988440bihCV.a) {
            CrashlyticsWrapper.log("NearbyC2FragmentV2", "AnnieXLiteFragment show, onResume skip");
            return;
        }
        C988300biT c988300biT = null;
        if (GrouponContainerOptExperiment.LIZ()) {
            C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
            NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.f7938m);
            if (nearbyHalfScreenFmpManagerLIZ != null) {
                nearbyHalfScreenFmpManagerLIZ.LIZLLL(StartState.ON_RESUME);
            }
            OV();
            VV();
            NearbyPageType nearbyPageType2 = this.f7938m;
            Intrinsics.checkNotNullParameter(nearbyPageType2, "<this>");
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType2);
            if (newNearbyUndertakeManagerLIZ != null && (undertakeStatus = newNearbyUndertakeManagerLIZ.getUndertakeStatus()) != null) {
                state = undertakeStatus.getState();
            } else {
                state = null;
            }
            if (state == NearbyUndertakeState.NEARBY_IN && (nearbyPageType = this.f7938m) != NearbyPageType.PAGE_GROUP_BUY) {
                c972480bIx.getClass();
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(nearbyPageType);
                if (newNearbyUndertakeManagerLIZ2 != null && (undertakeParams = newNearbyUndertakeManagerLIZ2.getUndertakeParams()) != null && undertakeParams.LJJIZ && C989900bl3.LJIIIIZZ(this.f7938m) == null) {
                    C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
                    if (c993790brKLJIIL != null) {
                        str = c993790brKLJIIL.LJJJ;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    if (this.f7938m == NearbyPageType.TAB_GROUP_BUY) {
                        str2 = "homepage_groupon";
                    } else {
                        str2 = "homepage_nearby";
                    }
                    C1009660cGv.LIZ(new C19787112Ne(str, str2));
                }
            }
            if (C012K.LIZ && this.E) {
                C1000780c2b c1000780c2b = C1000780c2b.LIZ;
                C1000780c2b.LIZLLL(this.f7938m, true);
            }
        }
        C988300biT c988300biT2 = this.D;
        if (c988300biT2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
        } else {
            c988300biT = c988300biT2;
        }
        c988300biT.onResume();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.N = interfaceC202449143g;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.A;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment
    @Subscribe
    public void onSetGroupChangeCityEvent(C989320bk7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onSetGroupChangeCityEvent(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void fmpFinished(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.LIZ(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefresh(C973600bKl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ.dependLifecycle()) {
            HV().refreshC2(event);
        } else {
            UV(event);
        }
    }

    public final void SV(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isHidden() && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) && this.E) {
            C988300biT c988300biT = this.D;
            if (c988300biT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c988300biT = null;
            }
            c988300biT.LIZIZ(params);
        }
    }

    public final void TV(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isHidden() && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) && this.E) {
            C988300biT c988300biT = this.D;
            if (c988300biT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c988300biT = null;
            }
            c988300biT.LIZJ(params);
        }
    }

    @Override // X.C1B2O
    @Deprecated(message = "Use handleResumeP")
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        this.E = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" handlePageResume ");
        sb.append(this.E);
        CrashlyticsWrapper.log("NearbyC2FragmentV2", StringBuilderCache.release(sb));
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.handlePageResume(z);
    }

    @Override // X.C1B2O
    @Deprecated(message = "Use handlePauseP")
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        this.E = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" handlePageStop ");
        sb.append(this.E);
        CrashlyticsWrapper.log("NearbyC2FragmentV2", StringBuilderCache.release(sb));
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.handlePageStop(z);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    @Subscribe
    public void onChangeCityEvent(C995390btu event) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!GrouponContainerOptExperiment.LIZ() || event.LJFF != this.f7938m || (activity = getActivity()) == null) {
            return;
        }
        super.onChangeCityEvent(event);
        C995370bts.LIZ(event, activity, NearbyFeedStyle.DUAL);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.getClass();
        Iterator it = ((ArrayList) c988300biT.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC988370bia) it.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            GV().LJ();
            if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                SV(new C981220bX3(NearbyPageLifecycleType.FRAGMENT_VISIBILITY));
                return;
            }
            return;
        }
        GV().LJFF();
        TV(new C981220bX3(NearbyPageLifecycleType.FRAGMENT_VISIBILITY));
    }

    @Subscribe
    public final void onNearbyCityChangeEvent(C990090blM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!GrouponContainerOptExperiment.LIZ() || event.LIZJ != this.f7938m) {
            return;
        }
        gp().LIZIZ(event, (C1000600c2J) this.U.getValue());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    @Subscribe
    public void onNearbyTabRefreshEvent(C994460bsP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f7938m != event.LIZJ) {
            return;
        }
        onRefresh(new C973600bKl(RefreshScene.NOW, RefreshType.REFRESH_FULL_AND_DUAL, null, null, null, null, false, null, 0, 508));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTriggerScene(C972400bIp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (GrouponRefreshRefactorExp.LIZIZ()) {
            ((InterfaceC972490bIy) this.f7940J.getValue()).LJFF(event);
        } else {
            ((InterfaceC972510bJ0) this.I.getValue()).LJII(event);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        this.E = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" handlePauseP ");
        sb.append(this.E);
        CrashlyticsWrapper.log("NearbyC2FragmentV2", StringBuilderCache.release(sb));
        C988300biT c988300biT = null;
        if (GrouponContainerOptExperiment.LIZ()) {
            if (c1690660tzJ != null && (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4)) {
                C1009660cGv.LIZ(new C08DE(this.f7938m));
            }
            NearbyTabPinTopDelegate nearbyTabPinTopDelegatePV = PV();
            if (nearbyTabPinTopDelegatePV != null) {
                nearbyTabPinTopDelegatePV.LIZIZ();
            }
            C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
            NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(this.f7938m);
            if (nearbyLifecycleLIZ != null) {
                nearbyLifecycleLIZ.LIZIZ(null);
            }
            if (C012K.LIZ) {
                C1000780c2b c1000780c2b = C1000780c2b.LIZ;
                C1000780c2b.LIZLLL(this.f7938m, false);
            }
        }
        GV().LIZ();
        C988300biT c988300biT2 = this.D;
        if (c988300biT2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
        } else {
            c988300biT = c988300biT2;
        }
        c988300biT.handlePauseP(c1690660tzJ);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        this.E = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" handleResumeP ");
        sb.append(this.E);
        CrashlyticsWrapper.log("NearbyC2FragmentV2", StringBuilderCache.release(sb));
        GV().LIZLLL();
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.handleResumeP(c1690660tzJ);
        if (GrouponContainerOptExperiment.LIZ()) {
            NearbyTabPinTopDelegate nearbyTabPinTopDelegatePV = PV();
            if (nearbyTabPinTopDelegatePV != null) {
                nearbyTabPinTopDelegatePV.LIZJ();
            }
            OV();
            FragmentActivity activity = getActivity();
            if (activity != null && this.f7938m == NearbyPageType.TAB_GROUP_BUY) {
                new GrouponTabMovingReminder(activity, null, null, null);
                GrouponTabMovingReminder.LJIIL();
                GrouponTabMovingReminder.LIZJ();
            }
            if (C012K.LIZ) {
                C1000780c2b c1000780c2b = C1000780c2b.LIZ;
                C1000780c2b.LIZLLL(this.f7938m, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (GrouponContainerOptExperiment.LIZ()) {
            NearbyTabPinTopDelegate nearbyTabPinTopDelegatePV = PV();
            if (nearbyTabPinTopDelegatePV != null) {
                nearbyTabPinTopDelegatePV.LIZLLL();
            }
            C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
            NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(this.f7938m);
            if (nearbyLifecycleLIZ != null) {
                ((ArrayList) nearbyLifecycleLIZ.LIZIZ).add(this);
            }
        }
        HV().getOnActivityCreated().setValue(bundle);
        HV().getC2RefreshEventLD().observe(GV(), new C507120Jnv(new ALambdaS907S0100000_23(this, 103)));
    }

    public final void UV(C973600bKl c973600bKl) {
        C981140bWv c981140bWv = null;
        if (GrouponRefreshRefactorExp.LIZIZ()) {
            InterfaceC972490bIy interfaceC972490bIy = (InterfaceC972490bIy) this.f7940J.getValue();
            C972280bId c972280bIdRV = RV();
            C981140bWv c981140bWv2 = this.C;
            if (c981140bWv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                c981140bWv2 = null;
            }
            interfaceC972490bIy.LIZLLL(new C972410bIq(c973600bKl, c972280bIdRV, c981140bWv2, null), new C972460bIv(), new ALambdaS496S0200000_23(c973600bKl, this, 15));
            return;
        }
        if (!c973600bKl.LJI) {
            if (c973600bKl.LIZIZ.showLoading()) {
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.A;
                if (feedSwipeRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                    feedSwipeRefreshLayout = null;
                }
                feedSwipeRefreshLayout.LJIIIIZZ(true, false);
            }
            if (c973600bKl.LIZIZ.scroll2Top()) {
                InterfaceC980900bWX interfaceC980900bWXQy = Qy();
                if (interfaceC980900bWXQy != null) {
                    interfaceC980900bWXQy.j5(false);
                }
                C972550bJ4 c972550bJ4 = C972550bJ4.LIZIZ;
                C981140bWv c981140bWv3 = this.C;
                if (c981140bWv3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                } else {
                    c981140bWv = c981140bWv3;
                }
                InterfaceC972900bJd interfaceC972900bJdLIZ = c972550bJ4.LIZ(c981140bWv);
                if (interfaceC972900bJdLIZ != null) {
                    interfaceC972900bJdLIZ.dD();
                }
            }
        }
        ((InterfaceC972510bJ0) this.I.getValue()).LIZJ(c973600bKl, RV(), new ALambdaS496S0200000_23(c973600bKl, this, 16));
        if (!c973600bKl.LIZIZ.scroll2Top()) {
            return;
        }
        HV().getHideLiveWindow().postValue(Boolean.TRUE);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.C1B2O
    public final boolean nf(boolean z) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = null;
        if (GrouponRefreshRefactorExp.LIZIZ()) {
            InterfaceC972490bIy interfaceC972490bIy = (InterfaceC972490bIy) this.f7940J.getValue();
            C973600bKl c973600bKl = new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_BOTTOM_NAV, null, null, null, null, false, null, 0, 508);
            C972280bId c972280bIdRV = RV();
            C981140bWv c981140bWv = this.C;
            if (c981140bWv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                c981140bWv = null;
            }
            interfaceC972490bIy.LIZLLL(new C972410bIq(c973600bKl, c972280bIdRV, c981140bWv, null), new C972460bIv(), new ALambdaS907S0100000_23(this, 104));
            return true;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.A;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        feedSwipeRefreshLayout2.LJIIIIZZ(true, false);
        if (C972440bIt.LIZ && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.A;
            if (feedSwipeRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                feedSwipeRefreshLayout = feedSwipeRefreshLayout3;
            }
            TimonTransmit.android_view_View_post(feedSwipeRefreshLayout, new Runnable() { // from class: X.0bc3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                    C999570c0e.LIZ(this.a.f7938m);
                    FeedSwipeRefreshLayout feedSwipeRefreshLayout4 = this.a.A;
                    if (feedSwipeRefreshLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                        feedSwipeRefreshLayout4 = null;
                    }
                    feedSwipeRefreshLayout4.LJIIIIZZ(false, true);
                }
            });
            C976490bPQ.LIZIZ(this.f7938m, true);
            return false;
        }
        ((InterfaceC972510bJ0) this.I.getValue()).LIZJ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_BOTTOM_NAV, null, null, null, null, false, null, 0, 508), RV(), new ALambdaS907S0100000_23(this, 105));
        HV().getHideGuideUp().postValue(5);
        HV().getHideLiveWindow().postValue(Boolean.TRUE);
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
        if (c993790brKLJIIL != null) {
            c993790brKLJIIL.LJJJJJ = true;
        }
        return true;
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        String str = null;
        if (z) {
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.f7938m);
            if (nearbyC2FmpManagerLIZIZ != null) {
                nearbyC2FmpManagerLIZIZ.LJJJJZI();
            }
            NearbyPageType nearbyPageType = this.f7938m;
            if (nearbyPageType == NearbyPageType.PAGE_GROUP_BUY) {
                boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyPageType);
                if (nearbyEnterStatusHelperLIZ != null) {
                    str = nearbyEnterStatusHelperLIZ.LIZ().LIZJ;
                }
                C989870bl0.LIZ = str;
            }
            if (!this.F) {
                C980760bWJ c980760bWJEV = EV();
                c980760bWJEV.b = c980760bWJEV.Zk1();
            } else {
                this.F = false;
            }
        } else {
            if (this.f7938m == NearbyPageType.PAGE_GROUP_BUY) {
                C989870bl0.LIZ = null;
            }
            C997040bwZ.LIZJ(this.f7938m);
        }
        if (GrouponContainerOptExperiment.LIZ()) {
            if (z) {
                C972830bJW<NearbyHalfScreenFmpManager> c972830bJW2 = NearbyHalfScreenFmpManager.LJIIJ;
                NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.f7938m);
                if (nearbyHalfScreenFmpManagerLIZ != null) {
                    nearbyHalfScreenFmpManagerLIZ.LIZLLL(StartState.ON_RESUME);
                }
                NearbyPageType pageType = this.f7938m;
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                C988360biZ.LIZ.put(pageType.name(), Boolean.TRUE);
                C1002590c5W.LIZJ(pageType, "nearby_bubble_guide").storeLong("nearby_bubble_last_enter_nearby", System.currentTimeMillis());
            }
            if (!C012K.LIZ) {
                C1000780c2b c1000780c2b = C1000780c2b.LIZ;
                C1000780c2b.LIZLLL(this.f7938m, z);
            }
            OV();
            VV();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        LaunchParams launchParams;
        InterfaceC975600bNz interfaceC975600bNz;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (launchParams = (LaunchParams) arguments.getParcelable("nearby_c2_launch_params")) == null) {
            launchParams = new LaunchParams(0);
        }
        KV(launchParams.a);
        C1002590c5W.LIZ(this.f7938m).register(this);
        if (GrouponContainerOptExperiment.LIZ()) {
            InterfaceC1002600c5X interfaceC1002600c5XLIZ = C1002580c5V.LIZIZ.LIZ(this.f7938m);
            Intrinsics.checkNotNullParameter(interfaceC1002600c5XLIZ, "<set-?>");
            this.o = interfaceC1002600c5XLIZ;
            NearbyContainerViewModel nearbyContainerViewModel = (NearbyContainerViewModel) ViewModelProviders.of(this, new C1007090cCm(this.f7938m)).get(NearbyContainerViewModel.class);
            Intrinsics.checkNotNullParameter(nearbyContainerViewModel, "<set-?>");
            this.n = nearbyContainerViewModel;
            HV().showSearchUI(FV().LIZJ().LIZIZ());
            HV().showSwitchBtnUI(FV().LIZJ().LJ());
            NearbyPageType nearbyPageType = this.f7938m;
            if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY && NearbyC2FeedMemoryDetailUploadExp.LIZ(nearbyPageType)) {
                C985260bdZ.LJ(this.f7938m);
                TransmitHandler transmitHandler = C985260bdZ.LIZ;
                if (transmitHandler != null) {
                    transmitHandler.post(RunnableC985350bdi.a);
                }
            }
        }
        if (this.f7938m == NearbyPageType.TAB_GROUP_BUY && ActivityResourceOptExp.LIZJ()) {
            GrouponResourcePreloader.LIZ.LJIIIIZZ();
        }
        C988480bil c988480bil = new C988480bil();
        c988480bil.LIZ = this.S;
        if (GrouponRefreshRefactorExp.LIZIZ()) {
            interfaceC975600bNz = (InterfaceC975600bNz) this.f7940J.getValue();
        } else {
            interfaceC975600bNz = (InterfaceC975600bNz) this.I.getValue();
        }
        c988480bil.LIZIZ = interfaceC975600bNz;
        c988480bil.LIZJ = (CommonResourceAbility) this.M.getValue();
        c988480bil.LIZLLL = this.p;
        c988480bil.LJ = FV().LIZLLL().LIZ();
        c988480bil.LJFF = HV();
        c988480bil.LJI = new ALambdaS854S0100000_23(this, 104);
        C988310biU c988310biU = new C988310biU(this, this.f7938m, GV(), c988480bil);
        this.B = new C981160bWx(this.f7938m, this, GV(), FV(), HV(), EV(), c988310biU, this);
        C981140bWv c981140bWv = new C981140bWv(c988310biU, this);
        this.C = c981140bWv;
        C988300biT c988300biT = new C988300biT(c981140bWv);
        this.D = c988300biT;
        c988300biT.onCreate();
        if (GrouponContainerOptExperiment.LIZ()) {
            C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
            NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.f7938m);
            if (nearbyHalfScreenFmpManagerLIZ != null) {
                nearbyHalfScreenFmpManagerLIZ.LIZLLL(StartState.ON_CREATE);
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC994470bsQ
    public final void s(String str, String str2) {
        String str3;
        C979700bUb undertakeCityHandler;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        C979700bUb undertakeCityHandler2;
        JSONObject jSONObject2;
        C979700bUb undertakeCityHandler3;
        JSONObject jSONObject3;
        String str4 = "";
        if (GrouponContainerOptExperiment.LIZ()) {
            C994330bsC.LJIIJJI(this.f7938m, getActivity(), str, str2, new ALambdaS234S1100000_23(this, str, 0));
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            NearbyPageType nearbyPageType = this.f7938m;
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
            if (newNearbyUndertakeManagerLIZ != null && (undertakeCityHandler = newNearbyUndertakeManagerLIZ.getUndertakeCityHandler()) != null && (jSONObject = undertakeCityHandler.LIZLLL) != null && (strOptString = jSONObject.optString("city_code")) != null && strOptString.length() > 0) {
                NearbyCities.CityBean cityBean = new NearbyCities.CityBean();
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(this.f7938m);
                if (newNearbyUndertakeManagerLIZ2 == null || (undertakeCityHandler3 = newNearbyUndertakeManagerLIZ2.getUndertakeCityHandler()) == null || (jSONObject3 = undertakeCityHandler3.LIZLLL) == null || (strOptString2 = jSONObject3.optString("roam_city_name")) == null) {
                    strOptString2 = "";
                }
                cityBean.setName(strOptString2);
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(this.f7938m);
                if (newNearbyUndertakeManagerLIZ3 == null || (undertakeCityHandler2 = newNearbyUndertakeManagerLIZ3.getUndertakeCityHandler()) == null || (jSONObject2 = undertakeCityHandler2.LIZLLL) == null || (strOptString3 = jSONObject2.optString("city_code")) == null) {
                    strOptString3 = "";
                }
                cityBean.setCode(strOptString3);
                C1006140cBF.LJIJJLI(cityBean);
                C1006140cBF.LJIL(cityBean, this.f7938m);
            }
        }
        HV().getOnEnter().setValue(TuplesKt.to(str, str2));
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.f7938m);
        if (nearbyEnterStatusHelperLIZ != null) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            nearbyEnterStatusHelperLIZ.LIZIZ = str3;
            if (str2 != null) {
                str4 = str2;
            }
            nearbyEnterStatusHelperLIZ.LIZJ = str4;
        }
        if (this.f7938m == NearbyPageType.TAB_NEARBY) {
            C998990bzi.LIZIZ(false);
        }
        String str5 = null;
        if (C989900bl3.LJIILJJIL(this.f7938m)) {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
            if (c993790brKLJIIL != null) {
                str5 = c993790brKLJIIL.LJJJJJL;
            }
            BtmSDK.INSTANCE.updateBtmPage(this, str5);
        }
        C1022420cbV c1022420cbV = C1022420cbV.LIZ;
        RSState rSState = RSState.JUMP_FINISH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFrom_");
        sb.append(str);
        sb.append("_enterMethod_");
        sb.append(str2);
        C1022420cbV.LIZ.LIZ(rSState, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
    }

    public final void NV(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C972830bJW<DopDiamondTraceHelper> c972830bJW = DopDiamondTraceHelper.LJIIIIZZ;
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C989080bjj.LIZ(this.f7938m);
        if (dopDiamondTraceHelperLIZ != null) {
            dopDiamondTraceHelperLIZ.LJFF("before_request");
        }
        int paddingBottom = view.getPaddingBottom();
        C981140bWv c981140bWv = this.C;
        C988300biT c988300biT = null;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv = null;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingRight(), view.getPaddingTop(), paddingBottom + c981140bWv.getPaddingBottom());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ViewGroup viewGroup = (ViewGroup) view;
        C981140bWv c981140bWv2 = this.C;
        if (c981140bWv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv2 = null;
        }
        this.z = new C987510bhC(contextRequireContext, viewGroup, c981140bWv2);
        C988300biT c988300biT2 = this.D;
        if (c988300biT2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT2 = null;
        }
        c988300biT2.onViewCreated(view, bundle);
        C987510bhC c987510bhC = this.z;
        if (c987510bhC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Container");
            c987510bhC = null;
        }
        this.A = c987510bhC.LJII;
        C981140bWv c981140bWv3 = this.C;
        if (c981140bWv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv3 = null;
        }
        if (c981140bWv3.getPageType() != NearbyPageType.PAGE_GROUP_BUY) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.A;
            if (feedSwipeRefreshLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout = null;
            }
            feedSwipeRefreshLayout.y.setVisibility(4);
        }
        MV(ExtKt.LJ(5), GV());
        if (GrouponContainerOptExperiment.LIZ()) {
            C988360biZ.LIZ(this.f7938m);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.refreshTheme(Boolean.FALSE);
            }
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.A;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        feedSwipeRefreshLayout2.setOnSwipeChangeListener(this.N);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.A;
        if (feedSwipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout3 = null;
        }
        feedSwipeRefreshLayout3.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2$initRefreshHandler$1
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                FeedSwipeRefreshLayout feedSwipeRefreshLayout4 = null;
                if (GrouponRefreshRefactorExp.LIZIZ()) {
                    InterfaceC972490bIy interfaceC972490bIy = (InterfaceC972490bIy) this.a.f7940J.getValue();
                    C973600bKl c973600bKl = new C973600bKl(RefreshScene.NOW, RefreshType.PULL_DOWN, null, null, null, null, false, null, 0, 508);
                    C972280bId c972280bIdRV = this.a.RV();
                    C981140bWv c981140bWv4 = this.a.C;
                    if (c981140bWv4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                        c981140bWv4 = null;
                    }
                    interfaceC972490bIy.LIZLLL(new C972410bIq(c973600bKl, c972280bIdRV, c981140bWv4, null), new C972460bIv(), new ALambdaS907S0100000_23(this.a, 101));
                    return;
                }
                if (C972440bIt.LIZ && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    FeedSwipeRefreshLayout feedSwipeRefreshLayout5 = this.a.A;
                    if (feedSwipeRefreshLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                    } else {
                        feedSwipeRefreshLayout4 = feedSwipeRefreshLayout5;
                    }
                    final NearbyC2FragmentV2 nearbyC2FragmentV2 = this.a;
                    TimonTransmit.android_view_View_post(feedSwipeRefreshLayout4, new Runnable() { // from class: X.0bc4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                            FeedSwipeRefreshLayout feedSwipeRefreshLayout6 = nearbyC2FragmentV2.A;
                            if (feedSwipeRefreshLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                                feedSwipeRefreshLayout6 = null;
                            }
                            feedSwipeRefreshLayout6.LJIIIIZZ(false, true);
                        }
                    });
                    C976490bPQ.LIZIZ(this.a.f7938m, false);
                    return;
                }
                ((InterfaceC972510bJ0) this.a.I.getValue()).LIZJ(new C973600bKl(RefreshScene.NOW, RefreshType.PULL_DOWN, null, null, null, null, false, null, 0, 508), this.a.RV(), new ALambdaS907S0100000_23(this.a, 102));
                C972830bJW<NearbyFeedDurationMgr> c972830bJW2 = NearbyFeedDurationMgr.LJIILL;
                NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.a.f7938m);
                if (nearbyFeedDurationMgrLIZ != null) {
                    nearbyFeedDurationMgrLIZ.LIZLLL("onPullDown...");
                    if (nearbyFeedDurationMgrLIZ.LJFF <= 0) {
                        nearbyFeedDurationMgrLIZ.LJFF = System.currentTimeMillis();
                    }
                }
                this.a.HV().getHideLiveWindow().postValue(Boolean.TRUE);
                C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.a.f7938m);
                if (c993790brKLJIIL == null) {
                    return;
                }
                c993790brKLJIIL.LJJJJJ = true;
            }
        });
        RefreshScene refreshScene = RefreshScene.NOW;
        RefreshType refreshType = RefreshType.INIT;
        InterfaceC980900bWX interfaceC980900bWXQy = Qy();
        if (interfaceC980900bWXQy != null && interfaceC980900bWXQy.Nf()) {
            z = true;
        } else {
            z = false;
        }
        C979490bUG.LIZ(new C973600bKl(refreshScene, refreshType, null, null, null, null, z, null, 0, 444), this.f7938m);
        C988300biT c988300biT3 = this.D;
        if (c988300biT3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
        } else {
            c988300biT = c988300biT3;
        }
        c988300biT.LJI(view);
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJIJJLI(GV(), this.f7941O);
        }
        if (this.f7938m == NearbyPageType.TAB_GROUP_BUY && GrouponFeedAnniexLifecycleOpt.LIZ()) {
            String enterFrom = this.f7938m.getEnterFrom();
            C988380bib listener = this.R;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Map<String, InterfaceC989510bkQ> map = C989210bjw.LIZ;
            if (!map.containsKey(enterFrom)) {
                map.put(enterFrom, listener);
            }
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewLJIIIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C988300biT c988300biT = this.D;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c988300biT = null;
        }
        c988300biT.onCreateView(inflater, viewGroup, bundle);
        if (GrouponRefreshRefactorExp.LIZ() && viewGroup != null) {
            return C1003890c7c.LIZ(R.layout.__res_0x7f0d2689, viewGroup);
        }
        C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
        if (NearbyC2MultiTabOptExperiment.LJ(this.f7938m) && (viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d2689, getContext(), "homepage_groupon")) != null) {
            return viewLJIIIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2689, viewGroup, false);
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
