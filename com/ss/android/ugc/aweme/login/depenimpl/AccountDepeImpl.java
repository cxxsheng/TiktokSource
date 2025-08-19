package com.ss.android.ugc.aweme.login.depenimpl;

import X.C0VEN;
import X.C0VL1;
import Y.ARunnableS355S0100000_19;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.nonage.NewUserAgeConfirmActivity;
import com.ss.android.ugc.aweme.account.business.nonage.config.NewUserAgeConfirmSwitch;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountActivity;
import com.ss.android.ugc.aweme.account.credential.afterlogin.CredentialGuideAction;
import com.ss.android.ugc.aweme.account.experiment.AccountDouyinAuthorizeErrorSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AccountDepeService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.login.depenimpl.AccountDepeImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AccountDepeImpl implements AccountDepeService {
    public static volatile AccountDepeImpl LIZ;

    public static AccountDepeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AccountDepeImpl.class) {
                if (LIZ == null) {
                    LIZ = new AccountDepeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.AccountDepeService
    public final List<C0VL1> LIZ(final Bundle bundle) {
        ArrayList arrayList = new ArrayList(C0VEN.LIZIZ.LJ());
        arrayList.add(new CredentialGuideAction());
        arrayList.add(new C0VL1() { // from class: X.0VKV
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                if (bundle2 == null) {
                    List<C0VL1> list = C0VIY.LIZ;
                    C800340VKz.LIZ(bundle2);
                    return;
                }
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null && bundle2.getBoolean("is_sub_account_create")) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "//account/sub_account_finish");
                    smartRouteBuildRoute.withParam(bundle2);
                    smartRouteBuildRoute.open();
                } else {
                    List<C0VL1> list2 = C0VIY.LIZ;
                    C800340VKz.LIZ(bundle2);
                }
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VHz
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                String string;
                if (bundle2 == null) {
                    List<C0VL1> list = C0VIY.LIZ;
                    C800340VKz.LIZ(bundle2);
                    return;
                }
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null && bundle2.getBoolean("is_from_email_login") && AccountProxyService.userService().isNewUser()) {
                    Activity currentActivity = appMonitor.getCurrentActivity();
                    if (currentActivity != null) {
                        string = currentActivity.getString(R.string.__res_0x7f117afa);
                    } else {
                        string = null;
                    }
                    bundle2.putString("set_password_title", string);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "//account/guide_set_password");
                    smartRouteBuildRoute.withParam(bundle2);
                    smartRouteBuildRoute.open();
                    return;
                }
                if (appMonitor.getCurrentActivity() != null && bundle2.getBoolean("is_sub_account_create") && C148400al.LIZ) {
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "//account/guide_set_password");
                    smartRouteBuildRoute2.withParam(bundle2);
                    smartRouteBuildRoute2.open();
                } else {
                    if (appMonitor.getCurrentActivity() != null && bundle2.getBoolean("is_from_business_active", false)) {
                        AccountLog.LIZJ("SetPasswordAction", "enterSetPasswordFromBusinessActive");
                        SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "//account/guide_set_password");
                        smartRouteBuildRoute3.withParam(bundle2);
                        smartRouteBuildRoute3.withCallback(new OpenResultCallback() { // from class: X.0V35
                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onSuccess() {
                                Activity activity;
                                ChooseAccountActivity chooseAccountActivity;
                                Context contextLIZIZ = C800090VKa.LIZIZ();
                                if (contextLIZIZ == null) {
                                    contextLIZIZ = AppContextManager.INSTANCE.getApplicationContext();
                                }
                                if (contextLIZIZ instanceof ChooseAccountActivity) {
                                    chooseAccountActivity = (ChooseAccountActivity) contextLIZIZ;
                                } else {
                                    Activity[] activityStack = ActivityStack.getActivityStack();
                                    Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                                    int length = activityStack.length;
                                    int i = 0;
                                    while (true) {
                                        activity = null;
                                        if (i >= length) {
                                            break;
                                        }
                                        activity = activityStack[i];
                                        if (activity instanceof ChooseAccountActivity) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    }
                                    if (activity instanceof ChooseAccountActivity) {
                                        chooseAccountActivity = (ChooseAccountActivity) activity;
                                    } else {
                                        return;
                                    }
                                }
                                if (chooseAccountActivity != null && !chooseAccountActivity.isFinishing()) {
                                    chooseAccountActivity.finish();
                                }
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onIntercept(String str) {
                                AccountLog.LIZJ("SetPasswordAction", "jump to set password intercept");
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onMatched(String str) {
                                AccountLog.LIZJ("SetPasswordAction", "jump to set password matched");
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onMissed(String str) {
                                AccountLog.LIZJ("SetPasswordAction", "jump to set password missed");
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onActionResult(Object obj) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("jump to set password result: ");
                                sb.append(obj);
                                AccountLog.LIZJ("SetPasswordAction", StringBuilderCache.release(sb));
                            }

                            @Override // com.bytedance.router.OpenResultCallback
                            public final void onFail(String str, String str2) {
                                AccountLog.LIZJ("SetPasswordAction", "jump to set password fail");
                            }
                        });
                        smartRouteBuildRoute3.open();
                        return;
                    }
                    List<C0VL1> list2 = C0VIY.LIZ;
                    C800340VKz.LIZ(bundle2);
                }
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKy
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                Activity activityLIZIZ = C800090VKa.LIZIZ();
                if (activityLIZIZ == null) {
                    AccountProxyService.loginService().LJJJJLI(bundle2);
                } else {
                    if (AccountProxyService.loginService().LJIJ(activityLIZIZ)) {
                        return;
                    }
                    AccountProxyService.loginService().LJJJJLI(bundle2);
                }
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKt
            @Override // X.C0VL1
            public final void LIZ(final Bundle bundle2) {
                if (bundle2 != null && ((Boolean) NewUserAgeConfirmSwitch.LIZ.getValue()).booleanValue() && AccountProxyService.userService().isNewUser() && AccountProxyService.userService().getUserAuthStatus() == 1 && bundle2.getBoolean("need_verify_new_user_age", false)) {
                    final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        List<C0VL1> list = C0VIY.LIZ;
                        C800340VKz.LIZ(bundle2);
                        return;
                    } else {
                        final Application application = currentActivity.getApplication();
                        new AbstractC803540VXh(currentActivity, bundle2, this, application) { // from class: X.0VKu
                            public final /* synthetic */ Activity LJIIIIZZ;
                            public final /* synthetic */ Bundle LJIIIZ;
                            public final /* synthetic */ C800280VKt LJIIJ;

                            @Override // X.AbstractC803540VXh
                            public final void LIZJ() {
                                C800280VKt c800280VKt = this.LJIIJ;
                                Bundle bundle3 = this.LJIIIZ;
                                c800280VKt.getClass();
                                List<C0VL1> list2 = C0VIY.LIZ;
                                C800340VKz.LIZ(bundle3);
                            }

                            @Override // X.AbstractC803540VXh
                            public final void LJ() {
                                C800280VKt c800280VKt = this.LJIIJ;
                                Bundle bundle3 = this.LJIIIZ;
                                c800280VKt.getClass();
                                List<C0VL1> list2 = C0VIY.LIZ;
                                C800340VKz.LIZ(bundle3);
                            }

                            @Override // X.AbstractC803540VXh
                            public final void LIZLLL(String uuidKey, String uuidValue) {
                                String string;
                                String string2;
                                Intrinsics.checkNotNullParameter(uuidKey, "uuidKey");
                                Intrinsics.checkNotNullParameter(uuidValue, "uuidValue");
                                Bundle bundle3 = new Bundle();
                                bundle3.putString(uuidKey, uuidValue);
                                Activity activity = this.LJIIIIZZ;
                                Bundle bundle4 = this.LJIIIZ;
                                String str = "";
                                if (bundle4 == null || (string = bundle4.getString("KEY_LOGIN_ENTER_FROM")) == null) {
                                    string = "";
                                }
                                Bundle bundle5 = this.LJIIIZ;
                                if (bundle5 != null && (string2 = bundle5.getString("KEY_LOGIN_ENTER_METHOD")) != null) {
                                    str = string2;
                                }
                                Intent intent = new Intent(activity, (Class<?>) NewUserAgeConfirmActivity.class);
                                intent.putExtra("KEY_LOGIN_ENTER_FROM", string);
                                intent.putExtra("KEY_LOGIN_ENTER_METHOD", str);
                                intent.putExtras(bundle3);
                                if (!(activity instanceof Activity)) {
                                    intent.addFlags(268435456);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(application);
                                Intrinsics.checkNotNull(application);
                            }
                        }.LJI();
                        return;
                    }
                }
                List<C0VL1> list2 = C0VIY.LIZ;
                C800340VKz.LIZ(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKS
            @Override // X.C0VL1
            public final void LIZ(final Bundle bundle2) {
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                User curUser = AccountProxyService.userService().getCurUser();
                String string = bundle2.getString("platform");
                if (currentActivity != null && !"mobile".equalsIgnoreCase(string) && !"google".equalsIgnoreCase(string) && curUser != null && !bundle2.getBoolean("block_bind_phone", false) && !curUser.isPhoneBinded() && !bundle2.getBoolean("only_login", false) && !AccountProxyService.userService().isAccountHasSafeMobile() && !AccountProxyService.userService().isAccountHasOperatorMobile().booleanValue()) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putBoolean("enter_from_after_login", true);
                    bundle4.putString("platform", string);
                    C0VMG c0vmg = (C0VMG) AccountProxyService.bindService();
                    c0vmg.LIZ = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("third_party_");
                    sb.append(string);
                    c0vmg.LIZIZ(currentActivity, StringBuilderCache.release(sb), bundle4, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VKT
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i, int i2, Object obj) {
                            Bundle bundle5 = bundle2;
                            bundle5.putBoolean("show_fill_detail", false);
                            AccountProxyService.loginService().LJJJJLI(bundle5);
                        }
                    });
                    return;
                }
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKq
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                boolean z;
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                if (((Boolean) AccountDouyinAuthorizeErrorSettings.LIZ.getValue()).booleanValue() && !bundle2.getString("auth_app", "").isEmpty() && !bundle2.getString("auth_from_app", "").isEmpty() && TextUtils.equals(bundle2.getString("enter_from", ""), "authorize")) {
                    z = true;
                } else {
                    z = false;
                }
                if (AccountProxyService.userService().isNewUser() && bundle2 != null && !z && !bundle2.getBoolean("is_sub_account_create", false) && bundle2.getBoolean("show_fill_detail", true)) {
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    if (appMonitor.getCurrentActivity() != null) {
                        Intent intentBuildIntent = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "//profile/editv3").buildIntent();
                        Bundle bundle4 = new Bundle();
                        bundle4.putBundle("login_action_bundle", bundle2);
                        bundle2.putBoolean("guide_to_complete_profile", false);
                        intentBuildIntent.putExtras(bundle4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(appMonitor.getCurrentActivity(), intentBuildIntent, 2);
                        return;
                    }
                    return;
                }
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VVB
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (bundle2 != null && !bundle2.getBoolean("is_sub_account_create", false) && bundle2.getBoolean("show_fill_detail", true) && bundle2.getBoolean("login_notify_popup", false) && currentActivity != null && !C19343610fH.LIZIZ.LIZIZ().LIZ()) {
                    Intent intentBuildIntent = SmartRouter.buildRoute(currentActivity, "//profile/contact_guide").buildIntent();
                    Bundle bundle4 = new Bundle();
                    bundle4.putBundle("login_action_bundle", bundle2);
                    intentBuildIntent.putExtras(bundle4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intentBuildIntent);
                    return;
                }
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VXe
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                AccountDepeImpl accountDepeImpl = this.LIZ;
                Bundle bundle3 = bundle;
                accountDepeImpl.getClass();
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                ComplianceServiceProvider.settingsService().LIZJ("AccountDepeImpl getAfterLoginActions before account page show.");
                ComplianceServiceProvider.settingsService().LIZLLL(new C858660XfZ(TokenEnum.REGET_SETTINGS_AFTER_LOGIN).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.depenimpl.AccountDepeImpl.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                });
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKr
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (bundle2.getBoolean("use_one_key_login_half_screen_force", false) && bundle2.getBoolean("has_accept_contacts_guide", true) && bundle2.getBoolean("guide_to_complete_profile", true) && (currentActivity instanceof FragmentActivity)) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putBundle("login_action_bundle", bundle2);
                    bundle4.putString("enter_from", bundle2.getString("enter_from"));
                    bundle4.putString("enter_method", bundle2.getString("enter_method"));
                    bundle4.putString("show_type", "show_type_after_login_or_bind");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "//profile/guide/fill_avatar_nick");
                    smartRouteBuildRoute.withParam(bundle4);
                    smartRouteBuildRoute.open();
                    return;
                }
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKs
            @Override // X.C0VL1
            public final void LIZ(final Bundle bundle2) {
                if (bundle2 != null && bundle2.getBoolean("need_show_recommend_user", false) && RelationService.INSTANCE.getAfterLoginRecommendUserDataManager().LIZ() && AccountProxyService.userService().isNewUser()) {
                    final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        List<C0VL1> list = C0VIY.LIZ;
                        C800340VKz.LIZ(bundle2);
                        return;
                    } else {
                        final Application application = currentActivity.getApplication();
                        new AbstractC803540VXh(currentActivity, bundle2, this, application) { // from class: X.0VKx
                            public final /* synthetic */ Activity LJIIIIZZ;
                            public final /* synthetic */ Bundle LJIIIZ;
                            public final /* synthetic */ C800270VKs LJIIJ;

                            @Override // X.AbstractC803540VXh
                            public final void LIZJ() {
                                C800270VKs c800270VKs = this.LJIIJ;
                                Bundle bundle3 = this.LJIIIZ;
                                c800270VKs.getClass();
                                List<C0VL1> list2 = C0VIY.LIZ;
                                C800340VKz.LIZ(bundle3);
                            }

                            @Override // X.AbstractC803540VXh
                            public final void LJ() {
                                C800270VKs c800270VKs = this.LJIIJ;
                                Bundle bundle3 = this.LJIIIZ;
                                c800270VKs.getClass();
                                List<C0VL1> list2 = C0VIY.LIZ;
                                C800340VKz.LIZ(bundle3);
                            }

                            @Override // X.AbstractC803540VXh
                            public final void LIZLLL(String uuidKey, String uuidValue) {
                                Intrinsics.checkNotNullParameter(uuidKey, "uuidKey");
                                Intrinsics.checkNotNullParameter(uuidValue, "uuidValue");
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LJIIIIZZ, "//relation/login_recommend");
                                smartRouteBuildRoute.withParam(uuidKey, uuidValue);
                                smartRouteBuildRoute.withParam(this.LJIIIZ);
                                smartRouteBuildRoute.open();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(application);
                                Intrinsics.checkNotNull(application);
                            }
                        }.LJI();
                        return;
                    }
                }
                List<C0VL1> list2 = C0VIY.LIZ;
                C800340VKz.LIZ(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKv
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                String string = bundle2.getString("router_schema", "");
                if (string.isEmpty()) {
                    AccountProxyService.loginService().LJJJJLI(bundle2);
                    return;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    AccountProxyService.loginService().LJJJJLI(bundle2);
                    return;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, string);
                Bundle bundle4 = bundle2.getBundle("router_bundle_extras");
                if (bundle4 != null) {
                    smartRouteBuildRoute.withParam(bundle4);
                }
                smartRouteBuildRoute.open();
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0Vmo
            @Override // X.C0VL1
            public final void LIZ(final Bundle bundle2) {
                AccountDepeImpl accountDepeImpl = this.LIZ;
                Bundle bundle3 = bundle;
                accountDepeImpl.getClass();
                if (bundle2 != null || (bundle2 = bundle3) != null) {
                    C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(new C0W5X() { // from class: X.0Vmp
                        @Override // X.C0W5X
                        public final boolean S() {
                            return false;
                        }

                        @Override // X.C0W5X
                        public final void onFailed(Exception exc) {
                            AccountProxyService.loginService().LJJJJLI(bundle2);
                        }

                        @Override // X.C0W5X
                        public final void onSuccess(PushSettings pushSettings) {
                            AccountProxyService.loginService().LJJJJLI(bundle2);
                        }
                    }, false, false, "after_account_login");
                }
            }
        });
        arrayList.add(new C0VL1() { // from class: X.0VKw
            @Override // X.C0VL1
            public final void LIZ(Bundle bundle2) {
                Bundle bundle3 = bundle;
                if (bundle2 == null) {
                    bundle2 = bundle3;
                }
                if (bundle2.getBoolean("need_restart", false)) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AccountDepeImpl_lambda$getAfterLoginActions$10");
                    transmitHandler.post(new ARunnableS355S0100000_19(bundle2, 18));
                }
                AccountProxyService.loginService().LJJJJLI(bundle2);
            }
        });
        return arrayList;
    }
}
