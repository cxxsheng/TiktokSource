package com.ss.videoarch.strategy.network;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.network.LSSDKConfig;
import com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class VeLSNetworkManagerImpl {
    public static String TAG = "VeLSSettingsManager";
    public HttpApi mHttpApi;

    public static class Inner {
        public static final VeLSNetworkManagerImpl instance = new VeLSNetworkManagerImpl();
    }

    private native void nativeNotifyNetworkChange(int i);

    public static VeLSNetworkManagerImpl getInstance() {
        return Inner.instance;
    }

    public void notifyNetworkChange() {
        nativeNotifyNetworkChange(getNetworkType());
    }

    public int getNetworkType() {
        return NetworkMonitorLoader.inst().getNetworkType();
    }

    public void init(LSSDKConfig lSSDKConfig) {
        this.mHttpApi = new HttpApi(lSSDKConfig);
    }

    public String SendRequest(String str) {
        return sendRequestByGet(str);
    }

    private String sendRequestByGet(String str) {
        try {
            return new LSSDKConfig.DefaultHttpExecutor().executeGet(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.VeLSNetworkManagerImpl", "sendRequestByGet", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public JSONObject sendDnsRequestByHosts(List<String> list) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Enabled", true);
            JSONArray jSONArray = new JSONArray();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    jSONArray.put(str);
                }
            }
            jSONObject.put("DomainNames", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("HTTPDNSRequest", jSONObject);
            return this.mHttpApi.postJson("/api/neptune/v3/sdk/PackLiveSDK", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.VeLSNetworkManagerImpl", "sendDnsRequestByHosts", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public String SendRequest(String str, String str2) {
        return sendRequestByPost(str, str2);
    }

    private String sendRequestByPost(String str, String str2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (this.mHttpApi == null) {
            return "";
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mHttpApi.postJson(str, new JSONObject(str2)));
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.VeLSNetworkManagerImpl", "sendRequestByPost", "java/lang/Exception", ProfileManager.VERSION);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }

    public String SendRequestWithNodeInfo(String str, String str2, boolean z, boolean z2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = null;
        }
        String strAddNodeOptimizerRequestBody = DnsOptimizer.inst().addNodeOptimizerRequestBody(z, z2, str3);
        if (!TextUtils.isEmpty(strAddNodeOptimizerRequestBody)) {
            String strSubstring = str2.substring(0, str2.length() - 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(strAddNodeOptimizerRequestBody);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append("}");
            str2 = StringBuilderCache.release(sb3);
        }
        return sendRequestByPost(str, str2);
    }
}
