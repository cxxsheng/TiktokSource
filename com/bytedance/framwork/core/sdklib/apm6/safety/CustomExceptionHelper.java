package com.bytedance.framwork.core.sdklib.apm6.safety;

import O.O;
import X.C1284320jPv;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.UrlUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.framwork.core.sdklib.apm6.SDKContext;
import com.bytedance.framwork.core.sdklib.thread.AsyncEventManager;
import com.bytedance.framwork.core.sdklib.util.JsonUtil;
import com.bytedance.framwork.core.sdkmonitor.MonitorNetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CustomExceptionHelper {
    public static String url;
    public static AtomicInteger innerExceptionReportCount = new AtomicInteger(0);
    public static boolean enableReport = true;

    public static void setEnableReport(boolean z) {
        enableReport = z;
    }

    public static void setExceptionUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            url = str;
        }
    }

    public static void setHost(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/monitor/collect/c/exception");
            url = StringBuilderCache.release(sb);
        }
    }

    public static String getThrowableStack(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        Throwable cause = th.getCause();
        if (cause != null) {
            cause.printStackTrace(printWriter);
            Throwable cause2 = cause.getCause();
            if (cause2 != null) {
                cause2.printStackTrace(printWriter);
            }
        }
        String string = stringWriter.toString();
        printWriter.close();
        return string;
    }

    public static void sendLog(String str, byte[] bArr) {
        if (!NetworkUtils.isNetworkAvailable(SDKContext.getContext())) {
            if (SDKContext.isDebugMode()) {
                C1284320jPv.LIZ("APM-SDK", "network unreachable");
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            try {
                HashMap map = new HashMap();
                byte[] bArrCompress = MonitorNetUtil.compress(bArr, map);
                HashMap map2 = new HashMap(SDKContext.getCommonParams());
                map2.put("aid", "44444");
                String strAddParamsToURL = UrlUtils.addParamsToURL(str, map2);
                if (SDKContext.isDebugMode()) {
                    C1284320jPv.LIZ("APM-SDK", O.C("http request:url:", strAddParamsToURL));
                }
                SDKContext.doPost(strAddParamsToURL, map, bArrCompress);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.safety.CustomExceptionHelper", "senl", "java/lang/Throwable", ProfileManager.VERSION);
                if (SDKContext.isDebugMode()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public static void reportSlardarIfNeed(final String str, final String str2, final Throwable th) {
        if (!TextUtils.isEmpty(url) && enableReport && innerExceptionReportCount.get() < 3) {
            innerExceptionReportCount.incrementAndGet();
            AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdklib.apm6.safety.CustomExceptionHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CustomExceptionHelper.reportException(str, str2, th);
                }
            });
        }
    }

    public static void reportException(String str, String str2, Throwable th) {
        ApmSDKInternalException apmSDKInternalException = new ApmSDKInternalException(O.C("tag=", str, " message=", str2), th);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("stack", getThrowableStack(apmSDKInternalException));
            jSONObject.put("exception_type", 1);
            new StringBuilder();
            jSONObject.put("message", O.C(str, "_", str2));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("apm_sdk", "apm6_error");
            jSONObject.put("filters", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            jSONObject3.put("data", jSONArray);
            JSONObject jSONObjectDeepCopy = JsonUtil.deepCopy(SDKContext.getHeader());
            if (jSONObjectDeepCopy != null) {
                jSONObjectDeepCopy.put("aid", "44444");
            }
            jSONObject3.put("header", jSONObjectDeepCopy);
            SDKContext.isDebugMode();
            sendLog(url, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3).getBytes());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.framwork.co.sdklib.apm6.safety.CustomExceptionHelper", "rexc", "java/lang/Throwable", ProfileManager.VERSION);
            SDKContext.isDebugMode();
        }
    }
}
