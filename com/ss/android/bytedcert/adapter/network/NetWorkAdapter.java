package com.ss.android.bytedcert.adapter.network;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.cert.manager.ablity.INetWork;
import com.ss.android.cert.manager.constants.UrlConstant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class NetWorkAdapter implements INetWork {
    @Override // com.ss.android.cert.manager.ablity.INetWork
    public int checkResponseException(Throwable th) {
        if (th instanceof HttpResponseException) {
            return 105;
        }
        if (th instanceof NetworkNotAvailabeException) {
            return -106;
        }
        return 0;
    }

    @Override // com.ss.android.cert.manager.ablity.INetWork
    public int getExceptionStatusCode(Throwable th) {
        if (th instanceof HttpResponseException) {
            return ((HttpResponseException) th).getStatusCode();
        }
        if (th instanceof CronetIOException) {
            return ((CronetIOException) th).getStatusCode();
        }
        return 0;
    }

    public static RequestContext LIZ(Map map) {
        RequestContext requestContext = new RequestContext();
        if (map != null) {
            if (map.containsKey("timeout_connect")) {
                requestContext.timeout_connect = ((Long) map.get("timeout_connect")).longValue();
            }
            if (map.containsKey("timeout_read")) {
                requestContext.timeout_read = ((Long) map.get("timeout_read")).longValue();
            }
            if (map.containsKey("timeout_write")) {
                requestContext.timeout_write = ((Long) map.get("timeout_write")).longValue();
            }
        }
        return requestContext;
    }

    @Override // com.ss.android.cert.manager.ablity.INetWork
    public String executeGet(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        SsResponse<String> ssResponseExecute;
        Call<String> callDoGet = NetWorkUtils.LIZIZ(str).doGet(true, str, map2, NetWorkUtils.LIZ(map), LIZ(map3));
        if (callDoGet != null && (ssResponseExecute = callDoGet.execute()) != null) {
            return ssResponseExecute.body();
        }
        return "request error";
    }

    @Override // com.ss.android.cert.manager.ablity.INetWork
    public String executePost(String str, Map<String, String> map, String str2, Map<String, Object> map2) {
        SsResponse<String> ssResponseExecute;
        Call<String> callPostBody = NetWorkUtils.LIZIZ(str).postBody(true, str, NetWorkUtils.LIZ(map), new TypedString(str2), LIZ(map2));
        if (callPostBody != null && (ssResponseExecute = callPostBody.execute()) != null) {
            return ssResponseExecute.body();
        }
        return "request error";
    }

    @Override // com.ss.android.cert.manager.ablity.INetWork
    public String executePost(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        SsResponse<String> ssResponseExecute;
        Call<String> callDoPost = NetWorkUtils.LIZIZ(str).doPost(true, str, NetWorkUtils.LIZ(map), map2, LIZ(map3));
        if (callDoPost != null && (ssResponseExecute = callDoPost.execute()) != null) {
            return ssResponseExecute.body();
        }
        return "request error";
    }

    @Override // com.ss.android.cert.manager.ablity.INetWork
    public String executePostFile(String str, Map<String, String> map, Map<String, String> map2, Map<String, Pair<String, byte[]>> map3) {
        SsResponse<String> ssResponseExecute;
        HashMap map4 = new HashMap();
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                map4.put(key, new TypedString(value));
            }
        }
        if (map3 != null && map3.size() != 0) {
            for (Map.Entry<String, Pair<String, byte[]>> entry2 : map3.entrySet()) {
                String key2 = entry2.getKey();
                Pair<String, byte[]> value2 = entry2.getValue();
                if (!TextUtils.isEmpty(key2) && value2 != null) {
                    String str2 = (String) value2.first;
                    byte[] bArr = (byte[]) value2.second;
                    if (!TextUtils.isEmpty(str2) && bArr != null) {
                        map4.put(key2, new TypedByteArray("application/octet-stream", bArr, str2));
                    }
                }
            }
        }
        Call<String> callPostMultiPart = ((NetService) RetrofitUtils.createSsService(UrlConstant.getBaseUrl(), NetService.class)).postMultiPart(true, -1, str, null, map4, NetWorkUtils.LIZ(map));
        if (callPostMultiPart != null && (ssResponseExecute = callPostMultiPart.execute()) != null) {
            return ssResponseExecute.body();
        }
        return "request error";
    }
}
