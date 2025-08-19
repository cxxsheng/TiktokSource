package com.bytedance.push.notification;

import X.C0HK3;
import X.C0HKM;
import X.C0HRI;
import X.C0HZ3;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushActivity extends Activity {
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.PushActivity", "com_bytedance_push_notification_PushActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0249 A[Catch: Exception -> 0x0284, TryCatch #2 {Exception -> 0x0284, blocks: (B:62:0x0227, B:73:0x0249, B:75:0x0256, B:76:0x0273), top: B:91:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0256 A[Catch: Exception -> 0x0284, TryCatch #2 {Exception -> 0x0284, blocks: (B:62:0x0227, B:73:0x0249, B:75:0x0256, B:76:0x0273), top: B:91:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ad  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.notification.PushActivity.onCreate(android.os.Bundle):void");
    }

    public static void LIZ(long j, String str, String str2, String str3, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("duration", j);
            jSONObject2.put("msg_body", str2);
            jSONObject2.put("sig", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.no.PushActivity", "monitorVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C0HRI c0hri = (C0HRI) C0HKM.LIZ(C0HRI.class);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        c0hri.monitorStatusAndDuration("push_source_verify_sign_v2", i, jSONObject, jSONObject2);
    }

    public static void LIZIZ(int i, boolean z, boolean z2, boolean z3, String str, String str2) throws JSONException {
        int i2;
        int i3;
        C0HK3 c0hk3 = C0HZ3.LJIJJLI.LIZJ().LJIIL;
        if (c0hk3 != null) {
            JSONObject jSONObject = new JSONObject();
            int i4 = 1;
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            try {
                jSONObject.put("intent_is_null", i2);
                if (z2) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("from_notification", i3);
                jSONObject.put("sign_flag", i);
                if (!z3) {
                    i4 = 0;
                }
                jSONObject.put("verify_success", i4);
                jSONObject.put("jump_result", str2);
                if (!TextUtils.equals(str2, "success") && !TextUtils.isEmpty(str)) {
                    jSONObject.put("push_body", str);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.no.PushActivity", "onPushActivityCreateEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c0hk3.onEventV3("push_activity_on_create", jSONObject);
        }
    }
}
