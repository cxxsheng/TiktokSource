package com.ss.android.ugc.aweme.ml.video.channel;

import X.AbstractC21647719h2;
import X.C05WE;
import X.C1227850hwq;
import X.C1690660tzJ;
import X.C1701900uHR;
import X.C1B2O;
import X.C1B52;
import X.C1B5H;
import X.C1BRZ;
import X.C1BUA;
import X.C1I11;
import X.C21331418Td;
import X.C2203401B5j;
import X.C2203591B6c;
import X.C2209831BUc;
import X.C2236081CXb;
import X.C565630M0g;
import X.InterfaceC1297170jke;
import X.InterfaceC1340580ksf;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2207741BMb;
import X.InterfaceC933860aIf;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.MLVideoChannelComponentsRoot;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelLifecycleOwner;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class MLVideoChannelFragment extends C1B2O implements LazyFragmentPagerAdapter.Laziable, C1BUA, InterfaceC202384140t, InterfaceC933860aIf {
    public AbstractC21647719h2 n;
    public C2Feed q;
    public Observer<C1I11> r;
    public final Lazy l = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1B52.class), new ALambdaS838S0100000_7((Fragment) this, 1074), null);

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11326m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 601));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 881));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 880));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 879));

    @Override // X.C1BUA
    public final void XC() {
    }

    @Override // X.C1B2O, X.C1BKF
    public final String getEventType() {
        return "homepage_mediumvideo";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/channel/MLVideoChannelFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MLVideoChannelFragment";
    }

    @Override // X.C1B2O
    public final void AV() {
        super.AV();
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIJJI(getUserVisibleHint());
    }

    public final MLVideoChannelComponentsRoot BV() {
        return (MLVideoChannelComponentsRoot) this.s.getValue();
    }

    public final MLVideoChannelLifecycleOwner CV() {
        return (MLVideoChannelLifecycleOwner) this.o.getValue();
    }

    public C1B52 EV() {
        return (C1B52) this.l.getValue();
    }

    @Override // X.C1B2O
    public final void zV() {
        super.zV();
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJIIIZ(getUserVisibleHint());
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        BV().LJIILL();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.r;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        this.r = null;
        super.onDestroyView();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        getLifecycle().removeObserver(BV());
        BV().LJIJ();
        super.onDetach();
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        BV().Pf(interfaceC202449143g);
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return BV().nf(z);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        BV().LJIILIIL(newConfig);
    }

    @Override // X.C1B2O
    public final void vV(long j) {
        super.vV(j);
        BV().LIZ();
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        CV().LIZ(z);
        BV().handlePageStop(z);
        OVideoResolutionUtils.LIZ();
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        PageMonitor.LJJLJ = false;
        CV().LIZIZ(c1690660tzJ);
        BV().LJIIIZ(c1690660tzJ);
        OVideoResolutionUtils.LIZ();
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        CV().LIZLLL(c1690660tzJ);
        BV().LJIIJ(c1690660tzJ);
        OVideoResolutionUtils.LJFF("homepage_mediumvideo", false);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        getLifecycle().addObserver(BV());
        BV().LJIIL(activity);
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C2203591B6c c2203591B6c = (C2203591B6c) this.p.getValue();
        if ((c2203591B6c instanceof C2203591B6c) && c2203591B6c != null) {
            c2203591B6c.d = z;
            c2203591B6c.LIZ();
        }
        BV().setUserVisibleHint(z);
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        PageMonitor.LJJLJ = true;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        CV().getClass();
        BV().handlePageResume(z);
        OVideoResolutionUtils.LJFF("homepage_mediumvideo", false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LIZIZ = System.currentTimeMillis();
        PageMonitor.LIZJ = SystemClock.uptimeMillis();
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b626969", (String) null);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LIZLLL = System.currentTimeMillis();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult = callScope2.getCallResult();
            C2203401B5j.LJIIL(6, "auto", null, false);
            EV().el1(PullType.REFRESH, "auto", true, true);
            callResult.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        C2203591B6c c2203591B6c = (C2203591B6c) this.p.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s3x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = C1701900uHR.LIZ(c2203591B6c, this, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, EV());
        BV().LJIJJLI(view, bundle);
        if (LocalTest.get().isMLChannelDebugOpen() && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s3x)) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C05WE c05we = new C05WE(context);
            c05we.LIZ("Debug入口");
            c05we.setGetAwemes(new ALambdaS864S0100000_33(this, 600));
            c05we.setFragment(this);
            float f = 54;
            viewGroup.addView(c05we, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            this.n = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.ul1(activity, new AObjectS182S0100000_46(this, 177));
            }
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            C1BRZ c1brz = new C1BRZ() { // from class: X.1B6e
                @Override // X.C1BRZ
                public final void onClick(View view2) {
                    if (ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILIIL(view2)) {
                        this.LIZ.CV().onPause(this.LIZ);
                    }
                }
            };
            InterfaceC2207741BMb interfaceC2207741BMbLJFF = C2209831BUc.LJFF();
            if (interfaceC2207741BMbLJFF != null) {
                interfaceC2207741BMbLJFF.Wf1(c1brz);
            }
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(this);
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.1B6a
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    final RecyclerView recyclerView;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    AnonymousClass0976.LIZ = -1;
                    C2Feed c2Feed = this.LIZ.q;
                    if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
                        if (!recyclerView.isComputingLayout() && !recyclerView.isAnimating()) {
                            RecyclerView.Adapter adapter = recyclerView.getAdapter();
                            if (adapter != null) {
                                adapter.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QSD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                                if (adapter2 != null) {
                                    adapter2.notifyDataSetChanged();
                                }
                            }
                        });
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.r = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
        }
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Unit.INSTANCE;
        }
        callScope3.getCallResult();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BV().LJIILJJIL(inflater, viewGroup, bundle);
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(C1B5H.LIZ(), getContext(), "homepage_mediumvideo");
        if (viewLJIIIZ != null) {
            C21331418Td.LIZIZ("preload fragment view");
            return viewLJIIIZ;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, C1B5H.LIZ(), viewGroup, false);
    }
}
