package com.unionpay;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC461990HxK;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UPPayWapActivity extends Activity {
    public static final /* synthetic */ int i = 0;
    public WebView a;
    public WebViewJavascriptBridge b;
    public AlertDialog c;
    public boolean d;
    public String e = "";
    public String f;
    public View g;
    public InterfaceC461990HxK h;

    public static String LIZIZ(String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject("{\"code\":\"0\",\"msg\":\"success\"}");
            jSONObject.put("code", str);
            if (str2 != null) {
                jSONObject.put("msg", str2);
            }
            if (str3 != null) {
                jSONObject.put("value", str3);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String LIZJ(String str, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject("{\"code\":\"0\",\"msg\":\"success\"}");
            jSONObject2.put("code", "0");
            if (str != null) {
                jSONObject2.put("msg", str);
            }
            jSONObject2.put("value", jSONObject);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final void LIZ(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("pay_result", str);
        intent.putExtra("result_data", str2);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public final void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0164 A[Catch: Exception -> 0x0236, TryCatch #1 {Exception -> 0x0236, blocks: (B:7:0x0032, B:9:0x0044, B:10:0x0047, B:12:0x0067, B:13:0x006b, B:17:0x00ab, B:25:0x00ec, B:26:0x00f1, B:32:0x011a, B:34:0x0164, B:35:0x0169, B:37:0x0177, B:39:0x0196, B:40:0x019b, B:42:0x019f, B:30:0x0116, B:21:0x00ca, B:23:0x00d7, B:36:0x016f, B:28:0x00fe), top: B:47:0x0032, inners: #2 }] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unionpay.UPPayWapActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        if (i2 == 4) {
            if (this.d) {
                WebView webView = this.a;
                if (webView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.a);
                    return true;
                }
                LIZ("cancel", null);
                return true;
            }
            onPause();
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) throws JSONException {
        String string;
        String string2;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1 && i3 == -1) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String str = "";
                    if (!extras.containsKey("pay_result")) {
                        if (!extras.containsKey("code")) {
                            string = "";
                        } else {
                            string = extras.getString("code");
                        }
                    } else {
                        string = extras.getString("pay_result");
                    }
                    if (TextUtils.isEmpty(string)) {
                        string = "";
                    }
                    if (!extras.containsKey("data")) {
                        string2 = "";
                    } else {
                        string2 = extras.getString("data");
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        str = string2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", string);
                    jSONObject.put("data", str);
                    InterfaceC461990HxK interfaceC461990HxK = this.h;
                    if (interfaceC461990HxK != null) {
                        interfaceC461990HxK.a(LIZJ(null, jSONObject));
                    }
                } else {
                    InterfaceC461990HxK interfaceC461990HxK2 = this.h;
                    if (interfaceC461990HxK2 != null) {
                        interfaceC461990HxK2.a(LIZIZ(ProfileManager.VERSION, "No pay result", null));
                    }
                }
            } catch (Exception unused) {
                InterfaceC461990HxK interfaceC461990HxK3 = this.h;
                if (interfaceC461990HxK3 != null) {
                    interfaceC461990HxK3.a(LIZIZ(ProfileManager.VERSION, "No pay result", null));
                }
            }
            this.h = null;
        }
        SceneContextTracker.pop(zPush);
    }
}
