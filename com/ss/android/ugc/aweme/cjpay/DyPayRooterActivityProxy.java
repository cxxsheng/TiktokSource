package com.ss.android.ugc.aweme.cjpay;

import O.O;
import X.C1138960fdT;
import X.C11JZ;
import X.C1314760kD1;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService;
import com.bytedance.caijing.sdk.infra.base.api.account.HostUserInfo;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.cjpay.DyPayRooterActivityProxy;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS150S0110000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DyPayRooterActivityProxy implements C11JZ {
    public final AppCompatActivity LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final ActivityStack.OnAppBackGroundListener LIZLLL;
    public final Lazy LJ;

    @Override // X.C11JZ
    public final void LIZIZ() {
        CJHelper.LIZJ().i("DyPayRooterActivity", "onRestoreInstanceState");
    }

    @Override // X.C11JZ
    public final void finish() {
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity finish");
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(false);
        SplashAdServices.getSplashServiceV2().LJIIL();
        C1138960fdT.LIZ = false;
        this.LIZ.overridePendingTransition(0, 0);
    }

    @Override // X.C11JZ
    public final void onPause() {
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onPause");
        if (!Intrinsics.areEqual(DeviceRegisterManager.getDeviceId(), "")) {
            TeaAgent.onPause(this.LIZ);
        }
    }

    public final JSONObject LIZLLL() {
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = ((JSONObject) this.LIZIZ.getValue()).keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            LJFF(jSONObject, next, ((JSONObject) this.LIZIZ.getValue()).opt(next));
        }
        return jSONObject;
    }

    @Override // X.C11JZ
    public final void onBackPressed() {
        if (!((ICJApiService) this.LJ.getValue()).isCJPluginReady()) {
            JSONObject jSONObject = new JSONObject();
            LJFF(jSONObject, "msg", "on back pressed, but plugin not ready");
            LJ(jSONObject);
        }
        CJOuterPay cJOuterPay = CJOuterPay.LIZ;
        AppCompatActivity activity = this.LIZ;
        cJOuterPay.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        CJOuterPayApiService cJOuterPayApiService = (CJOuterPayApiService) CJServiceManager.INSTANCE.getService(CJOuterPayApiService.class);
        if (cJOuterPayApiService != null) {
            cJOuterPayApiService.notifyRooterBackPressed(activity);
        }
    }

    @Override // X.C11JZ
    public final void onDestroy() {
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onDestroy");
        SplashAdServices.getSplashServiceV2().LJIIL();
        C1138960fdT.LIZ = false;
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(false);
        ActivityStack.removeAppBackGroundListener(this.LIZLLL);
        if (this.LIZ.isChangingConfigurations()) {
            CJHelper.LIZ().onEventV3("rooter_counter_config_change", LIZLLL());
        }
    }

    @Override // X.C11JZ
    public final void onResume() {
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onResume");
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(true);
        if (!Intrinsics.areEqual(DeviceRegisterManager.getDeviceId(), "")) {
            TeaAgent.onResume(this.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    @Override // X.C11JZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStop() {
        /*
            r11 = this;
            boolean r0 = com.ss.android.ugc.aweme.utils.ActivityStack.isAppBackGround()
            java.lang.String r3 = "DyPayRooterActivity"
            r4 = 0
            if (r0 != 0) goto L82
            android.app.Activity[] r9 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            java.lang.String r0 = "getActivityStack(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            int r8 = r9.length
            r7 = 1
            r6 = 0
            r5 = 1
        L16:
            if (r6 >= r8) goto L69
            r10 = r9[r6]
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isClearStack activity="
            r1.append(r0)
            java.lang.String r0 = r10.getLocalClassName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            java.lang.String r1 = r10.getLocalClassName()
            androidx.appcompat.app.AppCompatActivity r0 = r11.LIZ
            java.lang.String r0 = r0.getLocalClassName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L66
            java.lang.String r1 = r10.getLocalClassName()
            java.lang.String r2 = "getLocalClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "teen"
            boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r7)
            if (r0 != 0) goto L66
            java.lang.String r1 = r10.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "SplashActivity"
            boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r7)
            if (r0 != 0) goto L66
            r5 = 0
        L66:
            int r6 = r6 + 1
            goto L16
        L69:
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isClearStack isClearStack="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            if (r5 == 0) goto L87
        L82:
            X.0kD1 r0 = X.C1314760kD1.LIZIZ
            r0.setBlockTimeLockPageShow(r4)
        L87:
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "RooterActivity onStop isAppBackGround="
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.ActivityStack.isAppBackGround()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.DyPayRooterActivityProxy.onStop():void");
    }

    public DyPayRooterActivityProxy(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 466));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 467));
        this.LIZLLL = new ActivityStack.OnAppBackGroundListener() { // from class: X.11JV
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                CrashlyticsWrapper.log("DyPayRooterActivity", "onAppBackground");
                C1314760kD1.LIZIZ.setBlockTimeLockPageShow(false);
                DyPayRooterActivityProxy dyPayRooterActivityProxy = this.a;
                JSONObject jSONObject = new JSONObject();
                this.a.getClass();
                DyPayRooterActivityProxy.LJFF(jSONObject, "msg", "rooter page enter background");
                dyPayRooterActivityProxy.LJ(jSONObject);
            }
        };
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(369));
    }

    public final void LJ(JSONObject jSONObject) {
        JSONObject jSONObjectLIZLLL = LIZLLL();
        LJFF(jSONObjectLIZLLL, "client_duration", Long.valueOf(System.currentTimeMillis() - jSONObjectLIZLLL.optLong("client_base_time")));
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LJFF(jSONObjectLIZLLL, next, jSONObject.opt(next));
            }
        }
        CJHelper.LIZ().onEventV3("wallet_rd_outer_pay_dy_rooter_log", jSONObjectLIZLLL);
    }

    @Override // X.C11JZ
    public final Boolean LIZ(int i) {
        if (i == 4) {
            try {
                if (((ICJApiService) this.LJ.getValue()).LJIIIIZZ(this.LIZ)) {
                    return Boolean.FALSE;
                }
                return null;
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.DyPayRooterActivityProxy", "okdow1", "java/lang/NullPointerException", ProfileManager.VERSION);
                CJHelper.LIZJ().e("DyPayRooterActivity", "onKeyDown exception " + e + ", " + Log.getStackTraceString(e));
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C11JZ
    public final void LIZJ(Bundle bundle) {
        Intent intent;
        String userId;
        boolean z;
        if (bundle == null && (intent = this.LIZ.getIntent()) != null && intent.hasExtra("open_dy_callback")) {
            ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra("open_dy_callback");
            HostUserInfo hostCurrentUserInfo = ((CJAccountService) CJServiceManager.INSTANCE.getServiceNonNull(CJAccountService.class)).getHostCurrentUserInfo();
            int iBooleanValue = 0;
            iBooleanValue = 0;
            iBooleanValue = 0;
            if (hostCurrentUserInfo != null && (userId = hostCurrentUserInfo.getUserId()) != null) {
                if (userId.length() > 0 && !Intrinsics.areEqual(userId, "0")) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    iBooleanValue = boolValueOf.booleanValue();
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("isDyColdStart", intent.hasExtra("is_cj_cold_start") ? 1 : 0);
            bundle2.putInt("isLogin", iBooleanValue);
            CJHelper.LIZJ().i("CJOuterCallbackHelper", "try callback result with resultCode: 1000");
            if (resultReceiver != null) {
                try {
                    resultReceiver.send(1000, bundle2);
                    CJHelper.LIZJ().i("CJOuterCallbackHelper", "executed callback with resultCode: 1000");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.h.CJOuterCallbackHelper", "callbackOuterByResultReceiver", "java/lang/Throwable", ProfileManager.VERSION);
                    CJHelper.LIZJ().i("CJOuterCallbackHelper", O.C("exception: ", th.getLocalizedMessage()));
                }
            } else {
                CJHelper.LIZJ().i("CJOuterCallbackHelper", "resultReceiver is null");
            }
        }
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    @Override // X.C11JZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNewIntent(android.content.Intent r8) {
        /*
            r7 = this;
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r1 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.String r3 = "DyPayRooterActivity"
            java.lang.String r0 = "enter onNewIntent()"
            r1.i(r3, r0)
            r6 = 1
            r5 = 0
            if (r8 == 0) goto L8e
            java.lang.String r0 = "is_from_request_error"
            boolean r0 = r8.getBooleanExtra(r0, r5)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L8e
            r1.booleanValue()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "msg"
            java.lang.String r0 = "restart_pay_when_token_invalid"
            LJFF(r2, r1, r0)
            java.lang.String r0 = "deal_with_login_error_code"
            java.lang.String r1 = r8.getStringExtra(r0)
            if (r1 != 0) goto L38
            java.lang.String r1 = ""
        L38:
            java.lang.String r0 = "code"
            LJFF(r2, r0, r1)
            r7.LJ(r2)
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r1 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.String r0 = "Restart pay because of token invalid !"
            r1.i(r3, r0)
            r4 = 1
        L4a:
            X.0pd4 r0 = X.C1523100pd3.LIZ()
            int r0 = r0.LJFF()
            if (r0 != r6) goto L5f
            kotlin.Lazy r0 = r7.LIZJ
            java.lang.Object r0 = r0.getValue()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L5f:
            com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay r3 = com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay.LIZ
            androidx.appcompat.app.AppCompatActivity r2 = r7.LIZ
            android.content.Intent r1 = r2.getIntent()
            if (r4 == 0) goto L82
            java.lang.String r0 = "need_login_form_server"
            r1.putExtra(r0, r6)
        L6e:
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlin.Lazy r0 = r7.LIZJ
            java.lang.Object r0 = r0.getValue()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r3.getClass()
            com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay.LIZJ(r2, r1, r0, r5)
            return
        L82:
            if (r8 == 0) goto L6e
            android.net.Uri r0 = r8.getData()
            if (r0 == 0) goto L6e
            r1.setData(r0)
            goto L6e
        L8e:
            r4 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.DyPayRooterActivityProxy.onNewIntent(android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    @Override // X.C11JZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.DyPayRooterActivityProxy.onCreate(android.os.Bundle):void");
    }

    @Override // X.C11JZ
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        CJHelper.LIZJ().i("DyPayRooterActivity", "RooterActivity onSaveInstanceState");
    }

    public final void LJI(final long j, boolean z) {
        String string;
        Bundle extras;
        final ALambdaS150S0110000_39 aLambdaS150S0110000_39 = new ALambdaS150S0110000_39(this, z, 3);
        if (((ICJApiService) this.LJ.getValue()).isCJPluginReady()) {
            ((ICJApiService) this.LJ.getValue()).initCJSDK("DyPayRooterActivity");
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCJPluginReady, superCreate cost: ");
            sb.append(SystemClock.elapsedRealtime() - j);
            aLogServiceLIZJ.i("DyPayRooterActivity", StringBuilderCache.release(sb));
            aLambdaS150S0110000_39.invoke();
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Intent intent = this.LIZ.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("merchantId")) == null) {
            string = "";
        }
        JSONObject jSONObject = new JSONObject();
        LJFF(jSONObject, "msg", "start pay, plugin not ready");
        LJFF(jSONObject, "activity_create_duration", Long.valueOf(jElapsedRealtime));
        LJ(jSONObject);
        CJHelper.LIZJ().i("DyPayRooterActivity", "start ensure cjplugin...");
        ((ICJApiService) this.LJ.getValue()).LIZJ("dyrooter_startpay", new CJCallback<PluginState>() { // from class: X.11JN
            @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
            public final void onResult(CJResult<PluginState> result) {
                String str;
                Intrinsics.checkNotNullParameter(result, "result");
                DyPayRooterActivityProxy dyPayRooterActivityProxy = this.LIZ;
                JSONObject jSONObject2 = new JSONObject();
                DyPayRooterActivityProxy dyPayRooterActivityProxy2 = this.LIZ;
                long j2 = jElapsedRealtime;
                long j3 = jElapsedRealtime2;
                if (result.isSuccess()) {
                    str = "plugin_ensure_success";
                } else {
                    str = "plugin_ensure_fail";
                }
                dyPayRooterActivityProxy2.getClass();
                DyPayRooterActivityProxy.LJFF(jSONObject2, "msg", str);
                DyPayRooterActivityProxy.LJFF(jSONObject2, "activity_create_duration", Long.valueOf(j2));
                DyPayRooterActivityProxy.LJFF(jSONObject2, "ensure_plugin_duration", Long.valueOf(SystemClock.elapsedRealtime() - j3));
                dyPayRooterActivityProxy.LJ(jSONObject2);
                if (result.isSuccess()) {
                    ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ensureCJPluginReady cost: ");
                    sb2.append(SystemClock.elapsedRealtime() - j);
                    aLogServiceLIZJ2.i("DyPayRooterActivity", StringBuilderCache.release(sb2));
                    if (!this.LIZ.LIZ.isDestroyed()) {
                        aLambdaS150S0110000_39.invoke();
                        return;
                    }
                    return;
                }
                ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("plugin ensure fail: ");
                sb3.append(result);
                aLogServiceLIZJ3.i("DyPayRooterActivity", StringBuilderCache.release(sb3));
                DyPayRooterActivityProxy dyPayRooterActivityProxy3 = this.LIZ;
                AppCompatActivity appCompatActivity = dyPayRooterActivityProxy3.LIZ;
                Intent intent2 = new Intent();
                intent2.putExtra(MiPushCommandMessage.KEY_RESULT_CODE, ProfileManager.VERSION);
                intent2.putExtra("errorMsg", "Plugin not ready!");
                appCompatActivity.setResult(-1, intent2);
                dyPayRooterActivityProxy3.LIZ.finish();
            }
        }, string);
    }

    public static void LJFF(JSONObject jSONObject, String str, Object obj) {
        if (str != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.DyPayRooterActivityProxy", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                Lazy lazy = CJHelper.LIZ;
                CJHelper.LIZJ().e("DyPayRooterActivity", "json exception " + e + ", " + Log.getStackTraceString(e));
            }
        }
    }
}
