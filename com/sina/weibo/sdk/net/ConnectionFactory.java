package com.sina.weibo.sdk.net;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes3.dex */
public class ConnectionFactory {
    /* renamed from: com_sina_weibo_sdk_net_ConnectionFactory_-962619510_java_net_URL_openConnection, reason: not valid java name */
    public static URLConnection m749x5e4fcb5f(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(-962619510);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    public static HttpURLConnection createConnect(String str, Context context) {
        Proxy proxy;
        HttpURLConnection httpURLConnection;
        if (!TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith("https://"))) {
            HttpURLConnection httpURLConnection2 = null;
            try {
                URL url = new URL(str);
                Pair<String, Integer> apn = NetStateManager.getAPN();
                if (apn != null) {
                    proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) apn.first, ((Integer) apn.second).intValue()));
                } else {
                    proxy = null;
                }
                if (str.startsWith("http://")) {
                    if (proxy == null) {
                        httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                    } else {
                        httpURLConnection = (HttpURLConnection) m749x5e4fcb5f(url, proxy);
                    }
                } else if (proxy == null) {
                    httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                } else {
                    httpURLConnection = (HttpURLConnection) m749x5e4fcb5f(url, proxy);
                }
                httpURLConnection2 = httpURLConnection;
            } catch (MalformedURLException | IOException unused) {
            }
            httpURLConnection2.setUseCaches(false);
            try {
                httpURLConnection2.setRequestMethod("POST");
            } catch (ProtocolException unused2) {
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Content-Type", "application/x-www-form-urlencoded");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Connection", "Keep-Alive");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Charset", "UTF-8");
            httpURLConnection2.setReadTimeout(20000);
            httpURLConnection2.setConnectTimeout(25000);
            return httpURLConnection2;
        }
        throw new RuntimeException("非法url请求");
    }
}
