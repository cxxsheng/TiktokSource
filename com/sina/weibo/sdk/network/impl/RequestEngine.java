package com.sina.weibo.sdk.network.impl;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.net.NetStateManager;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.network.base.RequestBodyHelper;
import com.sina.weibo.sdk.network.base.UriUtils;
import com.sina.weibo.sdk.network.base.WbResponse;
import com.sina.weibo.sdk.network.base.WbResponseBody;
import com.sina.weibo.sdk.network.exception.RequestException;
import com.sina.weibo.sdk.utils.LogUtil;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class RequestEngine {
    public static URLConnection com_sina_weibo_sdk_network_impl_RequestEngine_231272516_java_net_URL_openConnection(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(231272516);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    public static WbResponse request(IRequestParam iRequestParam) throws RequestException, JSONException, IOException {
        Proxy proxy;
        HttpURLConnection httpURLConnection;
        String url = iRequestParam.getUrl();
        if (!TextUtils.isEmpty(url) && (url.startsWith("http") || url.startsWith("https"))) {
            String strBuildCompleteUri = UriUtils.buildCompleteUri(url, iRequestParam.getGetBundle());
            Pair<String, Integer> apn = NetStateManager.getAPN();
            if (apn != null) {
                proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) apn.first, ((Integer) apn.second).intValue()));
            } else {
                proxy = null;
            }
            try {
                URL url2 = new URL(strBuildCompleteUri);
                if ("https".startsWith(strBuildCompleteUri)) {
                    if (proxy == null) {
                        httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url2);
                    } else {
                        httpURLConnection = (HttpURLConnection) com_sina_weibo_sdk_network_impl_RequestEngine_231272516_java_net_URL_openConnection(url2, proxy);
                    }
                } else if (proxy == null) {
                    httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url2);
                } else {
                    httpURLConnection = (HttpURLConnection) com_sina_weibo_sdk_network_impl_RequestEngine_231272516_java_net_URL_openConnection(url2, proxy);
                }
                setRequestHeader(httpURLConnection, iRequestParam.getHeader());
                Bundle bundle = new Bundle();
                String boundry = RequestBodyHelper.getBoundry();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("------------");
                sb.append(boundry);
                String strRelease = StringBuilderCache.release(sb);
                if (iRequestParam.getMethod() == IRequestParam.RequestType.POST) {
                    httpURLConnection.setRequestMethod("POST");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "Keep-Alive");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Charset", "UTF-8");
                    httpURLConnection.setUseCaches(false);
                    if (iRequestParam.getPostBundle().getByteArray("body_byte_array") != null) {
                        bundle.putString("Content-Type", "application/octet-stream");
                    } else if (RequestBodyHelper.isMultipartRequest(iRequestParam)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("multipart/form-data;boundary=");
                        sb2.append(strRelease);
                        bundle.putString("Content-Type", StringBuilderCache.release(sb2));
                    } else {
                        bundle.putString("Content-Type", "application/x-www-form-urlencoded");
                    }
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                } else if (iRequestParam.getMethod() == IRequestParam.RequestType.GET) {
                    httpURLConnection.setRequestMethod("GET");
                } else if (iRequestParam.getMethod() == IRequestParam.RequestType.PATCH) {
                    httpURLConnection.setRequestMethod("PATCH");
                }
                httpURLConnection.setReadTimeout(iRequestParam.getResponseTimeout());
                httpURLConnection.setConnectTimeout(iRequestParam.getRequestTimeout());
                setRequestHeader(httpURLConnection, bundle);
                httpURLConnection.connect();
                if (iRequestParam.getMethod() != IRequestParam.RequestType.GET) {
                    RequestBodyHelper.fillRequestBody(iRequestParam, httpURLConnection, strRelease);
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                    return new WbResponse(new WbResponseBody(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection), httpURLConnection.getContentLength()));
                }
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 302 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 301) {
                    WbResponseBody wbResponseBody = new WbResponseBody(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection), httpURLConnection.getContentLength());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("服务器异常");
                    sb3.append(wbResponseBody.string());
                    throw new RequestException(StringBuilderCache.release(sb3));
                }
                iRequestParam.setUrl(httpURLConnection.getHeaderField("Location"));
                return request(iRequestParam);
            } catch (MalformedURLException e) {
                LogUtil.v("weibosdk", e.toString());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("请求异常");
                sb4.append(e.toString());
                throw new RequestException(StringBuilderCache.release(sb4));
            } catch (IOException e2) {
                LogUtil.v("weibosdk", e2.toString());
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("请求异常");
                sb5.append(e2.toString());
                throw new RequestException(StringBuilderCache.release(sb5));
            }
        }
        throw new RequestException("非法的请求地址");
    }

    public static void setRequestHeader(HttpURLConnection httpURLConnection, Bundle bundle) throws JSONException {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str, String.valueOf(bundle.get(str)));
        }
    }
}
