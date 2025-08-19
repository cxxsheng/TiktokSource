package com.bytedance.ttnet;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public interface ITTNetDepend {
    int checkHttpRequestException(Throwable th, String[] strArr);

    String executeGet(int i, String str);

    String getApiIHostPrefix();

    int getAppId();

    String getCdnHostSuffix();

    String[] getConfigServers();

    Context getContext();

    ArrayList<String> getCookieFlushPathList();

    Map<String, String> getHostReverseMap();

    String getHostSuffix();

    int getProviderInt(Context context, String str, int i);

    String getProviderString(Context context, String str, String str2);

    String getShareCookieMainDomain();

    Map<String, String> getTTNetServiceDomainMap();

    boolean isCronetPluginInstalled();

    boolean isPrivateApiAccessEnabled();

    void mobOnEvent(Context context, String str, String str2, JSONObject jSONObject);

    void monitorLogSend(String str, JSONObject jSONObject);

    void onAppConfigUpdated(Context context, JSONObject jSONObject);

    void onColdStartFinish();

    void onNetConfigUpdate(JSONObject jSONObject, boolean z);

    void onShareCookieConfigUpdated(String str);

    void saveMapToProvider(Context context, Map<String, ?> map);
}
