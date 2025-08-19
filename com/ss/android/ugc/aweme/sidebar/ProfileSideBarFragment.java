package com.ss.android.ugc.aweme.sidebar;

import X.AbstractC21647719h2;
import X.C0LNI;
import X.C0XG6;
import X.C0XHP;
import X.C0XOZ;
import X.C0XP2;
import X.C0XP6;
import X.C0XPE;
import X.C0XPH;
import X.C0XPO;
import X.C0XPQ;
import X.C0XPR;
import X.C0XPV;
import X.C0XQ5;
import X.C0XRA;
import X.C0XT5;
import X.C0XU1;
import X.C1315204yZ;
import X.C1I11;
import X.C2209211BRs;
import X.C565630M0g;
import X.C788130Up6;
import X.C849850XFk;
import X.C849860XFl;
import X.C851150XKk;
import X.C852290XOu;
import X.C852340XOz;
import X.C852830XQw;
import X.C852990XRm;
import X.InterfaceC1296730jjw;
import X.InterfaceC1297170jke;
import X.InterfaceC1853410yDo;
import X.InterfaceC829820Wa9;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS77S1200000_20;
import Y.AOSubscribeS769S0100000_20;
import Y.AOSubscribeS86S1100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.CombineRequestScene;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment;
import com.ss.android.ugc.aweme.profile.sidebar.ProfileSideBarLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.ui.ProfileSideBarNestedScrollView;
import com.ss.android.ugc.aweme.sidebar.ui.ProfileSideBarStretchScrollView;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

@BtmPage(auto = false, value = "a1128.b0740")
/* loaded from: classes14.dex */
public final class ProfileSideBarFragment extends CommonPageFragment implements InterfaceC1853410yDo, IBtmFragment, ViewPager.OnPageChangeListener, C0XPO {
    public InterfaceC1296730jjw A;
    public View B;
    public boolean C;
    public DoubleColorBallAnimationView D;
    public float E;
    public boolean F;
    public boolean G;
    public int e;
    public Observer<C1I11> f;
    public ProfileSideBarViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public C851150XKk f12659m;
    public boolean o;
    public int q;
    public ProfileSideBarStretchScrollView r;
    public ProfileSideBarNestedScrollView s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f12660t;
    public LinearLayout u;
    public LinearLayout v;
    public boolean w;
    public volatile boolean x;
    public ScrollableViewPager y;
    public AbstractC21647719h2 z;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(589));
    public String g = "";
    public long h = -1;
    public final C0XG6 j = new C0XG6();
    public final C0XG6 k = new C0XG6();
    public final CompositeDisposable n = new CompositeDisposable();
    public int p = -1;

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sidebar/ProfileSideBarFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileSideBarFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_setting";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0XPO
    public final View A2() {
        return this.r;
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // X.C0XPO
    public final View x3() {
        return this.s;
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(ProfileSideBarFragment.class, "a1128.b0740", false);
    }

    public final int AV() {
        return ((Number) this.d.getValue()).intValue();
    }

    @Override // X.C0XPO
    public final void ND() {
        C0XPO c0xpoBV = BV();
        if (c0xpoBV != null) {
            c0xpoBV.ND();
        }
    }

    @Override // X.C0XPO
    public final void Oz() {
        C0XPO c0xpoBV = BV();
        if (c0xpoBV != null) {
            c0xpoBV.Oz();
        }
    }

    public final AbstractC21647719h2 getScrollStateManager() {
        AbstractC21647719h2 abstractC21647719h2 = this.z;
        if (abstractC21647719h2 != null) {
            return abstractC21647719h2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
        return null;
    }

    public final C0XPO BV() {
        LifecycleOwner lifecycleOwnerLIZIZ = this.j.LIZIZ("more_item");
        if (lifecycleOwnerLIZIZ instanceof C0XPO) {
            return (C0XPO) lifecycleOwnerLIZIZ;
        }
        return null;
    }

    @Override // X.C0XPO
    public final boolean em() {
        C0XPO c0xpoBV = BV();
        if (c0xpoBV != null) {
            return c0xpoBV.em();
        }
        LinearLayout linearLayout = this.f12660t;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause, mInSideBar=");
        sb.append(this.o);
        String strRelease = StringBuilderCache.release(sb);
        c0xp6.getClass();
        ProfileSideBarLog.LIZLLL("ProfileSideBarFragment", strRelease);
    }

    public final void GV() {
        ProfileSideBarStretchScrollView profileSideBarStretchScrollView = this.r;
        if (profileSideBarStretchScrollView != null) {
            profileSideBarStretchScrollView.scrollTo(0, 0);
        }
        C0XP6.LIZIZ.getClass();
        ProfileSideBarLog.LIZLLL("ProfileSideBarFragment", "onComponentShow");
        if (em()) {
            this.j.LJIJ();
            if (this.q == 0) {
                this.j.LJIIL();
                return;
            }
            return;
        }
        this.k.LJIJ();
        if (this.q != 0) {
            return;
        }
        this.k.LJIIL();
    }

    public final void HV() {
        C0XP6.LIZIZ.LIZJ("ProfileSideBarFragment", "releaseComponents");
        if (this.o && isResumed()) {
            this.j.LJIILJJIL();
            this.k.LJIILJJIL();
        }
        xV();
        this.j.LJIIIZ();
        this.k.LJIIIZ();
        this.j.LIZJ();
        this.k.LIZJ();
        this.x = false;
        this.C = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getEnterFrom() {
        String str = C0XPH.LIZIZ;
        if (str.length() == 0) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "personal_homepage";
            }
            return (String) callScope.getCallResult().value;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.j.LJIIIZ();
        this.k.LJIIIZ();
        this.j.LIZJ();
        this.k.LIZJ();
        EventBusWrapper.unregister(this);
        this.n.dispose();
        C852290XOu.LIZIZ.LJFF(this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        xV();
        ScrollableViewPager scrollableViewPager = this.y;
        if (scrollableViewPager != null) {
            scrollableViewPager.LJJIJLIJ(this);
        }
        Observer<C1I11> observer = this.f;
        if (observer != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final void xV() {
        this.j.LJII();
        this.k.LJII();
        LinearLayout linearLayout = this.f12660t;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.v;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        LinearLayout linearLayout3 = this.u;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
        }
        this.w = false;
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Subscribe
    public final void onProfileSideBarTestEvent(C0XPV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.q = i;
        if (i == 0) {
            this.F = false;
            if (this.z != null) {
                if (getScrollStateManager().isCurrentPager("page_setting")) {
                    this.G = true;
                    getScrollStateManager().i.setValue(Boolean.TRUE);
                } else {
                    if (this.G && getScrollStateManager().isCurrentPager("page_feed")) {
                        getScrollStateManager().i.setValue(Boolean.FALSE);
                    }
                    this.G = false;
                }
            }
            if (this.o) {
                if (em()) {
                    this.j.LJIIL();
                } else {
                    this.k.LJIIL();
                }
            }
        }
    }

    public final void EV(Pair<C0XP2, C0XP2> pair) {
        C0XPE c0xpe;
        View divider;
        Integer numValueOf;
        ViewTreeObserver viewTreeObserver;
        if (isViewValid() && !this.w) {
            C0XP6.LIZIZ.LIZJ("ProfileSideBarFragment", "lazyLoadBusinessView");
            this.w = true;
            LinearLayout linearLayout = this.f12660t;
            if (linearLayout != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0XPI
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        ViewTreeObserver viewTreeObserver2;
                        LinearLayout linearLayout2;
                        ViewTreeObserver viewTreeObserver3;
                        LinearLayout linearLayout3 = this.a.f12660t;
                        if (linearLayout3 != null && (viewTreeObserver2 = linearLayout3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive() && (linearLayout2 = this.a.f12660t) != null && (viewTreeObserver3 = linearLayout2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver3, this);
                        }
                        C0XRA c0xraLIZLLL = C852830XQw.LIZLLL();
                        if (c0xraLIZLLL != null) {
                            c0xraLIZLLL.LIZIZ();
                        }
                        C1BUW.LIZIZ.LIZLLL("profile_side_bar");
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
            C0XP2 first = pair.getFirst();
            if (first != null) {
                LinearLayout linearLayout2 = this.u;
                if (linearLayout2 != null) {
                    C0XG6 c0xg6 = this.j;
                    List<C849850XFk> listLIZ = first.LIZ();
                    if (listLIZ != null) {
                        int i = 0;
                        for (Object obj : listLIZ) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ViewGroup viewGroupUV = uV(c0xg6, (C849850XFk) obj, linearLayout2);
                            if (viewGroupUV != null) {
                                linearLayout2.addView(viewGroupUV);
                            }
                            C0XP6 c0xp6 = C0XP6.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("createBottomBusinessView, childCount:");
                            if (viewGroupUV != null) {
                                numValueOf = Integer.valueOf(viewGroupUV.getChildCount());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
                            i = i2;
                        }
                    }
                }
                LinearLayout linearLayout3 = this.f12660t;
                if (linearLayout3 != null) {
                    wV(this.j, first, linearLayout3);
                    if (linearLayout3.getChildCount() > 0) {
                        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout3, linearLayout3.getChildCount() - 1);
                        if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0XPE) && (c0xpe = (C0XPE) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (divider = c0xpe.getDivider()) != null) {
                            divider.setVisibility(8);
                        }
                    }
                }
                this.j.LJIIJ();
            }
            C0XP2 second = pair.getSecond();
            if (second != null) {
                LinearLayout linearLayout4 = this.v;
                if (linearLayout4 != null) {
                    wV(this.k, second, linearLayout4);
                }
                this.k.LJIIJ();
            }
            ProfileSideBarStretchScrollView profileSideBarStretchScrollView = this.r;
            if (profileSideBarStretchScrollView != null) {
                TimonTransmit.android_view_View_post(profileSideBarStretchScrollView, new Runnable() { // from class: X.0XPD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf2;
                        C0XPE c0xpe2;
                        ViewGroup businessContainer;
                        ProfileSideBarStretchScrollView profileSideBarStretchScrollView2 = this.a.r;
                        if (profileSideBarStretchScrollView2 != null) {
                            numValueOf2 = Integer.valueOf(profileSideBarStretchScrollView2.getHeight());
                        } else {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null && numValueOf2.intValue() > 0) {
                            int iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 24.5f);
                            int iDip2Px2 = (int) UIUtils.dip2Px(this.a.getContext(), 62.0f);
                            int iDip2Px3 = (int) UIUtils.dip2Px(this.a.getContext(), 40.0f);
                            ProfileSideBarFragment profileSideBarFragment = this.a;
                            LinearLayout linearLayout5 = profileSideBarFragment.f12660t;
                            if (linearLayout5 != null) {
                                int childCount = linearLayout5.getChildCount();
                                int childCount2 = 0;
                                for (int i3 = 0; i3 < childCount; i3++) {
                                    KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout5, i3);
                                    if (!(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof C0XPE)) {
                                        return;
                                    }
                                    if (i3 != linearLayout5.getChildCount() - 1 || profileSideBarFragment.j.LIZIZ("personal_info_collection") == null) {
                                        childCount2 += ((C0XPE) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).getBusinessContainer().getChildCount();
                                    }
                                }
                                if (childCount2 == 0) {
                                    C0XP6.LIZIZ.LIZ("ProfileSideBarFragment", "updateMainPageItemSize, totalItemCount = 0");
                                    return;
                                }
                                if (((linearLayout5.getChildCount() - 1) * iDip2Px) + (childCount2 * iDip2Px2) > numValueOf2.intValue() && (iDip2Px2 = (numValueOf2.intValue() - (iDip2Px * (linearLayout5.getChildCount() - 1))) / childCount2) < iDip2Px3) {
                                    iDip2Px2 = iDip2Px3;
                                }
                                int childCount3 = linearLayout5.getChildCount();
                                for (int i4 = 0; i4 < childCount3; i4++) {
                                    KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout5, i4);
                                    if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof C0XPE) && (c0xpe2 = (C0XPE) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3) != null && (businessContainer = c0xpe2.getBusinessContainer()) != null) {
                                        int childCount4 = businessContainer.getChildCount();
                                        for (int i5 = 0; i5 < childCount4; i5++) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(businessContainer, i5).getLayoutParams().height = iDip2Px2;
                                        }
                                    }
                                }
                                linearLayout5.requestLayout();
                                C0XP6.LIZIZ.LIZJ("ProfileSideBarFragment", "updateMainPageItemSize, end");
                                return;
                            }
                            return;
                        }
                        C0XP6 c0xp62 = C0XP6.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateMainPageItemSize, containerHeight = ");
                        sb2.append(numValueOf2);
                        String msg = StringBuilderCache.release(sb2);
                        c0xp62.getClass();
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALog.isInitSuccess();
                        ((C0XP8) c0xp62.LIZ.getValue()).e("ProfileSideBarFragment", msg, null);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        c0xp6.LIZJ("ProfileSideBarFragment", "onCreate start");
        c0xp6.LIZJ("ProfileSideBarFragment", "fetchProfileSideBarData");
        String dataHash = C852340XOz.LJFF();
        CombineRequestScene combineRequestScene = CombineRequestScene.FIRST_ENTER_HOMEPAGE_PROFILE;
        String reason = combineRequestScene.getReason();
        Intrinsics.checkNotNullParameter(dataHash, "dataHash");
        C0XPQ c0xpq = new C0XPQ(null, reason, 0);
        c0xpq.LIZ(dataHash);
        C852990XRm.LIZIZ.LIZ(new C0XPR(null, c0xpq), combineRequestScene);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            EventBusWrapper.register(this);
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            Intrinsics.checkNotNullParameter(abstractC21647719h2LIZ, "<set-?>");
            this.z = abstractC21647719h2LIZ;
            this.o = getScrollStateManager().isCurrentPager("page_setting");
            C851150XKk c851150XKk = new C851150XKk(this, this.j, this.k);
            this.f12659m = c851150XKk;
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC829820Wa9.class, c851150XKk, this);
            C852290XOu.LIZIZ.LIZIZ(this);
            ProfileSideBarViewModel profileSideBarViewModel = (ProfileSideBarViewModel) ViewModelProviders.of(activity).get(ProfileSideBarViewModel.class);
            profileSideBarViewModel.e.observe(this, new AObjectS158S0100000_20(this, 101));
            this.l = profileSideBarViewModel;
            this.n.add(Observable.create(new AOSubscribeS769S0100000_20(this, 6)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 55)));
        }
    }

    public final void zV(Pair<C0XP2, C0XP2> pair) {
        List<C849850XFk> listLIZIZ;
        List<C849850XFk> listLIZ;
        List<C849850XFk> listLIZIZ2;
        boolean z;
        if (pair != null && !this.x) {
            if (this.x) {
                z = false;
            } else {
                ArrayList arrayList = new ArrayList();
                C0XG6 c0xg6 = this.j;
                C0XP2 first = pair.getFirst();
                ProfileSideBarViewModel profileSideBarViewModel = null;
                if (first != null) {
                    listLIZIZ = first.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                CV(c0xg6, listLIZIZ, arrayList);
                C0XG6 c0xg62 = this.j;
                C0XP2 first2 = pair.getFirst();
                if (first2 != null) {
                    listLIZ = first2.LIZ();
                } else {
                    listLIZ = null;
                }
                CV(c0xg62, listLIZ, arrayList);
                C0XG6 c0xg63 = this.k;
                C0XP2 second = pair.getSecond();
                if (second != null) {
                    listLIZIZ2 = second.LIZIZ();
                } else {
                    listLIZIZ2 = null;
                }
                CV(c0xg63, listLIZIZ2, arrayList);
                ProfileSideBarViewModel profileSideBarViewModel2 = this.l;
                if (profileSideBarViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    profileSideBarViewModel2 = null;
                }
                profileSideBarViewModel2.getClass();
                profileSideBarViewModel2.b = arrayList;
                z = true;
                this.x = true;
                C0XP6 c0xp6 = C0XP6.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initComponentsManager, loadedIds:");
                ProfileSideBarViewModel profileSideBarViewModel3 = this.l;
                if (profileSideBarViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                } else {
                    profileSideBarViewModel = profileSideBarViewModel3;
                }
                List<String> listEmptyList = profileSideBarViewModel.b;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                sb.append(listEmptyList);
                c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
                this.j.LJIILIIL();
                this.k.LJIILIIL();
            }
            C0XP6 c0xp62 = C0XP6.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initComponentsManager, needPerformCreate:");
            sb2.append(z);
            sb2.append(" from ensureInitComponents");
            c0xp62.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004c  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r18) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment.onPageSelected(int):void");
    }

    public final void IV(final boolean z, final TabRouteConfig tabRouteConfig) {
        if (getScrollStateManager().isCurrentPager("page_setting")) {
            InterfaceC1296730jjw interfaceC1296730jjw = this.A;
            if (interfaceC1296730jjw != null && interfaceC1296730jjw.e()) {
                ProfileSideBarStretchScrollView profileSideBarStretchScrollView = this.r;
                if (profileSideBarStretchScrollView != null) {
                    TimonTransmit.android_view_View_post(profileSideBarStretchScrollView, new Runnable() { // from class: X.0XPK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.IV(z, tabRouteConfig);
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC1296730jjw interfaceC1296730jjw2 = this.A;
            if (interfaceC1296730jjw2 != null) {
                interfaceC1296730jjw2.d(Boolean.valueOf(z), tabRouteConfig);
            }
        }
    }

    public final void FV(Runnable runnable, String str) {
        if (this.C) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadView start from:");
        sb.append(str);
        c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
        this.C = true;
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.D;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.D;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.startAnimate();
        }
        this.n.add(Observable.create(new AOSubscribeS86S1100000_20(this, str, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS77S1200000_20(this, str, runnable, 0)));
    }

    public final void vV(long j, final boolean z) {
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call closeSideBar, smooth=");
        sb.append(z);
        sb.append(", delay=");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        c0xp6.getClass();
        ProfileSideBarLog.LIZLLL("ProfileSideBarFragment", strRelease);
        if (!this.o) {
            return;
        }
        final TabRouteConfig tabRouteConfig = new TabRouteConfig("close_sidebar", "back_feed_click", "ProfileSideBarFragment_closeSideBar", 0);
        if (j <= 0) {
            IV(z, tabRouteConfig);
            return;
        }
        View view = getView();
        if (view == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0XPJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getScrollStateManager().isCurrentPager("page_feed")) {
                    return;
                }
                this.a.IV(z, tabRouteConfig);
            }
        }, j);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        ScrollableViewPager viewPager;
        InterfaceC1296730jjw helper;
        C0LNI c0lni;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LifecycleOwner activity = getActivity();
        ProfileSideBarViewModel profileSideBarViewModel = null;
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            if (iScrollSwitchAbility != null) {
                viewPager = iScrollSwitchAbility.getViewPager();
            } else {
                viewPager = null;
            }
            this.y = viewPager;
            if (viewPager != null) {
                viewPager.LIZJ(this);
            }
            if ((activity instanceof C0LNI) && (c0lni = (C0LNI) activity) != null) {
                helper = c0lni.getHelper();
            } else {
                helper = null;
            }
            this.A = helper;
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getActivity());
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.status_bar));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view3 = getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.status_bar)) != null) {
                this.c.put(Integer.valueOf(R.id.status_bar), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = statusBarHeight;
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initStatusBarView, height:");
        sb.append(statusBarHeight);
        sb.append(" dp:");
        sb.append(DuxUnitExtensionKt.LIZ(Integer.valueOf(statusBarHeight)));
        c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
        if (ProfileDarkBgExp.LIZIZ && (view2 = getView()) != null) {
            view2.setBackgroundResource(R.color.__res_0x7f060004);
        }
        CommonPageFragment commonPageFragmentDl1 = getScrollStateManager().dl1("page_feed");
        if (commonPageFragmentDl1 != null) {
            View view4 = C0XU1.LIZ(commonPageFragmentDl1).a;
            this.B = view4;
            if (view4 != null) {
                view4.setClickable(false);
            }
            View view5 = this.B;
            if (view5 != null) {
                view5.setAlpha(0.34f);
            }
            View view6 = this.B;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS40S0100000_2(this, ReportExperiment.REPORT_RANDOM_MAX));
            }
        }
        ProfileSideBarStretchScrollView profileSideBarStretchScrollView = this.r;
        if (profileSideBarStretchScrollView != null) {
            profileSideBarStretchScrollView.setScrollStateChangeListener(new C0XQ5() { // from class: X.0XPM
                @Override // X.C0XQ5
                public final void onStateChanged(int i) {
                    if (i == 2) {
                        this.LIZ.j.LJIIL();
                    }
                }
            });
        }
        ProfileSideBarNestedScrollView profileSideBarNestedScrollView = this.s;
        if (profileSideBarNestedScrollView != null) {
            profileSideBarNestedScrollView.setScrollStateChangeListener(new C0XQ5() { // from class: X.0XPN
                @Override // X.C0XQ5
                public final void onStateChanged(int i) {
                    if (i == 2) {
                        this.LIZ.k.LJIIL();
                    }
                }
            });
        }
        ProfileSideBarViewModel profileSideBarViewModel2 = this.l;
        if (profileSideBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
        } else {
            profileSideBarViewModel = profileSideBarViewModel2;
        }
        profileSideBarViewModel.f.observe(this, new C1315204yZ(new ALambdaS904S0100000_20(this, 306)));
        if (PadCoreSceneSplitScreenFixExperiment.LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0XPG
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    int width = (int) windowSizeUpdate.LIZIZ.getWidth();
                    if (width < this.LIZ.AV()) {
                        if (width > 0) {
                            ProfileSideBarFragment profileSideBarFragment = this.LIZ;
                            if (profileSideBarFragment.e != width) {
                                profileSideBarFragment.e = width;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        ProfileSideBarFragment profileSideBarFragment2 = this.LIZ;
                        if (profileSideBarFragment2.e == profileSideBarFragment2.AV()) {
                            return;
                        }
                        ProfileSideBarFragment profileSideBarFragment3 = this.LIZ;
                        profileSideBarFragment3.e = profileSideBarFragment3.AV();
                    }
                    ProfileSideBarViewModel profileSideBarViewModel3 = this.LIZ.l;
                    if (profileSideBarViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                        profileSideBarViewModel3 = null;
                    }
                    Pair<C0XP2, C0XP2> pairYk1 = profileSideBarViewModel3.Yk1();
                    if (pairYk1 != null) {
                        ProfileSideBarFragment profileSideBarFragment4 = this.LIZ;
                        profileSideBarFragment4.e = (int) windowSizeUpdate.LIZIZ.getWidth();
                        profileSideBarFragment4.HV();
                        profileSideBarFragment4.zV(pairYk1);
                        if (profileSideBarFragment4.o) {
                            profileSideBarFragment4.EV(pairYk1);
                            profileSideBarFragment4.GV();
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.f = DuxWindowAdaptManager.LIZLLL(view, 1, false, interfaceC1297170jke);
        }
        c0xp6.LIZJ("ProfileSideBarFragment", "load end");
        if ((C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) && getScrollStateManager().isCurrentPager("page_setting")) {
            onPageSelected(getScrollStateManager().kl1("page_setting"));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        String strCurrentShowTab;
        if (!this.F) {
            float f2 = this.E;
            if (f2 > 0.0f && f > f2 && f >= 0.2f) {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab, "homepage_profile")) {
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    Integer numLJFF = C2209211BRs.LIZ(fragmentActivityRequireActivity).d.LJFF("page_feed");
                    if (numLJFF != null && i == numLJFF.intValue()) {
                        this.F = true;
                        if (this.q == 1 && !this.C) {
                            C0XRA c0xraLIZLLL = C852830XQw.LIZLLL();
                            if (c0xraLIZLLL != null) {
                                c0xraLIZLLL.LIZ("slide");
                            }
                            FV(null, "pageScrolled");
                        }
                    }
                }
            }
        }
        this.E = f;
    }

    public final ViewGroup uV(C0XG6 c0xg6, C849850XFk c849850XFk, ViewGroup viewGroup) {
        int iAV;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        C0XOZ sideBarBridge = C852290XOu.LIZIZ.getSideBarBridge();
        if (!PadCoreSceneSplitScreenFixExperiment.LIZ() || (iAV = this.e) <= 0) {
            iAV = AV();
        }
        ProfileSideBarViewModel profileSideBarViewModel = this.l;
        if (profileSideBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            profileSideBarViewModel = null;
        }
        profileSideBarViewModel.getClass();
        ViewGroup viewGroupLJIIL = sideBarBridge.LJIIL(context, viewGroup, iAV, TiktokSkinHelper.isNightMode(), c849850XFk, c0xg6, null);
        if (viewGroupLJIIL != null && viewGroupLJIIL.getChildCount() > 0) {
            return viewGroupLJIIL;
        }
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildModuleView empty.moduleData:");
        sb.append(c849850XFk);
        c0xp6.LIZ("ProfileSideBarFragment", StringBuilderCache.release(sb));
        return null;
    }

    public final void wV(C0XG6 c0xg6, C0XP2 c0xp2, ViewGroup viewGroup) {
        Integer numValueOf;
        List<C849850XFk> listLIZIZ = c0xp2.LIZIZ();
        if (listLIZIZ != null) {
            int i = 0;
            for (Object obj : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ViewGroup viewGroupUV = uV(c0xg6, (C849850XFk) obj, viewGroup);
                if (viewGroupUV != null) {
                    viewGroup.addView(viewGroupUV);
                }
                C0XP6 c0xp6 = C0XP6.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createBusinessView, childCount:");
                if (viewGroupUV != null) {
                    numValueOf = Integer.valueOf(viewGroupUV.getChildCount());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
                i = i2;
            }
        }
    }

    public final void CV(C0XG6 c0xg6, List<C849850XFk> list, List<String> list2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ProfileSideBarViewModel profileSideBarViewModel = this.l;
        if (profileSideBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            profileSideBarViewModel = null;
        }
        profileSideBarViewModel.getClass();
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        if (list != null) {
            for (C849850XFk c849850XFk : list) {
                List<C0XHP> listLIZJ = c849850XFk.LIZJ();
                if (listLIZJ != null) {
                    for (C0XHP c0xhp : listLIZJ) {
                        C0XOZ sideBarBridge = C852290XOu.LIZIZ.getSideBarBridge();
                        String strLIZJ = c0xhp.LIZJ();
                        String str = "";
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        Class<? extends BaseSideBarCellComponent> clsLJFF = sideBarBridge.LJFF(strLIZJ);
                        if (clsLJFF != null) {
                            String strLIZIZ = c0xhp.LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            String strLIZJ2 = c0xhp.LIZJ();
                            if (strLIZJ2 == null) {
                                strLIZJ2 = "";
                            }
                            Map<String, Object> mapLIZ = c0xhp.LIZ();
                            if (mapLIZ == null) {
                                mapLIZ = new LinkedHashMap<>();
                            }
                            try {
                                BaseSideBarCellComponent baseSideBarCellComponentNewInstance = clsLJFF.getConstructor(C849860XFl.class).newInstance(new C849860XFl(this, zIsNightMode, strLIZIZ, strLIZJ2, mapLIZ, 64));
                                baseSideBarCellComponentNewInstance.getClass();
                                baseSideBarCellComponentNewInstance.n = c849850XFk;
                                if (baseSideBarCellComponentNewInstance.LJIJJ()) {
                                    String strLIZIZ2 = c0xhp.LIZIZ();
                                    if (strLIZIZ2 == null) {
                                        strLIZIZ2 = "";
                                    }
                                    if (c0xg6.LIZIZ(strLIZIZ2) == null) {
                                        String strLIZIZ3 = c0xhp.LIZIZ();
                                        if (strLIZIZ3 == null) {
                                            strLIZIZ3 = "";
                                        }
                                        Intrinsics.checkNotNull(baseSideBarCellComponentNewInstance);
                                        c0xg6.LIZ(strLIZIZ3, baseSideBarCellComponentNewInstance);
                                        String strLIZIZ4 = c0xhp.LIZIZ();
                                        if (strLIZIZ4 != null) {
                                            str = strLIZIZ4;
                                        }
                                        ((ArrayList) list2).add(str);
                                    }
                                }
                                C0XP6 c0xp6 = C0XP6.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initModuleComponent, can't load target biz:");
                                sb.append(c0xhp.LIZIZ());
                                c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.pro150", "inmod2com2", "java/lang/Exception", ProfileManager.VERSION);
                                C0XP6 c0xp62 = C0XP6.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("initComponents() e: ");
                                sb2.append(e);
                                c0xp62.LIZ("ProfileSideBarFragment", StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2bad, viewGroup, false);
        this.f12660t = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rhp);
        this.r = (ProfileSideBarStretchScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qeq);
        this.s = (ProfileSideBarNestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rka);
        this.u = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b9y);
        this.v = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rj_);
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(requireContext(), null, "HomeSideBarFragmentV2");
        int iDp2px = UnitUtils.dp2px(32.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, new FrameLayout.LayoutParams(iDp2px, iDp2px));
        ViewGroup.LayoutParams layoutParams2 = doubleColorBallAnimationView.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 17;
        }
        doubleColorBallAnimationView.setStartAnimationAfterAttach(false);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rhs);
        if (viewGroup2 != null) {
            viewGroup2.addView(doubleColorBallAnimationView);
        }
        this.D = doubleColorBallAnimationView;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
