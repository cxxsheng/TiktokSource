package com.ss.android.ugc.aweme.cjpay;

import X.C11JU;
import X.C11JZ;
import X.C557140LmP;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.cjpay.ORooterActivityProxy;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostEnvController;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS150S0110000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class ORooterActivityProxy implements C11JZ {
    public final AppCompatActivity LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public String LJ;

    @Override // X.C11JZ
    public final void LIZJ(Bundle bundle) {
    }

    @Override // X.C11JZ
    public final void LIZIZ() {
        CJHelper.LIZJ().i("ORooterActivityProxy", "onRestoreInstanceState");
    }

    @Override // X.C11JZ
    public final void onPause() {
        CJHelper.LIZJ().i("ORooterActivityProxy", "onPause");
    }

    @Override // X.C11JZ
    public final void onResume() {
        CJHelper.LIZJ().i("ORooterActivityProxy", "onResume");
    }

    @Override // X.C11JZ
    public final void finish() {
        CJHelper.LIZJ().i("ORooterActivityProxy", "finish");
        this.LIZ.overridePendingTransition(0, 0);
    }

    @Override // X.C11JZ
    public final void onStop() {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop isAppBackGround=");
        sb.append(ActivityStack.isAppBackGround());
        aLogServiceLIZJ.i("ORooterActivityProxy", StringBuilderCache.release(sb));
    }

    @Override // X.C11JZ
    public final void onBackPressed() {
        if (!CJHostEnvController.LIZ.isCJPluginReady()) {
            JSONObject jSONObject = new JSONObject();
            C557140LmP.LIZ(jSONObject, "msg", "on back pressed, but plugin not ready");
            ((C11JU) this.LIZJ.getValue()).LIZ("wallet_rd_outer_pay_dy_rooter_log", jSONObject);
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
        CJHelper.LIZJ().i("ORooterActivityProxy", "onDestroy");
        CJOuterPay cJOuterPay = CJOuterPay.LIZ;
        String str = this.LJ;
        if (str == null) {
            str = "";
        }
        cJOuterPay.getClass();
        ((ALogService) CJOuterPay.LIZIZ.getValue()).d("CJOuterPay", "outerDyPayDestroy start");
        ((CJOuterPayApiService) CJServiceManager.INSTANCE.getServiceNonNull(CJOuterPayApiService.class)).outerDyPayDestroy(str);
        if (this.LIZ.isChangingConfigurations()) {
            ((C11JU) this.LIZJ.getValue()).LIZ("rooter_counter_config_change", new JSONObject());
        }
    }

    public ORooterActivityProxy(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 473));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 472));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(373));
    }

    @Override // X.C11JZ
    public final Boolean LIZ(int i) {
        boolean isDisableBack;
        if (i == 4) {
            try {
                CJOuterPay cJOuterPay = CJOuterPay.LIZ;
                AppCompatActivity activity = this.LIZ;
                cJOuterPay.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                CJOuterPayApiService cJOuterPayApiService = (CJOuterPayApiService) CJServiceManager.INSTANCE.getService(CJOuterPayApiService.class);
                if (cJOuterPayApiService != null) {
                    isDisableBack = cJOuterPayApiService.getIsDisableBack(activity);
                } else {
                    isDisableBack = false;
                }
                if (isDisableBack) {
                    return Boolean.FALSE;
                }
                return null;
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.ORooterActivityProxy", "okdow1", "java/lang/NullPointerException", ProfileManager.VERSION);
                CJHelper.LIZJ().e("ORooterActivityProxy", "onKeyDown exception " + e + ", " + Log.getStackTraceString(e));
                return null;
            }
        }
        return null;
    }

    @Override // X.C11JZ
    public final void onNewIntent(Intent intent) {
        String str;
        boolean z;
        CJHelper.LIZJ().i("ORooterActivityProxy", "nNewIntent()");
        if (intent != null && (str = this.LJ) != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                CJOuterPay cJOuterPay = CJOuterPay.LIZ;
                AppCompatActivity activity = this.LIZ;
                String str2 = this.LJ;
                if (str2 == null) {
                    str2 = "";
                }
                cJOuterPay.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                ((ALogService) CJOuterPay.LIZIZ.getValue()).d("CJOuterPay", "outerDyPayNewIntent start");
                ((CJOuterPayApiService) CJServiceManager.INSTANCE.getServiceNonNull(CJOuterPayApiService.class)).outerDyPayNewIntent(activity, str2, intent);
            }
        }
    }

    @Override // X.C11JZ
    public final void onCreate(Bundle bundle) {
        boolean z;
        String string;
        Bundle extras;
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ.addContentView((View) this.LIZIZ.getValue(), new ViewGroup.LayoutParams(-1, -1));
        final ALambdaS150S0110000_39 aLambdaS150S0110000_39 = new ALambdaS150S0110000_39(this, z, 4);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((ICJApiService) this.LIZLLL.getValue()).isCJPluginReady()) {
            ((ICJApiService) this.LIZLLL.getValue()).initCJSDK("ORooterActivityProxy");
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCJPluginReady, superCreate cost: ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            aLogServiceLIZJ.i("ORooterActivityProxy", StringBuilderCache.release(sb));
            aLambdaS150S0110000_39.invoke();
        } else {
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            final long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            Intent intent = this.LIZ.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("merchantId")) == null) {
                string = "";
            }
            C11JU c11ju = (C11JU) this.LIZJ.getValue();
            JSONObject jSONObject = new JSONObject();
            C557140LmP.LIZ(jSONObject, "msg", "start pay, plugin not ready");
            C557140LmP.LIZ(jSONObject, "activity_create_duration", Long.valueOf(jElapsedRealtime2));
            c11ju.LIZ("wallet_rd_outer_pay_dy_rooter_log", jSONObject);
            CJHelper.LIZJ().i("ORooterActivityProxy", "start ensure cjplugin...");
            ((ICJApiService) this.LIZLLL.getValue()).LIZJ("dyrooter_startpay", new CJCallback<PluginState>() { // from class: X.11JO
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    String str;
                    Intrinsics.checkNotNullParameter(result, "result");
                    ORooterActivityProxy oRooterActivityProxy = this.LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    long j = jElapsedRealtime2;
                    long j2 = jElapsedRealtime3;
                    if (result.isSuccess()) {
                        str = "plugin_ensure_success";
                    } else {
                        str = "plugin_ensure_fail";
                    }
                    C557140LmP.LIZ(jSONObject2, "msg", str);
                    C557140LmP.LIZ(jSONObject2, "activity_create_duration", Long.valueOf(j));
                    C557140LmP.LIZ(jSONObject2, "ensure_plugin_duration", Long.valueOf(SystemClock.elapsedRealtime() - j2));
                    ((C11JU) oRooterActivityProxy.LIZJ.getValue()).LIZ("wallet_rd_outer_pay_dy_rooter_log", jSONObject2);
                    if (result.isSuccess()) {
                        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ensureCJPluginReady cost: ");
                        sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        aLogServiceLIZJ2.i("ORooterActivityProxy", StringBuilderCache.release(sb2));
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
                    aLogServiceLIZJ3.i("ORooterActivityProxy", StringBuilderCache.release(sb3));
                    ORooterActivityProxy oRooterActivityProxy2 = this.LIZ;
                    AppCompatActivity appCompatActivity = oRooterActivityProxy2.LIZ;
                    Intent intent2 = new Intent();
                    intent2.putExtra(MiPushCommandMessage.KEY_RESULT_CODE, ProfileManager.VERSION);
                    intent2.putExtra("errorMsg", "Plugin not ready!");
                    appCompatActivity.setResult(-1, intent2);
                    oRooterActivityProxy2.LIZ.finish();
                }
            }, string);
        }
        ICJReporter iCJReporter = (ICJReporter) CJServiceManager.INSTANCE.getService(ICJReporter.class);
        if (iCJReporter != null) {
            iCJReporter.reportCJBizModuleStart("outer_pay", null);
        }
    }

    @Override // X.C11JZ
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        CJHelper.LIZJ().i("ORooterActivityProxy", "onSaveInstanceState");
    }
}
