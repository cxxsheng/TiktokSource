package com.ss.android.ugc.aweme.account.business.popview;

import X.AbstractC19824012aZ;
import X.C0VW1;
import X.C0VWM;
import X.C0VWO;
import X.C0VX0;
import X.C112J;
import X.C155000bp;
import X.C549160LYx;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.userdialog.UserPopupStrategyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FindFriendsLoginGuideExp;
import com.ss.android.ugc.aweme.experiment.LoginAndContactGuideSettings;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class LoginAndContactGuideAsyncTask extends AbstractC19824012aZ<Dialog> {
    public static final C0VWO e = new C0VWO("common_login", "find_friend", "find_friend", null, false, 40);

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.LIZ;
        if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null) {
            return null;
        }
        LoginAndContactGuideDialog loginAndContactGuideDialog = new LoginAndContactGuideDialog(getStateWrapper(), activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loginAndContactGuideDialog);
        return loginAndContactGuideDialog;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideAsyncTask$runAsyncTask$1", f = "LoginAndContactGuideTask.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideAsyncTask$runAsyncTask$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginAndContactGuideAsyncTask.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AwemeAccountStrategyService.LIZ.getClass();
                AwemeAccountStrategyService awemeAccountStrategyServiceLIZ = C0VW1.LIZ();
                C0VWO c0vwo = LoginAndContactGuideAsyncTask.e;
                this.label = 1;
                obj = awemeAccountStrategyServiceLIZ.LJFF(c0vwo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0VWM c0vwm = (C0VWM) obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set async result: ");
            sb.append(c0vwm);
            AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb));
            C549160LYx.LIZ(LoginAndContactGuideAsyncTask.this, c0vwm.LIZ);
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        long jLIZIZ;
        PackageManager packageManager;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        LocalTestApi localTestApi = LocalTest.get();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (localTestApi.isOscarRun(appContextManager.getApplicationContext())) {
            return false;
        }
        if (UserPopupStrategyImpl.LIZIZ().LIZ("LoginAndContactGuideRegistry")) {
            AccountLog.LIZJ("AccountPopviewUtils", "needMutePopupForNewUser is true, jump login");
            return false;
        }
        int i = C155000bp.LIZ;
        LoginAndContactGuideRegistry.LIZ.getClass();
        if (C155000bp.LIZ != 755) {
            if (!((Boolean) FindFriendsLoginGuideExp.LIZ.getValue()).booleanValue()) {
                AccountLog.LIZJ("AccountPopviewUtils", "LoginAndContactGuideManager.showLoginGuide is false, jump login");
                return false;
            }
            if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                Context applicationContext = appContextManager.getApplicationContext();
                try {
                    packageManager = applicationContext.getPackageManager();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.pop1.acc32", "gfirins2ti", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (packageManager != null && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, applicationContext.getPackageName(), 0)) != null) {
                    jLIZIZ = C0VX0.LIZIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
                } else {
                    jLIZIZ = 0;
                }
                if (DateUtils.LIZIZ(System.currentTimeMillis()) - DateUtils.LIZIZ(jLIZIZ) >= LoginAndContactGuideSettings.LIZ().getDelayDays()) {
                    if (AccountProxyService.userService().isLogin()) {
                        AccountLog.LIZJ("AccountPopviewUtils", "isLogin is true, jump login");
                        return false;
                    }
                    return true;
                }
                AccountLog.LIZJ("AccountPopviewUtils", "firstInstallTimeCondition is false, jump login");
                return false;
            }
            AccountLog.LIZJ("AccountPopviewUtils", "isPrivacyCheckPassed is false, jump login");
            return false;
        }
        return true;
    }
}
