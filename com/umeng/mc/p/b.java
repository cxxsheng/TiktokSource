package com.umeng.mc.p;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.umeng.message.common.UPushHelper;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes3.dex */
public class b {
    public Pair<Integer, byte[]> a(String str, Map<String, String> map, byte[] bArr) {
        OutputStream outputStream;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream;
        try {
            String strC = com.umeng.message.a.a().c();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setConnectTimeout(60000);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, key, value);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "Content-Type", "application/octet-stream");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "Content-Encoding", "xgzip");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "appkey", strC);
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.setDoOutput(true);
            try {
                outputStream = httpURLConnection.getOutputStream();
            } catch (Throwable th) {
                th = th;
                outputStream = null;
            }
            try {
                outputStream.write(bArr);
                UPushHelper.safeClose(outputStream);
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 400) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                } else {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection);
                }
                byteArrayOutputStream.reset();
                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream != null) {
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        try {
                            int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i);
                        } finally {
                            UPushHelper.safeClose(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream);
                        }
                    }
                    UPushHelper.safeClose(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream);
                }
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused) {
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                    String headerField = httpURLConnection.getHeaderField("Content-Encoding");
                    if (!TextUtils.isEmpty(headerField) && !TextUtils.equals("xgzip", headerField)) {
                        if (TextUtils.equals("xor", headerField)) {
                            f.a(byteArray, strC.getBytes());
                        } else if (TextUtils.equals("gzip", headerField)) {
                            byteArrayOutputStream.reset();
                            f.b(byteArray, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                    } else {
                        f.a(byteArray, strC.getBytes());
                        byteArrayOutputStream.reset();
                        f.b(byteArray, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                }
                return new Pair<>(Integer.valueOf(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode), byteArray);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable unused2) {
            return new Pair<>(-1, bArr);
        }
    }
}
