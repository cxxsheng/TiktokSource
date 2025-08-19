package com.relax.embedding.net;

import com.GlobalProxyLancet;
import com.relax.embedding.ReflectionRegistry;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class NetworkLoader {
    public static void request(long j, String str, String str2, String str3, Map<String, String> map, NetworkCallback networkCallback) throws JSONException, IOException {
        if (ReflectionRegistry.hasHostFunction("NetworkLoader")) {
            requestByHost(j, str, str2, str3, map, networkCallback);
        } else {
            requestDefault(j, str, str2, str3, map, networkCallback);
        }
    }

    public static void request(long j, String str, String str2, String str3, Map<String, String> map, long j2) throws JSONException, IOException {
        request(j, str, str2, str3, map, new NetworkCallback(j2, j));
    }

    public static boolean requestByHost(long j, String str, String str2, String str3, Map<String, String> map, NetworkCallback networkCallback) {
        try {
            ReflectionRegistry.invokeMethod("NetworkLoader", "request", Long.valueOf(j), str, str2, str3, map, networkCallback);
            return true;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void requestDefault(long j, String str, String str2, String str3, Map<String, String> map, NetworkCallback networkCallback) throws JSONException, IOException {
        StringBuilder sb = new StringBuilder();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
            httpURLConnection.setRequestMethod(str2.toUpperCase());
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                }
            }
            if (str3 != null && !str3.isEmpty() && (str2.equalsIgnoreCase("POST") || str2.equalsIgnoreCase("PUT"))) {
                httpURLConnection.setDoOutput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    byte[] bytes = str3.getBytes("utf-8");
                    outputStream.write(bytes, 0, bytes.length);
                    outputStream.close();
                } finally {
                }
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection), "utf-8"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line.trim());
                    } else {
                        bufferedReader.close();
                        networkCallback.onSucceeded(sb.toString().getBytes());
                        httpURLConnection.disconnect();
                        return;
                    }
                } finally {
                }
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            networkCallback.onFailed(e.getMessage());
        }
    }
}
