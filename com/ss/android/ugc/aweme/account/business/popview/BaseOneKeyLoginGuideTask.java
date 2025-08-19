package com.ss.android.ugc.aweme.account.business.popview;

import X.AbstractC1022380cbR;
import X.C0VH9;
import X.C0VJ5;
import X.C0VW1;
import X.C0VWO;
import X.C0VX0;
import X.C112J;
import X.C549160LYx;
import X.C692702gM;
import X.C793650Uy0;
import X.C803170VVw;
import X.C856600XcF;
import X.InterfaceC800540VLt;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionTiming;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeKevaV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.IUGLandingService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class BaseOneKeyLoginGuideTask extends AbstractC1022380cbR {
    public boolean a;
    public Disposable b;
    public Disposable c;
    public C803170VVw d;
    public final C0VWO e = new C0VWO("common_login", "coldstart_login_guide", "coldstart_login_guide", null, false, 56);

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    static {
        new Object() { // from class: X.0VVy
        };
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.a && C0VX0.LIZ(context.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IUGLandingService.LIZ.getClass();
        if (IUGLandingService.Companion.LIZIZ.getValue().isShowLoginInSplash()) {
            AccountLog.LIZJ("BaseOneKeyLoginGuideTask", "search app login in splash , jump login");
            return false;
        }
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0VVw] */
    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(final C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.d == null) {
            this.d = new InterfaceC800540VLt() { // from class: X.0VVw
                @Override // X.InterfaceC800540VLt
                public final void LIZ() {
                    this.LIZ.LJFF(context);
                }
            };
        }
        C803170VVw c803170VVw = this.d;
        Intrinsics.checkNotNull(c803170VVw);
        C0VX0.LIZJ(PageSessionHandleDelay.DEFAULT, c803170VVw, new ALambdaS544S0200000_19(this, context, 37), new ALambdaS544S0200000_19(this, context, 38));
    }

    public final void LJFF(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FetchThemeConfigTask fetchThemeConfigTask = FetchThemeConfigTask.a;
        C803170VVw c803170VVw = this.d;
        fetchThemeConfigTask.getClass();
        if (c803170VVw != null) {
            ((ArrayList) FetchThemeConfigTask.c).remove(c803170VVw);
        }
        Lazy lazy = LoginShowThemeHelperV2.LIZ;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_cold_start_guide", true);
        bundle.putString("enter_from", "coldstart");
        bundle.putString("enter_method", "login_guide");
        LoginShowThemeHelperV2.LIZLLL(bundle);
        if (AccountProxyService.userService().isLogin() || ComplianceServiceProvider.businessService().isGuestMode()) {
            C549160LYx.LIZ(this, false);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseOneKeyLoginGuideTask$realRunAsyncTask$1(this, null), 2, null);
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        String strLJIIJ;
        C0VH9 c0vh9;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        String strLJIIJ2 = null;
        if (fragmentActivityLIZJ != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("force_system_ui_color", 0);
            bundle.putBoolean("login_activity_without_anim", true);
            bundle.putBoolean("is_cold_start_guide", true);
            bundle.putBoolean("is_login_guide", true);
            bundle.putString("login_guide_scene", "coldstart_login_guide");
            C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
            if (c0vj5 == null || (strLJIIJ = c0vj5.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            bundle.putString("themeId", strLJIIJ);
            bundle.putBoolean("only_one_login_activity", true);
            if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
                c0vh9 = new C0VH9() { // from class: X.0VWy
                    @Override // X.C0VH9
                    public final void LIZ(C799280VGx result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        LoginPageInteractionAction loginPageInteractionAction = result.LIZ;
                        LoginPageInteractionAction loginPageInteractionAction2 = LoginPageInteractionAction.CLOSE;
                        String str = "LoginGuideColdLaunchRegistry";
                        if (loginPageInteractionAction == loginPageInteractionAction2) {
                            C856560XcB c856560XcB = C856560XcB.LIZIZ;
                            String str2 = wrapper.LIZIZ;
                            if (str2 == null) {
                                str2 = "LoginGuideColdLaunchRegistry";
                            }
                            c856560XcB.LIZIZ(str2, PopViewClickType.CLOSE);
                        }
                        if (CollectionsKt__CollectionsKt.listOf((Object[]) new LoginPageInteractionAction[]{loginPageInteractionAction2, LoginPageInteractionAction.CLICK_OUTSIDE, LoginPageInteractionAction.ON_BACK_PRESSED}).contains(result.LIZ) && result.LIZIZ == LoginPageInteractionTiming.FIRST) {
                            C856560XcB c856560XcB2 = C856560XcB.LIZIZ;
                            String str3 = wrapper.LIZIZ;
                            if (str3 != null) {
                                str = str3;
                            }
                            c856560XcB2.LIZ(str, C0VX0.LIZLLL(result.LIZ));
                        }
                    }
                };
            } else {
                c0vh9 = null;
            }
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(fragmentActivityLIZJ);
            loginParamBuilder.LIZLLL = bundle;
            loginParamBuilder.setEnterFrom("coldstart_login_guide");
            loginParamBuilder.setEnterMethod("coldstart_login_guide");
            loginParamBuilder.LJI = true;
            loginParamBuilder.LJIIIZ = c0vh9;
            AccountProxyService.loginService().LIZJ(loginParamBuilder.build());
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_from", "coldstart_login_guide");
            c793650Uy0.LJFF("login_suggest_method", "login_guide");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_guide_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.popview.BaseOneKeyLoginGuideTask", "com.ss.android.ugc.aweme.account.business.popview.BaseOneKeyLoginGuideTask", "mobLoginGuideShow", "()V", "0");
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            Observable<C692702gM> activityCreatedOb = appMonitor.getActivityCreatedOb();
            final AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(215);
            this.c = activityCreatedOb.filter(new Predicate(aFLambdaS377S0000000_19) { // from class: X.0VVu
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS377S0000000_19, "function");
                    this.a = aFLambdaS377S0000000_19;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(wrapper, this, 49), 80));
            Observable<Activity> activityDestoryedOb = appMonitor.getActivityDestoryedOb();
            final AFLambdaS377S0000000_19 aFLambdaS377S0000000_192 = AFLambdaS377S0000000_19.get$arr$(216);
            this.b = activityDestoryedOb.filter(new Predicate(aFLambdaS377S0000000_192) { // from class: X.0VVu
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS377S0000000_192, "function");
                    this.a = aFLambdaS377S0000000_192;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(wrapper, this, 50), 80));
        }
        this.a = true;
        AwemeAccountStrategyService.LIZ.getClass();
        C0VW1.LIZ().LJ(this.e);
        Lazy lazy = LoginThemeKevaV2.LIZ;
        C0VJ5 c0vj52 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj52 != null) {
            strLJIIJ2 = c0vj52.LJIIJ();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from", "coldstart_login_guide");
        bundle2.putString("enter_method", "coldstart_login_guide");
        LoginThemeKevaV2.LIZJ(bundle2, strLJIIJ2, true);
    }
}
