package com.ss.android.token;

import X.C0VP1;
import X.C0VRW;
import X.C0VRX;
import X.C0VXG;
import X.C0VYC;
import X.C0VYY;
import X.C631990Ojq;
import X.C804750Vao;
import X.C810020VjJ;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URI;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TTTokenMonitor {
    public static final HashSet<String> LIZ = new HashSet<>();

    public enum SessionExpiredHandleResult {
        ignore,
        logout
    }

    public static void LJI() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_aid", 71769);
            jSONObject.put("sdk_version", "0.6.1-alpha.118");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorSdkSessionLaunch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onEvent("sdk_session_launch", jSONObject);
    }

    public static void LIZLLL(Throwable th) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception_msg", th.getMessage());
            jSONObject.put("exception_stack_trace", Log.getStackTraceString(th));
            onTokenEvent("tt_token_exception", jSONObject);
            C0VP1 c0vp1 = TTAccountInit.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorError", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                URI uri = new URI(str);
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(uri.getHost())) {
                    sb.append(uri.getHost());
                }
                if (!TextUtils.isEmpty(uri.getPath())) {
                    sb.append(uri.getPath());
                }
                return sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "gurpat", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return str;
    }

    public static void LIZIZ(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", str);
            jSONObject.put("old_token", C631990Ojq.LIZLLL(str2));
            onEvent("passport_login_token_update", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorClearToken", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIIIZZ(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", i);
            jSONObject.put("error_code_msg", str);
            jSONObject.put(MiPushMessage.KEY_EXTRA, new StringBuilder().toString());
            onTokenEvent("tt_token_beat", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorToken", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEvent(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("token_config_version", C0VYY.LIZIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "oe", "org/json/JSONException", ProfileManager.VERSION);
                C0VYC.LIZJ("AccountSDK", "onEvent error", e);
            }
        }
        C804750Vao.LIZ(str, jSONObject);
    }

    public static void onTokenEvent(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "onTokenEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.put("result", 0);
        onEvent(str, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r5, java.lang.String r6, org.json.JSONObject r7) throws org.json.JSONException {
        /*
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r7 != 0) goto Lb
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4e
            r7.<init>()     // Catch: java.lang.Exception -> L4e
        Lb:
            java.lang.String r0 = "error_name"
            r7.put(r0, r5)     // Catch: java.lang.Exception -> L4e
            java.lang.String r0 = "error_message"
            r7.put(r0, r6)     // Catch: java.lang.Exception -> L4e
            java.lang.String r6 = "network_available"
            android.content.Context r1 = com.ss.android.account.TTAccountInit.LIZIZ()     // Catch: java.lang.Exception -> L4e
            r5 = 0
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L32
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Exception -> L32
            android.net.NetworkInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)     // Catch: java.lang.Exception -> L32
            if (r0 == 0) goto L3a
            boolean r0 = r0.isConnected()     // Catch: java.lang.Exception -> L32
            if (r0 == 0) goto L3a
            r0 = 1
            goto L3b
        L32:
            r2 = move-exception
            java.lang.String r1 = "c.b.sd.ac.ut.net4"
            java.lang.String r0 = "isnetava"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r3, r4)     // Catch: java.lang.Exception -> L4e
        L3a:
            r0 = 0
        L3b:
            r7.put(r6, r0)     // Catch: java.lang.Exception -> L4e
            java.lang.String r1 = "app_in_foreground"
            int r0 = X.C804190VZu.LIZ     // Catch: java.lang.Exception -> L4e
            if (r0 <= 0) goto L45
            r5 = 1
        L45:
            r7.put(r1, r5)     // Catch: java.lang.Exception -> L4e
            java.lang.String r0 = "token_config_err_v2"
            onTokenEvent(r0, r7)     // Catch: java.lang.Exception -> L4e
            return
        L4e:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.tok2.TTTokenMonitor"
            java.lang.String r0 = "monitorConfigError"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.token.TTTokenMonitor.LIZJ(java.lang.String, java.lang.String, org.json.JSONObject):void");
    }

    public static void LJFF(String str, String str2, String str3) {
        C0VYY.LIZ();
        if (!C0VYY.LJ) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("host", str);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str3);
            TicketGuardEventHelper ticketGuardEventHelper = TicketGuardEventHelper.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" not mark get ticket");
            String strRelease = StringBuilderCache.release(sb);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            ticketGuardEventHelper.getClass();
            TicketGuardEventHelper.LJ("account_not_mark_get", "all", strRelease, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 0, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorPassportNotMarkGetTicket", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(String str, List list, boolean z) {
        try {
            String str2 = "";
            StringBuilder sb = new StringBuilder();
            if (list != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof C0VXG) {
                        if ("X-TT-LOGID".equalsIgnoreCase(((C0VXG) obj).LIZ)) {
                            str2 = ((C0VXG) obj).LIZIZ;
                        }
                    } else if (obj != null) {
                        sb.append(obj.toString());
                        sb.append(";");
                    }
                }
            }
            onSessionExpiredEvent("tt_token_logout", LIZ(str), str2, sb.toString(), z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorSessionExpired", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(e);
        }
    }

    public static void onSessionExpriedEvent(String str, String str2, String str3, String str4) throws JSONException {
        onSessionExpiredEvent(str, str2, str3, str4, C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).isLogin());
    }

    public static void LJIIIZ(String str, String str2, String str3, String str4) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            jSONObject.put("ticket_name", str2);
            jSONObject.put("error_code", str3);
            jSONObject.put("error_desc", str4);
            onEvent("passport_token_guard_fail", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorTokenGuardFail", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIJ(Long l, Long l2, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("old_id", String.valueOf(l));
            jSONObject.put("new_id", String.valueOf(l2));
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            jSONObject.put("from", str2);
            onEvent("passport_uid_update", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorUidUpdate", "org/json/JSONException", ProfileManager.VERSION);
            C0VYC.LIZJ("AccountSDK", "monitorUidUpdate error", e);
        }
    }

    public static void onSessionExpiredEvent(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        String str5;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("logid", str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("urlpath", str2);
            }
            jSONObject.put("sdkVersion", 2);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, str4);
            }
            if (z) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            jSONObject.put("user_was_login", str5);
            jSONObject.put("result", 0);
            onEvent(str, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "onSessionExpiredEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(long j, String str, String str2, String str3, String str4, boolean z) throws JSONException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("response_date", str);
            jSONObject.put("parse_time", j);
            jSONObject.put("local_time", jCurrentTimeMillis);
            jSONObject.put("time_gap", j - jCurrentTimeMillis);
            jSONObject.put("is_enable_opt", z);
            jSONObject.put("host", str2);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
            jSONObject.put("logid", str4);
            onEvent("bd_ticket_guard_intercept_date", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorGuardInterceptDate", "org/json/JSONException", ProfileManager.VERSION);
            C0VYC.LIZJ("AccountSDK", "monitorGuardInterceptDate error", e);
        }
    }

    public static void LJIIJJI(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        try {
            JSONObject jSONObject = new JSONObject();
            int i4 = 1;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("token_is_null", i);
            if (TextUtils.isEmpty(str3)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("response_sec_uid_is_null", i2);
            if (TextUtils.isEmpty(str4)) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("sec_uid_is_null", i3);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            jSONObject.put("logid", str2);
            if (!z2) {
                i4 = 0;
            }
            jSONObject.put("is_login", i4);
            jSONObject.put("sec_uid", str4);
            jSONObject.put("response_sec_uid", str3);
            jSONObject.put("error_name", str5);
            onEvent("passport_user_mixed_uid", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorUserMixedUid", "org/json/JSONException", ProfileManager.VERSION);
            C0VYC.LIZJ("AccountSDK", "monitorUserMixedUid error", e);
        }
    }

    public static void LJIIL(boolean z, long j, String str, boolean z2, String str2, long j2, String str3) {
        C0VRX.LIZ();
        if (!C0VRX.LJIIL) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("tee");
        }
        if (z2) {
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("ree");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("settings_duration", j);
            jSONObject.put("total_duration", j2);
            jSONObject.put("host", str);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
            jSONObject.put("sign_type", sb.toString());
            jSONObject.put("trigger_type", str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorXTTTokenGuard", "java/lang/Exception", ProfileManager.VERSION);
        }
        C0VRW.LIZJ("x_tt_token_guard", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
