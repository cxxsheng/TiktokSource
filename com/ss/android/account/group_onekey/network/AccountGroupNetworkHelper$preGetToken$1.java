package com.ss.android.account.group_onekey.network;

import X.AbstractC804180VZt;
import X.C0VIR;
import X.C0VYC;
import X.C804150VZq;
import X.C804160VZr;
import X.C804190VZu;
import X.C804750Vao;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.group_onekey.bean.GetTokenState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountGroupNetworkHelper$preGetToken$1 extends AbstractC804180VZt {
    public final /* synthetic */ C804150VZq LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ Context LJFF;
    public final /* synthetic */ long LJI;
    public final /* synthetic */ int LJII;
    public final /* synthetic */ String LJIIIIZZ;

    @Override // X.AbstractC804180VZt
    public final void LIZ(C804160VZr c804160VZr, boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preGetToken(), onResponse, success=");
        sb.append(c804160VZr.LIZ);
        sb.append(", ");
        sb.append("error=");
        sb.append(c804160VZr.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(c804160VZr.LIZJ);
        C0VYC.LIZLLL("AccountGroupNetworkHelper", StringBuilderCache.release(sb));
        c804160VZr.LJ = true;
        this.LIZ.LIZ = GetTokenState.DEFAULT;
        this.LIZ.LIZJ = c804160VZr;
        AbstractC804180VZt abstractC804180VZt = this.LIZ.LIZIZ;
        final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 98);
        if (abstractC804180VZt != null) {
            C0VYC.LIZLLL("AccountGroupNetworkHelper", "preGetToken(), onResponse, callback result");
            abstractC804180VZt.LIZ(c804160VZr, false);
            aLambdaS850S0100000_19.invoke$0();
            return;
        }
        if (!this.LIZ.LIZLLL) {
            this.LIZ.LIZLLL = true;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZJ;
            Intent intent = new Intent();
            String str = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append(".auth.AccountGroupAuthCallbackActivity");
            intent.setComponent(new ComponentName(str, StringBuilderCache.release(sb2)));
            intent.putExtra("server_auth_version", 3);
            if (c804160VZr.LIZLLL.length() > 0) {
                intent.putExtra("auth_token", c804160VZr.LIZLLL);
            }
            intent.putExtra("code", c804160VZr.LIZIZ);
            intent.putExtra("message", c804160VZr.LIZJ);
            intent.putExtra("challenge", this.LJ);
            intent.putExtra("server_app_is_cold_launch", 1);
            intent.putExtra("server_app_start_request_get_token_time", c804160VZr.LJI);
            intent.putExtra("server_app_end_request_get_token_time", c804160VZr.LJII);
            intent.putExtra("server_app_auth_wait_sdk_init_time", 0);
            intent.putExtra("callback_result_scene", "pre_get_token_direct");
            intent.addFlags(268435456);
            try {
                Context contextLIZIZ = C804190VZu.LIZIZ();
                if (contextLIZIZ == null) {
                    contextLIZIZ = this.LJFF;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLIZIZ, intent);
                this.LIZ.LIZLLL = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_cold_start", 1);
                jSONObject.put("duration", jElapsedRealtime);
                jSONObject.put("duration_from_app_start", this.LJI);
                jSONObject.put("duration_wait_sdk_init", c804160VZr.LJFF);
                jSONObject.put("duration_request_get_token", c804160VZr.LJIIIIZZ);
                jSONObject.put("is_token_sdk_init", 0);
                jSONObject.put("server_auth_version", 3);
                jSONObject.put("client_auth_version", this.LJII);
                jSONObject.put("error", c804160VZr.LIZIZ);
                jSONObject.put("fail_info", c804160VZr.LIZJ);
                jSONObject.put("callback_result_scene", "pre_get_token_direct");
                jSONObject.put("duration_wait_get_token", c804160VZr.LJIIIIZZ);
                C804750Vao.LIZ("uc_share_login_server_app_auth_result", jSONObject);
                C0VYC.LIZLLL("AccountGroupNetworkHelper", "preGetToken(), callback result by pre get token success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ac.group_onekey.n.AccountGroupNetworkHelper$preGetToken$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                C0VYC.LJ("AccountGroupNetworkHelper", "preGetToken(), callback result by pre get token fail, " + th.getMessage());
            }
        }
        TransmitHandler transmitHandler = C0VIR.LJ;
        Runnable runnable = new Runnable() { // from class: X.0VZs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("preGetToken(), key=");
                sb3.append(this.a.LIZIZ);
                sb3.append(", invalid cache");
                C0VYC.LIZLLL("AccountGroupNetworkHelper", StringBuilderCache.release(sb3));
                aLambdaS850S0100000_19.invoke$0();
            }
        };
        if (Intrinsics.areEqual("share_login", this.LJIIIIZZ)) {
            i = 300000;
        } else {
            i = 30000;
        }
        transmitHandler.postDelayed(runnable, i);
    }

    public AccountGroupNetworkHelper$preGetToken$1(C804150VZq c804150VZq, String str, long j, String str2, String str3, Context context, long j2, int i, String str4) {
        this.LIZ = c804150VZq;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = context;
        this.LJI = j2;
        this.LJII = i;
        this.LJIIIIZZ = str4;
    }
}
