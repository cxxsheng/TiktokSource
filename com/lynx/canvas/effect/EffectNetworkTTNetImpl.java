package com.lynx.canvas.effect;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class EffectNetworkTTNetImpl implements IEffectNetWorker {
    public HashMap<String, String> commonParams;
    public HashMap<String, List<String>> panelWhiteUrlListMap;

    /* renamed from: com_lynx_canvas_effect_EffectNetworkTTNetImpl_-1417492439_com_bytedance_retrofit2_Retrofit$Builder_build, reason: not valid java name */
    public static Retrofit m737x8fcde495(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(-1417492439);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    public void setCommonParams(HashMap<String, String> map) {
        this.commonParams = map;
    }

    public void setPanelWhiteUrlListMap(HashMap<String, List<String>> map) {
        this.panelWhiteUrlListMap = map;
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
    public InputStream execute(EffectRequest effectRequest) {
        SsResponse<TypedInput> ssResponseExecute;
        HashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        InputStream inputStreamIn = null;
        try {
            Pair<String, String> url = parseUrl(effectRequest.getUrl(), linkedHashMap);
            String str = (String) url.first;
            String str2 = (String) url.second;
            boolean zIsUseCommonParams = effectRequest.isUseCommonParams();
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.httpExecutor(new SsHttpExecutor());
            builder.setEndpoint(str);
            builder.client(new Client.Provider() { // from class: com.lynx.canvas.effect.EffectNetworkTTNetImpl.1
                @Override // com.bytedance.retrofit2.client.Client.Provider
                public Client get() {
                    return new SsRetrofitClient();
                }
            });
            EffectNetworkAPI effectNetworkAPI = (EffectNetworkAPI) m737x8fcde495(builder).create(EffectNetworkAPI.class);
            if (zIsUseCommonParams) {
                addCommonParams(linkedHashMap, str2);
            }
            if ("POST".equals(effectRequest.getHttpMethod())) {
                ssResponseExecute = effectNetworkAPI.doPost(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, effectRequest.getParams()).execute();
            } else {
                ssResponseExecute = effectNetworkAPI.doGet(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap).execute();
            }
            if (ssResponseExecute.isSuccessful()) {
                inputStreamIn = ssResponseExecute.body().in();
                effectRequest.setContentLength(ssResponseExecute.body().length());
                return inputStreamIn;
            }
        } catch (IOException e) {
            effectRequest.setErrorMsg(e.getMessage());
            return inputStreamIn;
        } catch (Exception e2) {
            effectRequest.setErrorMsg(e2.getMessage());
        }
        return inputStreamIn;
    }

    private void addCommonParams(HashMap<String, String> map, String str) {
        HashMap<String, String> map2;
        if (map == null || map.size() == 0 || (map2 = this.commonParams) == null || map2.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = map.get("panel");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        HashMap<String, List<String>> map3 = this.panelWhiteUrlListMap;
        if (map3 != null && map3.size() != 0) {
            if (!this.panelWhiteUrlListMap.containsKey(str2)) {
                return;
            }
            List<String> list = this.panelWhiteUrlListMap.get(str2);
            if (list != null && !list.isEmpty()) {
                map.putAll(this.commonParams);
                return;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    map.putAll(this.commonParams);
                }
            }
            return;
        }
        map.putAll(this.commonParams);
    }

    private Pair<String, String> parseUrl(String str, Map<String, String> map) throws IOException {
        String encodedQuery;
        if (str != null && str.length() != 0) {
            try {
                Uri uri = Uri.parse(str);
                StringBuilder sb = new StringBuilder();
                String scheme = uri.getScheme();
                String host = uri.getHost();
                int port = uri.getPort();
                if (host != null) {
                    if (scheme != null) {
                        sb.append(scheme);
                        sb.append("://");
                    }
                    sb.append(host);
                    if (port > 0) {
                        sb.append(':');
                        sb.append(port);
                    }
                }
                String string = sb.toString();
                String encodedPath = uri.getEncodedPath();
                if (map != null && (encodedQuery = uri.getEncodedQuery()) != null) {
                    for (String str2 : encodedQuery.split("&")) {
                        int iIndexOf = str2.indexOf("=");
                        if (iIndexOf >= 0) {
                            map.put(URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8"), URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8"));
                        } else {
                            map.put(URLDecoder.decode(str2, "UTF-8"), "");
                        }
                    }
                }
                return new Pair<>(string, encodedPath);
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new IOException("parseUrl url is fail !!!");
            }
        }
        throw new IOException("parseUrl url is null !!!");
    }
}
