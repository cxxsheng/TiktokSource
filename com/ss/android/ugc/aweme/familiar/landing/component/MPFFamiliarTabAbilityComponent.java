package com.ss.android.ugc.aweme.familiar.landing.component;

import X.AbstractC21633419ej;
import X.AbstractC2209641BTj;
import X.AbstractC383680EuJ;
import X.C039G;
import X.C0O4K;
import X.C0VSS;
import X.C0XU1;
import X.C1023760cdf;
import X.C1024850cfQ;
import X.C1025110cfq;
import X.C1277010jE8;
import X.C1318760kJT;
import X.C19514211Gf;
import X.C1BQP;
import X.C1BSN;
import X.C1BXO;
import X.C1D3O;
import X.C1D3X;
import X.C1D3Y;
import X.C1D3Z;
import X.C1D4H;
import X.C2065907wM;
import X.C21626919dg;
import X.C2209211BRs;
import X.C2254131D4m;
import X.C383660EuH;
import X.C556160Lkp;
import X.C700290RSe;
import X.C788130Up6;
import X.C800620VMb;
import X.C818850VxY;
import X.C871930Y2i;
import X.C986103ma;
import X.InterfaceC1147250fqq;
import X.InterfaceC1339640kr9;
import X.InterfaceC19305910Yc;
import X.InterfaceC2209291BSa;
import X.InterfaceC2248271CsQ;
import X.InterfaceC2253771D3c;
import X.InterfaceC2253951D3u;
import X.InterfaceC793350UxW;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.familiar.dot.FTDListenerService;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarDotNoticeSettingManager;
import com.ss.android.ugc.aweme.familiar.notice.IFTDListenerService;
import com.ss.android.ugc.aweme.familiar.notice.beat.LessFamiliarDeteriorationUnreadDotBeat;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotLess;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class MPFFamiliarTabAbilityComponent extends BaseComponent<ViewModel> implements InterfaceC2253771D3c {
    public static final /* synthetic */ Collection f;
    public FTDHelper a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 109));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 106));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 174));
    public C1318760kJT e;

    static {
        ArrayList arrayList = new ArrayList(6);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(104, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(105, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(106, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFamiliarTabAbilityComponent";
    }

    @Override // X.InterfaceC2253771D3c
    public final FTDHelper cc1() {
        return this.a;
    }

    @Override // X.InterfaceC2253771D3c
    public final View d() {
        C1BXO c1bxo;
        ActivityResultCaller activityResultCallerCQ0 = ((AbstractC2209641BTj) this.b.getValue()).cQ0("FAMILIAR");
        if (!(activityResultCallerCQ0 instanceof C1BXO) || (c1bxo = (C1BXO) activityResultCallerCQ0) == null) {
            return null;
        }
        return c1bxo.d();
    }

    @Override // X.InterfaceC2253771D3c
    public final void Ge0(String subTabName) {
        Intrinsics.checkNotNullParameter(subTabName, "subTabName");
        if (!FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            return;
        }
        ActivityResultCaller activityResultCallerCQ0 = ((AbstractC2209641BTj) this.b.getValue()).cQ0("FAMILIAR");
        if (activityResultCallerCQ0 instanceof C1BXO) {
            ((C1BXO) activityResultCallerCQ0).hV(subTabName);
        }
    }

    @Override // X.InterfaceC2253771D3c
    public final void wQ(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDot when enter familiar tab, forceClear = ");
        sb.append(bool);
        C700290RSe.LIZIZ(StringBuilderCache.release(sb));
        FTDHelper fTDHelper = this.a;
        if (fTDHelper != null) {
            fTDHelper.LIZ();
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            FTDHelper fTDHelper2 = this.a;
            if (fTDHelper2 != null) {
                fTDHelper2.LIZLLL(false);
                return;
            }
            return;
        }
        FTDHelper fTDHelper3 = this.a;
        if (fTDHelper3 == null) {
            return;
        }
        fTDHelper3.LJIIIZ(new C1D3Z("enter_tab"));
    }

    @Subscribe
    public final void onVideoPlayerStatusEvent(C871930Y2i event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (StoryExpManager.LIZ()) {
            C986103ma.LIZ("MPFFamiliarTabAbilityComponent", "onVideoPlayerStatusEvent: 瀑布流无需消重");
            return;
        }
        Aweme aweme = ((C21626919dg) this.c.getValue()).i;
        if (aweme != null && (aid = aweme.getAid()) != null && "homepage_hot".equals(event.LJ) && event.LIZJ == 2) {
            Lazy lazy = NoticeManager.LIZ;
            if (NoticeManager.LIZJ().removeReadAwemeId(53, aid)) {
                C700290RSe.LIZ("showFamiliarDot3: ", null);
                FTDHelper fTDHelper = this.a;
                if (fTDHelper != null) {
                    fTDHelper.LJIIIZ(new C1D3Z("dup_disappear"));
                }
            }
        }
    }

    @Override // X.InterfaceC2253771D3c
    public final void ph0(boolean z) {
        if (z) {
            C700290RSe.LIZIZ("top tab hideAvatar & show");
            FTDHelper fTDHelper = this.a;
            if (fTDHelper != null) {
                FTDHandlerManager fTDHandlerManagerLIZIZ = fTDHelper.LIZIZ();
                fTDHandlerManagerLIZIZ.LJIIIIZZ("top_home_tab_recreated");
                fTDHandlerManagerLIZIZ.LJII("top_home_tab_recreated");
                fTDHelper.LJIIIZ(new C1D3Z(NoticeManager.LIZJ().getLastNoticeCountSource(53)));
                return;
            }
            return;
        }
        FamiliarDotType familiarDotType = C1D3Y.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottom tab preDot = ");
        sb.append(familiarDotType);
        C700290RSe.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bottom tab subName = ");
        sb2.append("friend_moment");
        C700290RSe.LIZIZ(StringBuilderCache.release(sb2));
        XK0("friend_moment", null);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, activity);
        if (c1bsn == null) {
            return;
        }
        c1bsn.Ju();
    }

    @Subscribe
    public final void onReachLastReadEvent(C1023760cdf event) {
        IHomeBottomTabAbility bottomTabAbility;
        String strRL0;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
        if (!((AbsFragment) fragment).isViewValid()) {
            return;
        }
        if (BaseMainPageExperimentHelper.LIZ() && !FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity())) {
            return;
        }
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (familiarTabService.baseService().LLILZIL() && !TextUtils.equals(((AbstractC21633419ej) this.d.getValue()).j, "FAMILIAR")) {
            return;
        }
        int i = event.LIZ;
        if (i != 0) {
            if (i != 2) {
                ((AbstractC21633419ej) this.d.getValue()).Ol1("MPFFamiliarTabAbilityComponent#onReachLastReadEventOther", true);
                return;
            }
            ((AbstractC21633419ej) this.d.getValue()).Ol1("MPFFamiliarTabAbilityComponent#onReachLastReadEventClick", true);
            String str = "";
            TabRouteConfig tabRouteConfig = new TabRouteConfig("", "click_button", "MPFFamiliarTabAbilityComponent_onReachLastReadEvent", 0);
            if (BaseMainPageExperimentHelper.LIZ()) {
                if (!(((AbstractC2209641BTj) this.b.getValue()).getCurFragment() instanceof InterfaceC2209291BSa)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("checkShowing", true);
                C1BQP.LJI(tabRouteConfig, bundle);
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                if ((iMFPageAbility != null && (strRL0 = iMFPageAbility.rL0()) != null) || (strRL0 = (String) ((HashMap) InterfaceC1147250fqq.LIZ).get(0)) != null) {
                    str = strRL0;
                }
                C2209211BRs.LIZ(getActivity()).e.LIZ(bundle, str);
                return;
            }
            if (!familiarTabService.baseService().LLILZIL() || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
                return;
            }
            bottomTabAbility.ga0("HOME", tabRouteConfig);
            return;
        }
        ((AbstractC21633419ej) this.d.getValue()).Ol1("MPFFamiliarTabAbilityComponent#onReachLastReadEventShow", false);
    }

    @Override // X.InterfaceC2253771D3c
    public final void XK0(String tabName, String str) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZIZ("default_init_tab", tabName);
        if (!TextUtils.isEmpty(str)) {
            c0vss.LIZIZ("top_user_ids", str);
        }
        Bundle bundle = c0vss.LIZ;
        Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
        if (FamiliarTabService.INSTANCE.baseService().LLIILZL() && ((AbstractC2209641BTj) this.b.getValue()).cQ0("FAMILIAR") == null) {
            ((AbstractC2209641BTj) this.b.getValue()).Yk1().pV0(bundle, "FAMILIAR");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2253771D3c
    public final boolean V61(Boolean bool, String tabName) {
        AbsFragment absFragment;
        boolean zLLIIL;
        boolean z;
        boolean z2;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        int i = 0;
        if (!Intrinsics.areEqual("FAMILIAR", tabName)) {
            return false;
        }
        Fragment fragment = getFragment();
        C1024850cfQ c1024850cfQLIZJ = null;
        String string = null;
        if (!(fragment instanceof AbsFragment) || (absFragment = (AbsFragment) fragment) == null || !absFragment.isViewValid()) {
            return false;
        }
        Fragment fragment2 = getFragment();
        if ((fragment2 instanceof InterfaceC1339640kr9) && (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment2) != null) {
            interfaceC1339640kr9.hideSomeMainPageView();
        }
        if (!AccountProxyService.userService().isLogin() && getFragment() != null) {
            if (BaseMainPageExperimentHelper.LIZ()) {
                return false;
            }
            Fragment fragment3 = getFragment();
            if (fragment3 != null) {
                string = fragment3.getString(R.string.__res_0x7f112cce);
            }
            Fragment fragment4 = getFragment();
            if (fragment4 != null) {
                FragmentActivity activity = getActivity();
                String str = C0XU1.LIZ(fragment4).b;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                AccountProxyService.showLogin(activity, str, "click_2tab", c0vss.LIZ);
            }
            return false;
        }
        if (bool != null) {
            zLLIIL = bool.booleanValue();
        } else {
            zLLIIL = FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity());
        }
        if (!zLLIIL) {
            C1318760kJT c1318760kJT = this.e;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(NoticeManager.LJFF(), "action_dot_familiar_aweme_ids");
            }
            C1318760kJT c1318760kJT2 = this.e;
            if (c1318760kJT2 != null) {
                c1318760kJT2.bl1(NoticeManager.LIZJ().getReducedAwemeIds(53), "action_dot_reduced_familiar_aweme_ids");
            }
            C1318760kJT c1318760kJT3 = this.e;
            if (c1318760kJT3 != null) {
                Lazy lazy = NoticeManager.LIZ;
                c1318760kJT3.bl1(Integer.valueOf(NoticeManager.LJI(new int[]{53})), "action_unread_count");
            }
            C1318760kJT c1318760kJT4 = this.e;
            if (c1318760kJT4 != null) {
                InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
                if (interfaceC2248271CsQLJFF != null) {
                    c1024850cfQLIZJ = ((FTDHelper) interfaceC2248271CsQLJFF).LIZJ();
                }
                c1318760kJT4.bl1(c1024850cfQLIZJ, "action_showing_avatar_info");
            }
            FamiliarDotType familiarDotTypeLIZ = C1D3Y.LIZ();
            C1318760kJT c1318760kJT5 = this.e;
            if (c1318760kJT5 != null) {
                c1318760kJT5.bl1(familiarDotTypeLIZ, "action_dot_type");
            }
            if (familiarDotTypeLIZ == FamiliarDotType.FAKE_YELLOW_DOT) {
                z = true;
            } else {
                z = false;
            }
            if (((C383660EuH) FamiliarFeedDeteriorationUnreadDotLess.LIZIZ.getValue()).LIZJ() != 0 && LessFamiliarDeteriorationUnreadDotBeat.LJ.LIZIZ() && !new AbstractC383680EuJ() { // from class: X.0EuI
                @Override // X.AbstractC383680EuJ
                public final long LIZ() {
                    return ((C383660EuH) FamiliarFeedDeteriorationUnreadDotLess.LIZIZ.getValue()).LIZ();
                }

                @Override // X.AbstractC383680EuJ
                public final long LIZJ() {
                    return ((C383660EuH) FamiliarFeedDeteriorationUnreadDotLess.LIZIZ.getValue()).LIZLLL();
                }

                @Override // X.AbstractC383680EuJ
                public final Keva LIZIZ() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("less_familiar_deterioration_unread_dot_");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                    Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                    return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
                }
            }.LIZLLL()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                i = 1;
            } else if (!z2) {
                i = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fakeUnreadCount: ");
            sb.append(i);
            C986103ma.LIZ("action_fake_unread_count", StringBuilderCache.release(sb));
            C1318760kJT c1318760kJT6 = this.e;
            if (c1318760kJT6 != null) {
                c1318760kJT6.bl1(Integer.valueOf(i), "action_fake_unread_count");
            }
            C1318760kJT c1318760kJT7 = this.e;
            if (c1318760kJT7 != null) {
                c1318760kJT7.bl1(FamiliarTabService.INSTANCE.dotService().LJIILJJIL(), "action_familiar_feed_context");
            }
            C1318760kJT c1318760kJT8 = this.e;
            if (c1318760kJT8 != null) {
                c1318760kJT8.bl1(NoticeManager.LIZJ().getLastNoticeCountSource(53), "action_unread_count_source");
            }
            C1318760kJT c1318760kJT9 = this.e;
            if (c1318760kJT9 != null) {
                c1318760kJT9.bl1(Boolean.valueOf(C1D3X.LIZ.LIZ()), "action_is_numdot_downgraded");
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C19514211Gf c19514211Gf;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
            FTDHelper fTDHelper = new FTDHelper((AbsFragment) fragment);
            EventBusWrapper.register(fTDHelper);
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                C788130Up6.LIZ.getClass();
                C788130Up6.LJ(InterfaceC2248271CsQ.class, fTDHelper, fragment2);
            }
            this.a = fTDHelper;
            return;
        }
        if (i == 102) {
            if (getActivity() != null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                C788130Up6.LJ(InterfaceC2253771D3c.class, this, activity);
            }
            EventBusWrapper.register(this);
            return;
        }
        if (i == 103) {
            if (this.a != null) {
                FTDHelper.j = false;
            }
            this.e = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getActivity());
            FTDHelper fTDHelper2 = this.a;
            if (fTDHelper2 != null) {
                C1D4H.LIZLLL(fTDHelper2, "DotHelper onViewCreate");
                fTDHelper2.LJ();
                IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
                if (iFTDListenerServiceLIZIZ != null) {
                    iFTDListenerServiceLIZIZ.init();
                }
                InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = FamiliarTabService.INSTANCE.dotService().LJIJJLI();
                if (interfaceC2253951D3uLJIJJLI != null) {
                    interfaceC2253951D3uLJIJJLI.k51();
                }
                FamiliarDotNoticeSettingManager familiarDotNoticeSettingManager = FamiliarDotNoticeSettingManager.LIZ;
                Object listener = fTDHelper2.h.getValue();
                familiarDotNoticeSettingManager.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                CopyOnWriteArrayList<InterfaceC793350UxW> copyOnWriteArrayList = FamiliarDotNoticeSettingManager.LJ;
                if (!copyOnWriteArrayList.contains(listener)) {
                    copyOnWriteArrayList.add(listener);
                }
            }
            FTDHelper fTDHelper3 = this.a;
            if (fTDHelper3 != null && (c19514211Gf = fTDHelper3.i) != null) {
                fTDHelper3.onStartUpFamiliarTabNoticeEvent(c19514211Gf);
                fTDHelper3.i = null;
                return;
            }
            return;
        }
        if (i == 104) {
            if (NunkiOptAB.LIZ()) {
                ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 107);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aLambdaS879S0100000_48.invoke();
                        return;
                    } else {
                        C1277010jE8.LIZLLL(aLambdaS879S0100000_48, new ALambdaS209S1100000_33("enable_tab_redpoint_degrade", aLambdaS879S0100000_48, 6));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS879S0100000_48.invoke();
                return;
            }
            ALambdaS879S0100000_48 aLambdaS879S0100000_482 = new ALambdaS879S0100000_48(this, 108);
            long jLIZ = C2065907wM.LIZ("enable_tab_redpoint_degrade");
            if (jLIZ > 0) {
                BizDegradeStrategy.LIZIZ(jLIZ, "enable_tab_redpoint_degrade", aLambdaS879S0100000_482);
                return;
            } else {
                BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", aLambdaS879S0100000_482);
                return;
            }
        }
        if (i == 105) {
            FTDHelper fTDHelper4 = this.a;
            if (fTDHelper4 != null) {
                FTDHandlerManager fTDHandlerManagerLIZIZ = fTDHelper4.LIZIZ();
                C1D3O c1d3o = fTDHandlerManagerLIZIZ.LIZ;
                c1d3o.getClass();
                FamiliarRepetitionService.LIZ.LIZIZ(c1d3o.LJFF);
                AccountService.LIZLLL().removeLoginOrLogoutListener(c1d3o.LJI);
                BusinessComponentServiceUtils.getAppStateReporter().LIZ(c1d3o.LJII);
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LIZIZ(c1d3o.LIZIZ);
                iUserService.LJIILLIIL(c1d3o.LIZJ);
                iUserService.LIZ(c1d3o.LJ);
                iUserService.LJI(c1d3o.LIZLLL);
                if (StoryExpManager.LIZ()) {
                    InterfaceC19305910Yc interfaceC19305910Yc = c1d3o.LJIIIIZZ;
                    if (interfaceC19305910Yc != null) {
                        interfaceC19305910Yc.cancel();
                    }
                    c1d3o.LJIIIIZZ = null;
                }
                Disposable disposable = fTDHandlerManagerLIZIZ.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                FamiliarDotNoticeSettingManager familiarDotNoticeSettingManager2 = FamiliarDotNoticeSettingManager.LIZ;
                Object listener2 = fTDHelper4.h.getValue();
                familiarDotNoticeSettingManager2.getClass();
                Intrinsics.checkNotNullParameter(listener2, "listener");
                FamiliarDotNoticeSettingManager.LJ.remove(listener2);
                EventBusWrapper.unregister(fTDHelper4);
                InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI2 = FamiliarTabService.INSTANCE.dotService().LJIJJLI();
                if (interfaceC2253951D3uLJIJJLI2 != null) {
                    interfaceC2253951D3uLJIJJLI2.Uy0();
                }
            }
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJFF = null;
            C2254131D4m.LJII = null;
            return;
        }
        if (i == 106) {
            EventBusWrapper.unregister(this);
        }
    }
}
