package com.bytedance.bdlocation.network;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.request.RequestUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class NetworkRequestManager {
    public static String getBaseUrl() {
        String baseUrl = BDLocationConfig.getBaseUrl();
        if (!TextUtils.isEmpty(baseUrl)) {
            return baseUrl;
        }
        Logger.e("需要初始化时设置业务自身域名:BDLocationConfig.setBaseUrl(\"xxxx\")");
        return "";
    }

    public static String get(String str, Map<String, String> map, int i) {
        Map<String, String> linkedHashMap = map;
        try {
            if (!BDLocationConfig.getNetworkSignatureMode().isEmpty()) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkedHashMap.put("loc_aqua_ab", BDLocationConfig.getNetworkSignatureMode());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkRequest get Path:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
            String strBody = ((INetworkApiInner) RetrofitUtils.createSsService(getBaseUrl(), INetworkApiInner.class)).doGet(true, -1, str, linkedHashMap, RequestUtil.headerList(null, i), null).execute().body();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NetworkRequestManager post networkResponse:");
            sb2.append(strBody);
            Logger.i(StringBuilderCache.release(sb2));
            return strBody;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.NetworkRequestManager", "g", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NetworkRequestManager get exception:");
            sb3.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb3));
            return "";
        }
    }

    public static String postJson(String str, TypedString typedString, Map<String, String> map) {
        String strBody;
        if (!BDLocationConfig.isPrivacyConfirmed()) {
            Logger.i("The upload of data is allowed after user confirmed the privacy!");
            return "";
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkRequest post Path:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
            ICustomNetworkApi networkApi = BDLocationConfig.getNetworkApi();
            if (networkApi != null) {
                strBody = networkApi.doPostJson(getBaseUrl(), str, map, typedString, RequestUtil.overseaHeaderList(null), true);
            } else {
                strBody = ((INetworkApi) RetrofitUtils.createSsService(getBaseUrl(), INetworkApi.class)).postBody(-1, str, map, typedString, RequestUtil.overseaHeaderList(null)).execute().body();
            }
            Logger.i("NetworkRequestManager post intervalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--networkResponse:" + strBody);
            return strBody;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.NetworkRequestManager", "poj", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NetworkRequestManager post exception:");
            sb2.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static String post(String str, Map<String, String> map, Map<String, String> map2, int i) {
        SsResponse<String> ssResponseExecute;
        Map<String, String> linkedHashMap = map2;
        if (!BDLocationConfig.isPrivacyConfirmed()) {
            Logger.i("The upload of data is allowed after user confirmed the privacy!");
            return "";
        }
        try {
            if (!BDLocationConfig.getNetworkSignatureMode().isEmpty()) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkedHashMap.put("loc_aqua_ab", BDLocationConfig.getNetworkSignatureMode());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkRequest post Path:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
            ICustomNetworkApi networkApi = BDLocationConfig.getNetworkApi();
            if (networkApi != null) {
                ssResponseExecute = networkApi.doPost(getBaseUrl(), str, linkedHashMap, map, RequestUtil.headerList(null, i), true);
            } else {
                ssResponseExecute = ((INetworkApiInner) RetrofitUtils.createSsService(getBaseUrl(), INetworkApiInner.class)).doPost(-1, str, linkedHashMap, map, RequestUtil.headerList(null, i), null, true).execute();
            }
            if (ssResponseExecute == null) {
                return "";
            }
            String strBody = ssResponseExecute.body();
            Logger.i("NetworkRequestManager post intervalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--networkResponse:" + strBody);
            return strBody;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.NetworkRequestManager", "po", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NetworkRequestManager post exception:");
            sb2.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static SsResponse<String> submitPost(String str, Map<String, String> map, Map<String, String> map2, int i, String str2) {
        SsResponse<String> ssResponseExecute;
        Map<String, String> linkedHashMap = map2;
        if (!BDLocationConfig.isPrivacyConfirmed()) {
            Logger.i("The upload of data is allowed after user confirmed the privacy!");
            return null;
        }
        try {
            boolean zIsBackground = LocationUtil.isBackground();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!BDLocationConfig.getNetworkSignatureMode().isEmpty()) {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkedHashMap.put("loc_aqua_ab", BDLocationConfig.getNetworkSignatureMode());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkRequest post Path:");
            sb.append(str);
            Logger.i(StringBuilderCache.release(sb));
            ICustomNetworkApi networkApi = BDLocationConfig.getNetworkApi();
            if (networkApi != null) {
                ssResponseExecute = networkApi.doPost(getBaseUrl(), str, linkedHashMap, map, RequestUtil.headerList(null, i), true);
            } else {
                ssResponseExecute = ((INetworkApiInner) RetrofitUtils.createSsService(getBaseUrl(), INetworkApiInner.class)).doPost(-1, str, linkedHashMap, map, RequestUtil.headerList(null, i), null, true).execute();
            }
            if (ssResponseExecute == null) {
                LocationMonitor.doSubmitSource(SystemClock.elapsedRealtime() - jElapsedRealtime, -2, "response is null", zIsBackground, str2);
                return null;
            }
            LocationMonitor.doSubmitSource(SystemClock.elapsedRealtime() - jElapsedRealtime, 0, "response is not null", zIsBackground, str2);
            Logger.i("NetworkRequestManager post intervalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return ssResponseExecute;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.NetworkRequestManager", "submitPost", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NetworkRequestManager post exception:");
            sb2.append(e.getMessage());
            Logger.e(StringBuilderCache.release(sb2));
            return null;
        }
    }
}
