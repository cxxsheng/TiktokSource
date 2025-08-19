package com.ss.android.ugc.aweme.legoImp.task;

import X.AbstractC793770UyC;
import X.AbstractC793800UyF;
import X.AbstractC794140Uyn;
import X.C0V19;
import X.C0V5P;
import X.C0VM8;
import X.C0VMS;
import X.C0VMX;
import X.C794230Uyw;
import X.C794240Uyx;
import X.C798570VEe;
import X.C798580VEf;
import X.C798600VEh;
import X.C798910VFm;
import X.C800460VLl;
import X.C810030VjK;
import X.C810080VjP;
import X.InterfaceC798620VEj;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.legoImp.task.LoginTasks;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LoginTasks {
    public static final LoginTasks INSTANCE = new LoginTasks();
    public static InterfaceC798620VEj quickLoginCallbackListener;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VEe] */
    private final C798570VEe getQuickLoginCallback() {
        return new AbstractC793770UyC() { // from class: X.0VEe
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794230Uyw> c0v19) {
                LoginTasks.INSTANCE.handleLoginSuccess(c0v19);
                InterfaceC798620VEj interfaceC798620VEj = LoginTasks.quickLoginCallbackListener;
                if (interfaceC798620VEj != null) {
                    interfaceC798620VEj.loginSuccess();
                }
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794230Uyw> c0v19, int i) {
                String str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(i);
                sb.append(", onSuccess: ");
                String str2 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                sb.append(str);
                StringBuilderCache.release(sb);
                InterfaceC798620VEj interfaceC798620VEj = LoginTasks.quickLoginCallbackListener;
                if (interfaceC798620VEj != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getQuickLoginCallback failed:");
                    if (c0v19 != null) {
                        str2 = c0v19.errorMsg;
                    }
                    sb2.append(str2);
                    interfaceC798620VEj.loginFailed(i, StringBuilderCache.release(sb2));
                }
            }
        };
    }

    public final boolean isLogin() {
        String str = UserManager.c;
        return C0VMX.LIZ.LJ();
    }

    public final C798600VEh getLocalPhoneNum() {
        ArrayList arrayList = new ArrayList();
        for (long j = 12342578363L; j < 12342578463L; j++) {
            arrayList.add(new C798600VEh(j, 8641L));
        }
        long j2 = 12342014921L;
        do {
            arrayList.add(new C798600VEh(j2, 3704L));
            j2++;
        } while (j2 < 12342015021L);
        long j3 = 12342011502L;
        do {
            arrayList.add(new C798600VEh(j3, 4961L));
            j3++;
        } while (j3 < 12342011602L);
        long j4 = 12342010764L;
        do {
            arrayList.add(new C798600VEh(j4, 1947L));
            j4++;
        } while (j4 < 12342010864L);
        long j5 = 12341929289L;
        do {
            arrayList.add(new C798600VEh(j5, 5194L));
            j5++;
        } while (j5 < 12341929389L);
        long j6 = 12341929189L;
        do {
            arrayList.add(new C798600VEh(j6, 2473L));
            j6++;
        } while (j6 < 12341929289L);
        return (C798600VEh) arrayList.get(Random.Default.nextInt(0, arrayList.size()));
    }

    public final void logout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BDAccountDelegate.createBDAccountApi(context).logout("user_logout", null, new AbsApiCall<C798910VFm>() { // from class: X.0VEi
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null && baseApiResponse.success) {
                    C823920WDr.LIZ("已登出");
                } else {
                    C823920WDr.LIZ("登出失败");
                }
            }
        });
    }

    public final void handleLoginSuccess(C0V19<C794230Uyw> c0v19) {
        C794230Uyw c794230Uyw;
        C810080VjP c810080VjP;
        boolean z;
        boolean z2;
        if (c0v19 != null && (c794230Uyw = (C794230Uyw) c0v19.LIZ) != null && (c810080VjP = c794230Uyw.LJFF) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("userInfo:");
            sb.append(c810080VjP);
            LLog.LIZIZ("DebugCrashLog", StringBuilderCache.release(sb), new Object[0]);
            C800460VLl.LJIILIIL(c810080VjP);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            IBDAccount iBDAccountLIZ = C0VM8.LIZ(applicationContext);
            String str = UserManager.c;
            iBDAccountLIZ.LJII(C0VMX.LIZ.LJ());
            BDAccountDelegate.createBDAccountApi(applicationContext).LJIILL("login", null);
            EnterpriseUserKeva.LJI(c810080VjP);
            if (c810080VjP instanceof C810030VjK) {
                MultiAccountsDataManager.LJIIJ((C810030VjK) c810080VjP);
            }
            C0VMS.LIZJ();
            Bundle bundle = new Bundle();
            Step step = Step.PHONE_SMS_LOGIN;
            Step step2 = Step.ONE_KEY_LOGIN_HALF_SCREEN;
            if (step == step2 && bundle.getBoolean("use_one_key_login_half_screen_force", false)) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("use_one_key_login_half_screen_force", z);
            bundle.putBoolean("need_verify_new_user_age", SetsKt__SetsKt.setOf((Object[]) new Step[]{Step.PHONE_SMS_INPUT_SMS, step, step2, Step.ONE_KEY_LOGIN, Step.THIRD_PARTY_LOGIN, Step.UPSMS_LOGIN}).contains(step));
            if (step == Step.TRUSTED_ENV_LOGIN) {
                z2 = true;
            } else {
                z2 = false;
            }
            bundle.putBoolean("is_trusted_env_login", z2);
            bundle.putString("platform", "mobile");
            bundle.putString("login_path", "phone_sms");
            if (C800460VLl.LJ().LJJJJLL()) {
                bundle.putBoolean("only_login", true);
            }
            bundle.putInt("user_mode", 0);
            bundle.putBoolean("is_callback_from_login_success", true);
            try {
                Activity topActivity = ActivityStack.getTopActivity();
                Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((C0V5P) ViewModelProviders.of((FragmentActivity) topActivity).get(C0V5P.class)).b.postValue(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.log29", "hlogsu", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Login error : ");
                sb2.append(e.getMessage());
                StringBuilderCache.release(sb2);
            }
        }
    }

    public final void handlePasswordLoginSuccess(C0V19<C794240Uyx> c0v19) {
        JSONObject jSONObject;
        C794240Uyx c794240Uyx;
        C810080VjP c810080VjP;
        boolean z;
        boolean z2;
        C794240Uyx c794240Uyx2;
        C810080VjP c810080VjP2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess: ");
        if (c0v19 != null && (c794240Uyx2 = (C794240Uyx) c0v19.LIZ) != null && (c810080VjP2 = c794240Uyx2.LJFF) != null) {
            jSONObject = c810080VjP2.LJIILJJIL;
        } else {
            jSONObject = null;
        }
        sb.append(jSONObject);
        LLog.LIZIZ("DebugCrashLog", StringBuilderCache.release(sb), new Object[0]);
        if (c0v19 != null && (c794240Uyx = (C794240Uyx) c0v19.LIZ) != null && (c810080VjP = c794240Uyx.LJFF) != null) {
            C800460VLl.LJIILIIL(c810080VjP);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            IBDAccount iBDAccountLIZ = C0VM8.LIZ(applicationContext);
            String str = UserManager.c;
            iBDAccountLIZ.LJII(C0VMX.LIZ.LJ());
            BDAccountDelegate.createBDAccountApi(applicationContext).LJIILL("login", null);
            EnterpriseUserKeva.LJI(c810080VjP);
            if (c810080VjP instanceof C810030VjK) {
                MultiAccountsDataManager.LJIIJ((C810030VjK) c810080VjP);
            }
            C0VMS.LIZJ();
            Bundle bundle = new Bundle();
            Step step = Step.PHONE_SMS_LOGIN;
            Step step2 = Step.ONE_KEY_LOGIN_HALF_SCREEN;
            if (step == step2 && bundle.getBoolean("use_one_key_login_half_screen_force", false)) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("use_one_key_login_half_screen_force", z);
            bundle.putBoolean("need_verify_new_user_age", SetsKt__SetsKt.setOf((Object[]) new Step[]{Step.PHONE_SMS_INPUT_SMS, step, step2, Step.ONE_KEY_LOGIN, Step.THIRD_PARTY_LOGIN, Step.UPSMS_LOGIN}).contains(step));
            if (step == Step.TRUSTED_ENV_LOGIN) {
                z2 = true;
            } else {
                z2 = false;
            }
            bundle.putBoolean("is_trusted_env_login", z2);
            bundle.putString("platform", "mobile");
            bundle.putString("login_path", "phone_sms");
            if (C800460VLl.LJ().LJJJJLL()) {
                bundle.putBoolean("only_login", true);
            }
            bundle.putInt("user_mode", 0);
            bundle.putBoolean("is_callback_from_login_success", true);
            try {
                Activity topActivity = ActivityStack.getTopActivity();
                Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((C0V5P) ViewModelProviders.of((FragmentActivity) topActivity).get(C0V5P.class)).b.postValue(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.log29", "hpas2logsu", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Login error : ");
                sb2.append(e.getMessage());
                StringBuilderCache.release(sb2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VEf] */
    private final C798580VEf getSendCodeCallback(final String str, final String str2) {
        return new AbstractC794140Uyn() { // from class: X.0VEf
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C0VFW> c0v19) {
                LoginTasks.INSTANCE.doRealQuickLogin(str, str2);
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C0VFW> c0v19, int i) {
                String str3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(i);
                sb.append(", onSuccess: ");
                String str4 = null;
                if (c0v19 != null) {
                    str3 = c0v19.errorMsg;
                } else {
                    str3 = null;
                }
                sb.append(str3);
                StringBuilderCache.release(sb);
                InterfaceC798620VEj interfaceC798620VEj = LoginTasks.quickLoginCallbackListener;
                if (interfaceC798620VEj != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getSendCodeCallback failed:");
                    if (c0v19 != null) {
                        str4 = c0v19.errorMsg;
                    }
                    sb2.append(str4);
                    interfaceC798620VEj.loginFailed(i, StringBuilderCache.release(sb2));
                }
            }
        };
    }

    public final void doRealQuickLogin(String str, String str2) {
        if (ActivityStack.getMainActivity() != null) {
            BDAccountDelegate.createBDAccountApi(ActivityStack.getMainActivity()).LJIILJJIL(str, str2, 0, null, getQuickLoginCallback());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0VEg] */
    @JvmStatic
    public static final void loginPassword(String mobile, String password, final InterfaceC798620VEj callback) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJ(mobile, password, new AbstractC793800UyF() { // from class: X.0VEg
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794240Uyx> c0v19) {
                callback.loginSuccess();
                LoginTasks.INSTANCE.handlePasswordLoginSuccess(c0v19);
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794240Uyx> c0v19, int i) {
                String str;
                InterfaceC798620VEj interfaceC798620VEj = callback;
                StringBuilder sb = StringBuilderCache.get();
                String str2 = null;
                if (c0v19 != null) {
                    str = c0v19.mDetailErrorMsg;
                } else {
                    str = null;
                }
                sb.append(str);
                if (c0v19 != null) {
                    str2 = c0v19.errorMsg;
                }
                sb.append(str2);
                interfaceC798620VEj.loginFailed(i, StringBuilderCache.release(sb));
            }
        });
    }

    public final void quickLogin(String phoneNumber, String code, InterfaceC798620VEj callback) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("old_mobile", ""));
        quickLoginCallbackListener = callback;
        BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJJJI(phoneNumber, 24, "", -1, "", "", mapMutableMapOf, getSendCodeCallback(phoneNumber, code));
    }
}
