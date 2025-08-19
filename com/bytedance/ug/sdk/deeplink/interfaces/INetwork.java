package com.bytedance.ug.sdk.deeplink.interfaces;

import X.C0HN2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes3.dex */
public interface INetwork {
    public static final INetwork DEFAULT = new INetwork() { // from class: X.0HN1
        @Override // com.bytedance.ug.sdk.deeplink.interfaces.INetwork
        public final void fetchScheme(String str, String str2, int i, C0HN2 c0hn2) {
        }

        @Override // com.bytedance.ug.sdk.deeplink.interfaces.INetwork
        public final String get(String str, Map<String, String> map, boolean z, long j) throws IOException {
            URL url;
            try {
                url = new URL(str);
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.int137.INetwork$1", "g", "java/net/MalformedURLException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                url = null;
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setRequestMethod("GET");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                    }
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read();
                        if (i != -1) {
                            byteArrayOutputStream.write(i);
                        } else {
                            return byteArrayOutputStream.toString();
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.dee.int137.INetwork$1", "g", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            return null;
        }

        @Override // com.bytedance.ug.sdk.deeplink.interfaces.INetwork
        public final String post(String str, Map<String, String> map, byte[] bArr, long j, boolean z, String str2, boolean z2) throws IOException {
            URL url;
            try {
                url = new URL(str);
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.int137.INetwork$1", "po", "java/net/MalformedURLException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                url = null;
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                    }
                }
                if (j > 0) {
                    httpURLConnection.setConnectTimeout((int) j);
                }
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", str2);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.connect();
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read();
                        if (i != -1) {
                            byteArrayOutputStream.write(i);
                        } else {
                            return byteArrayOutputStream.toString();
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.dee.int137.INetwork$1", "po", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            return null;
        }
    };

    void fetchScheme(String str, String str2, int i, C0HN2 c0hn2);

    String get(String str, Map<String, String> map, boolean z, long j);

    String post(String str, Map<String, String> map, byte[] bArr, long j, boolean z, String str2, boolean z2);
}
