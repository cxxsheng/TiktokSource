package com.bytedance.webx.seclink.util;

import X.C1557180qW1;
import X.C1557230qW6;
import X.C1557300qWD;
import X.InterfaceC1557240qW7;
import X.InterfaceC1557250qW8;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ReportUtil {
    public static boolean LIZ = true;

    /* loaded from: classes13.dex */
    public enum ERROR_TYPE {
        ApiFail("ApiRequest"),
        ApiResultError("ApiResultError"),
        Other("other");

        public String type;

        public String getType() {
            return this.type;
        }

        ERROR_TYPE(String str) {
            this.type = str;
        }
    }

    public static boolean LJI() {
        Context applicationContext;
        if (LIZ) {
            boolean z = false;
            if (!TextUtils.isEmpty("init_date")) {
                try {
                    Context context = SecLinkFacade.LIZ;
                    if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "sec_link_config", 0);
                        String string = sharedPreferences.getString("init_date", "");
                        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                        if (string != null && !string.equals(str)) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString("init_date", str);
                            editorEdit.commit();
                            z = true;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.webx.sec1.uti.ReportUtil", "saveSate", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            LIZ = z;
        }
        return LIZ;
    }

    public static final void LJIIIIZZ(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("custom", "");
            jSONObject.put(Scene.SCENE_SERVICE, str);
            jSONObject.put("key", "start_pull_setting");
            onEvent("seclink_special_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "startPullSetting", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void LJ(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            jSONObject.put("custom", "index=" + i);
            jSONObject.put("key", "host_schedule");
            onEvent("seclink_special_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "hostSchedule", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEvent(String str, JSONObject jSONObject) throws JSONException {
        InterfaceC1557240qW7 interfaceC1557240qW7;
        try {
            InterfaceC1557250qW8 interfaceC1557250qW8 = C1557230qW6.LIZ;
            if (interfaceC1557250qW8 == null) {
                return;
            }
            C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
            if (c1557180qW1 != null) {
                jSONObject.put(Constants.APP_ID, c1557180qW1.LIZ);
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, c1557180qW1.LIZLLL);
                String strLIZ = c1557180qW1.LIZ();
                if (TextUtils.isEmpty(strLIZ) && (interfaceC1557240qW7 = c1557180qW1.LJIIIZ) != null) {
                    strLIZ = interfaceC1557240qW7.deviceId();
                }
                jSONObject.put("device_id", strLIZ);
            }
            jSONObject.put("sdk_version", "1.1.0");
            jSONObject.put("platform", "android");
            jSONObject.put("params_for_special", "seclink_sdk_log");
            interfaceC1557250qW8.report(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(final long j, final String str, final String str2) {
        try {
            if (C1557230qW6.LIZ == null) {
                return;
            }
            C1557300qWD c1557300qWDLIZ = C1557300qWD.LIZ();
            Runnable runnable = new Runnable() { // from class: X.0UeS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        if (ReportUtil.LJI()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("key", "init");
                            jSONObject.put(Scene.SCENE_SERVICE, str);
                            jSONObject.put("custom", str2);
                            jSONObject.put("duration", j);
                            ReportUtil.onEvent("seclink_special_event", jSONObject);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            };
            if (c1557300qWDLIZ.LIZ == null) {
                c1557300qWDLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
            }
            c1557300qWDLIZ.LIZ.execute(runnable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "in", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJII(long j, String str, String str2, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "setting");
            jSONObject.put("duration", j);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("result", i);
            jSONObject.put("host", str);
            jSONObject.put("custom", str2);
            onEvent("seclink_special_event", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "setting", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void LIZIZ(int i, int i2, String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("biz_tag", str3);
            jSONObject.put("mode", i2);
            jSONObject.put("key", "handle_load_url");
            jSONObject.put("url", str);
            jSONObject.put(Scene.SCENE_SERVICE, str2);
            onEvent("seclink_normal_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "hlour", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void LIZJ(int i, int i2, String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("biz_tag", str3);
            jSONObject.put("mode", i2);
            jSONObject.put("key", "handle_override_url_loading");
            jSONObject.put("url", str);
            jSONObject.put(Scene.SCENE_SERVICE, str2);
            onEvent("seclink_normal_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "hovurloa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZLLL(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put(Scene.SCENE_SERVICE, str2);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("result", i);
            jSONObject.put("custom", str4);
            jSONObject.put("biz_tag", str3);
            jSONObject.put("key", "hit_cache");
            onEvent("seclink_normal_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "hitCache", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void LIZ(String str, String str2, String str3, String str4, String str5, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("custom", str5);
            jSONObject.put(Scene.SCENE_SERVICE, str3);
            jSONObject.put("biz_tag", str4);
            jSONObject.put("host", str);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("result", i);
            jSONObject.put("url", str2);
            jSONObject.put("key", "build_middle_page");
            onEvent("seclink_normal_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "buildMiddlePage", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIIZ(String str, boolean z, String str2, String str3, String str4, boolean z2, long j, int i, String str5, int i2) {
        int i3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("host", str);
            jSONObject.put("url", str3);
            jSONObject.put(Scene.SCENE_SERVICE, str2);
            jSONObject.put("biz_tag", str4);
            int i4 = 1;
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("result", i3);
            jSONObject.put("mode", i);
            if (!z2) {
                i4 = 0;
            }
            jSONObject.put("show_mid_page", i4);
            jSONObject.put("risk", i2);
            jSONObject.put("custom", str5);
            jSONObject.put("duration", j);
            jSONObject.put("key", "verify");
            onEvent("seclink_normal_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "verifyResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
