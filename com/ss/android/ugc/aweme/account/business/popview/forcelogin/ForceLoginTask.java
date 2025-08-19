package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import X.AbstractC1022380cbR;
import X.C0V6Z;
import X.C0VW1;
import X.C0VWO;
import X.C0VX0;
import X.C112J;
import X.C549160LYx;
import X.C803120VVr;
import X.C803140VVt;
import X.C803180VVx;
import X.InterfaceC800540VLt;
import Y.ACallableS406S0100000_19;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginTask;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.deeplink.IUGLandingService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class ForceLoginTask extends AbstractC1022380cbR {
    public static final /* synthetic */ int f = 0;
    public boolean c;
    public Disposable d;
    public final C803180VVx a = new InterfaceC800540VLt() { // from class: X.0VVx
        @Override // X.InterfaceC800540VLt
        public final void LIZ() {
            ForceLoginTask forceLoginTask = this.LIZ;
            forceLoginTask.c = true;
            forceLoginTask.LJII();
        }
    };
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(241));
    public final C0VWO e = new C0VWO("common_login", "force_login_guide", "force_login_guide", null, false, 40);

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public static boolean LJFF() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pop1.tes12", "isena", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!SettingsManager.getInstance().getBooleanValue("test_force_login_guide", false) || AccountProxyService.userService().isLogin()) {
            return false;
        }
        return true;
    }

    public final void LJI() {
        AccountLog.LIZJ("FLogin", "login success");
        AwemeAccountStrategyService.LIZ.getClass();
        C0VW1.LIZ().LJI(this.e, "fail_condition");
        C0VW1.LIZ().LJI(this.e, "no_operation_condition");
    }

    public final void LJIIIIZZ() {
        String strOptString = ((JSONObject) this.b.getValue()).optString("user_pop_type", "");
        C803140VVt c803140VVt = UserPopType.Companion;
        Intrinsics.checkNotNull(strOptString);
        c803140VVt.getClass();
        if (C803140VVt.LIZ(strOptString) == UserPopType.NEW_USER_POP) {
            AwemeAccountStrategyService.LIZ.getClass();
            C0VW1.LIZ().LIZLLL(this.e, "fail_condition");
            C0VW1.LIZ().LIZLLL(this.e, "no_operation_condition");
        }
    }

    public final void LJII() {
        FetchThemeConfigTask fetchThemeConfigTask = FetchThemeConfigTask.a;
        C803180VVx c803180VVx = this.a;
        fetchThemeConfigTask.getClass();
        if (c803180VVx != null) {
            ((ArrayList) FetchThemeConfigTask.c).remove(c803180VVx);
        }
        if (this.c) {
            Lazy lazy = LoginShowThemeHelperV2.LIZ;
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_cold_start_guide", true);
            bundle.putString("enter_from", "force_login_guide");
            bundle.putString("enter_method", "force_login_guide");
            LoginShowThemeHelperV2.LIZLLL(bundle);
        }
        if (LJFF()) {
            C549160LYx.LIZ(this, true);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ForceLoginTask$realRunAsyncTaskV2$1(this, null), 2, null);
        }
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new C803120VVr().LIZ(new ALambdaS850S0100000_19(this, 305));
    }

    @Subscribe
    public final void onLoginFailure(C0V6Z event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AccountLog.LIZJ("FLogin", "login fail");
        AwemeAccountStrategyService.LIZ.getClass();
        C0VW1.LIZ().LIZIZ(this.e, "fail_condition");
        C0VW1.LIZ().LJI(this.e, "no_operation_condition");
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IUGLandingService.LIZ.getClass();
        if (IUGLandingService.Companion.LIZIZ.getValue().isShowLoginInSplash()) {
            AccountLog.LIZJ("FLogin", "search app login in splash , jump login");
            return false;
        }
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0VVs
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "ForceLoginTask";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    if (i == 1 && z) {
                        this.a.LJI();
                        AccountLog.LIZJ("FLogin", "login success, clear counting");
                    }
                }
            });
        }
        if (!C0VX0.LIZ(context.LIZ)) {
            Task.callInBackground(new ACallableS406S0100000_19(this, 4));
            if (!LJFF()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x014c  */
    @Override // X.InterfaceC19820312Zy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showPopView(X.C112J r14, final X.C856600XcF r15) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginTask.showPopView(X.112J, X.0XcF):void");
    }
}
