package com.ss.android.ugc.aweme.familiar.landing.component;

import X.AbstractC21633419ej;
import X.AbstractC2209641BTj;
import X.C0O4K;
import X.C0XU1;
import X.C1006580cBx;
import X.C1013620cNJ;
import X.C1025110cfq;
import X.C1271850j5o;
import X.C16EX;
import X.C1BJL;
import X.C1BSL;
import X.C1BSN;
import X.C1BXO;
import X.C2015907oI;
import X.C2248911CtS;
import X.C2253801D3f;
import X.C2254131D4m;
import X.C700290RSe;
import X.C788130Up6;
import X.C986103ma;
import X.InterfaceC1024630cf4;
import X.InterfaceC1024860cfR;
import X.InterfaceC1339640kr9;
import X.InterfaceC1658930tA8;
import X.InterfaceC2206011BFk;
import X.InterfaceC2209271BRy;
import X.InterfaceC2209291BSa;
import X.InterfaceC2209471BSs;
import X.InterfaceC2253771D3c;
import X.InterfaceC2253781D3d;
import X.InterfaceC2253951D3u;
import Y.ACallableS434S0100000_48;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MPFFamiliarTabLandingComponent extends BaseComponent<ViewModel> implements C1BSN, IRouteListener, InterfaceC2209471BSs {
    public static final /* synthetic */ Collection f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 111));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 110));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 176));
    public boolean d;
    public boolean e;

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onViewDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFamiliarTabLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C1BSN
    public final void w31() {
        this.d = false;
    }

    @Override // X.C1BSN
    public final boolean isHasLandedToFamiliarAfterPublish() {
        return this.d;
    }

    @Override // X.C1BSN
    public final boolean wE0() {
        return this.e;
    }

    @Override // X.C1BSN
    public final void Ju() {
        LLIIIL("click");
    }

    public final boolean LLI() {
        return FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity());
    }

    public final String getEnterFrom() {
        InterfaceC1339640kr9 interfaceC1339640kr9;
        String enterFrom;
        ActivityResultCaller fragment = getFragment();
        if (!(fragment instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    public final boolean LLFZ() {
        String stringExtra = getActivity().getIntent().getStringExtra("uri_string");
        if (stringExtra != null) {
            return Intrinsics.areEqual(Uri.parse(stringExtra).getQueryParameter("im_push_jump_to_familiar"), "true");
        }
        return false;
    }

    @Override // X.C1BSN
    public final void Pg1() {
        if (AccountProxyService.userService().isLogin()) {
            Task.call(new ACallableS434S0100000_48(this, 2), Task.UI_THREAD_EXECUTOR);
            return;
        }
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        AccountProxyService.showLogin(getActivity(), C0XU1.LIZ(fragment).b, "push", null, new AccountProxyService.OnLoginCallback() { // from class: X.1D3a
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.rE0(new TabRouteConfig("MPFFamiliarTabLandingComponent", "push", "MPFFamiliarTabLandingComponent_showFamiliarLogic", 0), "push");
                C700290RSe.LIZ("changeTab by showFamiliarLogic", null);
                MPFFamiliarTabLandingComponent mPFFamiliarTabLandingComponent = this.a;
                mPFFamiliarTabLandingComponent.getClass();
                Task.call(new ACallableS434S0100000_48(mPFFamiliarTabLandingComponent, 2), Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    public final void LLIIIL(String str) {
        if (BaseMainPageExperimentHelper.LIZ()) {
            return;
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC2209271BRy interfaceC2209271BRy = (InterfaceC2209271BRy) C788130Up6.LJFF(InterfaceC2209271BRy.class, activity);
        if (interfaceC2209271BRy != null) {
            interfaceC2209271BRy.Vb0(str, getEnterFrom());
        }
    }

    public final void LLIIII(Bundle bundle, String str) {
        Boolean boolValueOf;
        String enterFrom;
        C2253801D3f c2253801D3f = new C2253801D3f();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2253801D3f.LIZ = str;
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = familiarTabService.dotService().LJIJJLI();
        if (interfaceC2253951D3uLJIJJLI != null) {
            boolValueOf = Boolean.valueOf(interfaceC2253951D3uLJIJJLI.ZU());
        } else {
            boolValueOf = null;
        }
        c2253801D3f.LIZIZ = boolValueOf;
        if (Intrinsics.areEqual("lite_task_page", str)) {
            enterFrom = "task_page";
        } else {
            enterFrom = getEnterFrom();
        }
        c2253801D3f.LIZLLL = enterFrom;
        c2253801D3f.LJ = bundle;
        familiarTabService.getFamiliarTabStatics().LJIIIZ(c2253801D3f);
    }

    public final boolean LLII(Intent intent, TabRouteConfig tabRouteConfig) {
        String str;
        Boolean boolValueOf;
        String stringExtra = intent.getStringExtra("enter_method");
        if (!Intrinsics.areEqual(stringExtra, "recommend_push") && !Intrinsics.areEqual(stringExtra, "push_people")) {
            return false;
        }
        intent.removeExtra("sub_tab_name");
        String stringExtra2 = intent.getStringExtra("top_user_ids");
        String str2 = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (Intrinsics.areEqual(stringExtra, "recommend_push")) {
            str = "friend_recommend";
        } else {
            Intrinsics.areEqual(stringExtra, "push_people");
            str = "friend_moment";
        }
        if (!(((AbstractC2209641BTj) this.a.getValue()).getCurFragment() instanceof C1BXO)) {
            LLIIIL(stringExtra);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC1658930tA8 interfaceC1658930tA8 = (InterfaceC1658930tA8) C788130Up6.LJFF(InterfaceC1658930tA8.class, activity);
            if (interfaceC1658930tA8 == null) {
                InterfaceC2253771D3c interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity());
                if (interfaceC2253771D3c != null) {
                    interfaceC2253771D3c.XK0(str, stringExtra2);
                }
            } else {
                interfaceC1658930tA8.oa0(stringExtra2);
            }
            C2253801D3f c2253801D3f = new C2253801D3f();
            FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
            InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = familiarTabService.dotService().LJIJJLI();
            if (interfaceC2253951D3uLJIJJLI != null) {
                boolValueOf = Boolean.valueOf(interfaceC2253951D3uLJIJJLI.ZU());
            } else {
                boolValueOf = null;
            }
            c2253801D3f.LIZIZ = boolValueOf;
            if (stringExtra != null) {
                str2 = stringExtra;
            }
            c2253801D3f.LIZ = str2;
            c2253801D3f.LIZLLL = getEnterFrom();
            familiarTabService.getFamiliarTabStatics().LJIIIZ(c2253801D3f);
            rE0(tabRouteConfig, stringExtra);
            return true;
        }
        ActivityResultCaller activityResultCallerYk1 = ((AbstractC21633419ej) this.c.getValue()).Yk1();
        if (!(activityResultCallerYk1 instanceof C1BXO)) {
            return true;
        }
        if (!Intrinsics.areEqual(((C1BXO) activityResultCallerYk1).Gv(), str)) {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up62.getClass();
            InterfaceC2253771D3c interfaceC2253771D3c2 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, activity2);
            if (interfaceC2253771D3c2 == null) {
                return true;
            }
            interfaceC2253771D3c2.Ge0(str);
            return true;
        }
        if (stringExtra == null) {
            stringExtra = "";
        }
        EventBusWrapper.post(new C2015907oI(stringExtra));
        return true;
    }

    @Override // X.C1BSN
    public final void Zx0(C16EX c16ex, TabRouteConfig routeConfig) {
        Boolean bool;
        int i;
        String str;
        Boolean boolValueOf;
        Object obj;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        Object obj2 = null;
        if (c16ex != null) {
            bool = c16ex.LJIJ;
        } else {
            bool = null;
        }
        int i2 = -1;
        if (bool == null) {
            i = -1;
        } else if (Intrinsics.areEqual(c16ex.LJIJ, Boolean.TRUE)) {
            i = 1;
        } else {
            i = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c16ex != null) {
            i2 = c16ex.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("publish_landing", i2);
        eventMapBuilderNewBuilder.appendParam("is_retry", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_landing_all", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent", "com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent", "mobLandingFamiliarPageIfNeed", "(Lcom/ss/android/ugc/aweme/shortvideo/event/PublishStatus;)V", "0");
        if (!LLI()) {
            FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
            InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = familiarTabService.dotService().LJIJJLI();
            if (interfaceC2253951D3uLJIJJLI != null) {
                boolValueOf = Boolean.valueOf(interfaceC2253951D3uLJIJJLI.ZU());
            } else {
                boolValueOf = null;
            }
            C2253801D3f c2253801D3f = new C2253801D3f();
            c2253801D3f.LIZ = "publish_landing";
            c2253801D3f.LIZIZ = boolValueOf;
            c2253801D3f.LIZLLL = getEnterFrom();
            if (c16ex != null) {
                obj = c16ex.LIZJ;
            } else {
                obj = null;
            }
            if (obj instanceof Bundle) {
                bundle = (Bundle) obj;
            } else {
                bundle = null;
            }
            c2253801D3f.LJ = bundle;
            familiarTabService.getFamiliarTabStatics().LJIIIZ(c2253801D3f);
        }
        LLIIIL("publish_landing");
        if (StoryExpManager.LIZ()) {
            str = "friends_story";
        } else {
            str = "friend_moment";
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC2253771D3c interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, activity);
        if (interfaceC2253771D3c != null) {
            interfaceC2253771D3c.XK0(str, null);
        }
        if (c16ex != null) {
            obj2 = c16ex.LIZJ;
        }
        boolean z = obj2 instanceof Bundle;
        rE0(routeConfig, "publish_landing");
        InterfaceC2253771D3c interfaceC2253771D3c2 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, getActivity());
        if (interfaceC2253771D3c2 != null) {
            interfaceC2253771D3c2.Ge0(str);
        }
        this.d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(java.lang.String r7, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener.SuccessType r8) {
        /*
            r6 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.homepage.land.router.IRouteListener$SuccessType r0 = com.ss.android.ugc.aweme.homepage.land.router.IRouteListener.SuccessType.URL
            if (r8 != r0) goto L8b
            com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl.LJIIIIZZ()
            android.os.Bundle r1 = r0.getRouteParams()
            if (r1 == 0) goto L8b
            java.lang.String r0 = "url"
            java.lang.String r4 = r1.getString(r0)
            if (r4 == 0) goto L8b
            java.lang.String r0 = "tabid"
            java.lang.String r1 = X.C022H.LIZIZ(r4, r0)
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L8b
            boolean r0 = com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper.LIZ()
            java.lang.String r5 = "enter_method"
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            X.1D3b r1 = r0.getFamiliarTabStatics()
            java.lang.String r0 = X.C022H.LIZIZ(r4, r5)
            r1.LJIIJJI(r0)
        L43:
            java.lang.String r0 = "aweme_ids"
            java.lang.String r2 = X.C022H.LIZIZ(r4, r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService r0 = r0.cachePreloadService()
            r0.LJIIJ()
        L58:
            java.lang.String r0 = "need_refresh"
            java.lang.String r0 = X.C022H.LIZIZ(r4, r0)
            if (r0 == 0) goto L8c
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L8c
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L8c
        L6d:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L8b
            if (r1 == 0) goto L8b
            Y.ACallableS434S0100000_48 r1 = new Y.ACallableS434S0100000_48
            r0 = 2
            r1.<init>(r6, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task.call(r1, r0)
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r1 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            java.lang.String r0 = "already Land"
            r1.setForceInsertIds(r2, r0)
        L8b:
            return
        L8c:
            r1 = 0
            goto L6d
        L8e:
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            X.1D3b r3 = r0.getFamiliarTabStatics()
            X.1D3f r2 = new X.1D3f
            r2.<init>()
            java.lang.String r1 = X.C022H.LIZIZ(r4, r5)
            java.lang.String r0 = "getQueryParameter(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.LIZ = r1
            java.lang.String r0 = "enter_from"
            java.lang.String r0 = X.C022H.LIZIZ(r4, r0)
            r2.LIZLLL = r0
            r3.LJIIIZ(r2)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent.onSuccess(java.lang.String, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener$SuccessType):void");
    }

    @Override // X.C1BSN
    public final void rE0(TabRouteConfig routeConfig, String str) {
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        if (!FamiliarTabService.INSTANCE.baseService().haveFamiliarTab()) {
            C700290RSe.LIZ("toFamiliarTab failed: no familiar tab", null);
            return;
        }
        if (LLI()) {
            return;
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC2253771D3c interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, activity);
        if (interfaceC2253771D3c != null && !interfaceC2253771D3c.V61(null, "FAMILIAR")) {
            return;
        }
        C700290RSe.LIZ("changeTab by toFamiliarTab", null);
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            iMPFPageAbility.Qc0();
        }
        String str2 = "homepage_hot";
        if (BaseMainPageExperimentHelper.LIZ()) {
            if (!LLI()) {
                C700290RSe.LIZ("changeTab to familiar tab in main tab", null);
                C1006580cBx.LIZIZ(AutoRefreshType.TAB_FAMILIAR);
                C2248911CtS c2248911CtS = C2248911CtS.LIZ;
                String enterFrom = getEnterFrom();
                if (enterFrom.length() != 0) {
                    str2 = enterFrom;
                }
                c2248911CtS.landToFamiliar(str2, str, routeConfig, getActivity());
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(C1271850j5o.LIZJ(), "FAMILIAR")) {
            return;
        }
        C700290RSe.LIZ("changeTab by toSecondTab", null);
        C2248911CtS c2248911CtS2 = C2248911CtS.LIZ;
        String enterFrom2 = getEnterFrom();
        if (enterFrom2.length() != 0) {
            str2 = enterFrom2;
        }
        c2248911CtS2.landToFamiliar(str2, str, routeConfig, getActivity());
    }

    @Override // X.C1BSN
    public final void AL(Intent intent, TabRouteConfig tabRouteConfig) {
        boolean z;
        InterfaceC2253781D3d interfaceC2253781D3d;
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        if (intent.getIntExtra("need_refresh", 0) != 1 && !intent.getBooleanExtra("refresh", false)) {
            z = false;
        } else {
            z = true;
        }
        String stringExtra = intent.getStringExtra("aweme_ids");
        String stringExtra2 = getActivity().getIntent().getStringExtra("enter_method");
        if (stringExtra2 == null) {
            if (LLFZ()) {
                stringExtra2 = "im_push";
            } else {
                stringExtra2 = "push";
            }
        }
        if (LLII(intent, tabRouteConfig)) {
            return;
        }
        Bundle bundle = new Bundle();
        String stringExtra3 = getActivity().getIntent().getStringExtra("uri_string");
        if (stringExtra3 != null && (queryParameter = Uri.parse(stringExtra3).getQueryParameter("task_id")) != null && StringUtilsKt.isNonNullOrEmpty(queryParameter)) {
            String stringExtra4 = getActivity().getIntent().getStringExtra("uri_string");
            if (stringExtra4 != null) {
                queryParameter2 = Uri.parse(stringExtra4).getQueryParameter("task_id");
            } else {
                queryParameter2 = null;
            }
            bundle.putString("task_id", queryParameter2);
            GoldBoosterDowngradeImpl.LIZ().updateDiggTaskToastStatus(true);
        }
        if (StringUtilsKt.isNonNullOrEmpty(stringExtra)) {
            FamiliarTabService.INSTANCE.cachePreloadService().LJIIJ();
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C1BJL c1bjl = (C1BJL) C788130Up6.LJFF(C1BJL.class, activity);
        if (c1bjl != null) {
            c1bjl.g10(null);
        }
        if (BaseMainPageExperimentHelper.LIZ() && !LLI()) {
            LLIIII(bundle, stringExtra2);
            LLIIIL(stringExtra2);
            rE0(tabRouteConfig, stringExtra2);
            Fragment fragmentYk1 = ((AbstractC21633419ej) this.c.getValue()).Yk1();
            if (z && (fragmentYk1 instanceof InterfaceC2209291BSa)) {
                FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
                if (familiarTabService.baseService().LLILL()) {
                    familiarTabService.setForceInsertIds(stringExtra, "onNewIntent 1");
                    InterfaceC2206011BFk iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility();
                    if (iMFSwipeRefreshAbility != null) {
                        iMFSwipeRefreshAbility.lp(13, "");
                    }
                    intent.putExtra("need_refresh", 0);
                    intent.putExtra("refresh", false);
                    return;
                }
                return;
            }
            return;
        }
        if (BaseMainPageExperimentHelper.LIZIZ() && !(((AbstractC2209641BTj) this.a.getValue()).getCurFragment() instanceof C1BXO)) {
            LLIIII(bundle, stringExtra2);
            LLIIIL(stringExtra2);
            rE0(tabRouteConfig, stringExtra2);
            if (!z) {
                return;
            }
            FamiliarTabService.INSTANCE.setForceInsertIds(stringExtra, "onNewIntent 2");
            ActivityResultCaller activityResultCallerYk1 = ((AbstractC21633419ej) this.c.getValue()).Yk1();
            if ((activityResultCallerYk1 instanceof C1BXO) && (interfaceC2253781D3d = (InterfaceC2253781D3d) activityResultCallerYk1) != null) {
                interfaceC2253781D3d.nf(false);
            }
            intent.putExtra("need_refresh", 0);
            intent.putExtra("refresh", false);
            return;
        }
        if (!z) {
            return;
        }
        ActivityResultCaller activityResultCallerYk12 = ((AbstractC21633419ej) this.c.getValue()).Yk1();
        if (!(activityResultCallerYk12 instanceof C1BXO)) {
            return;
        }
        C1BXO c1bxo = (C1BXO) activityResultCallerYk12;
        if (!TextUtils.equals(c1bxo.Gv(), "friend_moment")) {
            c1bxo.hV("friend_moment");
        }
        FamiliarTabService.INSTANCE.setForceInsertIds(stringExtra, "onNewIntent 3");
        c1bxo.nf(false);
        intent.putExtra("need_refresh", 0);
        intent.putExtra("refresh", false);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle bundle, String str, String str2) {
        C1013620cNJ.LIZ(str, str2, bundle);
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        String string;
        if (Intrinsics.areEqual(str, "FAMILIAR") && bundle != null && bundle.getBoolean("from_top_bottom_replace", false)) {
            C2253801D3f c2253801D3f = new C2253801D3f();
            c2253801D3f.LIZ = "switch_landing";
            c2253801D3f.LIZLLL = getEnterFrom();
            C700290RSe.LIZIZ("after bottom tab in");
            FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJIIIZ(c2253801D3f);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC2253771D3c interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, activity);
            if (interfaceC2253771D3c != null) {
                interfaceC2253771D3c.wQ(Boolean.TRUE);
            }
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
            if (interfaceC1024630cf4LIZLLL != null) {
                interfaceC1024630cf4LIZLLL.sA0(true);
            }
        }
        if (!Intrinsics.areEqual(str, "FAMILIAR")) {
            if (bundle != null) {
                string = bundle.getString("key_replace_to_top_tab_id");
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, "homepage_familiar")) {
                return;
            }
        }
        if (bundle != null && bundle.getBoolean("from_top_bottom_replace", false)) {
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJIIJJI(true);
            Iterator it = FTPortraitBuildManager.LJFF().iterator();
            while (it.hasNext()) {
                ((InterfaceC1024860cfR) it.next()).LJIIIIZZ();
            }
            C986103ma.LIZ("FamiliarTabStatistics", "底二 tab 热切,重置 vvSet");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0235  */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r12, com.ss.android.ugc.aweme.tetris.State r13, android.os.Bundle r14, X.C039G r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent.run(int, com.ss.android.ugc.aweme.tetris.State, android.os.Bundle, X.039G, boolean):void");
    }
}
