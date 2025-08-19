package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C0XT1;
import X.C154V;
import X.C1BQH;
import X.C1BTG;
import X.C2023207pT;
import X.C2248791CtG;
import X.C2248801CtH;
import X.C2248811CtI;
import X.C2248821CtJ;
import X.C2248831CtK;
import X.C2248881CtP;
import X.C565630M0g;
import X.C853320XSt;
import X.InterfaceC2209471BSs;
import X.InterfaceC2248871CtO;
import X.InterfaceC779850Ubk;
import X.InterfaceC852610XQa;
import Y.ACallableS139S0200000_48;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.experiment.RealTimeActivityInitOptimizeExperiment;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MFHomeActivityComponent extends BaseComponent<ViewModel> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ Collection f10392m;
    public final String a = "MFHomeActivityComponent";
    public AbstractC21647719h2 b;
    public C1BQH c;
    public final IActivityTopicTabService d;
    public boolean e;
    public List<String> f;
    public final C2248831CtK g;
    public final Lazy h;
    public C2248801CtH i;
    public C2248821CtJ j;
    public final C2248791CtG k;
    public final C2248811CtI l;

    static {
        ArrayList arrayList = new ArrayList(3);
        f10392m = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f10392m;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFHomeActivityComponent";
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CtK] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CtG] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1CtI] */
    public MFHomeActivityComponent() {
        IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
        Intrinsics.checkNotNullExpressionValue(iActivityTopicTabServiceLJJIII, "getService(...)");
        this.d = iActivityTopicTabServiceLJJIII;
        this.g = new ActivityStack.OnAppBackGroundListener() { // from class: X.1CtK
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                int iEM0;
                C1BTG c1btg = C1BTG.LIZIZ;
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1btg.getClass();
                    PLog.LJFF("ActivityTab", "onAppForeground");
                }
                if (C2023207pT.LIZ()) {
                    MFHomeActivityComponent mFHomeActivityComponent = this.a;
                    mFHomeActivityComponent.getClass();
                    boolean zLJIIL = C2209831BUc.LJIIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(mFHomeActivityComponent.a);
                    sb.append("]doTryOfflineActivity, isInHomeTab: ");
                    sb.append(zLJIIL);
                    c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
                    if (!zLJIIL) {
                        mFHomeActivityComponent.d.LJIJJ();
                        return;
                    }
                    IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                    if (iMFPageAbility != null) {
                        iEM0 = iMFPageAbility.EM0(false);
                    } else {
                        iEM0 = -1;
                    }
                    C2208691BPs.LIZ.getClass();
                    String strLIZJ = C2208691BPs.LIZJ(iEM0);
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    boolean zLJIILLIIL = C1BTA.LIZIZ.LJIILLIIL(strLIZJ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(mFHomeActivityComponent.a);
                    sb2.append("]doTryOfflineActivity, inActivityTab: ");
                    sb2.append(zLJIILLIIL);
                    c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
                    if (zLJIILLIIL) {
                        return;
                    }
                    mFHomeActivityComponent.d.LJIJJ();
                }
            }
        };
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 166));
        this.k = new InterfaceC2209471BSs() { // from class: X.1CtG
            public final void LIZ(String str, String str2, boolean z, boolean z2) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(this.a.a);
                sb.append("]mTabChangeManager: tabName: ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1btg.getClass();
                    PLog.LJFF("ActivityTab", strRelease);
                }
                MFHomeActivityComponent mFHomeActivityComponent = this.a;
                if (mFHomeActivityComponent.e) {
                    Task.call(new ACallableS139S0200000_48(mFHomeActivityComponent, mFHomeActivityComponent.f, 4), Task.UI_THREAD_EXECUTOR);
                }
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
        this.l = new InterfaceC2248871CtO() { // from class: X.1CtI
            @Override // X.InterfaceC2248871CtO
            public final void LIZ(boolean z) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(this.LIZ.a);
                sb.append("]onTabSwitch, isDisable: ");
                sb.append(z);
                c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
                if (z) {
                    MFHomeActivityComponent mFHomeActivityComponent = this.LIZ;
                    mFHomeActivityComponent.e = true;
                    Task.call(new ACallableS139S0200000_48(mFHomeActivityComponent, null, 4), Task.UI_THREAD_EXECUTOR);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0XT1, X.1CtH] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        InterfaceC852610XQa interfaceC852610XQaLIZLLL;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = null;
        if (i == 102) {
            if (C2023207pT.LIZ()) {
                ActivityStack.addAppBackGroundListener(this.g);
            }
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            this.b = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.Cl1(getActivity(), (Observer) this.h.getValue());
            }
            C1BQH c1bqhLIZ = C0M1D.LIZ(getActivity());
            this.c = c1bqhLIZ;
            if (c1bqhLIZ != null) {
                c1bqhLIZ.x7(this.k);
            }
            CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList = C154V.LIZ;
            final C2248811CtI listener = this.l;
            final FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNullParameter(listener, "listener");
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerActivityTabSwitch: ");
            sb.append(listener);
            c1btg.LIZLLL("HomepageActivityStageService", StringBuilderCache.release(sb));
            CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList2 = C154V.LIZ;
            if (!copyOnWriteArrayList2.contains(listener)) {
                copyOnWriteArrayList2.add(listener);
            }
            if (activity2 != null) {
                activity2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(listener, activity2) { // from class: X.1CtL
                    public final InterfaceC2248871CtO a;
                    public final LifecycleOwner b;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDestroy: ");
                        sb2.append(this.b);
                        String strRelease = StringBuilderCache.release(sb2);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c1btg2.getClass();
                            PLog.LJFF("HomepageStageLifecycleObserver", strRelease);
                        }
                        InterfaceC2248871CtO interfaceC2248871CtO = this.a;
                        if (interfaceC2248871CtO != null) {
                            CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList3 = C154V.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("unregisterActivityTabSwitch: ");
                            sb3.append(interfaceC2248871CtO);
                            c1btg2.LIZLLL("HomepageActivityStageService", StringBuilderCache.release(sb3));
                            C154V.LIZ.remove(interfaceC2248871CtO);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Intrinsics.checkNotNullParameter(activity2, "owner");
                        this.a = listener;
                        this.b = activity2;
                    }
                });
            }
            ?? r4 = new C0XT1() { // from class: X.1CtH
                @Override // X.C0XT1
                public final int LIZ() {
                    return 10000;
                }

                @Override // X.C0XT1
                public final void LIZIZ(C852660XQf msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1BTG c1btg2 = C1BTG.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZ.a);
                    sb2.append(" sync msg:");
                    sb2.append(msg);
                    c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
                    if (C1BTA.LIZIZ.LJIILLIIL(msg.LIZLLL()) && msg.LIZ() == 1) {
                        MFHomeActivityComponent mFHomeActivityComponent = this.LIZ;
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(msg.LIZLLL());
                        mFHomeActivityComponent.e = true;
                        Task.call(new ACallableS139S0200000_48(mFHomeActivityComponent, listListOf, 4), Task.UI_THREAD_EXECUTOR);
                    }
                }
            };
            this.i = r4;
            InterfaceC852610XQa interfaceC852610XQaLIZLLL2 = C853320XSt.LIZIZ.LIZLLL("homepage");
            if (interfaceC852610XQaLIZLLL2 != 0) {
                Fragment fragment = getFragment();
                if (fragment != null) {
                    viewLifecycleOwner = fragment.getViewLifecycleOwner();
                }
                interfaceC852610XQaLIZLLL2.LJ(viewLifecycleOwner, r4);
            }
            C2248821CtJ c2248821CtJ = new C2248821CtJ(this);
            this.j = c2248821CtJ;
            C2248881CtP.LIZIZ.LIZJ(c2248821CtJ, true);
            if (RealTimeActivityInitOptimizeExperiment.LIZ()) {
                LuckyDogServiceProviderImpl.LJIILJJIL().LJIIIIZZ(new InterfaceC779850Ubk() { // from class: X.1CtM
                    @Override // X.InterfaceC779850Ubk
                    public final void onFailed() {
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(this.LIZ.a);
                        sb2.append("]ensureInitAndPluginLoadedAsync failed");
                        c1btg2.LIZ("ActivityTab", StringBuilderCache.release(sb2));
                        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
                        if (iLuckyDogServiceProviderLJIILJJIL != null && iLuckyDogServiceProviderLJIILJJIL.isInitialized()) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            IActivityTopicTabService iActivityTopicTabService = this.LIZ.d;
                            if (iActivityTopicTabService != null) {
                                iActivityTopicTabService.LJIIJJI();
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append('[');
                            sb3.append(this.LIZ.a);
                            sb3.append("]registerStage ");
                            sb3.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                            sb3.append("ms");
                            String strRelease = StringBuilderCache.release(sb3);
                            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                PLog.LJFF("ActivityTab", strRelease);
                            }
                        }
                    }

                    @Override // X.InterfaceC779850Ubk
                    public final void onSuccess() {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        IActivityTopicTabService iActivityTopicTabService = this.LIZ.d;
                        if (iActivityTopicTabService != null) {
                            iActivityTopicTabService.LJIIJJI();
                        }
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(this.LIZ.a);
                        sb2.append("]registerStage ");
                        sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        sb2.append("ms");
                        String strRelease = StringBuilderCache.release(sb2);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c1btg2.getClass();
                            PLog.LJFF("ActivityTab", strRelease);
                        }
                    }
                });
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            IActivityTopicTabService iActivityTopicTabService = this.d;
            if (iActivityTopicTabService != null) {
                iActivityTopicTabService.LJIIJJI();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(this.a);
            sb2.append("]registerStage ");
            sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb2.append("ms");
            String strRelease = StringBuilderCache.release(sb2);
            if (HpHomeLogPerformanceOptExp.LIZ()) {
                return;
            }
            PLog.LJFF("ActivityTab", strRelease);
            return;
        }
        if (i == 103) {
            if (C2023207pT.LIZ()) {
                ActivityStack.removeAppBackGroundListener(this.g);
            }
            AbstractC21647719h2 abstractC21647719h2 = this.b;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Fl1((Observer) this.h.getValue());
            }
            this.b = null;
            C1BQH c1bqh = this.c;
            if (c1bqh != null) {
                c1bqh.Wh(this.k);
            }
            this.c = null;
            IActivityTopicTabService iActivityTopicTabService2 = this.d;
            if (iActivityTopicTabService2 != null) {
                iActivityTopicTabService2.LJIJ();
            }
            C2248801CtH c2248801CtH = this.i;
            if (c2248801CtH != null && (interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage")) != null) {
                interfaceC852610XQaLIZLLL.LIZLLL(c2248801CtH);
            }
            C2248821CtJ c2248821CtJ2 = this.j;
            if (c2248821CtJ2 != null) {
                C2248881CtP.LIZIZ.LIZ(c2248821CtJ2);
            }
            this.f = null;
        }
    }
}
