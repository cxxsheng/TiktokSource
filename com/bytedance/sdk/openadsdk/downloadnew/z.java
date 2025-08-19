package com.bytedance.sdk.openadsdk.downloadnew;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public class z {
    public static Map<String, String> yv(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i = 0; i < size; i++) {
            map.put(httpURLConnection.getHeaderFieldKey(i), httpURLConnection.getHeaderField(i));
        }
        return map;
    }

    public static yv yv(String str, List<HttpHeader> list) {
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode;
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (HttpHeader httpHeader : list) {
                map.put(httpHeader.getName(), httpHeader.getValue());
            }
        }
        HttpURLConnection httpURLConnectionYv = yv(str, map);
        if (httpURLConnectionYv == null || (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionYv)) < 200 || iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 300) {
            return null;
        }
        Map<String, String> mapYv = yv(httpURLConnectionYv);
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionYv);
        String contentEncoding = httpURLConnectionYv.getContentEncoding();
        if (!TextUtils.isEmpty(contentEncoding) && contentEncoding.contains("gzip")) {
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = new GZIPInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
        }
        return new yv(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream, mapYv, iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, httpURLConnectionYv);
    }

    public static HttpURLConnection yv(String str, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        } catch (Exception e) {
            e = e;
        }
        try {
            httpURLConnection.setInstanceFollowRedirects(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "accept", "*/*");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "connection", "Keep-Alive");
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                }
            }
            httpURLConnection.connect();
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
            if ((iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 200 || iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 300) && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 300 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 400) {
                return yv(httpURLConnection.getHeaderField("Location"), map);
            }
            return httpURLConnection;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.downloadnew.z", "yv", "java/lang/Exception", ProfileManager.VERSION);
            return httpURLConnection2;
        }
    }

    public static class yv {
        public HttpURLConnection b;
        public Map<String, String> fo;
        public InputStream yv;
        public int z;

        public yv(InputStream inputStream, Map<String, String> map, int i, HttpURLConnection httpURLConnection) {
            this.yv = inputStream;
            this.fo = map;
            this.z = i;
            this.b = httpURLConnection;
        }
    }
}
