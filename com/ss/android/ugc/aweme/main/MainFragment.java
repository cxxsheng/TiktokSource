package com.ss.android.ugc.aweme.main;

import X.AbstractC21647719h2;
import X.AnonymousClass0367;
import X.C03OG;
import X.C0M4G;
import X.C1021840caZ;
import X.C1027220cjF;
import X.C1147630frS;
import X.C1155380g3x;
import X.C1155400g3z;
import X.C1232430i4E;
import X.C1233220i5V;
import X.C1259950imc;
import X.C1275550jBm;
import X.C1289380jY5;
import X.C1289400jY7;
import X.C1302550jtK;
import X.C1351460lAD;
import X.C1353130lCu;
import X.C1365010lW4;
import X.C1404830mYI;
import X.C16EX;
import X.C18DZ;
import X.C18QP;
import X.C1B2O;
import X.C1BKF;
import X.C1BS1;
import X.C1BS2;
import X.C1BSW;
import X.C1BTG;
import X.C1BTU;
import X.C20234413zf;
import X.C21626919dg;
import X.C21635019ez;
import X.C2208361BOl;
import X.C2209161BRn;
import X.C2209551BTa;
import X.C2209581BTd;
import X.C2209591BTe;
import X.C2209601BTf;
import X.C2210121BVf;
import X.C2250271Cve;
import X.C2397141Ilx;
import X.C782040UfH;
import X.C782170UfU;
import X.C788130Up6;
import X.C921920ZzP;
import X.C922000ZzX;
import X.C959703iK;
import X.C997103oM;
import X.InterfaceC1005250c9o;
import X.InterfaceC1021830caY;
import X.InterfaceC1676770tcu;
import X.InterfaceC1676930tdA;
import X.InterfaceC1853410yDo;
import X.InterfaceC2209281BRz;
import X.InterfaceC2209291BSa;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS105S1100000_46;
import Y.AObjectS119S0000000_25;
import Y.AObjectS49S0000000_46;
import Y.AObjectS523S0100000_46;
import Y.AObserverS273S0100000_46;
import Y.ARunnableS382S0100000_46;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.FixTopTabBlink2Settings;
import com.ss.android.ugc.aweme.experiment.NPreCreateAB;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HpMFDismissTitleEventExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpMfWaterMaskExper;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpTopTabDismissFromCommentOpt;
import com.ss.android.ugc.aweme.homepage.tab.top.shadow.TopShadowViewProxy;
import com.ss.android.ugc.aweme.homepage.tetris.ComponentsLoggerIntercepter;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CFragmentMain;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.inflate.LegoInflaterRazorOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.PreDrawableInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.MainFragment;
import com.ss.android.ugc.aweme.main.experiment.HpFixTopTabPageSelectedFromTetris;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManageServiceImpl;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.settings.FixTopTabBlinkSettings;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewNoZoom;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public class MainFragment extends AmeBaseFragment implements InterfaceC2209291BSa, InterfaceC1676770tcu, InterfaceC1853410yDo, C1BS1 {
    public static boolean z = true;
    public C21635019ez c;
    public FrameLayout d;
    public FlippableViewPager e;
    public View f;
    public VisibilityControlledFrameLayout g;
    public TopShadowViewProxy h;
    public MainTitleBar j;
    public ViewGroup k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public PagerAdapter f11172m;
    public AnimatorSet n;
    public MainTabPreferences o;
    public AbstractC21647719h2 p;
    public C21626919dg q;
    public C18DZ r;
    public C2209161BRn s;

    /* renamed from: t, reason: collision with root package name */
    public Aweme f11173t;
    public C2209551BTa x;
    public final C2209581BTd u = new Object() { // from class: X.1BTd
    };
    public boolean v = false;
    public View[] w = null;
    public boolean y = false;

    @Override // X.InterfaceC1676770tcu
    public final void Px() {
    }

    @Override // X.C1BS1
    public final void aj0() {
        this.y = false;
    }

    @Override // X.InterfaceC2209291BSa
    public final void cr() {
        this.y = true;
    }

    @Override // X.InterfaceC1676770tcu
    public final void g6() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/main/MainFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MainFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "HOME";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C1BS1
    public final boolean Ow0() {
        return this.y;
    }

    @Override // X.InterfaceC1676770tcu
    public final Aweme getCurrentAweme() {
        return this.f11173t;
    }

    @Override // X.InterfaceC1676770tcu
    public final boolean tb1() {
        return SY0() instanceof C20234413zf;
    }

    @Override // X.InterfaceC2209291BSa
    /* renamed from: vV, reason: merged with bridge method [inline-methods] */
    public final C1B2O u2() {
        return (C1B2O) SY0();
    }

    @Override // X.InterfaceC1676770tcu
    public final Fragment SY0() {
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        FragmentActivity activity = getActivity();
        companion.getClass();
        return IMFPageAbility.Companion.LIZ(activity);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C21635019ez c21635019ez = this.c;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_START, null, null);
        }
    }

    @Override // X.InterfaceC1676770tcu
    public final int hw0() {
        if (this.e == null) {
            return -1;
        }
        return this.f11172m.getCount() - this.e.getCurrentItem();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        C21635019ez c21635019ez = this.c;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.BEFORE_SUPER_ON_STOP, null, null);
        }
        super.onStop();
        C21635019ez c21635019ez2 = this.c;
        if (c21635019ez2 != null) {
            c21635019ez2.LJI(State.ON_STOP, null, null);
        }
    }

    @Override // X.InterfaceC2209291BSa
    public final boolean eA() {
        if (isViewValid() && !getActivity().isFinishing()) {
            Fragment fragmentSY0 = SY0();
            if (fragmentSY0 instanceof C20234413zf) {
                return ((C20234413zf) fragmentSY0).dW(false);
            }
        }
        return false;
    }

    @Override // X.InterfaceC2209291BSa
    public final String getEnterFrom() {
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            if (iMFPageAbility.onFeedPage()) {
                return "homepage_hot";
            }
            if (iMFPageAbility.G01()) {
                return "homepage_follow";
            }
            if (iMFPageAbility.z70()) {
                return "homepage_fresh";
            }
        }
        if (FamiliarTabService.INSTANCE.baseService().LLILL()) {
            return "homepage_familiar";
        }
        if (iMFPageAbility != null && iMFPageAbility.zS()) {
            return "homepage_more";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.c.LJI(State.ON_DESTROY, null, null);
        this.c.LIZLLL();
        super.onDestroy();
        EventBusWrapper.unregister(this);
        getClass();
        LiveOuterService.LLLLLLIL().LLLJL().getClass();
        this.c.LJI(State.ON_DESTROY_VIEW, null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView: ");
        sb.append(this);
        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb));
        this.v = true;
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIIIIZZ(hashCode(), "MainFragment");
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        C2209161BRn c2209161BRn = this.s;
        if (c2209161BRn != null) {
            C2208361BOl.LJI(c2209161BRn);
            this.s = null;
        }
        C2210121BVf.LIZJ(MultiTabBubble.MALL_GUIDE);
        this.c.LJI(State.BEFORE_SUPER_ON_DESTROY_VIEW, null, null);
        EzHomePage.INSTANCE.clearMainFragmentLifecycleOwner(getViewLifecycleOwner());
        C21635019ez c21635019ez = this.c;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        c21635019ez.getClass();
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIJJI(viewLifecycleOwner);
        super.onDestroyView();
        this.w = null;
        this.c.LJI(State.ON_DESTROY_VIEW, null, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        this.c.LJI(State.BEFORE_SUPER_ON_PAUSE, null, null);
        super.onPause();
        if (this.o == null) {
            this.o = (MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class);
        }
        this.o.setLiveSquareGuideShown(false);
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.onHide();
        }
        C1289380jY5.LJ(0, "feed", "hot");
        C1289380jY5.LJ(0, "feed", "follow");
        this.c.LJI(State.ON_PAUSE, null, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_page_fragment_resume_to_main_fragment_resume", false);
            c1259950imc.LIZLLL("main_fragment_resume_duration", false);
        }
        this.c.LJI(State.BEFORE_SUPER_ON_RESUME, null, null);
        super.onResume();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C03OG c03og = (C03OG) C788130Up6.LJFF(C03OG.class, activity);
        if (c03og != null) {
            c03og.WZ();
        }
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null) {
            iMFViewPagerAbility.Z1();
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.onShow();
        }
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_resume_duration", false);
            c1259950imc.LIZLLL("main_fragment_resume_to_focus", false);
            c1259950imc.LIZLLL("main_fragment_resume_to_recommend_view_created", false);
        }
        this.c.LJI(State.ON_RESUME, null, null);
    }

    public final void wV() {
        TopShadowViewProxy topShadowViewProxy;
        if (isViewValid() && (topShadowViewProxy = this.h) != null) {
            C1BTU c1btu = new C1BTU(topShadowViewProxy);
            if (c1btu.LIZ.getContext() != null) {
                View view = c1btu.LIZ;
                if (c1btu.LIZJ == null) {
                    c1btu.LIZJ = ContextCompat.getDrawable(view.getContext(), c1btu.LIZIZ);
                }
                view.setBackground(c1btu.LIZJ);
                UIUtils.updateLayout(c1btu.LIZ, -3, (int) (UIUtils.getStatusBarHeight(c1btu.LIZ.getContext()) + UIUtils.dip2Px(c1btu.LIZ.getContext(), 64.0f)));
                c1btu.LIZ.setVisibility(0);
            }
        }
    }

    @Subscribe
    public void onFollowVideoPublishEvent(C2209591BTe c2209591BTe) {
        throw null;
    }

    @Subscribe
    public void onVideoPageChangeEvent(C1232430i4E c1232430i4E) {
        this.f11173t = c1232430i4E.LIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onExitBasicModeEvent(C18QP c18qp) {
        AwemePaasTargetUtilsKt.call(new AObjectS119S0000000_25(2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSettingsDoneEvent(C1275550jBm c1275550jBm) {
        LiveOuterService.LLLLLLIL().LLLJL().LIZ(getContext());
    }

    @Override // X.InterfaceC2209291BSa
    public final void handlePageResume(boolean z2) {
        if (this.f11172m == null) {
            return;
        }
        C1BSW iMainFragmentPageStateAbility = EzHomePage.INSTANCE.getIMainFragmentPageStateAbility();
        if (iMainFragmentPageStateAbility != null) {
            iMainFragmentPageStateAbility.handlePageResume(z2);
        }
        this.c.LJI(State.ON_HANDLE_PAGE_RESUME, null, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.c.LJI(State.BEFORE_ON_CONFIGURATION_CHANGED, null, new C1302550jtK(configuration));
        super.onConfigurationChanged(configuration);
        this.c.LJI(State.ON_CONFIGURATION_CHANGED, null, new C1302550jtK(configuration));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onExitGuestModeEvent(C2209601BTf c2209601BTf) {
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null) {
            iMFViewPagerAbility.Z1();
        }
        AwemePaasTargetUtilsKt.call(new AObjectS119S0000000_25(1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z2) {
        super.onHiddenChanged(z2);
        C21626919dg c21626919dg = this.q;
        if (c21626919dg != null) {
            c21626919dg.p.setValue(Boolean.valueOf(z2));
        }
        if (z2) {
            C1289380jY5.LJ(0, "feed", "hot");
            C1289380jY5.LJ(0, "feed", "follow");
        }
    }

    @Subscribe
    public void onLiveSquareGuideEvent(C1353130lCu c1353130lCu) {
        if (this.o == null) {
            this.o = (MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class);
        }
        this.o.setLiveSquareGuideShown(false);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z2) {
        FlippableViewPager flippableViewPager;
        int iGc1;
        String str;
        super.setUserVisibleHint(z2);
        if (z2 && (flippableViewPager = this.e) != null) {
            int currentItem = flippableViewPager.getCurrentItem();
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iGc1 = iMFPageAbility.gc1(currentItem, false);
            } else {
                iGc1 = -1;
            }
            if (iGc1 != 0) {
                if (iGc1 != 1) {
                    if (iGc1 != 7) {
                        if (iGc1 != 22) {
                            if (iGc1 == 72) {
                                Feed0VVManagerUtils.LIZLLL(PAGE.FEED_VIDEO_HOTSOON);
                            }
                        } else {
                            Feed0VVManagerUtils.LIZLLL(PAGE.FAMILIAR);
                        }
                    } else {
                        Feed0VVManagerUtils.LIZLLL(PAGE.NEARBY);
                    }
                    str = "unknown";
                } else {
                    Feed0VVManagerUtils.LIZLLL(PAGE.FOLLOW);
                    str = "homepage_follow";
                }
            } else {
                Feed0VVManagerUtils.LIZLLL(PAGE.FEED);
                str = "homepage_hot";
            }
            if (!TextUtils.equals(str, "unknown") && C1365010lW4.LIZ(getContext(), str)) {
                EventBusWrapper.post(new C1404830mYI(str, true));
            }
        }
        if (this.c != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isVisibleToUser", z2);
            this.c.LJI(State.ON_SET_USER_VISIBLE_HINT, bundle, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    @Override // X.InterfaceC1853410yDo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment getFragmentByName(java.lang.String r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L40
            int r2 = r0.vU()
        Lc:
            X.19dg r0 = r5.q
            r4 = -1
            if (r0 == 0) goto L42
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.f4535t
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            int r3 = X.C1147690frY.LIZ(r6)
            r1 = 0
            r2 = 0
        L25:
            androidx.viewpager.widget.PagerAdapter r0 = r5.f11172m
            int r0 = r0.getCount()
            if (r2 >= r0) goto L56
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L3e
            int r0 = r0.gc1(r2, r1)
        L39:
            if (r0 == r3) goto L57
            int r2 = r2 + 1
            goto L25
        L3e:
            r0 = -1
            goto L39
        L40:
            r2 = 1
            goto Lc
        L42:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L57
            X.1BPs r0 = X.C2208691BPs.LIZ
            r0.getClass()
            java.lang.String r0 = X.C2208691BPs.LIZLLL(r6)
            int r2 = r1.getTabPosition(r0)
            goto L57
        L56:
            r2 = -1
        L57:
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.1BS2 r0 = r0.getIMFViewPagerAbility()
            if (r2 == r4) goto L8c
            if (r0 == 0) goto L8c
            androidx.lifecycle.MutableLiveData r1 = r0.BM0()
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L8c
            if (r1 == 0) goto L8c
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r1.getValue()
            android.util.SparseArray r0 = (android.util.SparseArray) r0
            java.lang.Object r1 = r0.get(r2)
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 != 0) goto L8b
        L81:
            androidx.viewpager.widget.PagerAdapter r0 = r5.f11172m
            if (r0 == 0) goto L8b
            X.1BRr r0 = (X.InterfaceC2209201BRr) r0
            androidx.fragment.app.Fragment r1 = r0.getFragment(r2)
        L8b:
            return r1
        L8c:
            r1 = 0
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.MainFragment.getFragmentByName(java.lang.String):androidx.fragment.app.Fragment");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate:");
        sb.append(this);
        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb));
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_page_fragment_view_created_to_main_create", false);
            c1259950imc.LIZLLL("main_fragment_create_duration", false);
        }
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJI(hashCode(), "MainFragment");
        if (!z) {
            HomepageComplexServiceImpl.LIZ().LJ();
        }
        z = false;
        C21635019ez c21635019ez = new C21635019ez(HomepageComplexServiceImpl.LIZ().LJIIZILJ());
        this.c = c21635019ez;
        c21635019ez.LIZJ(this, "MainFragment");
        C21635019ez c21635019ez2 = this.c;
        c21635019ez2.LIZIZ = ComponentsLoggerIntercepter.LIZ;
        c21635019ez2.LJI(State.BEFORE_SUPER_ON_CREATE, bundle, null);
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        InterfaceC1005250c9o interfaceC1005250c9o = new InterfaceC1005250c9o() { // from class: X.0jEU
            @Override // X.InterfaceC1005250c9o
            public final boolean q3() {
                return HomepageComplexServiceImpl.LIZ().LJIILIIL();
            }
        };
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LJ(InterfaceC1005250c9o.class, interfaceC1005250c9o, activity);
        FragmentActivity activity2 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LJ(InterfaceC1676770tcu.class, this, activity2);
        FragmentActivity activity3 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C1BS1.class, this, activity3);
        this.c.LJI(State.ON_CREATE, bundle, null);
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_create_duration", false);
            c1259950imc.LIZLLL("main_fragment_create_to_create_view", false);
        }
    }

    @Subscribe
    public void onDislikeAwemeEvent(C1351460lAD c1351460lAD) {
        float f;
        if (!isViewValid()) {
            return;
        }
        if (c1351460lAD.LJII) {
            C1BTG.LIZIZ.LIZLLL("MainFragment", "DislikeAwemeEvent, return because without ui change");
            return;
        }
        if (c1351460lAD.LIZIZ == 1) {
            if (c1351460lAD.LJFF == 9 && ((Boolean) HpTopTabDismissFromCommentOpt.LIZ.getValue()).booleanValue()) {
                C1BTG.LIZIZ.getClass();
                PLog.LJ("HsTopTabVisibility", "onDislikeAwemeEvent , return by comment");
                return;
            }
            if (this.w == null) {
                MainTitleBar mainTitleBar = this.j;
                mainTitleBar.getClass();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainTitleBar, R.id._00d_res_0x7f0aafa1);
                InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                this.w = new View[]{C1021840caZ.LIZIZ(), this.k, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.h};
            }
            if (c1351460lAD.LIZ) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            if (c1351460lAD.LJFF == 2) {
                for (View view : this.w) {
                    if (view != null) {
                        try {
                            C959703iK.LIZ(view.getAlpha(), f, view);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai11", "prite", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                        }
                    }
                }
                if (f == 1.0f) {
                    HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).setTitleTabVisibility(true, "MainFragment::onDislikeAwemeEvent");
                }
            } else {
                for (View view2 : this.w) {
                    if (view2 != null) {
                        try {
                            C959703iK.LIZ(view2.getAlpha(), f, view2);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mai.mai11", "prite", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e2);
                        }
                    }
                }
            }
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MainFragment onDislikeAwemeEvent updateContainerAndShadowAlpha,  alpha: ");
            sb.append(f);
            sb.append(" enterFrom: ");
            sb.append(c1351460lAD.LIZIZ);
            sb.append(" isEnter: ");
            sb.append(c1351460lAD.LIZ);
            sb.append(" type: ");
            sb.append(c1351460lAD.LJFF);
            sb.append(" requestId: ");
            sb.append(c1351460lAD.LJIILIIL);
            c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
        }
    }

    @Subscribe
    public void onLiveCleanEvent(C922000ZzX c922000ZzX) {
        float f;
        if (C921920ZzP.LIZ() > 0 || !isViewValid()) {
            return;
        }
        if (this.w == null) {
            MainTitleBar mainTitleBar = this.j;
            mainTitleBar.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainTitleBar, R.id._00d_res_0x7f0aafa1);
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            this.w = new View[]{C1021840caZ.LIZIZ(), this.k, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.h};
        }
        boolean z2 = c922000ZzX.LIZ;
        if (!z2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        if (!z2) {
            for (View view : this.w) {
                try {
                    C959703iK.LIZ(view.getAlpha(), f, view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai11", "prite", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
            if (f == 1.0f) {
                HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).setTitleTabVisibility(true, "MainFragment::onLiveCleanEvent");
            }
        } else {
            for (View view2 : this.w) {
                try {
                    view2.setAlpha(f);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mai.mai11", "prite", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e2);
                }
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainFragment onLiveCleanEvent updateContainerAndShadowAlpha, alpha: ");
        sb.append(f);
        c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
    }

    @Subscribe(sticky = true)
    public void onPublishStatusUpdate(C16EX c16ex) {
        String string;
        CreateBaseAwemeResponse createBaseAwemeResponse;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPublishStatusUpdate, event: ");
        if (c16ex != null) {
            string = c16ex.toString();
        } else {
            string = "null";
        }
        sb.append(string);
        CrashlyticsWrapper.log("MainFragment", StringBuilderCache.release(sb));
        if (!isViewValid()) {
            return;
        }
        if (c16ex.LIZ == 9 && !c16ex.LJIIIZ && !c16ex.LJIIJ) {
            CrashlyticsWrapper.log("MainFragment", "publish failed, showUploadRecoverIfNeed");
            ToolsLogUtil.LIZ("MainFragment publish failed, showUploadRecoverIfNeed");
            final boolean z2 = c16ex.LJFF;
            final AwemeDraft awemeDraft = c16ex.LJIIZILJ;
            IExternalService.Companion.asyncSpi().execute(new Function1<IExternalService, Object>() { // from class: X.0JXR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(IExternalService iExternalService) {
                    iExternalService.publishService().showUploadRecoverIfNeed(awemeDraft, z2, this.c.getActivity(), false);
                    return null;
                }
            });
        }
        if (c16ex.LIZ == 10 && (createBaseAwemeResponse = c16ex.LJI) != null) {
            final String activityH5Url = createBaseAwemeResponse.getActivityH5Url();
            if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    PopViewManager.LJIIIIZZ(this, new String[]{"ActivityH5Registry"}, new AObjectS49S0000000_46(7));
                    RelationService.INSTANCE.rpService().LIZIZ(activity, ((CreateAwemeResponse) createBaseAwemeResponse).aweme, activityH5Url, new AObjectS105S1100000_46(this, activityH5Url, 4));
                    return;
                } else {
                    RelationService.INSTANCE.rpService().LIZLLL(((CreateAwemeResponse) createBaseAwemeResponse).aweme, activityH5Url).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS133S0100000_46(this, 78), new Consumer() { // from class: X.1BTS
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            MainFragment mainFragment = this.a;
                            String str = activityH5Url;
                            mainFragment.getClass();
                            PopViewManager.LJIIIIZZ(mainFragment, new String[]{"ActivityH5Registry"}, new AObjectS105S1100000_46(mainFragment, str, 1));
                        }
                    });
                    return;
                }
            }
            PopViewManager.LJIIIIZZ(this, new String[]{"ActivityH5Registry"}, new AObjectS105S1100000_46(this, activityH5Url, 0));
        }
    }

    public final String uV(String str) {
        int i;
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            C18DZ c18dz = this.r;
            if (c18dz != null) {
                i = c18dz.a;
            } else {
                i = -1;
            }
            IMFPageAbility.LLZ.getClass();
            String strLIZIZ = IMFPageAbility.Companion.LIZIZ(i);
            if (!uri.getScheme().startsWith("http") && TextUtils.equals("webview", uri.getAuthority()) && uri.getPathSegments().isEmpty() && queryParameterNames.contains("url")) {
                Uri uriBuild = Uri.parse(uri.getQueryParameter("url")).buildUpon().appendQueryParameter("enter_from", strLIZIZ).build();
                builderBuildUpon.clearQuery();
                for (String str2 : queryParameterNames) {
                    if (str2.equals("url")) {
                        queryParameter = uriBuild.toString();
                    } else {
                        queryParameter = uri.getQueryParameter(str2);
                    }
                    builderBuildUpon.appendQueryParameter(str2, queryParameter);
                }
                return builderBuildUpon.build().toString();
            }
            return builderBuildUpon.appendQueryParameter("enter_from", strLIZIZ).build().toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai11", "apenfforou1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return str;
        }
    }

    @Subscribe
    public void onDismissTitleTabEvent(C2209551BTa c2209551BTa) {
        boolean z2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        C2209551BTa c2209551BTa2;
        C2209551BTa c2209551BTa3;
        C2209551BTa c2209551BTa4;
        Lazy lazy = FixTopTabBlinkSettings.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue() && (c2209551BTa4 = this.x) != null && c2209551BTa4.LIZ == c2209551BTa.LIZ && c2209551BTa4.LIZIZ == c2209551BTa.LIZIZ) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MainFragment caller:");
            sb.append(c2209551BTa.LIZJ);
            sb.append(" return by FixTopTabBlink. isShow:");
            sb.append(c2209551BTa.LIZ);
            sb.append(" animType:");
            sb.append(c2209551BTa.LIZIZ);
            c1btg.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb));
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (C1027220cjF.LIZIZ().needMainTabShowConfig() && ((bottomTabAbility != null && !"homepage_home".equals(bottomTabAbility.currentShowTab())) || ActivityStack.getTopActivity() != ActivityStack.getMainActivity())) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MainFragment caller:");
            sb2.append(c2209551BTa.LIZJ);
            sb2.append(" return by NotInMainActivity. isShow:");
            sb2.append(c2209551BTa.LIZ);
            sb2.append(" animType:");
            sb2.append(c2209551BTa.LIZIZ);
            c1btg2.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb2));
            return;
        }
        InterfaceC1676930tdA mFBarContainerAbility = EzHomePage.INSTANCE.getMFBarContainerAbility(this);
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null && animatorSet.isRunning()) {
            if (((Boolean) lazy.getValue()).booleanValue() && (c2209551BTa3 = this.x) != null && c2209551BTa3.LIZ == c2209551BTa.LIZ && c2209551BTa3.LIZIZ == c2209551BTa.LIZIZ) {
                C1BTG c1btg3 = C1BTG.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MainFragment caller:");
                sb3.append(c2209551BTa.LIZJ);
                sb3.append(" return by FixTopTabBlink. isShow:");
                sb3.append(c2209551BTa.LIZ);
                sb3.append(" animType:");
                sb3.append(c2209551BTa.LIZIZ);
                c1btg3.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb3));
                return;
            }
            this.n.cancel();
            if (((Boolean) FixTopTabBlink2Settings.LIZ.getValue()).booleanValue() && (c2209551BTa2 = this.x) != null) {
                boolean z3 = c2209551BTa2.LIZ;
                int i = c2209551BTa2.LIZIZ;
                if (z3 == c2209551BTa.LIZ && z3 && i == 1) {
                    if (HpMFDismissTitleEventExp.LIZ() && mFBarContainerAbility != null) {
                        mFBarContainerAbility.vI(1.0f, c2209551BTa.LIZJ);
                    } else {
                        this.g.setAlpha(1.0f);
                        this.h.setAlpha(1.0f);
                    }
                }
            }
        }
        if (this.g == null) {
            return;
        }
        this.x = c2209551BTa;
        this.n = new AnimatorSet();
        if (!c2209551BTa.LIZ) {
            if (c2209551BTa.LIZIZ == 0) {
                VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.g;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityControlledFrameLayout, "translationY", visibilityControlledFrameLayout.getTranslationY(), -(this.g.getHeight() + this.f.getHeight()));
                TopShadowViewProxy topShadowViewProxy = this.h;
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(topShadowViewProxy, "translationY", topShadowViewProxy.getTranslationY(), -(this.h.getHeight() + this.f.getHeight()));
                C1BTG c1btg4 = C1BTG.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("MainFragment caller:");
                sb4.append(c2209551BTa.LIZJ);
                sb4.append(" updateTabVisibility slide outvisibility: 8");
                c1btg4.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb4));
            } else if (HpMFDismissTitleEventExp.LIZ() && mFBarContainerAbility != null) {
                mFBarContainerAbility.wa0(8, Integer.MIN_VALUE, c2209551BTa.LIZJ, false, true);
                return;
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.g, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.h, "alpha", 1.0f, 0.0f);
            }
        } else {
            Fragment fragmentSY0 = SY0();
            if (C2250271Cve.LIZIZ.LJII(fragmentSY0)) {
                z2 = !TiktokSkinHelper.isNightMode();
            } else {
                z2 = false;
            }
            if (z2 || C1027220cjF.LIZIZ().checkIsMallFragment(fragmentSY0) || (fragmentSY0 instanceof C1BKF)) {
                zV(8, c2209551BTa.LIZJ, mFBarContainerAbility);
            } else if (fragmentSY0 != null && C2397141Ilx.LIZIZ.LJJJJ(fragmentSY0) && HtsFollowTwoColumnsAb.LIZ()) {
                zV(8, c2209551BTa.LIZJ, mFBarContainerAbility);
            } else {
                zV(0, c2209551BTa.LIZJ, mFBarContainerAbility);
            }
            if (!HpMFDismissTitleEventExp.LIZ() || mFBarContainerAbility == null) {
                this.g.setVisibility(0);
            }
            if (c2209551BTa.LIZIZ == 0) {
                VisibilityControlledFrameLayout visibilityControlledFrameLayout2 = this.g;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityControlledFrameLayout2, "translationY", visibilityControlledFrameLayout2.getTranslationY(), 0.0f);
                TopShadowViewProxy topShadowViewProxy2 = this.h;
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(topShadowViewProxy2, "translationY", topShadowViewProxy2.getTranslationY(), 0.0f);
                C1BTG c1btg5 = C1BTG.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("MainFragment caller:");
                sb5.append(c2209551BTa.LIZJ);
                sb5.append(" updateTabVisibility slide outvisibility: 0");
                c1btg5.LIZLLL("HsTopTabVisibility", StringBuilderCache.release(sb5));
            } else if (HpMFDismissTitleEventExp.LIZ() && mFBarContainerAbility != null) {
                mFBarContainerAbility.wa0(0, Integer.MIN_VALUE, c2209551BTa.LIZJ, false, true);
                return;
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.g, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.h, "alpha", 0.0f, 1.0f);
            }
        }
        if (objectAnimatorOfFloat == null || objectAnimatorOfFloat2 == null) {
            return;
        }
        if (c2209551BTa.LIZIZ == 0) {
            this.n.setDuration(300L);
        } else {
            this.n.setDuration(150L);
        }
        this.n.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        this.n.start();
    }

    @Override // X.InterfaceC1676770tcu
    public final void Mw0(int i, TabRouteConfig tabRouteConfig) {
        if (i < 0) {
            return;
        }
        this.p.Jl1(i, false, tabRouteConfig);
    }

    public final void xV(int i, int i2) {
        if (i >= 0) {
            C18DZ c18dz = this.r;
            c18dz.a = i;
            c18dz.b = i2;
            C21626919dg c21626919dg = this.q;
            IMFPageAbility.LLZ.getClass();
            c21626919dg.k = IMFPageAbility.Companion.LIZIZ(i);
            this.q.Zk1(IMFPageAbility.Companion.LIZIZ(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int statusBarHeight;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated: ");
        sb.append(this);
        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb));
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        ezHomePage.setMainFragmentLifecycleOwner(getViewLifecycleOwner());
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_create_view_to_view_created", false);
            c1259950imc.LIZLLL("main_fragment_view_created_duration", false);
        }
        this.c.LJI(State.BEFORE_SUPER_ON_VIEW_CREATED, bundle, null);
        this.mUnBinder = new MainFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        this.c.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id._008_res_0x7f0aafc0), "MFTopTabComponent");
        if (((String[]) HpMfWaterMaskExper.LIZIZ.getValue()).length != 0) {
            this.c.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.qtv), "MFDarkMaskComponent");
        }
        this.c.LJI(State.ON_VIEW_CREATED, bundle, null);
        EventBusWrapper.register(this);
        if (getContext() != null) {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).kevaCleanFix(getContext());
        }
        this.p = AbstractC21647719h2.Ql1(getActivity());
        this.q = C0M4G.LIZ(getActivity());
        this.r = C1147630frS.LIZ(getActivity());
        if (LegoInflaterRazorOpt.LIZ()) {
            int statusBarHeight2 = StatusBarUtils.getStatusBarHeight(getActivity());
            this.f.getLayoutParams().height = statusBarHeight2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initStatusBarView, height:");
            sb2.append(statusBarHeight2);
            sb2.append(" dp:");
            sb2.append(UnitUtils.px2dp(statusBarHeight2));
            CrashlyticsWrapper.log("MainFragment", StringBuilderCache.release(sb2));
        } else {
            PreDrawableInflate preDrawableInflate = (PreDrawableInflate) Lego.INSTANCE.getInflate(PreDrawableInflate.class);
            FragmentActivity activity = getActivity();
            Object obj = ((ConcurrentHashMap) preDrawableInflate.a).get("status_bar_height");
            if (obj instanceof Integer) {
                statusBarHeight = ((Integer) obj).intValue();
            } else {
                statusBarHeight = StatusBarUtils.getStatusBarHeight(activity);
                ((ConcurrentHashMap) preDrawableInflate.a).put("status_bar_height", Integer.valueOf(statusBarHeight));
            }
            this.f.getLayoutParams().height = statusBarHeight;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initStatusBarView,PreDrawableInflate  height:");
            sb3.append(statusBarHeight);
            sb3.append(" dp:");
            sb3.append(UnitUtils.px2dp(statusBarHeight));
            CrashlyticsWrapper.log("MainFragment", StringBuilderCache.release(sb3));
        }
        C782040UfH.LIZ(getActivity());
        this.f11172m = ezHomePage.getIMFViewPagerAbility().S4();
        FlippableViewPager viewPager = ezHomePage.getIMFViewPagerAbility().getViewPager();
        this.e = viewPager;
        if (viewPager == null) {
            Throwable th = new Throwable();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("MainFragment:mViewPager is null when onViewCreated");
            sb4.append(ezHomePage.getIMFViewPagerAbility());
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", th, StringBuilderCache.release(sb4));
        }
        this.p.Cl1(getActivity(), new AObserverS273S0100000_46(this, 28));
        this.e.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.1BTQ
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("ViewPager#onPageSelected position: ");
                sb5.append(i);
                c1btg2.LIZLLL("MainFragment", StringBuilderCache.release(sb5));
                if (((Boolean) HpFixTopTabPageSelectedFromTetris.LIZ.getValue()).booleanValue()) {
                    MainFragment mainFragment = this.a;
                    mainFragment.getClass();
                    C788130Up6.LIZ.getClass();
                    InterfaceC2209561BTb interfaceC2209561BTb = (InterfaceC2209561BTb) C788130Up6.LJFF(InterfaceC2209561BTb.class, mainFragment);
                    if (interfaceC2209561BTb != null) {
                        interfaceC2209561BTb.Po0(i);
                    } else {
                        c1btg2.LIZ("MainFragment", "observeTopPageSelected pageChangeAbility is null");
                    }
                }
            }
        });
        InterfaceC2209281BRz mFLandTabAbility = ezHomePage.getMFLandTabAbility();
        if (mFLandTabAbility != null) {
            mFLandTabAbility.b61();
        } else {
            c1btg.LIZ("MainFragment", "onViewCreated handle initTab error");
        }
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        if (C1289400jY7.LJFF == 0 && (iMFPageAbility == null || !iMFPageAbility.onFeedPage())) {
            C1289400jY7.LIZ();
        }
        this.p.ql1(this, new AObserverS273S0100000_46(this, 29));
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZJ("enable_title_shadow_degrade", new AObjectS523S0100000_46(this, 3));
        } else {
            C1233220i5V.LIZIZ("enable_title_shadow_degrade", new AObjectS523S0100000_46(this, 4));
        }
        if (view == null) {
            CrashlyticsWrapper.log(4, "MainFragment", "initTeenagerModeView -> rootView is null");
        } else {
            MainTitleBar mainTitleBar = this.j;
            if (mainTitleBar != null) {
                mainTitleBar.setVisibility(0);
            }
        }
        AnonymousClass0367 anonymousClass0367 = AnonymousClass0367.LIZIZ;
        if (!anonymousClass0367.LIZLLL()) {
            anonymousClass0367.LJFF(this.d, this);
        }
        FeedNetworkStateManager.LIZ.getClass();
        if (C1155400g3z.LIZ()) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FeedNetworkStateManager.LIZJ = new C1155380g3x(contextRequireContext, FeedNetworkStateManager.LIZLLL.get(), FeedNetworkStateManager.LJ.get());
            Lifecycle lifecycle = getLifecycle();
            C1155380g3x c1155380g3x = FeedNetworkStateManager.LIZJ;
            if (c1155380g3x == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifeCycleObserver");
                c1155380g3x = null;
            }
            lifecycle.addObserver(c1155380g3x);
        }
        ((C782170UfU) ViewModelProviders.of(getActivity()).get(C782170UfU.class)).a.observe(getActivity(), new AObserverS273S0100000_46(this, 31));
        ScreenInBurnManageServiceImpl.LIZLLL().LIZIZ(this.g, ScreenInBurnManageService.ShiftLayoutType.TOP);
        if (ServiceManager.get() != null && LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().LLLIIIL(System.currentTimeMillis());
        }
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_view_created_duration", false);
            c1259950imc.LIZLLL("main_fragment_view_created_to_main_page_resume", false);
        }
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILIIL(new ARunnableS382S0100000_46(this, 12), "top_tab");
        BootHomeStyleService.Companion.LIZ().LJIILIIL(new ARunnableS382S0100000_46(this, 13), "top_tab");
        VisibilityControlledFrameLayout view2 = this.g;
        Intrinsics.checkNotNullParameter(view2, "view");
        ViewNoZoom.noZoomAll$default(view2, null, 2, null);
    }

    public final void zV(int i, String str, InterfaceC1676930tdA interfaceC1676930tdA) {
        if (HpMFDismissTitleEventExp.LIZ() && interfaceC1676930tdA != null) {
            interfaceC1676930tdA.Et0(i, str);
        } else {
            this.h.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView: ");
        sb.append(this);
        c1btg.LIZLLL("MainFragment", StringBuilderCache.release(sb));
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_create_to_create_view", false);
            c1259950imc.LIZLLL("main_fragment_create_view_duration", false);
        }
        this.c.LJI(State.ON_CREATE_VIEW_BEFORE, bundle, null);
        getClass();
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (NPreCreateAB.LIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("MainFragmentNitaView");
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            view = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d153d, (Activity) context, false, 4, null);
        } else {
            view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentMain.class)).getView(getContext(), R.layout.__res_0x7f0d153d);
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" x2CFragmentMain end ");
            sb2.append(System.currentTimeMillis());
            StringBuilderCache.release(sb2);
        }
        this.c.LJI(State.ON_CREATE_VIEW, bundle, null);
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_create_view_duration", false);
            c1259950imc.LIZLLL("main_fragment_create_view_to_view_created", false);
        }
        return view;
    }
}
