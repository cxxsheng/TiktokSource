package com.ss.android.cert.manager.utils.event;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.ablity.ICertMonitorConfig;
import com.ss.android.cert.manager.ablity.IEventParamsInterceptor;
import com.ss.android.cert.manager.ablity.IExceptionCallback;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import com.ss.android.cert.manager.utils.net.CertResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class EventLogUtils {
    public static String lastModule = "";
    public static String module = "";

    public static void eventSdkSessionLaunch() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_aid", 7374);
            jSONObject.put("sdk_version", "4.5.1");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ev.EventLogUtils", "eventSdkSessionLaunch", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onEvent("sdk_session_launch", jSONObject);
    }

    public static void onEvent(String str) {
        onEvent(str, (JSONObject) null);
    }

    public static void removeSensitiveKey(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            for (String str : BytedCertConstant.SENSITIVE_KEY_SETS) {
                if (str.equalsIgnoreCase(next)) {
                    itKeys.remove();
                }
            }
        }
    }

    public static void onEvent(String str, String str2) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ev.EventLogUtils", "oe", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        onEvent(str, jSONObject);
    }

    public static JSONObject appendParams(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Collection<IEventParamsInterceptor> eventParamsInterceptors = CertManager.getInstance().getEventParamsInterceptors();
        if (eventParamsInterceptors != null && eventParamsInterceptors.size() > 0) {
            for (IEventParamsInterceptor iEventParamsInterceptor : eventParamsInterceptors) {
                if (iEventParamsInterceptor != null) {
                    jSONObject = iEventParamsInterceptor.intercept(str, jSONObject);
                }
            }
        }
        return jSONObject;
    }

    public static void onEvent(String str, Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ev.EventLogUtils", "oe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        onEvent(str, jSONObject);
    }

    public static void onExceptionEvent(Throwable th, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (th != null) {
                jSONObject.put("exception_stack_trace", Log.getStackTraceString(th));
                jSONObject.put("exception_msg", th.getMessage());
            }
            jSONObject.put("error_code", i);
            onEvent("byted_cert_sdk_exception", jSONObject);
            IExceptionCallback exceptionCallback = CertManager.getInstance().getExceptionCallback();
            if (exceptionCallback != null) {
                exceptionCallback.onException(th, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ev.EventLogUtils", "oexce", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEvent(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            removeSensitiveKey(jSONObject);
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("uc_verify_action_time", System.currentTimeMillis());
            jSONObject.put("sdk_version", "4.5.1");
            ICertMonitorConfig monitor = CertManager.getInstance().getMonitor();
            if (monitor != null) {
                jSONObject.put(Constants.APP_ID, monitor.getAppId() + "");
                jSONObject.put("last_module", lastModule);
                jSONObject.put("module", module);
                monitor.onEvent(str, appendParams(str, jSONObject));
                return;
            }
            throw new NullPointerException("cert monitor is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ev.EventLogUtils", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void performanceEvent(String str, CertResponse certResponse, Integer num, JSONObject jSONObject) {
        String str2;
        String str3;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (certResponse != null) {
            try {
                if (certResponse.success) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObject.put("result", str2);
                jSONObject.put("error_code", String.valueOf(certResponse.errorCode));
                String str4 = "";
                if (TextUtils.isEmpty(certResponse.errorMsg)) {
                    str3 = "";
                } else {
                    str3 = certResponse.errorMsg;
                }
                jSONObject.put("fail_reason", str3);
                if (!TextUtils.isEmpty(certResponse.detailErrorMsg)) {
                    str4 = certResponse.detailErrorMsg;
                }
                jSONObject.put("error_stack", str4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ev.EventLogUtils", "performanceEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (num != null) {
            jSONObject.put("duration", num);
        }
        onEvent(str, jSONObject);
    }
}
