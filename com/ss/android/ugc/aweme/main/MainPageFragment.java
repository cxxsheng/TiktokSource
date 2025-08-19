package com.ss.android.ugc.aweme.main;

import X.AbstractC21647719h2;
import X.AnonymousClass0367;
import X.C08MV;
import X.C0M1D;
import X.C0M4G;
import X.C0NG4;
import X.C0UEY;
import X.C0UWQ;
import X.C0VVW;
import X.C0X7J;
import X.C0XU1;
import X.C0XU2;
import X.C1003310c6g;
import X.C1008610cFE;
import X.C1043940dAD;
import X.C1232430i4E;
import X.C1259950imc;
import X.C1289380jY5;
import X.C1302550jtK;
import X.C1339660krB;
import X.C1351600lAR;
import X.C1353120lCt;
import X.C1353130lCu;
import X.C1353140lCv;
import X.C1383290lzY;
import X.C140Z;
import X.C14HE;
import X.C1690660tzJ;
import X.C1690670tzK;
import X.C16EO;
import X.C19512111Fk;
import X.C1968807gh;
import X.C1974307ha;
import X.C1B2O;
import X.C1BQH;
import X.C1BRK;
import X.C1BSL;
import X.C1BSR;
import X.C1BSU;
import X.C1BSW;
import X.C1BSX;
import X.C1BT2;
import X.C1BTA;
import X.C1BXO;
import X.C1E7Q;
import X.C2002107m4;
import X.C21615819bt;
import X.C21615919bu;
import X.C21626919dg;
import X.C21635019ez;
import X.C21637219fL;
import X.C2207811BMi;
import X.C2209221BRt;
import X.C2209831BUc;
import X.C2396821IlR;
import X.C2401111IsM;
import X.C3214016j;
import X.C565630M0g;
import X.C788130Up6;
import X.C920003bv;
import X.C927620a8b;
import X.C997103oM;
import X.InterfaceC1009270cGI;
import X.InterfaceC1025670cgk;
import X.InterfaceC1232080i3f;
import X.InterfaceC1339640kr9;
import X.InterfaceC1681300tkD;
import X.InterfaceC1681770tky;
import X.InterfaceC1783480wP1;
import X.InterfaceC1853410yDo;
import X.InterfaceC21617819cD;
import X.InterfaceC21628319du;
import X.InterfaceC2207751BMc;
import X.InterfaceC2209291BSa;
import X.InterfaceC2209571BTc;
import X.InterfaceC2210471BWo;
import X.InterfaceC997603oR;
import Y.AObjectS182S0100000_46;
import Y.AObjectS334S0100000_46;
import Y.AObserverS273S0100000_46;
import Y.ARunnableS168S0000000_46;
import Y.ARunnableS382S0100000_46;
import Y.ARunnableS55S1100000_46;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.homepage.tetris.ComponentsLoggerIntercepter;
import com.ss.android.ugc.aweme.homepage.ui.MainPageFragmentUIIniter;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CFragmentMainPage;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBarContainer;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.task.LocationStatusReportTask;
import com.ss.android.ugc.aweme.main.MainBottomTabShadowStateChangedEvent;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.android.ugc.aweme.main.landing.push.IPushLandingService;
import com.ss.android.ugc.aweme.main.landing.push.PushLandingServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class MainPageFragment extends CommonPageFragment implements InterfaceC21617819cD, InterfaceC1339640kr9, InterfaceC21628319du, InterfaceC2210471BWo, LazyFragmentPagerAdapter.Laziable, FragmentTabHost.OnTabSwitchListener, InterfaceC1853410yDo {
    public static boolean firstCreate = true;
    public C08MV bubbleGuideHelper;
    public ViewStub bubbleGuideHolder;
    public C21635019ez componentsManager;
    public C21626919dg homeViewModel;
    public int lastPosition;
    public boolean mAwesomeSplashShowing;
    public boolean mBubbleGuidePending;
    public int mCommentDialogState;
    public FrameLayout mContain;
    public int mCurScreenWidthDp;
    public int mCurScreenWidthPixel;
    public DisLikeAwemeLayout mDisLikeAwemeLayout;
    public boolean mEventSent;
    public String mLastUserId;
    public View mMainBottomTabShadowView;
    public C1BQH mTabChangeManager;
    public FragmentTabHost mTabHost;
    public C0XU2 mainPageViewModel;
    public View rootView;
    public AbstractC21647719h2 stateManager;
    public View vwSettingShadow;
    public C21637219fL fragmentProxy = new C21637219fL();
    public String lastPage = null;

    public static /* synthetic */ void lambda$dismissAllBottomBubble$8() {
    }

    public static /* synthetic */ void lambda$initBubbleGuideHelper$11() {
    }

    @Override // X.InterfaceC1339640kr9
    public Fragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC21617819cD
    public /* bridge */ /* synthetic */ String getPlayListId() {
        return "";
    }

    @Override // X.InterfaceC21617819cD
    public /* bridge */ /* synthetic */ String getPlayListIdKey() {
        return "";
    }

    @Override // X.InterfaceC21617819cD
    public /* bridge */ /* synthetic */ String getPlayListType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/main/MainPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MainPageFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public String getTetrisPageName() {
        return "page_feed";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_ss_android_ugc_aweme_main_MainPageFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(this, i, strArr, iArr);
    }

    @Override // X.InterfaceC21617819cD
    public String getLastUserId() {
        return this.mLastUserId;
    }

    @Override // X.InterfaceC21628319du
    public AbstractC21647719h2 getScrollStateManager() {
        return this.stateManager;
    }

    @Override // X.InterfaceC21628319du
    public void hideSomeMainPageViewAbility() {
        hideSomeMainPageView();
    }

    private void handleMainPageResume() {
        handleMainPageResume(null, false);
    }

    public Fragment getCurFragment() {
        return this.stateManager.Yk1();
    }

    @Override // X.InterfaceC1339640kr9
    public Aweme getCurrentAweme() {
        return this.homeViewModel.i;
    }

    private Intent getIntent() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.getIntent();
        }
        return null;
    }

    private void initHomeBubble() {
        HomepageComplexServiceImpl.LIZ().LIZLLL(getContext());
    }

    private void initMainBottomTabShadowViewEvent() {
        View view = this.mMainBottomTabShadowView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.1BTX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MainPageFragment.lambda$initMainBottomTabShadowViewEvent$4(view2);
                }
            });
        }
    }

    private void observeTriggerMainPageResume() {
        this.homeViewModel.v.observe(this, new AObserverS273S0100000_46(this, 30));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportBottomTab() {
        View viewLJII = C2209831BUc.LJII();
        if (viewLJII != null) {
            TimonTransmit.android_view_View_post(viewLJII, new ARunnableS168S0000000_46(0));
        }
    }

    @Override // X.InterfaceC1339640kr9
    public void hideSomeMainPageView() {
        C08MV c08mv = this.bubbleGuideHelper;
        if (c08mv != null) {
            this.mBubbleGuidePending = false;
            c08mv.LIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_START, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_STOP, null, null);
        }
    }

    @Override // X.InterfaceC1339640kr9
    public void requestUserMaterialAuthSetting() {
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).requestUserMaterialAuthSetting(getActivity());
    }

    private void initBubbleGuideHelper() {
        this.bubbleGuideHelper = new C08MV(this.bubbleGuideHolder);
        AwemePaasTargetUtilsKt.call(new AObjectS334S0100000_46(this, 3));
    }

    private void tryInitMainBottomTabShadowView() {
        if (this.mMainBottomTabShadowView == null) {
            this.mMainBottomTabShadowView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.qd5);
            initMainBottomTabShadowViewEvent();
        }
    }

    public boolean couldShowBottomBubble() {
        if (!isViewValid() || this.mCommentDialogState == 1) {
            return false;
        }
        DisLikeAwemeLayout disLikeAwemeLayout = this.mDisLikeAwemeLayout;
        if (disLikeAwemeLayout != null && disLikeAwemeLayout.getVisibility() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1339640kr9
    public String getEnterFrom() {
        return HomepageDetailService.LIZ().LJIILLIIL(getActivity(), this.mTabChangeManager.sc());
    }

    @Override // X.InterfaceC1339640kr9
    public boolean isLandingRecommendByPush() {
        IPushLandingService iPushLandingServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushLandingService.class, false);
        if (serviceFromMap != null) {
            iPushLandingServiceLIZLLL = (IPushLandingService) serviceFromMap;
        } else {
            iPushLandingServiceLIZLLL = PushLandingServiceImpl.LIZLLL();
        }
        return iPushLandingServiceLIZLLL.LIZ(this.homeViewModel);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.componentsManager.LJI(State.ON_DESTROY, null, null);
        this.componentsManager.LIZLLL();
        HomepageComplexServiceImpl.LIZ().LJIIJ();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.componentsManager.LJI(State.BEFORE_SUPER_ON_PAUSE, null, null);
        super.onPause();
        this.componentsManager.LJI(State.ON_PAUSE, null, null);
    }

    /* renamed from: getCurrentViewHolder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public IFeedViewHolder m938getCurrentViewHolder() {
        ActivityResultCaller activityResultCallerLIZIZ;
        ActivityResultCaller curFragment = getCurFragment();
        if (curFragment instanceof MainFragment) {
            activityResultCallerLIZIZ = ((MainFragment) curFragment).u2();
        } else if (curFragment instanceof C1BSX) {
            activityResultCallerLIZIZ = ((C1BSX) curFragment).LIZIZ();
        } else {
            if (curFragment instanceof InterfaceC1025670cgk) {
                return ((InterfaceC1025670cgk) curFragment).getViewHolder();
            }
            activityResultCallerLIZIZ = null;
        }
        if (!(activityResultCallerLIZIZ instanceof InterfaceC1681770tky)) {
            return null;
        }
        return ((InterfaceC1681770tky) activityResultCallerLIZIZ).getViewHolder();
    }

    @Override // X.InterfaceC21628319du
    public Aweme getSelectedAwemeInCurTab() {
        AbstractC21647719h2 abstractC21647719h2 = this.stateManager;
        if (abstractC21647719h2 != null) {
            ActivityResultCaller activityResultCallerYk1 = abstractC21647719h2.Yk1();
            if (activityResultCallerYk1 instanceof InterfaceC2209291BSa) {
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                if (iMFPageAbility != null) {
                    activityResultCallerYk1 = iMFPageAbility.Pc1();
                }
            } else if (activityResultCallerYk1 instanceof C1BXO) {
                return ((C1BXO) activityResultCallerYk1).getCurrentAweme();
            }
            if (activityResultCallerYk1 instanceof C140Z) {
                C140Z c140z = (C140Z) activityResultCallerYk1;
                if (c140z.HV() != null) {
                    return c140z.HV().getCurrentAweme();
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public void initView() {
        if (getContext() instanceof IMainActivity) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC1681300tkD interfaceC1681300tkD = (InterfaceC1681300tkD) C788130Up6.LJFF(InterfaceC1681300tkD.class, activity);
            if (interfaceC1681300tkD != null) {
                this.mDisLikeAwemeLayout = interfaceC1681300tkD.dj0();
            }
        }
        if (getActivity() != null) {
            C2401111IsM.LIZIZ.LJIILL(getActivity()).a.observe(this, new AObserverS273S0100000_46(this, 35));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C0NG4.LJIIIIZZ("MainPageFragment");
        this.componentsManager.LJI(State.BEFORE_SUPER_ON_RESUME, null, null);
        super.onResume();
        this.componentsManager.LJI(State.ON_RESUME, null, null);
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_page_fragment_resume_duration", false);
            c1259950imc.LIZLLL("main_page_fragment_resume_to_main_fragment_resume", false);
        }
        C1BTA.LIZIZ.LJIILIIL(new ARunnableS382S0100000_46(this, 11));
        C1BT2.LIZ.LIZLLL(3);
        C0NG4.LJII("MainPageFragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1339640kr9
    public void stopMainPageCalTime() {
        C1B2O c1b2o;
        ActivityResultCaller activityResultCallerYk1 = this.stateManager.Yk1();
        if (activityResultCallerYk1 != null && (activityResultCallerYk1 instanceof MainFragment)) {
            MainFragment mainFragment = (MainFragment) activityResultCallerYk1;
            if (mainFragment.f11172m != null && (c1b2o = (C1B2O) mainFragment.SY0()) != 0) {
                if (c1b2o instanceof InterfaceC1009270cGI) {
                    ((InterfaceC1009270cGI) c1b2o).stopMainPageCalTime();
                    return;
                } else {
                    c1b2o.AV();
                    return;
                }
            }
            return;
        }
        if (!(activityResultCallerYk1 instanceof C1BSX)) {
            return;
        }
        ((C1BSX) activityResultCallerYk1).LIZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initBubbleGuideHelper$12() {
        InterfaceC1783480wP1<Boolean> interfaceC1783480wP1BubbleGuideShown = IExternalService.Companion.getOrDefault().configService().avsettingsConfig().bubbleGuideShown();
        C0VVW fastLocalUser = AccountProxyService.userService().getFastLocalUser();
        if (AccountProxyService.userService().isLogin() && fastLocalUser.LIZLLL() && !interfaceC1783480wP1BubbleGuideShown.get().booleanValue()) {
            if (SplashAdServices.getSplashAdService().LIZIZ()) {
                this.mBubbleGuidePending = true;
            } else {
                this.bubbleGuideHelper.LIZIZ();
            }
            interfaceC1783480wP1BubbleGuideShown.set(Boolean.TRUE);
        }
    }

    public static void lambda$reportBottomTab$6() {
        View viewLJIIJ = C2209831BUc.LJIIJ("HOME");
        if ((viewLJIIJ instanceof MainTab) && viewLJIIJ != null) {
            C1383290lzY.LIZ |= 4;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJIIJ, iArr);
            Application application = ApplicationHolder.getApplication();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = viewLJIIJ.getContext();
            c14he.getClass();
            C1383290lzY.LIZIZ.appendParam("feed_framework_bottom_tab_y", (iArr[1] + viewLJIIJ.getHeight()) - ((int) UIUtils.dip2Px(application, C14HE.LJIIJ(context))));
            C1383290lzY.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIIIIZZ(hashCode(), "MainPageFragment");
        this.componentsManager.LJI(State.BEFORE_SUPER_ON_DESTROY_VIEW, null, null);
        C21635019ez c21635019ez = this.componentsManager;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        c21635019ez.getClass();
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIJJI(viewLifecycleOwner);
        super.onDestroyView();
        C08MV c08mv = this.bubbleGuideHelper;
        if (c08mv != null) {
            this.mBubbleGuidePending = false;
            c08mv.LIZ();
        }
        HomepageComplexServiceImpl.LIZ().LJIIIIZZ();
        this.mTabChangeManager.onDestroyView();
        HomepageComplexServiceImpl.LIZ().LJIILLIIL();
        this.componentsManager.LJI(State.ON_DESTROY_VIEW, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observeTriggerMainPageResume$7(Boolean bool) {
        handleMainPageResume();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Subscribe
    public void onShootEvent(C0UEY c0uey) {
        C2209831BUc.LJ();
    }

    @Override // X.InterfaceC21628319du
    public void dismissAllBottomBubble(final String str) {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1BTV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.lambda$dismissAllBottomBubble$10(str, (CallScope) obj);
            }
        });
    }

    @Override // X.InterfaceC2210471BWo
    public void dispatchBottomTabClickEvent(Bundle bundle) {
        this.componentsManager.LJI(State.BOTTOM_TAB_CLICK, bundle, null);
    }

    @Subscribe
    public void onCommentDialogEvent(C1043940dAD c1043940dAD) {
        this.mCommentDialogState = c1043940dAD.LIZ;
        dismissAllBottomBubble("open_comment");
    }

    @Subscribe
    public void onMobEnterFromEvent(C1351600lAR c1351600lAR) {
        C0XU2 c0xu2 = this.mainPageViewModel;
        String str = c1351600lAR.LIZ;
        c0xu2.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0xu2.b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dismissNearbyBubble, reason: merged with bridge method [inline-methods] */
    public void lambda$dismissAllBottomBubble$9(String str) {
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        if (c2401111IsM.LLILZ()) {
            c2401111IsM.LJLIIIL(NearbyPageType.TAB_NEARBY, str);
            c2401111IsM.LJLIIIL(NearbyPageType.TAB_GROUP_BUY, str);
        }
    }

    private int getScreenWidth(Context context) {
        if (context.getResources().getConfiguration() != null) {
            return context.getResources().getConfiguration().screenWidthDp;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$initBubbleGuideHelper$13(CallScope callScope) {
        callScope.on(5, new ARunnableS168S0000000_46(1));
        return callScope.onDefault(new ARunnableS382S0100000_46(this, 14));
    }

    public static /* synthetic */ void lambda$initMainBottomTabShadowViewEvent$4(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        EventBusWrapper.post(new MainBottomTabShadowStateChangedEvent(MainBottomTabShadowStateChangedEvent.State.CLICK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$5(Boolean bool) {
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (bool != null && iMPFPageAbility != null && iMPFPageAbility.Qd()) {
            changeStatusBarMainTab(getActivity(), "NEARBY");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$3(Integer num) {
        if (num.intValue() == 0) {
            this.mEventSent = false;
        }
        C1289380jY5.LJ(0, "feed", "hot");
        C1289380jY5.LJ(0, "feed", "follow");
    }

    @Override // X.InterfaceC2210471BWo
    public boolean interceptBottomTabClick(String str) {
        InterfaceC997603oR interfaceC997603oR = (InterfaceC997603oR) this.componentsManager.LJII("MPFBottomTabClickFinishComponent");
        if (interfaceC997603oR != null) {
            return interfaceC997603oR.LJLJLJ(str);
        }
        return false;
    }

    @Subscribe
    public void onMainBottomTabShadowStateChangedEvent(MainBottomTabShadowStateChangedEvent mainBottomTabShadowStateChangedEvent) {
        View view;
        MainBottomTabShadowStateChangedEvent.State state = mainBottomTabShadowStateChangedEvent.LIZ;
        if (state == MainBottomTabShadowStateChangedEvent.State.VISIBLE) {
            tryInitMainBottomTabShadowView();
            this.mMainBottomTabShadowView.setVisibility(0);
        } else {
            if (state != MainBottomTabShadowStateChangedEvent.State.GONE || (view = this.mMainBottomTabShadowView) == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC21628319du
    public void saveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("cur_fragment", C2209221BRt.Yk1(getActivity()).d.LIZJ("page_feed"));
        bundle.putString("last_fragment", this.lastPage);
    }

    @Override // X.InterfaceC21628319du
    public void showBubbleGuide(boolean z) {
        if (z) {
            if (this.mBubbleGuidePending) {
                this.mBubbleGuidePending = false;
                C08MV c08mv = this.bubbleGuideHelper;
                if (c08mv != null) {
                    c08mv.LIZIZ();
                    return;
                }
                return;
            }
            return;
        }
        C08MV c08mv2 = this.bubbleGuideHelper;
        if (c08mv2 == null) {
            return;
        }
        this.mBubbleGuidePending = false;
        c08mv2.LIZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(Triple triple) {
        if (((Integer) triple.getFirst()).intValue() == this.stateManager.kl1("page_feed")) {
            if (!this.mEventSent) {
                this.mEventSent = true;
                EventBusWrapper.post(new C1003310c6g());
                EventBusWrapper.post(new C1353140lCv());
                EventBusWrapper.post(new C1353120lCt());
            }
            EventBusWrapper.post(new C1353130lCu());
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(final Configuration configuration) {
        this.componentsManager.LJI(State.BEFORE_ON_CONFIGURATION_CHANGED, null, new C1302550jtK(configuration));
        super.onConfigurationChanged(configuration);
        this.componentsManager.LJI(State.ON_CONFIGURATION_CHANGED, null, new C1302550jtK(configuration));
        int i = configuration.screenWidthDp;
        final int i2 = configuration.densityDpi * i;
        int i3 = this.mCurScreenWidthDp;
        new Object(this, i2, configuration) { // from class: X.1BTY
        };
        if (i3 != i) {
            lambda$onConfigurationChanged$14(i2, configuration);
        } else {
            i = i3;
        }
        this.mCurScreenWidthDp = i;
        this.mCurScreenWidthPixel = i2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoPageChangeEvent(C1232430i4E c1232430i4E) {
        Aweme aweme = c1232430i4E.LIZ;
        if (aweme != null && aweme.getAuthor() != null) {
            String uid = c1232430i4E.LIZ.getAuthor().getUid();
            this.homeViewModel.i = c1232430i4E.LIZ;
            if (TextUtils.equals(this.mLastUserId, uid)) {
                return;
            }
            this.mLastUserId = uid;
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            dismissAllBottomBubble("main_invisible");
        }
        C0X7J.LJI().LJII(z);
        if (this.componentsManager != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isVisibleToUser", z);
            this.componentsManager.LJI(State.ON_SET_USER_VISIBLE_HINT, bundle, null);
        }
    }

    @Override // X.InterfaceC1853410yDo
    public Fragment getFragmentByName(String str) {
        FragmentManager childFragmentManager;
        FragmentTabHost fragmentTabHost;
        Fragment fragmentFindFragmentByTag = null;
        try {
            childFragmentManager = getChildFragmentManager();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai29", "gfrbna", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            childFragmentManager = null;
        }
        if (childFragmentManager != null) {
            fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(str);
        }
        if (fragmentFindFragmentByTag == null && (fragmentTabHost = this.mTabHost) != null && fragmentTabHost.getCurrentFragment() != null && this.mTabHost.getCurrentFragment().getTag() != null && this.mTabHost.getCurrentFragment().getTag().equals(str)) {
            return this.mTabHost.getCurrentFragment();
        }
        return fragmentFindFragmentByTag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onViewCreated$2(Integer num) {
        C1BSW iMainFragmentPageStateAbility;
        String pagerNameByIndex = this.stateManager.getPagerNameByIndex(num.intValue());
        Bundle bundle = new Bundle();
        bundle.putString("pageName", pagerNameByIndex);
        bundle.putInt("position", num.intValue());
        bundle.putString("enter_from", getEnterFrom());
        this.componentsManager.LJI(State.PAGE_SELECTED, bundle, null);
        EventBusWrapper.post(new C1968807gh(this.stateManager.isCurrentPager("page_feed")));
        if (num.intValue() == 1) {
            EventBusWrapper.post(new C21615819bt());
        }
        int i = this.lastPosition;
        this.lastPosition = num.intValue();
        if (TextUtils.isEmpty(C1339660krB.LIZIZ)) {
            C1339660krB.LIZ = pagerNameByIndex;
        }
        if (!TextUtils.equals(pagerNameByIndex, "page_feed")) {
            C1690670tzK.LJII().LJIIIZ();
            C927620a8b.LIZ().LIZJ();
        }
        String pagerNameByIndex2 = this.stateManager.getPagerNameByIndex(i);
        IFeedViewHolder iFeedViewHolderM938getCurrentViewHolder = m938getCurrentViewHolder();
        pagerNameByIndex.getClass();
        if (pagerNameByIndex.equals("page_feed")) {
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.Uw(pagerNameByIndex);
            }
            EventBusWrapper.post(new C21615919bu());
            if (iFeedViewHolderM938getCurrentViewHolder != null) {
                iFeedViewHolderM938getCurrentViewHolder.onHolderResume(1);
            }
            handleMainPageResume(null, true);
            if (TextUtils.equals("page_profile", pagerNameByIndex2) && TextUtils.equals("homepage_hot", this.homeViewModel.getEventType())) {
                C1974307ha.LIZ(this.homeViewModel.getEventType(), C16EO.LIZIZ(this.homeViewModel.e), C16EO.LIZJ(this.homeViewModel.e));
            }
        }
        if (getActivity() != null) {
            Aweme awemeAl1 = C2002107m4.al1(getActivity());
            if (!pagerNameByIndex.equals("page_feed") && awemeAl1 != null && awemeAl1.feedEventCardInfo != null && (this.stateManager.Yk1() instanceof InterfaceC2209291BSa) && (iMainFragmentPageStateAbility = EzHomePage.INSTANCE.getIMainFragmentPageStateAbility()) != null) {
                iMainFragmentPageStateAbility.W0(2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C0NG4.LJ("MainPageFragment");
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJI(hashCode(), "MainPageFragment");
        if (!firstCreate) {
            HomepageComplexServiceImpl.LIZ().LJIIJ();
        }
        firstCreate = false;
        C21635019ez c21635019ez = new C21635019ez(HomepageComplexServiceImpl.LIZ().LJII());
        this.componentsManager = c21635019ez;
        c21635019ez.LIZJ(this, "MainPageFragment");
        C21635019ez c21635019ez2 = this.componentsManager;
        c21635019ez2.LIZIZ = ComponentsLoggerIntercepter.LIZ;
        c21635019ez2.LJI(State.BEFORE_SUPER_ON_CREATE, bundle, null);
        super.onCreate(bundle);
        this.componentsManager.LJI(State.ON_CREATE, bundle, null);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        c788130Up6.getClass();
        C1BSR c1bsr = (C1BSR) C788130Up6.LJFF(C1BSR.class, this);
        if (c1bsr != null) {
            c1bsr.ua0(this.componentsManager);
        }
        C0UWQ c0uwq = new C0UWQ() { // from class: X.1BTW
            @Override // X.C0UWQ
            public final IFeedViewHolder getCurrentViewHolder() {
                return this.a.lambda$onCreate$0();
            }
        };
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LJ(C0UWQ.class, c0uwq, activity);
        InterfaceC1232080i3f interfaceC1232080i3f = new InterfaceC1232080i3f() { // from class: X.0tTv
            @Override // X.InterfaceC1232080i3f
            public final InterfaceC1690510tz4 Wy0() {
                return new C1690500tz3();
            }

            @Override // X.InterfaceC1232080i3f
            public final boolean qT0(Aweme aweme, Fragment fragment, boolean z, Activity activity2, String str) {
                if (!fragment.getUserVisibleHint()) {
                    return false;
                }
                FreeFlowStrategy.LIZJ().LIZIZ(str, CommonAdDataBaseUtils.LJJJ(aweme));
                if (!z) {
                    return false;
                }
                if (activity2 != null) {
                    AbstractC21647719h2.w.getClass();
                    if (!C565630M0g.LIZ((FragmentActivity) activity2).isCurrentPager("page_feed")) {
                        return false;
                    }
                }
                return true;
            }
        };
        String simpleName = InterfaceC1232080i3f.class.getSimpleName();
        c788130Up6.getClass();
        C788130Up6.LIZIZ(InterfaceC1232080i3f.class, interfaceC1232080i3f, simpleName);
        C0NG4.LIZLLL("MainPageFragment");
    }

    private void handleMainPageResume(String str, boolean z) {
        InterfaceC2207751BMc iMainPageFragmentPageStateAbility = EzHomePage.INSTANCE.getIMainPageFragmentPageStateAbility();
        if (iMainPageFragmentPageStateAbility != null) {
            iMainPageFragmentPageStateAbility.handleMainPageResume(str, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$dismissAllBottomBubble$10(String str, CallScope callScope) {
        callScope.on(5, new ARunnableS168S0000000_46(2));
        return callScope.onDefault(new ARunnableS55S1100000_46(this, str, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConfigurationChanged$14(int i, Configuration configuration) {
        C1BRK homepageContainerAbility;
        if (!IPadCommonServiceDelegate.INSTANCE.LJJIJIIJIL() || i == this.mCurScreenWidthPixel) {
            C1E7Q.LIZIZ.onConfigurationChanged(configuration);
        }
        KeyEvent.Callback callbackLJII = C2209831BUc.LJII();
        if (callbackLJII != null && (callbackLJII instanceof InterfaceC2209571BTc)) {
            ((InterfaceC2209571BTc) callbackLJII).setHasFixSize(false);
        }
        if (getActivity() != null && (homepageContainerAbility = EzHomePage.INSTANCE.getHomepageContainerAbility()) != null) {
            MainTitleBarContainer mainTitleBarContainerHe1 = homepageContainerAbility.he1();
            if (mainTitleBarContainerHe1 instanceof InterfaceC2209571BTc) {
                mainTitleBarContainerHe1.setHasFixSize(false);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (r7.equals("NEARBY") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if (r7.equals("NOTIFICATION") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r7.equals("THEATER") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (r7.equals("HOME") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007b, code lost:
    
        if (r7.equals("USER") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        if (r7.equals("FOLLOW") == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void changeStatusBarMainTab(android.app.Activity r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.MainPageFragment.changeStatusBarMainTab(android.app.Activity, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0NG4.LJIIJ("MainPageFragment");
        this.componentsManager.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_b_res_0x7f0a12fa), "MPFBottomTabComponent");
        if (C2396821IlR.LIZIZ.LJIJJLI() != 0) {
            this.componentsManager.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_b_res_0x7f0a12fa), "MPFPadBottomControlComponent");
        }
        this.componentsManager.LJI(State.BEFORE_SUPER_ON_VIEW_CREATED, bundle, null);
        this.mUnBinder = new MainPageFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LJ(InterfaceC21628319du.class, this, activity);
        this.rootView = view;
        view.setHapticFeedbackEnabled(true);
        this.homeViewModel = C0M4G.LIZ(getActivity());
        C0XU2 c0xu2LIZ = C0XU1.LIZ(this);
        this.mainPageViewModel = c0xu2LIZ;
        c0xu2LIZ.a = this.vwSettingShadow;
        this.mCurScreenWidthDp = getScreenWidth(getContext());
        this.mTabChangeManager = C0M1D.LIZ(getActivity());
        AbstractC21647719h2 abstractC21647719h2Ql1 = AbstractC21647719h2.Ql1(getActivity());
        this.stateManager = abstractC21647719h2Ql1;
        abstractC21647719h2Ql1.sl1(getActivity(), new AObserverS273S0100000_46(this, 32));
        this.stateManager.ul1(getActivity(), new AObserverS273S0100000_46(this, 33));
        this.stateManager.rl1(getActivity(), new AObserverS273S0100000_46(this, 34));
        initView();
        C21637219fL c21637219fL = this.fragmentProxy;
        c21637219fL.getClass();
        c21637219fL.LIZ.LIZ(this, view);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.xB();
            AbstractC21647719h2 abstractC21647719h2 = this.stateManager;
            AObjectS182S0100000_46 aObjectS182S0100000_46 = new AObjectS182S0100000_46(bottomTabAbility, 153);
            abstractC21647719h2.getClass();
            abstractC21647719h2.e.observe(this, aObjectS182S0100000_46);
        }
        if (this.stateManager != null && getActivity() != null) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" addBottomTabClickObserver, ScrollSwitchStateManager@");
            sb.append(this.stateManager.hashCode());
            sb.append(", activity@");
            sb.append(getActivity().hashCode());
            c2207811BMi.LIZLLL("MainPageFragment", StringBuilderCache.release(sb));
        }
        initBubbleGuideHelper();
        initHomeBubble();
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new LocationStatusReportTask());
        taskTransaction.commit();
        AnonymousClass0367 anonymousClass0367 = AnonymousClass0367.LIZIZ;
        if (!anonymousClass0367.LIZIZ()) {
            anonymousClass0367.LJ(this);
        }
        getActivity();
        this.componentsManager.LJI(State.ON_VIEW_CREATED, bundle, null);
        initMainBottomTabShadowViewEvent();
        observeTriggerMainPageResume();
        C0NG4.LJIIIZ("MainPageFragment");
    }

    public void com_ss_android_ugc_aweme_main_MainPageFragment__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) {
        AwemePermissionUtils.onRequestPermissionsResult(getActivity(), i, strArr, iArr);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost.OnTabSwitchListener
    public void onTabSwitched(String str, Fragment fragment, Fragment fragment2) {
        changeStatusBarMainTab(getActivity(), str);
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (c19512111Fk.isMyProfileFragment(fragment2) || C2401111IsM.LIZIZ.LLJJ(fragment2) || (fragment2 instanceof MainFragment) || (fragment2 instanceof C1BXO) || (fragment2 instanceof C1BSU)) {
            fragment2.setUserVisibleHint(false);
        }
        if (fragment2 instanceof InterfaceC1025670cgk) {
            ((C1BXO) fragment2).handlePageStop(false);
            ((InterfaceC1025670cgk) fragment2).handlePauseP(new C1690660tzJ(0));
        }
        if (fragment2 instanceof C1BSU) {
            C1BSU c1bsu = (C1BSU) fragment2;
            c1bsu.handlePageStop();
            c1bsu.LIZJ();
        }
        if (c19512111Fk.isMyProfileFragment(fragment)) {
            c19512111Fk.updateProfileActivityEntranceVisibility(fragment);
        }
        if (fragment2 instanceof C1008610cFE) {
            ((C1B2O) fragment2).handlePageStop(false);
        }
        RelationService.INSTANCE.onMainPageTabSwitched(str);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        C0NG4.LJI("MainPageFragment");
        this.componentsManager.LJI(State.ON_CREATE_VIEW_BEFORE, bundle, null);
        C21637219fL c21637219fL = this.fragmentProxy;
        c21637219fL.getClass();
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MainPageFragmentUIIniter mainPageFragmentUIIniter = c21637219fL.LIZ;
        mainPageFragmentUIIniter.getClass();
        int iLIZ = C3214016j.LIZ();
        if (NPreCreateAB.LIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("MainFragmentPageNitaView");
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            view = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, iLIZ, (Activity) context, false, 4, null);
        } else {
            view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentMainPage.class)).getView(getContext(), iLIZ);
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("x2CFragmentMainPage end ");
            sb.append(System.currentTimeMillis());
            StringBuilderCache.release(sb);
        }
        FragmentTabHost fragmentTabHost = (FragmentTabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qff);
        mainPageFragmentUIIniter.LIZ = fragmentTabHost;
        if (fragmentTabHost != null) {
            fragmentTabHost.setHideWhenTabChanged(true);
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        c565630M0g.getClass();
        C565630M0g.LIZ(activity);
        this.mTabHost = (FragmentTabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qff);
        this.componentsManager.LJI(State.ON_CREATE_VIEW, bundle, null);
        C0NG4.LJFF("MainPageFragment");
        return view;
    }

    public static void com_ss_android_ugc_aweme_main_MainPageFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(MainPageFragment mainPageFragment, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        mainPageFragment.com_ss_android_ugc_aweme_main_MainPageFragment__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }
}
