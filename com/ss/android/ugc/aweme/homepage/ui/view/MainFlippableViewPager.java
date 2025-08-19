package com.ss.android.ugc.aweme.homepage.ui.view;

import X.C037J;
import X.C0XNL;
import X.C1275350jBS;
import X.C1BN7;
import X.C1BRN;
import X.C1BRW;
import X.C1BS2;
import X.C1BTG;
import X.C2002107m4;
import X.C2207911BMs;
import X.C2208361BOl;
import X.C788130Up6;
import X.C8327037a;
import X.C888230YmA;
import X.C973350bKM;
import X.C978540bSj;
import X.InterfaceC1660210tCC;
import X.InterfaceC21636419fD;
import X.InterfaceC21636619fF;
import X.InterfaceC2208901BQn;
import X.InterfaceC884570YgG;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.experiment.SkipInsetListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollInBottomOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HpLazyMFViewPagerPageLimitExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpMainFlippableViewPagerPageChangeOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabPerfOptConfig;
import com.ss.android.ugc.aweme.homepage.experiment.MultiTabForceLayoutExperiment;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.MainFlippablePageScrollExp;
import com.ss.android.ugc.aweme.homepage.tab.monitor.HomePredictStartLoadingExp;
import com.ss.android.ugc.aweme.homepage.ui.LazyMainPagerAdapter;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class MainFlippableViewPager extends FlippableViewPager {
    public float q4;
    public int r4;
    public int s4;
    public int t4;
    public final HashMap<Integer, Long> u4;

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJIIZILJ() {
        return !IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager
    public final boolean LJJJJIZL() {
        Lazy lazy = MainFlippablePageScrollExp.LIZ;
        return ((Boolean) MainFlippablePageScrollExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager
    public final boolean LJJJJJL() {
        if (((Number) HomeScrollInBottomOpt.LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJIILIIL() {
        int i;
        if (HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZ() && HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZIZ() && (i = this.t4) >= 0) {
            this.t4 = -1;
            LJJJJZI(i, false, true);
        }
    }

    public final void LJJJLIIL() {
        if ((!Intrinsics.areEqual(HpLazyMFViewPagerPageLimitExp.LIZ.getValue(), (Object) null)) && !(!C888230YmA.LIZIZ)) {
            this.f14255J = 0;
            C973350bKM.LIZ = C978540bSj.LIZ(new Runnable() { // from class: X.19fE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C790970Utg.LIZIZ.LIZLLL("MainFlippableViewPager", "restore PageLimit");
                    this.a.setOffscreenPageLimit(1);
                }
            }, "RestoreMainViewPagerLimitManager");
            C888230YmA.LIZ.add(new InterfaceC884570YgG() { // from class: X.0b5e
                @Override // X.InterfaceC884570YgG
                public final void LIZ() {
                    C961530b1I c961530b1I = (C961530b1I) HpLazyMFViewPagerPageLimitExp.LIZ.getValue();
                    if (c961530b1I != null && c961530b1I.LIZ()) {
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0bKJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C981080bWp c981080bWp = C973350bKM.LIZ;
                                if (c981080bWp != null) {
                                    c981080bWp.LIZ();
                                }
                            }
                        });
                    }
                }

                @Override // X.InterfaceC884570YgG
                public final void LIZIZ(boolean z) {
                    long jLIZIZ;
                    C961530b1I c961530b1I = (C961530b1I) HpLazyMFViewPagerPageLimitExp.LIZ.getValue();
                    long j = 0;
                    if (c961530b1I != null) {
                        jLIZIZ = c961530b1I.LIZIZ();
                    } else {
                        jLIZIZ = 0;
                    }
                    if (!z) {
                        j = jLIZIZ;
                    }
                    ThreadUtils.LIZJ(j, new Runnable() { // from class: X.0bKK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C981080bWp c981080bWp = C973350bKM.LIZ;
                            if (c981080bWp != null) {
                                c981080bWp.LIZIZ("onFirstRenderVideoFrame");
                            }
                            C973350bKM.LIZ = null;
                        }
                    });
                }
            });
        }
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_flippable_viewpager_bg")) {
            setBackground(null);
        }
        if ((((Number) SkipInsetListener.LIZ.getValue()).intValue() & 4) == 4) {
            setOptSkipRegisterInsetListener(true);
        }
        this.r4 = ViewConfiguration.get(getContext()).getScaledPagingTouchSlop();
    }

    @Override // dmt.viewpager.DmtViewPager
    public Map<View, Integer> getViewIndexMap() {
        View view;
        PagerAdapter adapter = getAdapter();
        if (adapter == null || !(adapter instanceof C1BRN)) {
            return null;
        }
        LazyMainPagerAdapter lazyMainPagerAdapter = (LazyMainPagerAdapter) adapter;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i : lazyMainPagerAdapter.e) {
            Fragment fragmentCd = lazyMainPagerAdapter.Cd(i);
            if (fragmentCd != null) {
                view = fragmentCd.getView();
            } else {
                view = null;
            }
            if (!HpTabPerfOptConfig.LIZ()) {
                C1BTG c1btg = C1BTG.LIZIZ;
                String str = lazyMainPagerAdapter.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findFragmentIndex ");
                sb.append(i);
                sb.append(' ');
                sb.append(ArraysKt___ArraysKt.indexOf(lazyMainPagerAdapter.e, i));
                sb.append(' ');
                sb.append(fragmentCd);
                sb.append(' ');
                sb.append(view);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1btg.getClass();
                    PLog.LJFF(str, strRelease);
                }
            }
            if (fragmentCd != null && view != null) {
                linkedHashMap.put(view, Integer.valueOf(ArraysKt___ArraysKt.indexOf(lazyMainPagerAdapter.e, i)));
            }
        }
        if (!HpTabPerfOptConfig.LIZ()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                C1BTG c1btg2 = C1BTG.LIZIZ;
                String str2 = lazyMainPagerAdapter.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("positions ");
                sb2.append(key);
                sb2.append(' ');
                sb2.append(iIntValue);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1btg2.getClass();
                    PLog.LJFF(str2, strRelease2);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager, dmt.viewpager.DmtViewPager, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
    }

    public MainFlippableViewPager(Context context) {
        super(context);
        this.r4 = 16;
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new HashMap<>();
        LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager
    public final void LJJJJI(boolean z) {
        super.LJJJJI(z);
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainFlippableViewPager#enablePaging: ");
        sb.append(z);
        c1btg.LIZLLL("PageSwitch", StringBuilderCache.release(sb));
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.q4 = motionEvent.getX();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJIIJJI(int i) {
        if (HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZIZ()) {
            if (this.s4 == 2) {
                this.t4 = i;
                LJJJJZI(i, false, false);
                return;
            } else {
                this.t4 = -1;
                LJJJJZI(i, true, false);
                return;
            }
        }
        LJJJJZI(i, true, false);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager
    public final boolean LJJJJ(int i) {
        if (getAdapter() != null && (getAdapter() instanceof LazyMainPagerAdapter)) {
            C8327037a c8327037a = HomeTopTabFragLoadDelay.LIZ;
            if (!HomeTopTabFragLoadDelay.LIZIZ((String) ArraysKt___ArraysKt.getOrNull(((LazyMainPagerAdapter) getAdapter()).g, i))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager, dmt.viewpager.DmtViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.MainFlippableViewPager", "com_ss_android_ugc_aweme_homepage_ui_view_MainFlippableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJIIL(int i) {
        this.s4 = i;
        if (!HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZ() && HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZIZ()) {
            int i2 = this.t4;
            if (i == 0) {
                if (i2 >= 0) {
                    this.t4 = -1;
                    LJJJJZI(i2, false, true);
                }
                this.a = true;
            }
        } else if (i == 0) {
            this.a = true;
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.v2;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            this.T1 = true;
            int size = ((ArrayList) list).size();
            for (int i3 = 0; i3 < size; i3++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.V1).get(i3);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i);
                }
            }
            this.T1 = false;
        }
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJIII(int i) {
        int i2;
        if (getAdapter() instanceof C1BRN) {
            List<Fragment> listLJJI = ((LazyMainPagerAdapter) getAdapter()).LJJI();
            int[] iArr = new int[2];
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                Iterator it = ((ArrayList) listLJJI).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Fragment) it.next()).getView() == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) {
                            break;
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                        int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth();
                        if (iArr[0] > 0) {
                            i2 = 5;
                        } else {
                            i2 = -5;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.offsetLeftAndRight(width * i2);
                    }
                }
            }
        }
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJIJLIJ(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (!this.T1) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MainFlippableViewPager#removeOnPageChangeListener: ");
            sb.append(onPageChangeListener);
            c1btg.LIZLLL("PageSwitch", StringBuilderCache.release(sb));
            super.LJJIJLIJ(onPageChangeListener);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can't change ");
        sb2.append(getClass().getSimpleName());
        sb2.append(".mOnPageChangeListeners when dispatching OnPageChangeListener.");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager
    public final void LJJJJL(int i) {
        EzHomePage ezHomePage;
        LifecycleOwner mainActivityLifecycleOwner;
        String tabId;
        C1BN7 c1bn7;
        if (((Boolean) HomePredictStartLoadingExp.LIZ.getValue()).booleanValue() && (mainActivityLifecycleOwner = (ezHomePage = EzHomePage.INSTANCE).getMainActivityLifecycleOwner()) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner);
            if (interfaceC2208901BQn != null) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null || (tabId = topTabAbility.getTabId(i)) == null) {
                    tabId = "";
                }
                C2207911BMs c2207911BMsAQ0 = interfaceC2208901BQn.aQ0(tabId, false);
                if (c2207911BMsAQ0 != null && (c1bn7 = c2207911BMsAQ0.LJI) != null) {
                    InterfaceC21636619fF.LIZ.getClass();
                    C1BRW.LIZ(c1bn7, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET, ezHomePage.getMainFragmentLifecycleOwner());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Aweme awemeAl1;
        boolean zPush = SceneContextTracker.push(this, "onInterceptTouchEvent", "view");
        boolean zOnInterceptTouchEvent = false;
        if (motionEvent.getAction() != 2 || this.q4 - motionEvent.getX() <= this.r4 || EzHomePage.getTopTabAbility() == null || !EzHomePage.getTopTabAbility().currentShowTab(true).equals("homepage_hot") || !(getContext() instanceof FragmentActivity) || (awemeAl1 = C2002107m4.al1((FragmentActivity) getContext())) == null || !awemeAl1.isAd()) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.MainFlippableViewPager", "com_ss_android_ugc_aweme_homepage_ui_view_MainFlippableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void canScrollMonitor(boolean z, View view) {
        super.canScrollMonitor(z, view);
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJJ(int i, boolean z) throws Resources.NotFoundException {
        super.LJJJ(i, z);
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        if (getAdapter() instanceof LazyMainPagerAdapter) {
            getAdapter().getClass();
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null) {
                iMFViewPagerAbility.requestLayout();
            }
        }
    }

    public MainFlippableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r4 = 16;
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new HashMap<>();
        LJJJLIIL();
    }

    @Override // dmt.viewpager.DmtViewPager
    public final int LJJIJL(int i, int i2) {
        if ((IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) && IPadUIService.LIZ.getInstance().LJFF()) {
            return i * ((getCurrentItem() - i2) + 1);
        }
        return getCurrentItem() * i;
    }

    public static boolean LJJJJZ(ViewPager.OnPageChangeListener onPageChangeListener, boolean z, boolean z2) {
        String listenerId;
        Boolean boolLIZ;
        Boolean boolLIZ2;
        if (z) {
            return true;
        }
        if (onPageChangeListener instanceof InterfaceC1660210tCC) {
            listenerId = ((InterfaceC1660210tCC) onPageChangeListener).getListenerId();
        } else {
            listenerId = "default";
        }
        boolean zBooleanValue = false;
        if (z2) {
            C037J c037jLIZJ = HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZJ(listenerId);
            if (c037jLIZJ == null || (boolLIZ2 = c037jLIZJ.LIZ()) == null) {
                return false;
            }
            return boolLIZ2.booleanValue();
        }
        C037J c037jLIZJ2 = HpMainFlippableViewPagerPageChangeOpt.LIZ().LIZJ(listenerId);
        if (c037jLIZJ2 != null && (boolLIZ = c037jLIZJ2.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        }
        return !zBooleanValue;
    }

    public final void LJJJJZI(int i, boolean z, boolean z2) {
        if (this.v2 != null && LJJJJZ(null, z, z2)) {
            this.v2.onPageSelected(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            this.T1 = true;
            int size = ((ArrayList) list).size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) ((ArrayList) this.V1).get(i2);
                if (onPageChangeListener != null && LJJJJZ(onPageChangeListener, z, z2)) {
                    onPageChangeListener.onPageSelected(i);
                }
            }
            this.T1 = false;
        }
    }

    public final boolean LJJJJLL(ViewPager.OnPageChangeListener onPageChangeListener, boolean z, long j, float f) {
        if (onPageChangeListener instanceof InterfaceC1660210tCC) {
            return LJJJJLI(onPageChangeListener, ((InterfaceC1660210tCC) onPageChangeListener).getListenerId(), z, j, f);
        }
        return LJJJJLI(onPageChangeListener, "default", z, j, f);
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJIIJ(float f, int i, int i2, int i3) {
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.s4 == 2) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC21636419fD interfaceC21636419fD = this.l4;
        if (interfaceC21636419fD != null) {
            interfaceC21636419fD.LIZ(f, i, i2, i3);
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.v2;
        if (onPageChangeListener != null && LJJJJLL(onPageChangeListener, z, jUptimeMillis, f)) {
            this.v2.onPageScrolled(i, f, i2);
        }
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            this.T1 = true;
            int size = ((ArrayList) list).size();
            for (int i4 = 0; i4 < size; i4++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.V1).get(i4);
                if (onPageChangeListener2 != null && LJJJJLL(onPageChangeListener2, z, jUptimeMillis, f)) {
                    onPageChangeListener2.onPageScrolled(i, f, i2);
                }
            }
            this.T1 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJLI(androidx.viewpager.widget.ViewPager.OnPageChangeListener r11, java.lang.String r12, boolean r13, long r14, float r16) {
        /*
            r10 = this;
            int r9 = r11.hashCode()
            r0 = 0
            int r0 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            r8 = 0
            r7 = 1
            if (r0 == 0) goto L5b
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r0 == 0) goto L5b
            r5 = 0
            if (r13 == 0) goto L46
            X.037H r0 = com.ss.android.ugc.aweme.homepage.experiment.HpMainFlippableViewPagerPageChangeOpt.LIZ()
            X.037J r0 = r0.LIZJ(r12)
            if (r0 == 0) goto L5b
            java.lang.Long r0 = r0.LIZJ()
            if (r0 == 0) goto L5b
            long r3 = r0.longValue()
        L29:
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L5b
            java.util.HashMap<java.lang.Integer, java.lang.Long> r1 = r10.u4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L3f
            long r5 = r0.longValue()
        L3f:
            long r1 = r14 - r5
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L5b
            return r8
        L46:
            X.037H r0 = com.ss.android.ugc.aweme.homepage.experiment.HpMainFlippableViewPagerPageChangeOpt.LIZ()
            X.037J r0 = r0.LIZJ(r12)
            if (r0 == 0) goto L5b
            java.lang.Long r0 = r0.LIZIZ()
            if (r0 == 0) goto L5b
            long r3 = r0.longValue()
            goto L29
        L5b:
            java.util.HashMap<java.lang.Integer, java.lang.Long> r2 = r10.u4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.Long r0 = java.lang.Long.valueOf(r14)
            r2.put(r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.ui.view.MainFlippableViewPager.LJJJJLI(androidx.viewpager.widget.ViewPager$OnPageChangeListener, java.lang.String, boolean, long, float):boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.FlippableViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && (getAdapter() instanceof C1BRN)) {
            List<Fragment> listLJJI = ((LazyMainPagerAdapter) getAdapter()).LJJI();
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
                Iterator it = ((ArrayList) listLJJI).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Fragment) it.next()).getView() == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) {
                            break;
                        }
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, 0, 0, 0);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && ((Boolean) MultiTabForceLayoutExperiment.LIZ.getValue()).booleanValue()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
                        }
                    }
                }
            }
        }
    }
}
