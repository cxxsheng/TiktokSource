package com.ss.android.ugc.aweme.cjpay.hostimpl.cloudunionpay;

import X.C1261510ip8;
import X.C1261570ipE;
import X.CountDownTimerC460520Hux;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInCloudUnionPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class CJCloudUnionPayResultActivity extends AppCompatActivity {
    public CountDownTimerC460520Hux a;
    public boolean b;
    public boolean c;
    public String d = "";

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CountDownTimerC460520Hux countDownTimerC460520Hux = this.a;
        if (countDownTimerC460520Hux != null) {
            countDownTimerC460520Hux.cancel();
        }
        this.d = "";
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.clo33.cjc", "com_ss_android_ugc_aweme_cjpay_hostimpl_cloudunionpay_CJCloudUnionPayResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cjp.hos1.clo33.cjc", "com_ss_android_ugc_aweme_cjpay_hostimpl_cloudunionpay_CJCloudUnionPayResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws JSONException {
        super.onPause();
        CountDownTimerC460520Hux countDownTimerC460520Hux = this.a;
        if (countDownTimerC460520Hux != null) {
            countDownTimerC460520Hux.cancel();
        }
        if (!this.c) {
            JSONObject jSONObject = new JSONObject();
            try {
                int i = 1;
                jSONObject.put("result", 1);
                PlugInCloudUnionPayService plugInCloudUnionPayService = (PlugInCloudUnionPayService) CJServiceManager.INSTANCE.getService(PlugInCloudUnionPayService.class);
                if (plugInCloudUnionPayService == null || !plugInCloudUnionPayService.isInstalled(this)) {
                    i = 0;
                }
                jSONObject.put("is_install", i);
                jSONObject.put("error_code", "success");
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "");
                String str = this.d;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("orderinfo", str);
                jSONObject.put("pop_type", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.clo33.cjc", "rappinv1e", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            PlugInCloudUnionPayService plugInCloudUnionPayService2 = (PlugInCloudUnionPayService) CJServiceManager.INSTANCE.getService(PlugInCloudUnionPayService.class);
            if (plugInCloudUnionPayService2 != null) {
                plugInCloudUnionPayService2.reportEvent(plugInCloudUnionPayService2.currentSession(), "wallet_cashier_unionpay_app_invoke", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    public final void W3(String str) {
        PlugInCloudUnionPayService plugInCloudUnionPayService = (PlugInCloudUnionPayService) CJServiceManager.INSTANCE.getService(PlugInCloudUnionPayService.class);
        if (plugInCloudUnionPayService != null) {
            plugInCloudUnionPayService.notifyResult(plugInCloudUnionPayService.currentSession(), str);
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Hux, android.os.CountDownTimer, java.lang.Object] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r15) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.hostimpl.cloudunionpay.CJCloudUnionPayResultActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CJCloudUnionPayResultActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        String string;
        int i3;
        String str;
        SharedPreferences sharedPreference;
        SharedPreferences.Editor editorEdit;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("CJCloudUnionPayResultActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (intent == null) {
            finish();
        } else {
            Bundle extras = intent.getExtras();
            String str2 = "";
            if (extras == null || (string = extras.getString("pay_result")) == null) {
                string = "";
            }
            CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
            CJKVStoreService cJKVStoreService = (CJKVStoreService) cJServiceManager.getServiceNonNull(CJKVStoreService.class);
            if (cJKVStoreService != null && (sharedPreference = cJKVStoreService.getSharedPreference("cj_cloud_union_pay_sp_name", 0)) != null && (editorEdit = sharedPreference.edit()) != null) {
                String str3 = this.d;
                if (str3 != null) {
                    str2 = str3;
                }
                editorEdit.putString("cj_cloud_union_pay_tn_key", str2);
                editorEdit.putString("cj_cloud_union_pay_result_key", string);
                editorEdit.apply();
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result", 1);
                PlugInCloudUnionPayService plugInCloudUnionPayService = (PlugInCloudUnionPayService) cJServiceManager.getService(PlugInCloudUnionPayService.class);
                if (plugInCloudUnionPayService != null && plugInCloudUnionPayService.isInstalled(this)) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("is_install", i3);
                if (string.length() == 0) {
                    str = "no_data";
                } else {
                    str = string;
                }
                jSONObject.put("error_code", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.clo33.cjc", "runi11frocal1", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            PlugInCloudUnionPayService plugInCloudUnionPayService2 = (PlugInCloudUnionPayService) CJServiceManager.INSTANCE.getService(PlugInCloudUnionPayService.class);
            if (plugInCloudUnionPayService2 != null) {
                plugInCloudUnionPayService2.reportEvent(plugInCloudUnionPayService2.currentSession(), "wallet_cashier_unionpay_front_callback", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            W3(string);
        }
        SceneContextTracker.pop(zPush);
    }
}
