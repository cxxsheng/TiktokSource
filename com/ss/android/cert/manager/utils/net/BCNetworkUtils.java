package com.ss.android.cert.manager.utils.net;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.ablity.INetWork;
import com.ss.android.cert.manager.ablity.IRequestExtraInterceptor;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import com.ss.android.cert.manager.constants.ErrorConstant;
import com.ss.android.cert.manager.constants.UrlConstant;
import com.ss.android.cert.manager.utils.event.EventLogUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URI;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BCNetworkUtils {
    public final NetworkEventProcessor mEventProcessor;
    public static final Map<String, String> generalParams = new HashMap();
    public static final Map<String, String> businessFlowParams = new HashMap();

    public interface NetworkEventProcessor {
        void onExceptionEvent(Throwable th, int i);

        void performanceEvent(String str, CertResponse certResponse, Integer num, JSONObject jSONObject);
    }

    public static void clearBusinessFlowParams() {
        businessFlowParams.clear();
    }

    public static INetWork getNetwork() {
        return CertManager.getInstance().getNetWork();
    }

    public BCNetworkUtils(NetworkEventProcessor networkEventProcessor) {
        this.mEventProcessor = networkEventProcessor;
    }

    public static void putGeneralParams(Map<String, String> map) {
        if (map != null) {
            generalParams.putAll(map);
        }
    }

    public static CertResponse convertToBDResponse(String str) {
        return new CertResponse(new BCResponse(str));
    }

    public static Map<String, String> appendExtra(Map<String, String> map) {
        Collection<IRequestExtraInterceptor> requestExtraInterceptors = CertManager.getInstance().getRequestExtraInterceptors();
        if (requestExtraInterceptors != null && requestExtraInterceptors.size() > 0) {
            for (IRequestExtraInterceptor iRequestExtraInterceptor : requestExtraInterceptors) {
                if (iRequestExtraInterceptor != null) {
                    map = iRequestExtraInterceptor.intercept(map);
                }
            }
        }
        return map;
    }

    public static String getDetailMessage(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
            th.printStackTrace(printWriter);
            printWriter.flush();
            stringWriter.flush();
            return stringWriter.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "getDetailMessage", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String getUrlPath(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                URI uri = new URI(str);
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(uri.getPath())) {
                    sb.append(uri.getPath());
                }
                return sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "gurpat", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return str;
    }

    public static Map<String, String> processEnvHeaders(Map<String, String> map) {
        if (UrlConstant.getEnvType() == UrlConstant.EnvType.PPE) {
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("x-use-ppe", ProfileManager.VERSION);
            map.put("x-tt-env", UrlConstant.getEnv());
            return map;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("x-use-boe", ProfileManager.VERSION);
        map.put("x-tt-env", UrlConstant.getEnv());
        return map;
    }

    public static void putBusinessFlowParam(String str, String str2) {
        businessFlowParams.put(str, str2);
    }

    public static void putGeneralParam(String str, String str2) {
        generalParams.put(str, str2);
    }

    public void onExceptionEvent(Throwable th, int i) {
        NetworkEventProcessor networkEventProcessor = this.mEventProcessor;
        if (networkEventProcessor == null) {
            EventLogUtils.onExceptionEvent(th, i);
        } else {
            networkEventProcessor.onExceptionEvent(th, i);
        }
    }

    public static Map<String, String> addGeneralParams(Map<String, String> map, boolean z) {
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, String> map2 = generalParams;
        if (map2.size() > 0) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !map.containsKey(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Map<String, String> map3 = businessFlowParams;
        if (map3.size() > 0) {
            for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                if (!TextUtils.isEmpty(entry2.getKey()) && !map.containsKey(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                    map.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        if (z) {
            map = appendExtra(map);
        }
        map.put("sdk_version", "4.5.1");
        return map;
    }

    public CertResponse postMultiPartWithUrl(String str, Map<String, String> map, Map<String, Pair<String, byte[]>> map2) {
        return postMultiPartWithUrl(str, null, map, map2);
    }

    public CertResponse postMultiPart(String str, Map<String, String> map, Map<String, Pair<String, byte[]>> map2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return postMultiPartWithUrl(StringBuilderCache.release(sb), null, map, map2);
    }

    private void netPerformanceEvent(CertResponse certResponse, long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("url_path", getUrlPath(str));
            }
            if (!TextUtils.isEmpty(certResponse.logId)) {
                jSONObject.put("log_id", certResponse.logId);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "netPerformanceEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        NetworkEventProcessor networkEventProcessor = this.mEventProcessor;
        if (networkEventProcessor == null) {
            EventLogUtils.performanceEvent("auth_sdk_network_request", certResponse, Integer.valueOf((int) jCurrentTimeMillis), jSONObject);
        } else {
            networkEventProcessor.performanceEvent("auth_sdk_network_request", certResponse, Integer.valueOf((int) jCurrentTimeMillis), jSONObject);
        }
    }

    public CertResponse fetchPostBody(String str, Map<String, String> map, String str2, Map<String, Object> map2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return fetchPostBodyWithUrl(StringBuilderCache.release(sb), map, str2, map2);
    }

    public CertResponse postMultiPart(String str, Map<String, String> map, Map<String, String> map2, Map<String, Pair<String, byte[]>> map3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return postMultiPartWithUrl(StringBuilderCache.release(sb), map, map2, map3);
    }

    public CertResponse fetchGet(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return fetchGetWithUrl(StringBuilderCache.release(sb), true, map, map2, map3);
    }

    public CertResponse fetchPost(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return fetchPostWithUrl(StringBuilderCache.release(sb), true, map, map2, map3);
    }

    public CertResponse fetchPostBodyWithUrl(String str, Map<String, String> map, String str2, Map<String, Object> map2) throws JSONException {
        CertResponse certResponse;
        INetWork network;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            network = getNetwork();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "fetchPostBodyWithUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            int iCheckApiException = ErrorConstant.checkApiException(e);
            certResponse = new CertResponse(ErrorConstant.Client.ERROR_NETWORK_ERROR);
            onExceptionEvent(e, iCheckApiException);
        }
        if (network != null) {
            certResponse = convertToBDResponse(network.executePost(str, map, str2, map2));
            netPerformanceEvent(certResponse, jCurrentTimeMillis, str);
            return certResponse;
        }
        throw new NullPointerException("network is null");
    }

    public CertResponse postMultiPartWithUrl(String str, Map<String, String> map, Map<String, String> map2, Map<String, Pair<String, byte[]>> map3) throws JSONException {
        CertResponse certResponse;
        Map<String, String> mapAddGeneralParams;
        INetWork network;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            mapAddGeneralParams = addGeneralParams(map2, true);
            network = getNetwork();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "postMultiPartWithUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            int iCheckApiException = ErrorConstant.checkApiException(e);
            certResponse = new CertResponse(ErrorConstant.Client.ERROR_NETWORK_ERROR);
            onExceptionEvent(e, iCheckApiException);
        }
        if (network != null) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Iterator<Map.Entry<String, String>> it = mapAddGeneralParams.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                if (!"face_detect_info".equals(next.getKey())) {
                    builderBuildUpon.appendQueryParameter(next.getKey(), next.getValue());
                    for (String str2 : BytedCertConstant.SENSITIVE_KEY_SETS) {
                        if (str2.equalsIgnoreCase(next.getKey())) {
                            it.remove();
                        }
                    }
                }
            }
            certResponse = convertToBDResponse(network.executePostFile(builderBuildUpon.build().toString(), map, mapAddGeneralParams, map3));
            netPerformanceEvent(certResponse, jCurrentTimeMillis, str);
            return certResponse;
        }
        throw new NullPointerException("network is null");
    }

    public CertResponse fetchGet(String str, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return fetchGetWithUrl(StringBuilderCache.release(sb), z, map, map2, map3);
    }

    public CertResponse fetchPost(String str, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UrlConstant.getBaseUrl());
        sb.append(str);
        return fetchPostWithUrl(StringBuilderCache.release(sb), z, map, map2, map3);
    }

    public CertResponse fetchGetWithUrl(String str, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) throws JSONException {
        CertResponse certResponse;
        Map<String, String> mapAddGeneralParams;
        INetWork network;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            mapAddGeneralParams = addGeneralParams(map2, z);
            network = getNetwork();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "fetchGetWithUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            int iCheckApiException = ErrorConstant.checkApiException(e);
            certResponse = new CertResponse(ErrorConstant.Client.ERROR_NETWORK_ERROR);
            onExceptionEvent(e, iCheckApiException);
        }
        if (network != null) {
            certResponse = convertToBDResponse(network.executeGet(str, map, mapAddGeneralParams, map3));
            netPerformanceEvent(certResponse, jCurrentTimeMillis, str);
            return certResponse;
        }
        throw new NullPointerException("network is null");
    }

    public CertResponse fetchPostWithUrl(String str, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) throws JSONException {
        CertResponse certResponse;
        Map<String, String> mapAddGeneralParams;
        INetWork network;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            mapAddGeneralParams = addGeneralParams(map2, z);
            network = getNetwork();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.BCNetworkUtils", "fetchPostWithUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            int iCheckApiException = ErrorConstant.checkApiException(e);
            certResponse = new CertResponse(ErrorConstant.Client.ERROR_NETWORK_ERROR);
            onExceptionEvent(e, iCheckApiException);
        }
        if (network != null) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry<String, String> entry : mapAddGeneralParams.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            certResponse = convertToBDResponse(network.executePost(builderBuildUpon.build().toString(), map, mapAddGeneralParams, map3));
            netPerformanceEvent(certResponse, jCurrentTimeMillis, str);
            return certResponse;
        }
        throw new NullPointerException("network is null");
    }
}
