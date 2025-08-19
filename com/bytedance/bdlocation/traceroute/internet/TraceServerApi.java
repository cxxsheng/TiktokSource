package com.bytedance.bdlocation.traceroute.internet;

import O.O;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.ICustomNetworkApi;
import com.bytedance.bdlocation.traceroute.BDTraceRouterHelper;
import com.bytedance.bdlocation.traceroute.cache.TraceRouterCache;
import com.bytedance.bdlocation.traceroute.response.TraceRouterResp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TraceServerApi {
    public static String fetchConfig() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        SsResponse<String> ssResponseDoPost = doPost("/location/config/", linkedHashMap, linkedHashMap2, getHeaderList(), "fetchConfig info success", "fetchConfig info failed");
        if (ssResponseDoPost != null) {
            String strBody = ssResponseDoPost.body();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doPost:");
            sb.append(strBody);
            Logger.i(StringBuilderCache.release(sb));
            return strBody;
        }
        return "";
    }

    public static List<Header> getHeaderList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Header("Content-Type", "application/json"));
        arrayList.add(new Header("Encode-Type", ProfileManager.VERSION));
        if (BDTraceRouterHelper.getInstance().useBoe()) {
            arrayList.add(new Header("x-use-boe", ProfileManager.VERSION));
        }
        return arrayList;
    }

    public static List<Header> getRequestHeader() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Header("Content-Type", "application/json"));
        if (BDTraceRouterHelper.getInstance().useBoe()) {
            arrayList.add(new Header("x-use-boe", ProfileManager.VERSION));
        }
        return arrayList;
    }

    public static void setTraceRouterCache(Context context) {
        TraceRouterCache.getInstance(context).setLongValue("trace_router_interval", System.currentTimeMillis() / 1000);
        Logger.i("setTraceRouterCache success");
    }

    public static String packFingerprint(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes("utf-8");
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (bytes[i] ^ (-99));
            }
            return Base64.encodeToString(bytes, 10);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.internet.TraceServerApi", "packFingerprint", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e(O.C("packFingerprint exception:", e.getMessage()));
            return null;
        }
    }

    public static String upload(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadOuter");
        sb.append(str);
        Logger.i(StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("traceroute_info", new JSONObject(str).optJSONArray("tracerouteInfo"));
            TypedString typedString = new TypedString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sdk_version", "2.17.6-rc.46.1-bugfix");
            return outerSubmitResult("/location/region/", linkedHashMap, typedString, getHeaderList());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.internet.TraceServerApi", "up", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadOuter Exception");
            sb2.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static void uploadTraceRouterInfo(Context context, String str) throws JSONException {
        if (!BDTraceRouterHelper.getInstance().isPrivacyConfirmed()) {
            Logger.i("The upload of data is allowed after user confirmed the privacy!");
        } else if (str == null) {
            Logger.i("The upload of reportInfo data is null!");
        } else {
            setTraceRouterCache(context, upload(str), SystemClock.elapsedRealtime());
        }
    }

    public static void setTraceRouterCache(Context context, String str, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOuterTraceRouterCache upload result:");
        sb.append(str);
        Logger.d(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            TraceRouterResp traceRouterResp = (TraceRouterResp) new Gson().fromJson(str, TraceRouterResp.class);
            if (traceRouterResp != null) {
                LocationMonitor.uploadTraceroute(SystemClock.elapsedRealtime() - j, traceRouterResp.resultStatus, traceRouterResp.resultCode, traceRouterResp.resultMsg);
                if (traceRouterResp.resultStatus == 0) {
                    setTraceRouterCache(context);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.internet.TraceServerApi", "setTraceRouterCache", "java/lang/Exception", ProfileManager.VERSION);
            LocationMonitor.uploadTraceroute(SystemClock.elapsedRealtime() - j, 1, -1, e.getMessage());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setOuterTraceRouterCache exception:");
            sb2.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb2));
        }
    }

    public static String outerSubmitResult(String str, Map<String, String> map, TypedString typedString, List<Header> list) {
        String baseUrl = BDTraceRouterHelper.getInstance().getBaseUrl();
        try {
            ICustomNetworkApi networkApi = BDTraceRouterHelper.getInstance().getNetworkApi();
            if (networkApi != null) {
                return networkApi.doPostJson(baseUrl, str, map, typedString, getRequestHeader(), true);
            }
            Logger.i("outerSubmitResult");
            String strBody = ((INetworkApi) RetrofitUtils.createSsService(baseUrl, INetworkApi.class)).postBody(-1, str, map, typedString, list).execute().body();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("outerSubmitResult:");
            sb.append(strBody);
            Logger.i(StringBuilderCache.release(sb));
            return strBody;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.internet.TraceServerApi", "outerSubmitResult", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("outerSubmitResult exception:");
            sb2.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static SsResponse<String> doPost(String str, Map<String, String> map, Map<String, String> map2, List<Header> list, String str2, String str3) {
        try {
            Logger.i("TraceServerApi doPost");
            String baseUrl = BDTraceRouterHelper.getInstance().getBaseUrl();
            ICustomNetworkApi networkApi = BDTraceRouterHelper.getInstance().getNetworkApi();
            if (networkApi != null) {
                return networkApi.doPost(baseUrl, str, map2, map, list, true);
            }
            return ((INetworkApiCopy) RetrofitUtils.createSsService(baseUrl, INetworkApiCopy.class)).doPost(-1, str, map2, map, list, null, true).execute();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.internet.TraceServerApi", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TraceServerApi doPost");
            sb.append(e);
            Logger.e(StringBuilderCache.release(sb));
            return null;
        }
    }
}
