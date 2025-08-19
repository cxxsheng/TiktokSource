package com.ss.android.ugc.aweme.homepage.ui.view;

import X.C0W7I;
import X.C1232770i4m;
import X.C19WV;
import X.C1BQX;
import X.C1BXN;
import X.C1BXO;
import X.C20192613sv;
import X.C21626919dg;
import X.C2208461BOv;
import X.C2208591BPi;
import X.C335001Bp;
import X.C858740Xfh;
import X.C858760Xfj;
import X.InterfaceC1009270cGI;
import X.InterfaceC1090940eO1;
import X.InterfaceC1109440err;
import X.InterfaceC1146560fpj;
import X.InterfaceC21632419eZ;
import X.InterfaceC21632519ea;
import X.InterfaceC2209291BSa;
import X.InterfaceC828170WUa;
import X.InterfaceC852380XPd;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.DifTabsLeftSlidingAreaExpr;
import com.ss.android.ugc.aweme.experiment.FixDifTabsLeftSlidingAreaAllExpr;
import com.ss.android.ugc.aweme.experiment.SkipInsetListener;
import com.ss.android.ugc.aweme.experiment.ViewPagerInLayoutMeasureOpt;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.homepage.experiment.HomeLeftSlideExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollInBottomOpt;
import com.ss.android.ugc.aweme.homepage.experiment.ScrollableViewPagerCanScrollOpt;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.service.IFollowFeedService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.setting.HpFixSideBarInFoldScreen;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class MainScrollableViewPager extends C0W7I {
    public static final int T4 = UnitUtils.dp2px(76.0d);
    public float F4;
    public float G4;
    public int H4;
    public int I4;
    public int J4;
    public Boolean K4;
    public Boolean L4;
    public C20192613sv M4;
    public C21626919dg N4;
    public C1232770i4m O4;
    public final List<InterfaceC852380XPd> P4;
    public final IFollowFeedService Q4;
    public InterfaceC828170WUa R4;
    public final boolean S4;

    @Override // dmt.viewpager.DmtViewPager
    public int getPositionForSaveInstanceState() {
        return this.I4;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager
    public final void LJJJJJL() {
        this.A4 = -1;
        this.J4 = -1;
    }

    private String getCurrentTopTabId() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.currentShowTab(true);
        }
        return "";
    }

    public final String LJJJLL() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.currentShowTab();
        }
        return "";
    }

    public final boolean LJJLIIIIJ() {
        if (getCurrentItem() == this.I4) {
            return true;
        }
        return false;
    }

    private View getCurrentFamiliarTabRootView() {
        Fragment fragmentLLILII;
        ActivityResultCaller curFragment = ((IMainActivity) getContext()).getCurFragment();
        if ((curFragment instanceof C1BXO) && (fragmentLLILII = ((C1BXO) curFragment).LLILII()) != null) {
            return fragmentLLILII.getView();
        }
        return null;
    }

    public final boolean LJJJLZIJ() {
        if (!DifTabsLeftSlidingAreaExpr.LIZIZ(null) && !LJJLIIIJ() && !LJJLIIIJILLIZJL()) {
            return false;
        }
        return true;
    }

    public final boolean LJJLI() {
        if ((getContext() instanceof IMainActivity) && (((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa)) {
            return true;
        }
        return false;
    }

    private View getCurrentTabRootView() {
        FragmentActivity activity;
        if ((((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa) && (activity = ((IMainActivity) getContext()).getCurFragment().getActivity()) != null) {
            IMFPageAbility.LLZ.getClass();
            Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(activity);
            if (fragmentLIZ != null) {
                return fragmentLIZ.getView();
            }
            return null;
        }
        return null;
    }

    private int getCurrentTopTabPosition() {
        IMFPageAbility iMFPageAbility;
        if (!(getContext() instanceof IMainActivity) || !(((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null) {
            return -1;
        }
        return iMFPageAbility.SJ();
    }

    private View getCurrentTopTabRootView() {
        IMFPageAbility iMFPageAbility;
        Fragment fragmentPc1;
        if (!(((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || (fragmentPc1 = iMFPageAbility.Pc1()) == null) {
            return null;
        }
        return fragmentPc1.getView();
    }

    @Override // dmt.viewpager.DmtViewPager
    public final int LJIJI() {
        if (HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain()) {
            String strLJJJLL = LJJJLL();
            if (getCurrentItem() != 0) {
                if (LJJLIIIIJ() && LJJLIIIJL(strLJJJLL) && LJJJLIIL(this.F4, strLJJJLL)) {
                    return 0;
                }
                return this.I4;
            }
            return 0;
        }
        return 0;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJJIIJZLJL() {
        List<InterfaceC852380XPd> list = this.P4;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC852380XPd) it.next()).LIZ(getCurrentItem());
            }
        }
        return super.LJJIIJZLJL();
    }

    public final void LJJJZ() {
        boolean z;
        this.H4 = ViewConfiguration.get(getContext()).getScaledPagingTouchSlop();
        if (ViewPagerInLayoutMeasureOpt.LIZ() > 0 && (ViewPagerInLayoutMeasureOpt.LIZ() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        setInLayoutMeasureOpt(z);
        if ((((Number) SkipInsetListener.LIZ.getValue()).intValue() & 4) == 4) {
            setOptSkipRegisterInsetListener(true);
        }
    }

    public final boolean LJJLIIIJ() {
        if (getCurrentItem() == this.I4 && (((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa)) {
            EzHomePage.INSTANCE.getIMFPageAbility();
            return FamiliarTabService.INSTANCE.baseService().LLILL();
        }
        return false;
    }

    public final boolean LJJLIIIJILLIZJL() {
        ActivityResultCaller curFragment = ((IMainActivity) getContext()).getCurFragment();
        if (getCurrentItem() == this.I4 && (curFragment instanceof InterfaceC2209291BSa)) {
            ActivityResultCaller activityResultCallerU2 = ((InterfaceC2209291BSa) curFragment).u2();
            if ((activityResultCallerU2 instanceof InterfaceC21632419eZ) && ((InterfaceC21632419eZ) activityResultCallerU2).LJJLIL() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    private InterfaceC21632519ea getFeedFragmentILeftSlideToProfile() {
        ActivityResultCaller curFragment = ((IMainActivity) getContext()).getCurFragment();
        if (curFragment instanceof InterfaceC2209291BSa) {
            ActivityResultCaller activityResultCallerU2 = ((InterfaceC2209291BSa) curFragment).u2();
            if (activityResultCallerU2 instanceof InterfaceC1109440err) {
                activityResultCallerU2 = ((InterfaceC1109440err) activityResultCallerU2).getCurrentFragment();
            } else if (activityResultCallerU2 instanceof InterfaceC1009270cGI) {
                activityResultCallerU2 = ((InterfaceC1009270cGI) activityResultCallerU2).getFragment();
            } else if (activityResultCallerU2 instanceof InterfaceC1090940eO1) {
                activityResultCallerU2 = ((InterfaceC1090940eO1) activityResultCallerU2).LJJLIL();
            } else if (activityResultCallerU2 instanceof InterfaceC21632419eZ) {
                activityResultCallerU2 = ((InterfaceC21632419eZ) activityResultCallerU2).LJJLIL();
            }
            if (activityResultCallerU2 instanceof InterfaceC1146560fpj) {
                activityResultCallerU2 = ((InterfaceC1146560fpj) activityResultCallerU2).LJJLIL();
            }
            if (activityResultCallerU2 instanceof InterfaceC21632519ea) {
                return (InterfaceC21632519ea) activityResultCallerU2;
            }
            return null;
        }
        return null;
    }

    @Override // X.C0W7I
    public void setMainPageIndex(int i) {
        this.I4 = i;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final int LJIJJ(float f) {
        return super.LJIJJ(f);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager
    public final boolean LJJJJJ(MotionEvent motionEvent) {
        return super.LJJJJJ(motionEvent);
    }

    @Override // X.C0W7I
    public void setScrollableInterceptor(Object obj) {
        this.R4 = (InterfaceC828170WUa) obj;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager
    public final void LJJJJZ(MotionEvent motionEvent) {
        if (this.m4 == null) {
            this.m4 = EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
        }
        C19WV c19wv = this.m4;
        if (c19wv != null) {
            c19wv.onMonitorTouchEvent(motionEvent, this.n4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainScrollableViewPager(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.H4 = 16;
        this.I4 = 1;
        this.J4 = -1;
        this.P4 = new ArrayList();
        this.Q4 = FollowFeedServiceImpl.LJ();
        this.R4 = null;
        this.S4 = NewHubbleHomePageSearchPlan.LIZ();
        LJJJZ();
    }

    public final void LJJLIIIJJIZ(boolean z) {
        if (this.O4 == null) {
            FragmentActivity activity = (FragmentActivity) getContext();
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.O4 = (C1232770i4m) ViewModelProviders.of(activity).get(C1232770i4m.class);
        }
        C1232770i4m c1232770i4m = this.O4;
        if (c1232770i4m != null) {
            c1232770i4m.a.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (((java.lang.Boolean) com.ss.android.ugc.aweme.search.abtest.experiment.HubbleChangeSlideRightActionAB.LIZ.getValue()).booleanValue() == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIIJL(java.lang.String r3) {
        /*
            r2 = this;
            X.0XPm r0 = X.C852470XPm.LIZIZ
            java.lang.String r0 = r0.LIZ()
            boolean r0 = r3.equals(r0)
            r1 = 1
            if (r0 != 0) goto L29
            java.lang.String r0 = "homepage_search_home"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2a
            boolean r0 = r2.S4
            if (r0 == 0) goto L2a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.HubbleChangeSlideRightActionAB.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.HubbleChangeSlideRightActionAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2a
        L29:
            return r1
        L2a:
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0XF5 r0 = r0.getHomeSideBarEntranceAbility()
            if (r0 == 0) goto L39
            boolean r0 = r0.LIZIZ(r3)
            if (r0 == 0) goto L39
            return r1
        L39:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager.LJJLIIIJL(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zTG;
        if (motionEvent.getAction() == 0) {
            this.F4 = motionEvent.getX();
            motionEvent.getY();
            this.G4 = motionEvent.getRawY();
            if (this.m4 == null) {
                this.m4 = EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
            }
            C19WV c19wv = this.m4;
            if (c19wv != null) {
                zTG = c19wv.tG();
            } else {
                zTG = false;
            }
            this.n4 = zTG;
            this.K4 = null;
            this.L4 = null;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean LJJLIIIJJI(MotionEvent motionEvent) {
        if (((Number) HomeScrollInBottomOpt.LIZ.getValue()).intValue() == 2) {
            return LJJJJLL(motionEvent);
        }
        if (C335001Bp.LIZ) {
            if (-1 == this.J4) {
                this.J4 = MainPageExperimentServiceImpl.LJ().LIZIZ(getContext());
            }
            if (this.J4 < this.G4) {
                return true;
            }
            return false;
        }
        return MainPageExperimentServiceImpl.LJ().LIZLLL(getContext(), motionEvent);
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJIII(int i) {
        C858740Xfh c858740XfhLJJIIZI;
        if (i > 0 && getAdapter() != null && (getAdapter() instanceof C858760Xfj)) {
            HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
            if (homeSideBarServiceProxy.isLeftSideBarPageInMain() && !IPadCommonServiceDelegate.INSTANCE.LJII() && (c858740XfhLJJIIZI = ((C858760Xfj) getAdapter()).LJJIIZI(homeSideBarServiceProxy.getSideBarPageName())) != null) {
                int iDp2px = DuxUnitExtensionKt.dp2px(i);
                float fDp2px = (UnitUtils.dp2px(homeSideBarServiceProxy.pageWidth()) * 1.0f) / iDp2px;
                c858740XfhLJJIIZI.LIZLLL = fDp2px;
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MainScrollableViewPager, newScreenWidthDp = ");
                sb.append(i);
                sb.append(",screenWidthPx:");
                sb.append(iDp2px);
                sb.append(",pageWidthPercent:");
                sb.append(fDp2px);
                c1bqx.LIZLLL("PageWidth", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager
    public final void LJJIJLIJ(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (!this.T1) {
            C2208591BPi c2208591BPi = C2208591BPi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MainScrollableViewPager#removeOnPageChangeListener: ");
            sb.append(onPageChangeListener);
            c2208591BPi.LIZLLL("PageSwitch", StringBuilderCache.release(sb));
            super.LJJIJLIJ(onPageChangeListener);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can't change ");
        sb2.append(getClass().getSimpleName());
        sb2.append(".mOnPageChangeListeners when dispatching OnPageChangeListener.");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtViewPager, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        if (configuration.screenHeightDp != this.k4 || configuration.screenWidthDp != this.l4) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            if (ezHomePage.getHomeSideBarAbility() != null && ezHomePage.getHomeSideBarAbility().LJIILIIL()) {
                Lazy lazy = HpFixSideBarInFoldScreen.LIZ;
                if (((Boolean) HpFixSideBarInFoldScreen.LIZ.getValue()).booleanValue() && C1BXN.LIZIZ.isFoldDevice()) {
                    ezHomePage.getHomeSideBarAbility().LJJLJ("onConfigurationChanged", false);
                }
            }
        }
        super.onConfigurationChanged(configuration);
    }

    public final boolean LJJL(String str) {
        int iDp2px;
        IMFPageAbility iMFPageAbility;
        String str2;
        int screenWidth = ScreenUtils.getScreenWidth(getContext());
        if (DifTabsLeftSlidingAreaExpr.LIZIZ(str)) {
            if (DifTabsLeftSlidingAreaExpr.LIZ() != null) {
                Map mapLIZ = DifTabsLeftSlidingAreaExpr.LIZ();
                if (str == null) {
                    str2 = "max_width";
                } else {
                    str2 = str;
                }
                if (mapLIZ.get(str2) != null) {
                    Map mapLIZ2 = DifTabsLeftSlidingAreaExpr.LIZ();
                    if (str == null) {
                        str = "max_width";
                    }
                    iDp2px = UnitUtils.dp2px(((Double) mapLIZ2.get(str)).intValue());
                }
            }
            return false;
        }
        if (((Boolean) FixDifTabsLeftSlidingAreaAllExpr.LIZIZ.getValue()).booleanValue() && !LJJLIIIJILLIZJL() && !LJJLIIIJ() && (getCurrentItem() != this.I4 || !(((IMainActivity) getContext()).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || !iMFPageAbility.G01())) {
            return false;
        }
        iDp2px = T4;
        int i = screenWidth - iDp2px;
        if (i > 0 && this.F4 > i) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // X.C0W7I, com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = com.ss.android.ugc.aweme.homepage.experiment.HomeLeftSlideExp.LIZ()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L4b
            int r1 = r7.getAction()
            r0 = 2
            if (r1 != r0) goto L3a
            java.lang.Boolean r0 = r6.L4
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3a
            java.lang.Boolean r0 = r6.K4
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3a
            boolean r0 = r6.K
            if (r0 == 0) goto L3a
            r0 = 0
            r6.L4 = r0
            r6.LJJLIIIJJIZ(r3)
        L2b:
            boolean r0 = super.onTouchEvent(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L93
            boolean r5 = r0.booleanValue()
            goto L74
        L3a:
            int r0 = r7.getAction()
            if (r0 == r3) goto L47
            int r1 = r7.getAction()
            r0 = 3
            if (r1 != r0) goto L2b
        L47:
            r6.LJJLIIIJJIZ(r2)
            goto L2b
        L4b:
            int r0 = r7.getAction()
            if (r0 != r3) goto L2b
            boolean r0 = r6.LJJJLZIJ()
            if (r0 == 0) goto L5a
            r6.LJJLIIIJJIZ(r2)
        L5a:
            X.13sv r0 = r6.M4
            if (r0 != 0) goto L6a
            android.content.Context r0 = r6.getContext()
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            X.13sv r0 = X.C782140UfR.LIZ(r0)
            r6.M4 = r0
        L6a:
            X.13sv r0 = r6.M4
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.i
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            goto L2b
        L74:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L86
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L92
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L86
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L92
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L86
            return r5
        L86:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ho.ui.v.mai36"
            java.lang.String r0 = "com_ss_android_ugc_aweme_homepage_ui_view_MainScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L92:
            return r5
        L93:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0130  */
    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager
    public final void LJJJJL(String str, boolean z) {
        if (!z || z != this.r4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MainScrollableViewPager#enablePaging: ");
            sb.append(z);
            sb.append(";caller: ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            ScrollLogScene scrollLogScene = ScrollLogScene.OTHER;
            if (this.m4 == null) {
                this.m4 = EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
            }
            C19WV c19wv = this.m4;
            if (c19wv != null) {
                c19wv.eJ(strRelease, scrollLogScene);
            }
        }
        super.LJJJJL(str, z);
    }

    public final boolean LJJJLIIL(float f, String str) {
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        if (!homeSideBarServiceProxy.touchInScrollHotArea(getContext(), f, str)) {
            if (!str.equals("homepage_home") || !homeSideBarServiceProxy.canSwipeInLeftTabFullScreen() || getCurrentTopTabPosition() != 0) {
                if (str.equals("homepage_search_home") && this.S4) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public MainScrollableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H4 = 16;
        this.I4 = 1;
        this.J4 = -1;
        this.P4 = new ArrayList();
        this.Q4 = FollowFeedServiceImpl.LJ();
        this.R4 = null;
        this.S4 = NewHubbleHomePageSearchPlan.LIZ();
        LJJJZ();
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void canScrollMonitor(boolean z, View view) {
        String strRelease;
        String string;
        super.canScrollMonitor(z, view);
        if (z) {
            String name = view.getClass().getName();
            int id = view.getId();
            String resourceEntryName = GeckoXAdapter.INVALID_BUCKET_ID;
            if (id != -1) {
                StringBuilder sb = StringBuilderCache.get();
                try {
                    resourceEntryName = view.getResources().getResourceEntryName(id);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ui.v.mai36", "gres2ent1na", "java/lang/Throwable", ProfileManager.VERSION);
                }
                sb.append(resourceEntryName);
                sb.append("-self");
                strRelease = StringBuilderCache.release(sb);
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (!(parent instanceof View)) {
                        break;
                    }
                    int id2 = ((View) parent).getId();
                    if (id2 != -1) {
                        id = id2;
                        break;
                    }
                    parent = parent.getParent();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                try {
                    resourceEntryName = view.getResources().getResourceEntryName(id);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.ui.v.mai36", "gres2ent1na", "java/lang/Throwable", ProfileManager.VERSION);
                }
                sb2.append(resourceEntryName);
                sb2.append("-parent");
                strRelease = StringBuilderCache.release(sb2);
            }
            if (view.getTag() != null) {
                string = view.getTag().toString();
            } else {
                string = "noTag";
            }
            boolean enablePaging = getEnablePaging();
            boolean blockCanScroll = getBlockCanScroll();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MainScrollableViewPager canScrollMonitor: ");
            sb3.append(name);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append(strRelease);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append(string);
            sb3.append("-enablePaging=");
            sb3.append(enablePaging);
            sb3.append("-blockCanScroll=");
            sb3.append(blockCanScroll);
            LJJJJZI(StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtViewPager
    public final boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        ITopTabAbility topTabAbility;
        String strCurrentShowTab;
        View currentTabRootView;
        View currentTabRootView2;
        if (view != this && ((Boolean) ScrollableViewPagerCanScrollOpt.LIZ.getValue()).booleanValue()) {
            return super.canScroll(view, z, i, i2, i3);
        }
        String strLJJJLL = LJJJLL();
        if (i > 0 && view == this && HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain() && LJJLIIIIJ() && LJJLIIIJL(strLJJJLL)) {
            if (!LJJJLIIL(this.F4, strLJJJLL)) {
                return true;
            }
            if (strLJJJLL.equals("homepage_home")) {
                View currentTopTabRootView = getCurrentTopTabRootView();
                if (currentTopTabRootView != null) {
                    return super.canScroll(currentTopTabRootView, z, i, i2, i3);
                }
            } else if (strLJJJLL.equals("homepage_familiar")) {
                View currentFamiliarTabRootView = getCurrentFamiliarTabRootView();
                if (currentFamiliarTabRootView != null) {
                    return super.canScroll(currentFamiliarTabRootView, z, i, i2, i3);
                }
            } else {
                if (strLJJJLL.equals("homepage_notification")) {
                    return super.canScroll(view, z, i, i2, i3);
                }
                if (strLJJJLL.equals("homepage_search_home") && this.S4) {
                    return super.canScroll(view, z, i, i2, i3);
                }
            }
        }
        if (HomeLeftSlideExp.LIZ()) {
            if (i < 0) {
                if (Boolean.TRUE.equals(this.K4) && view == this && (currentTabRootView2 = getCurrentTabRootView()) != null) {
                    return super.canScroll(currentTabRootView2, z, i, i2, i3);
                }
            }
        } else if (i < 0 && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (strCurrentShowTab = topTabAbility.currentShowTab(false)) != null) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            if (strCurrentShowTab.equals(C2208461BOv.LJ("homepage_home", true)) && view == this && (currentTabRootView = getCurrentTabRootView()) != null) {
                return super.canScroll(currentTabRootView, z, i, i2, i3);
            }
        }
        return super.canScroll(view, z, i, i2, i3);
    }
}
