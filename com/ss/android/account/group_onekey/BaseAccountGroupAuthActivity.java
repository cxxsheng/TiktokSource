package com.ss.android.account.group_onekey;

import X.AbstractC804180VZt;
import X.C0H84;
import X.C0VYC;
import X.C0VZ8;
import X.C0VZL;
import X.C0VZT;
import X.C804130VZo;
import X.C804150VZq;
import X.C804160VZr;
import X.C804190VZu;
import X.C804750Vao;
import X.C810020VjJ;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity;
import com.ss.android.account.group_onekey.bean.GetTokenState;
import com.ss.android.agilelogger.ALog;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseAccountGroupAuthActivity extends Activity {
    public static final /* synthetic */ KProperty[] r;
    public final String a = "BaseAccountGroupAuthActivity";
    public int b = 1;
    public String c = "";
    public String d = "";
    public String e = "";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(154));
    public boolean g;
    public long h;
    public long i;
    public boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8329m;
    public long n;
    public long o;
    public long p;
    public long q;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BaseAccountGroupAuthActivity.class), "isEnableGroupOneLoginOpt", "isEnableGroupOneLoginOpt()Z");
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    public abstract void LIZJ();

    public final boolean LIZLLL() {
        Lazy lazy = this.f;
        KProperty[] kPropertyArr = r;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    public abstract void LJFF();

    public boolean LJ() {
        C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(this);
        Intrinsics.checkExpressionValueIsNotNull(c810020VjJLJIILJJIL, "BDAccountDelegateInner.i…AccountGroupAuthActivity)");
        return c810020VjJLJIILJJIL.isLogin();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ac.group_onekey.BaseAccountGroupAuthActivity", "com_ss_android_account_group_onekey_BaseAccountGroupAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        long jElapsedRealtime;
        boolean z;
        boolean z2;
        String str;
        String str2;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ac.group_onekey.BaseAccountGroupAuthActivity", "INVOKESPECIAL_com_ss_android_account_group_onekey_BaseAccountGroupAuthActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (getIntent() == null) {
            finish();
            return;
        }
        this.h = SystemClock.elapsedRealtime();
        if (C804190VZu.LIZLLL > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - C804190VZu.LIZLLL;
        } else {
            jElapsedRealtime = -1;
        }
        this.i = jElapsedRealtime;
        if (jElapsedRealtime < 15000 && C804190VZu.LIZIZ.size() <= 1) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.b = getIntent().getIntExtra("client_auth_version", 1);
        String stringExtra = getIntent().getStringExtra("client_package");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.c = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("client_challenge");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.d = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("login_scene");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.e = stringExtra3;
        this.g = getIntent().getBooleanExtra("is_enable_pre_get_token", false);
        if (this.b >= 2) {
            String callingPackage = getCallingPackage();
            if (callingPackage != null && callingPackage.length() != 0) {
                this.c = callingPackage;
            } else {
                C0VYC.LIZIZ(this.a, "callingPackage is null, downgrade to clientAuthVersion=1");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", "callingPackage is null, downgrade to clientAuthVersion=1");
                C804750Vao.LIZ("uc_share_login_ensure_not_reach_here", jSONObject);
                this.b = 1;
            }
        }
        if (this.b == 1 && ((str = this.c) == null || str.length() == 0 || (str2 = this.d) == null || str2.length() == 0)) {
            finish();
            return;
        }
        if (Intrinsics.areEqual(this.c, getPackageName())) {
            C0VYC.LIZIZ(this.a, "clientPkg should not be same as packageName");
            finish();
            return;
        }
        final String stringExtra4 = getIntent().getStringExtra("client_aid");
        if (stringExtra4 != null && stringExtra4.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            LIZ(-8, "", "param invalid,aid is empty", "default");
            return;
        }
        final String stringExtra5 = getIntent().getStringExtra("client_challenge_method");
        if (stringExtra5 != null && stringExtra5.length() != 0) {
            if (!LJ()) {
                LIZ(-2, "", "not login", "default");
                return;
            }
            final String strLIZIZ = C0H84.LIZIZ(C0H84.LIZ(this, this.c));
            LJFF();
            this.f8329m = TTTokenManager.LIZ;
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.o = System.currentTimeMillis();
            C0VYC.LIZLLL(this.a, "start get token");
            if (this.g) {
                final long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                String str3 = this.d;
                String str4 = this.c;
                String str5 = this.e;
                AbstractC804180VZt abstractC804180VZt = new AbstractC804180VZt() { // from class: X.0VZp
                    @Override // X.AbstractC804180VZt
                    public final void LIZ(C804160VZr c804160VZr, boolean z3) throws JSONException {
                        String str6;
                        this.LIZ.n = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                        this.LIZ.LIZJ();
                        if (z3) {
                            this.LIZ.finish();
                            return;
                        }
                        BaseAccountGroupAuthActivity baseAccountGroupAuthActivity = this.LIZ;
                        baseAccountGroupAuthActivity.k = c804160VZr.LJFF;
                        baseAccountGroupAuthActivity.p = c804160VZr.LJI;
                        baseAccountGroupAuthActivity.q = c804160VZr.LJII;
                        baseAccountGroupAuthActivity.l = c804160VZr.LJIIIIZZ;
                        if (c804160VZr.LJ) {
                            str6 = "pre_get_token";
                        } else {
                            str6 = "default";
                        }
                        baseAccountGroupAuthActivity.LIZ(c804160VZr.LIZIZ, c804160VZr.LIZLLL, c804160VZr.LIZJ, str6);
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getToken(), start, clientPkg=");
                sb.append(str4);
                sb.append(", challenge=");
                sb.append(str3);
                sb.append(", loginScene=");
                sb.append(str5);
                C0VYC.LIZLLL("AccountGroupNetworkHelper", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str4);
                sb2.append('_');
                sb2.append(str3);
                String strRelease = StringBuilderCache.release(sb2);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C804130VZo.LIZ;
                C804150VZq c804150VZq = (C804150VZq) concurrentHashMap.get(strRelease);
                if (c804150VZq != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getToken(), had cache, state=");
                    sb3.append(c804150VZq.LIZ);
                    sb3.append(", isTokenValid=");
                    sb3.append(c804150VZq.LIZ());
                    sb3.append(", hadCallback=");
                    sb3.append(c804150VZq.LIZLLL);
                    C0VYC.LIZLLL("AccountGroupNetworkHelper", StringBuilderCache.release(sb3));
                    if (c804150VZq.LIZ == GetTokenState.REQUESTING) {
                        c804150VZq.LIZIZ = abstractC804180VZt;
                        return;
                    }
                    if (c804150VZq.LIZ()) {
                        C804160VZr c804160VZr = c804150VZq.LIZJ;
                        if (c804160VZr == null) {
                            Intrinsics.throwNpe();
                        }
                        abstractC804180VZt.LIZ(c804160VZr, c804150VZq.LIZLLL);
                        C0VYC.LIZLLL("AccountGroupAuthService", "GetTokenCache invalid");
                        c804150VZq.LIZJ = null;
                        c804150VZq.LIZIZ = null;
                        concurrentHashMap.remove(strRelease);
                        return;
                    }
                }
                C804130VZo.LIZ(str3, stringExtra5, stringExtra4, str4, str5, abstractC804180VZt);
                return;
            }
            if (LIZLLL()) {
                TTTokenManager.LJ(new C0VZL() { // from class: X.0VZj
                    @Override // X.C0VZL
                    public final void onError(String str6) throws JSONException {
                        this.LIZ.LIZ(-1, "", str6, "default");
                    }

                    @Override // X.C0VZL
                    public final void LIZ(Map<String, String> map) {
                        this.LIZ.k = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        this.LIZ.p = System.currentTimeMillis();
                        if (map != null) {
                            map.put("x-uc-bypass-token", ProfileManager.VERSION);
                        }
                        ICommonRequestApi iCommonRequestApiLJIIIIZZ = C801230VOk.LJIIIIZZ();
                        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("local_account_sdk_skip_network_check", ProfileManager.VERSION), TuplesKt.to("token_challenge", this.LIZ.d), TuplesKt.to("token_challenge_method", stringExtra5), TuplesKt.to("client_aid", stringExtra4), TuplesKt.to("client_package", this.LIZ.c), TuplesKt.to("client_signature", strLIZIZ), TuplesKt.to("login_scene", this.LIZ.e), TuplesKt.to("response_format_type", "app"));
                        BaseAccountGroupAuthActivity baseAccountGroupAuthActivity = this.LIZ;
                        baseAccountGroupAuthActivity.getClass();
                        ((C801230VOk) iCommonRequestApiLJIIIIZZ).LIZ("/passport/safe/get_token/", map, mapMapOf, new C804090VZk(baseAccountGroupAuthActivity, SystemClock.elapsedRealtime()));
                    }
                });
                return;
            } else {
                C0VZ8.LIZ(new C0VZT() { // from class: X.0VZn
                    @Override // X.C0VZT
                    public final void onInitFinish() throws JSONException {
                        this.LIZ.k = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        this.LIZ.p = System.currentTimeMillis();
                        if (!this.LIZ.LJ()) {
                            this.LIZ.LIZ(-2, "", "not login", "default");
                            this.LIZ.LIZJ();
                            return;
                        }
                        ICommonRequestApi iCommonRequestApiLJIIIIZZ = C801230VOk.LJIIIIZZ();
                        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("token_challenge", this.LIZ.d), TuplesKt.to("token_challenge_method", stringExtra5), TuplesKt.to("client_aid", stringExtra4), TuplesKt.to("client_package", this.LIZ.c), TuplesKt.to("client_signature", strLIZIZ), TuplesKt.to("login_scene", this.LIZ.e), TuplesKt.to("response_format_type", "app"));
                        BaseAccountGroupAuthActivity baseAccountGroupAuthActivity = this.LIZ;
                        baseAccountGroupAuthActivity.getClass();
                        ((C801230VOk) iCommonRequestApiLJIIIIZZ).LIZ("/passport/safe/get_token/", null, mapMapOf, new C804090VZk(baseAccountGroupAuthActivity, SystemClock.elapsedRealtime()));
                    }
                });
                return;
            }
        }
        LIZ(-8, "", "param invalid,challenge method is empty", "default");
    }

    public final void LIZ(int i, String str, String str2, String str3) throws JSONException {
        Intent intent = new Intent();
        if (this.b == 1) {
            String str4 = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(".auth.AccountGroupAuthCallbackActivity");
            intent.setComponent(new ComponentName(str4, StringBuilderCache.release(sb)));
        }
        intent.putExtra("server_auth_version", 3);
        intent.putExtra("server_app_enable_group_one_login_opt", LIZLLL() ? 1 : 0);
        intent.putExtra("server_app_auth_activity_on_create_time", this.h);
        if (str.length() > 0) {
            intent.putExtra("auth_token", str);
        }
        intent.putExtra("code", i);
        intent.putExtra("challenge", this.d);
        if (str2 != null) {
            intent.putExtra("message", str2);
        }
        intent.putExtra("server_app_is_cold_launch", this.j ? 1 : 0);
        intent.putExtra("server_app_start_request_get_token_time", this.p);
        intent.putExtra("server_app_end_request_get_token_time", this.q);
        intent.putExtra("server_app_auth_wait_sdk_init_time", this.o);
        intent.putExtra("callback_result_scene", str3);
        intent.putExtra("duration_wait_get_token", this.n);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_cold_start", this.j ? 1 : 0);
        jSONObject.put("duration", SystemClock.elapsedRealtime() - this.h);
        jSONObject.put("duration_from_app_start", this.i);
        jSONObject.put("duration_wait_sdk_init", this.k);
        jSONObject.put("duration_request_get_token", this.l);
        jSONObject.put("is_token_sdk_init", this.f8329m ? 1 : 0);
        jSONObject.put("is_enable_group_one_login_opt", LIZLLL() ? 1 : 0);
        jSONObject.put("server_auth_version", 3);
        jSONObject.put("client_auth_version", this.b);
        jSONObject.put("error", i);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("fail_info", str2);
        jSONObject.put("callback_result_scene", str3);
        jSONObject.put("duration_wait_get_token", this.n);
        C804750Vao.LIZ("uc_share_login_server_app_auth_result", jSONObject);
        if (this.b == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        } else {
            setResult(-1, intent);
        }
        finish();
    }
}
