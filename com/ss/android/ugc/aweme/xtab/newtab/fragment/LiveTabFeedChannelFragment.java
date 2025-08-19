package com.ss.android.ugc.aweme.xtab.newtab.fragment;

import X.AbstractC21647719h2;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1BUA;
import X.C565630M0g;
import X.C932210aG0;
import X.C932220aG1;
import X.C932530aGW;
import X.C933440aHz;
import X.C933550aIA;
import X.C933560aIB;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC933860aIf;
import Y.AObjectS160S0100000_22;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.moreliveentrance.DefaultTabPriority;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveTabFeedChannelComponentsRoot;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPreloadSingleClearSetting;
import com.ss.android.ugc.aweme.xtab.newtab.util.Status;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTabFeedChannelFragment extends C1B2O implements LazyFragmentPagerAdapter.Laziable, C1BUA, InterfaceC202384140t, InterfaceC933860aIf {
    public AbstractC21647719h2 o;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 815));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13750m = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 816));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 350));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 814));

    @Override // X.C1BUA
    public final void XC() {
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/xtab/newtab/fragment/LiveTabFeedChannelFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveTabFeedChannelFragment";
    }

    @Override // X.C1B2O, X.C1BKF
    public final String getEventType() {
        String str = this.d;
        if (str == null) {
            return "homepage_tablive";
        }
        return str;
    }

    public final LiveTabFeedChannelComponentsRoot BV() {
        return (LiveTabFeedChannelComponentsRoot) this.p.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().LJIIL();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetach#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        getLifecycle().removeObserver(BV());
        BV().LJIILIIL();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().getClass();
        Set<String> set = C933560aIB.LIZ;
        if (((Boolean) LiveTabPreloadSingleClearSetting.LIZ.getValue()).booleanValue()) {
            C932530aGW.LJ("LiveTabPreloadManager", "resetChannelPreloadManager");
            C933560aIB.LIZJ.compareAndSet(true, false);
            C933560aIB.LJIIIIZZ = null;
            C933560aIB.LJIIIZ = false;
            C933560aIB.LIZ = null;
            C933560aIB.LIZIZ = null;
            C933560aIB.LIZLLL = false;
            C933560aIB.LJ = null;
            C933560aIB.LJFF = null;
            C933560aIB.LJII = false;
        }
        C932220aG1 c932220aG1 = C932210aG0.LJIIIZ;
        c932220aG1.LIZ = 1;
        c932220aG1.LIZIZ = "精选";
        c932220aG1.LIZJ = "";
        c932220aG1.LIZLLL = DefaultTabPriority.DEFAULT;
        C932210aG0.LJIIJ = -1;
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        C932530aGW.LJ("LiveTabFeedChannelFragment", "setSwipeChangeListener");
        BV().LJIILL(interfaceC202449143g);
    }

    @Override // X.C1B2O, X.InterfaceC21632519ea
    public final boolean Ts(boolean z) {
        return BV().LIZ(z);
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageResume ");
        sb.append(z);
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().LJFF(z);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C932530aGW.LJ("LiveTabFeedChannelFragment", "onConfigurationChanged");
        BV().LJIIJ(newConfig);
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint isVisibleToUser ");
        sb.append(z);
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().LJIILLIIL(z);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageStop ");
        sb.append(z);
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().LJI(z);
        C933550aIA.LIZ.getClass();
        C933550aIA.LJI();
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP ");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().LJII(c1690660tzJ);
        C933550aIA.LIZ.getClass();
        C933550aIA.LJI();
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP ");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        BV().LJIIIIZZ(c1690660tzJ);
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null && activity.getApplication() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRefresh ");
            sb.append(z);
            C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
            return BV().LJIIZILJ(z);
        }
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttach#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        getLifecycle().addObserver(BV());
        BV().LJIIIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C933550aIA.LIZ.getClass();
        String str = "";
        if (((Boolean) LiveTabPreloadSingleClearSetting.LIZ.getValue()).booleanValue()) {
            QmiHandler.removeCallbacks2(C933550aIA.LJJJJ, C933550aIA.LJJJJI);
            C933550aIA.LIZJ = 0L;
            C933550aIA.LIZLLL = 0L;
            C933550aIA.LJ = 0L;
            C933550aIA.LJFF = 0L;
            C933550aIA.LJI = 0L;
            C933550aIA.LJII = 0L;
            C933550aIA.LJIIIIZZ = 0L;
            C933550aIA.LJIIIZ = 0L;
            C933550aIA.LJIIJ = 0;
            C933550aIA.LJIIJJI = 0;
            C933550aIA.LJIIL = 0;
            C933550aIA.LJIILIIL = 0;
            C933550aIA.LJIILJJIL = 0L;
            C933550aIA.LJIILL = 0L;
            C933550aIA.LJIILLIIL = "";
            C933550aIA.LJIIZILJ = "";
            C933550aIA.LJIJ = 0;
            C933550aIA.LJIJI = 0;
            C933550aIA.LJIJJ = 0;
            C933550aIA.LJIJJLI = 0;
            C933550aIA.LJIL = "";
            C933550aIA.LJJ = "";
            Status status = Status.DEFAULT_STATUS;
            C933550aIA.LJJI = status;
            C933550aIA.LJJIFFI = status;
            C933550aIA.LJJII = 0;
            C933550aIA.LJJIII = "";
            C933550aIA.LJJIIJZLJL = false;
            C933550aIA.LJJIIZ = false;
            C933550aIA.LJJIIZI = false;
            C933550aIA.LJJIJ = false;
            C933550aIA.LJJIJIIJI = "";
            C933550aIA.LJJIJIIJIL = -1;
            C933550aIA.LJJIJIL = -1L;
            C933550aIA.LJJIJL = -1L;
            C933550aIA.LJJIL = 0L;
            C933550aIA.LJJIJLIJ = 0L;
            C933550aIA.LJJIZ = 0L;
            C933550aIA.LJJJ = 0L;
            C933550aIA.LJJJI = 0L;
            C933550aIA.LJJJJJ = -1L;
            C933550aIA.LJJJJJL = 0L;
            C933550aIA.LJJJJL = 0L;
            C933550aIA.LJJJJLI = false;
        }
        C933550aIA.LIZIZ++;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C933550aIA.LJJJJJ = jElapsedRealtime - C933550aIA.LJJJJIZL;
        C933550aIA.LJJJJIZL = jElapsedRealtime;
        if (C933550aIA.LIZJ <= 0) {
            C933550aIA.LIZJ = jElapsedRealtime;
            C933550aIA.LJJJJ.postDelayed(C933550aIA.LJJJJI, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        Bundle bundle2 = new Bundle();
        String str2 = C932210aG0.LJ;
        if (str2 != null) {
            str = str2;
        }
        bundle2.putString("live_tab_enter_method", str);
        C933560aIB.LJ(bundle2, "feed_create");
        if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LJII()) {
            C933560aIB.LJFF();
        }
        BV().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated#");
        sb.append(hashCode());
        C932530aGW.LJ("LiveTabFeedChannelFragment", StringBuilderCache.release(sb));
        C933440aHz c933440aHz = (C933440aHz) this.l.getValue();
        if (c933440aHz != null) {
            c933440aHz.dl1(RefreshMethod.REFRESH_AUTO);
        }
        BV().LJIILJJIL(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            this.o = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.ul1(activity, new AObjectS160S0100000_22(this, 264));
            }
        }
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LJII()) {
            C933560aIB.LJFF();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
        /*
            r8 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onCreateView#"
            r1.append(r0)
            int r0 = r8.hashCode()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveTabFeedChannelFragment"
            X.C932530aGW.LJ(r0, r1)
            r6 = 1
            X.C933560aIB.LIZLLL = r6
            com.ss.android.ugc.aweme.xtab.newtab.component.LiveTabFeedChannelComponentsRoot r0 = r8.BV()
            r0.LJIIJJI(r9, r10, r11)
            androidx.fragment.app.FragmentActivity r2 = r8.getActivity()
            com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo r3 = com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo.LIVE_TAB_FEED_CHANNEL_FRAGMENT_LAYOUT
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting.LIZ(r6)
            r7 = 0
            if (r0 == 0) goto L5a
            if (r2 == 0) goto L5a
            java.util.Set<java.lang.String> r1 = X.C933560aIB.LIZ
            if (r1 == 0) goto Lab
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lab
            r0 = 0
        L47:
            if (r0 != 0) goto L5a
            java.lang.String r0 = r3.getViewTag()
            boolean r0 = r1.contains(r0)
            java.lang.String r5 = "LiveTabPreloadManager"
            if (r0 != 0) goto L6f
            java.lang.String r0 = "getLiveTabLayout not preload "
            X.C932530aGW.LIZ(r5, r0)
        L5a:
            r1 = 0
        L5b:
            X.0aIA r0 = X.C933550aIA.LIZ
            if (r1 != 0) goto L60
            r6 = 0
        L60:
            r0.getClass()
            X.C933550aIA.LJJIJ = r6
            if (r1 != 0) goto L6e
            r0 = 2131567227(0x7f0d227b, float:1.8760018E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r9, r0, r10, r7)
        L6e:
            return r1
        L6f:
            com.bytedance.nita.Nita r1 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r3.getViewTag()     // Catch: java.lang.Exception -> L89
            com.bytedance.nita.api.INitaView r1 = r1.getNitaView(r0)     // Catch: java.lang.Exception -> L89
            com.bytedance.nita.api.AbsGlobalNitaView r1 = (com.bytedance.nita.api.AbsGlobalNitaView) r1     // Catch: java.lang.Exception -> L89
            int r0 = r3.getResId()     // Catch: java.lang.Exception -> L89
            android.view.View r1 = r1.getReuseViewWithActvity(r0, r2, r6)     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = "getLiveTabLayout success "
            X.C932530aGW.LIZ(r5, r0)     // Catch: java.lang.Exception -> L89
            goto L5b
        L89:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.xt.new10.pre1.liv170"
            java.lang.String r0 = "glivtabboo1lay"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getLiveTabLayout failed  "
            r1.<init>(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C932530aGW.LIZ(r5, r0)
            goto L5a
        Lab:
            r0 = 1
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveTabFeedChannelFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
