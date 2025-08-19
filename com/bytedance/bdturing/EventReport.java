package com.bytedance.bdturing;

import O.O;
import X.AbstractC825440WJn;
import X.C0HRB;
import X.C0WBP;
import X.C0WBQ;
import X.C0WK6;
import X.C0WL2;
import X.C0WL7;
import X.C0WLB;
import X.C461630Hwk;
import X.C825650WKi;
import X.C825670WKk;
import X.C826090WMa;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class EventReport {
    public static long LIZ = 0;
    public static long LIZIZ = 0;
    public static String LIZJ = null;
    public static String LIZLLL = null;
    public static String LJ = null;
    public static int LJFF = -1;
    public static int LJI;
    public static boolean LJII;
    public static Long LJIIIIZZ;
    public static String LJIIIZ;

    public enum CloseType {
        CLOSE_REASON_MASK("mask_click_close"),
        CLOSE_REASON_BACK("back_close"),
        CLOSE_REASON_APP("app_close"),
        CLOSE_REASON_PAGE_LOAD_FAILED("page_load_failed_close"),
        CLOSE_FB_MASK("close_fb_mask"),
        CLOSE_FB_CLOSE("close_fb_close"),
        CLOSE_FB_FEEDBACK("close_fb_feedback"),
        CLOSE_FB_SYSTEM("close_fb_system");

        public String name;

        public String getName() {
            return this.name;
        }

        CloseType(String str) {
            this.name = str;
        }
    }

    public static void LJJI(AbstractC825440WJn abstractC825440WJn) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "verify_param_received");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "onVerifyParamReceive", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIJIL(AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "background");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticDialogBackground", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
    }

    public static void LJJIJL(AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "pop");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticDialogPop", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJ(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("key", "pre_create_load_success");
            onEvent("turing_verify_sdk", jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticPreCreateLoadSuccess", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJI(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("key", "pre_create_success");
            onEvent("turing_verify_sdk", jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticPreCreateSuccess", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJZ(AbstractC825440WJn abstractC825440WJn) throws JSONException {
        LIZ = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "verify_start");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyStart", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJLL(AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "onAttachedToWindow");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "webViewOnAttachedToWindow", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static boolean LJIIL(String str) {
        Context applicationContext;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig == null || (applicationContext = bdTuringConfig.getApplicationContext()) == null) {
                return false;
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "turing_log_config", 0);
            String string = sharedPreferences.getString(str, "");
            String str2 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            if (string == null || string.equals(str2)) {
                return false;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
            z = true;
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.EventReport", "isFirstTime", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return z;
        }
    }

    public static void LJJIFFI(AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "report_no_captcha_data");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tracer_init:");
            sb.append(C826090WMa.LIZJ().LJFF);
            sb.append(";");
            sb.append(C461630Hwk.LJ);
            jSONObject.put("custom", StringBuilderCache.release(sb));
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "reportNoCaptchaData", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJII(AbstractC825440WJn abstractC825440WJn) {
        String str;
        String strLJIIIIZZ;
        int iLJI;
        String str2;
        boolean z;
        long j;
        String str3 = "";
        if (abstractC825440WJn == null) {
            str = "";
        } else {
            str = abstractC825440WJn.LJ;
        }
        LIZJ = str;
        if (abstractC825440WJn == null) {
            strLJIIIIZZ = "";
        } else {
            strLJIIIIZZ = abstractC825440WJn.LJIIIIZZ();
        }
        LIZLLL = strLJIIIIZZ;
        int i = -1;
        if (abstractC825440WJn != null) {
            iLJI = abstractC825440WJn.LJI();
        } else {
            iLJI = -1;
        }
        LJFF = iLJI;
        if (abstractC825440WJn == null) {
            str2 = "";
        } else {
            str2 = abstractC825440WJn.LJI;
        }
        LJ = str2;
        if (abstractC825440WJn != null && abstractC825440WJn.LJFF) {
            z = true;
        } else {
            z = false;
        }
        LJII = z;
        if (abstractC825440WJn != null) {
            i = abstractC825440WJn.LJIIIIZZ;
        }
        LJI = i;
        if (abstractC825440WJn != null) {
            str3 = abstractC825440WJn.LJIIL;
        }
        LJIIIZ = str3;
        if (abstractC825440WJn != null) {
            j = abstractC825440WJn.LJIIJJI;
        } else {
            j = 0;
        }
        LJIIIIZZ = Long.valueOf(j);
    }

    public static void LIZ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_detect_camera_permission");
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "LiveCameraPermission", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(boolean z, C0WK6 c0wk6) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "confirm_dialog_display");
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, c0wk6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "confirmDialogShow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIIZ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_success", i);
            jSONObject.put("key", "front_pop");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "identity_confirm_dialog_pop", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJIIJ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_success", i);
            jSONObject.put("key", "load_real_name");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "identity_load_cert_sdk", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJIILJJIL(AbstractC825440WJn abstractC825440WJn, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_camera_state");
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveCameraState", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIILLIIL(boolean z, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_start_btn_click");
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveDetectStartBtnClick", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIJJ(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "local_cache_state");
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "localCacheState", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIJJLI(boolean z, AbstractC825440WJn abstractC825440WJn) {
        String deviceId;
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null) {
                deviceId = bdTuringConfig.getDeviceId();
            } else {
                deviceId = "";
            }
            jSONObject.put("did", deviceId);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("key", "login_result");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "loginVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIII(AbstractC825440WJn abstractC825440WJn, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "sdk_sate_error");
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "sdkStateError", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIIZ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "senseless_dialog_close");
            jSONObject.put("result", i);
            if (!TextUtils.isEmpty("")) {
                jSONObject.put("custom", "");
            }
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "senselessDialogClose", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIJ(int i, boolean z) throws JSONException {
        int i2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "sensor_state");
            jSONObject.put("type", i);
            if (z) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            jSONObject.put("result", i2);
            onEvent("turing_verify_sdk", jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "sensorState", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJIJIIJIL(CloseType closeType, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", System.currentTimeMillis() - LIZ);
            jSONObject.put("result", closeType.getName());
            jSONObject.put("key", "close");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticCloseReason", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIL(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            jSONObject.put("key", "orientation");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticOrientation", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIZ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            jSONObject.put("key", "orientation_change");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticOrientationChange", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJIL(long j, BdTuringConfig bdTuringConfig) throws JSONException {
        if (LJIIL("turing_init_date")) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
                jSONObject.put("key", "init");
                jSONObject.put("custom", bdTuringConfig.toString());
                onEvent("turing_verify_sdk", jSONObject, null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticSdkInit", "org/json/JSONException", ProfileManager.VERSION);
                C0WBP.LIZIZ(e);
            }
        }
    }

    public static void LJJJJ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", System.currentTimeMillis() - LIZ);
            jSONObject.put("result", i);
            jSONObject.put("key", "result");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJJL(AbstractC825440WJn abstractC825440WJn, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", System.currentTimeMillis() - LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_onCreate");
            jSONObject.put("key", StringBuilderCache.release(sb));
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyActivityOnCreate", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJL(AbstractC825440WJn abstractC825440WJn, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "verify_conflict");
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyConflict", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJZI(String str, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            jSONObject.put("result", i);
            jSONObject.put("key", "client_status_report_result");
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                jSONObject.put("custom", str);
            }
            onEvent("turing_verify_sdk", jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyStateReportResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJIIIIZZ(int i, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            jSONObject.put("key", "agree");
            C825650WKi c825650WKi = C825650WKi.LIZ;
            if (C825650WKi.LJ("common").optInt("identity_use_dialog_v2", 0) == 1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("verify_use_dialog_v2", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "identity_confirm_dialog_agree", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJIIJJI(String str, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (C825670WKk.class.getName().equals(str) && !LJIIL("turing_pty_init_date")) {
                return;
            }
            jSONObject.put("key", "pty_init");
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "initPTY", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJ(JSONObject jSONObject, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        Object obj;
        Object obj2;
        if (jSONObject == null) {
            return;
        }
        try {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null) {
                jSONObject.put("sdk_version", "4.0.2.cn");
                jSONObject.put("host_app_id", bdTuringConfig.getAppId());
            }
            jSONObject.put("is_back_ground", C826090WMa.LIZJ().LIZIZ);
            jSONObject.put("app_first_launch", C0WL7.LIZLLL());
            if (LIZIZ > 0) {
                jSONObject.put("app_alive_time", System.currentTimeMillis() - LIZIZ);
            }
            String str = "0";
            if (!jSONObject.has("verify_use_dialog_v2")) {
                C825650WKi c825650WKi = C825650WKi.LIZ;
                if (C825650WKi.LJ("common").optInt("verify_use_dialog_v2", 0) != 1) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                jSONObject.put("verify_use_dialog_v2", obj2);
            }
            if (!jSONObject.has("h5_load_retry_enable")) {
                C825650WKi c825650WKi2 = C825650WKi.LIZ;
                if (C825650WKi.LJ("common").optInt("h5_load_retry_enable", 0) != 1) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                jSONObject.put("h5_load_retry_enable", obj);
            }
            if (!jSONObject.has("verify_cancellable")) {
                C825650WKi c825650WKi3 = C825650WKi.LIZ;
                if (C825650WKi.LJIIIIZZ()) {
                    str = ProfileManager.VERSION;
                }
                jSONObject.put("verify_cancellable", str);
            }
            if (abstractC825440WJn != null) {
                if (!jSONObject.has("shark_log_id")) {
                    jSONObject.put("shark_log_id", abstractC825440WJn.LJ);
                }
                jSONObject.put("mode", abstractC825440WJn.LJIIIIZZ());
                jSONObject.put("request_type", abstractC825440WJn.LJI());
                jSONObject.put("call_type", abstractC825440WJn.LJIIIIZZ);
                jSONObject.put("h5_popup", abstractC825440WJn.LJFF);
                jSONObject.put("verify_scene", abstractC825440WJn.LJI);
                jSONObject.put("verify_type_code", abstractC825440WJn.LJIIJJI);
                jSONObject.put("verify_sub_type", abstractC825440WJn.LJIIL);
                return;
            }
            if (!jSONObject.has("shark_log_id")) {
                jSONObject.put("shark_log_id", LIZJ);
            }
            jSONObject.put("mode", LIZLLL);
            jSONObject.put("request_type", LJFF);
            jSONObject.put("call_type", LJI);
            jSONObject.put("h5_popup", LJII);
            jSONObject.put("verify_scene", LJ);
            jSONObject.put("verify_type_code", LJIIIIZZ);
            jSONObject.put("verify_sub_type", LJIIIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "appendCommonParam", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(AbstractC825440WJn abstractC825440WJn, String str, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_remote_result");
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "LiveRemoteVerifyResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZLLL(AbstractC825440WJn abstractC825440WJn, String str, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_verify_state");
            jSONObject.put("custom", str);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "VerifyStateChange", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJI(AbstractC825440WJn abstractC825440WJn, String str, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_create_session_result");
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "createSessionResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIILIIL(AbstractC825440WJn abstractC825440WJn, String str, boolean z) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_available_check");
            jSONObject.put("custom", str);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveAvailableCheck", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIILL(int i, AbstractC825440WJn abstractC825440WJn, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_detect_error");
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveDetectError", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIL(int i, AbstractC825440WJn abstractC825440WJn, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_detect_page_close");
            jSONObject.put("custom", str);
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "onLivePageClose", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJ(AbstractC825440WJn abstractC825440WJn, String str, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_detect_page_display");
            jSONObject.put("custom", str);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "onLivePageCreate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJIJIIJI(AbstractC825440WJn abstractC825440WJn, String str, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "start_activity");
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "stac", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJI(int i, long j, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("result", i);
            jSONObject.put("key", "turingH5LoadResult");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "turingH5LoadResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJIZL(long j, String str, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("key", str.concat("_onDestroy"));
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "turingVerifyActivityOnDestroy", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJJJLI(int i, C0WK6 c0wk6, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "verify_protect_notify_result");
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, c0wk6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyProtectNotify", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJJJLL(int i, JSONObject jSONObject, C0WK6 c0wk6) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "verify_protect_result");
            jSONObject2.put("result", i);
            jSONObject2.put("custom", jSONObject);
            onEvent("turing_verify_sdk", jSONObject2, c0wk6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyProtectResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEvent(String str, JSONObject jSONObject, AbstractC825440WJn abstractC825440WJn) {
        C0WL2 eventClient;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put("params_for_special", "turing");
            LJ(jSONObject, abstractC825440WJn);
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null && (eventClient = bdTuringConfig.getEventClient()) != null) {
                eventClient.onEvent(str, jSONObject);
            }
            if (C0WBP.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "oe", "java/lang/Exception", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJII(int i, JSONObject jSONObject, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("duration", System.currentTimeMillis() - LIZ);
            jSONObject2.put("result", i);
            jSONObject2.put("key", "final_verify_result");
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            jSONObject2.put("custom", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            onEvent("turing_verify_sdk", jSONObject2, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "finalVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJIIZILJ(int i, int i2, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_dialog_state");
            jSONObject.put("custom", "type=" + i + ":state=" + i2 + ":scene=liveDetectPage:msg=");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveDialogState", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJJJJ(boolean z, JSONObject jSONObject, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        int i;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("duration", System.currentTimeMillis() - LIZ);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject2.put("result", i);
            jSONObject2.put("key", "twice_verify_result");
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            jSONObject2.put("custom", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            onEvent("turing_verify_sdk", jSONObject2, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "twiceVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LIZIZ(boolean z, long j, String str, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_local_result");
            jSONObject.put("duration", j);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "LiveLocalVerifyResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIJI(AbstractC825440WJn abstractC825440WJn, String str, String str2, boolean z) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_dispatch_result");
            jSONObject.put("custom", str2);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            jSONObject.put("live_dispatch_type", str);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveDispatchResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJJLIIL(boolean z, boolean z2, long j, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        int i2 = 1;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("pageFinished", i);
            if (!z2) {
                i2 = 0;
            }
            jSONObject.put("loadFail", i2);
            jSONObject.put("duration", j);
            jSONObject.put("key", "onDetachedFromWindow");
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "webViewDetachedFromWindow", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIIJZLJL(AbstractC825440WJn abstractC825440WJn, int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "send_request_retry");
            StringBuilder sb = new StringBuilder("retry_num=");
            sb.append(i);
            if (!TextUtils.isEmpty(str2)) {
                sb.append(";errorMessage=");
                sb.append(str2);
            }
            jSONObject.put("request_path", "nocaptcha/report");
            jSONObject.put("type", str);
            jSONObject.put("custom", sb.toString());
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "sendRequestRetry", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIIZI(int i, AbstractC825440WJn abstractC825440WJn, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            jSONObject.put("key", "senseless_report_result");
            jSONObject.put("type", str);
            jSONObject.put("custom", "lifeCycleRegister result:" + C461630Hwk.LIZIZ().LIZ + ";" + str2);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "senselessReportResult", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIJLIJ(int i, String str, int i2, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", System.currentTimeMillis() - LIZ);
            jSONObject.put("result", i);
            jSONObject.put("custom", str);
            jSONObject.put("key", "load_webview");
            jSONObject.put("hit_cache", i2);
            jSONObject.put("cache_sate", C0HRB.LJFF().LJI);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "statisticLoadPage", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static void LJJIIJ(List<C0WLB> list, boolean z, PTYTaskData pTYTaskData, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "turing_live_detect_frame_results");
                    JSONArray jSONArray = new JSONArray();
                    int i = 0;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        C0WLB c0wlb = list.get(i2);
                        if (c0wlb != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("status", c0wlb.LIZ);
                            jSONObject2.put("ts", c0wlb.LIZIZ);
                            jSONObject2.put("ptyTime", c0wlb.LIZJ);
                            jSONObject2.put("dataConvertTime", c0wlb.LIZLLL);
                            jSONObject2.put("image_width", c0wlb.LJ);
                            jSONObject2.put("image_height", c0wlb.LJFF);
                            jSONObject2.put("image_size", c0wlb.LJI);
                            jSONArray.put(jSONObject2);
                        }
                    }
                    Object objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    if (pTYTaskData != null && pTYTaskData.getParams() != null) {
                        objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pTYTaskData.getParams());
                    }
                    jSONObject.put("last_frame_result", objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    jSONObject.put("result", jSONArray);
                    if (!z) {
                        i = 1;
                    }
                    jSONObject.put("custom", i);
                    onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "sendDetectDetail", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIJ(boolean z, String str, String str2, String str3, AbstractC825440WJn abstractC825440WJn) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_dispatch");
            new StringBuilder();
            jSONObject.put("custom", O.C(str, ":errorMessage=", str3));
            jSONObject.put("live_dispatch_type", str2);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("result", i);
            onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveDispatch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
