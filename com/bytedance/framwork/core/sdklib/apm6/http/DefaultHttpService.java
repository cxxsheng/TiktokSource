package com.bytedance.framwork.core.sdklib.apm6.http;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.MonitorNetUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public class DefaultHttpService {
    public static String METHOD_POST = "POST";

    public static HttpResponse doPost(String str, byte[] bArr, Map<String, String> map) {
        return doRequest(str, bArr, METHOD_POST, map);
    }

    public static HttpResponse doRequest(String str, byte[] bArr, String str2, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
        byte[] byteArray;
        if (str2 != null) {
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                try {
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    if (map != null && !map.isEmpty()) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            if (entry != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    httpURLConnection.setDoOutput(TextUtils.equals(str2, METHOD_POST));
                    httpURLConnection.setRequestMethod(str2);
                    if (bArr != null && bArr.length > 0) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    }
                    int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                    if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                        try {
                            String contentEncoding = httpURLConnection.getContentEncoding();
                            if (!TextUtils.isEmpty(contentEncoding) && contentEncoding.equalsIgnoreCase("gzip")) {
                                GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                byteArray = MonitorNetUtil.toByteArray(gZIPInputStream);
                                gZIPInputStream.close();
                            } else {
                                byteArray = MonitorNetUtil.toByteArray(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            }
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            HashMap map2 = new HashMap();
                            for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                                String key = entry2.getKey();
                                List<String> value = entry2.getValue();
                                if (value != null && value.size() > 0) {
                                    map2.put(key, value.get(0));
                                }
                            }
                            HttpResponse httpResponse = new HttpResponse(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, map2, byteArray);
                            IOUtils.closeQuietly(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            try {
                                httpURLConnection.disconnect();
                                return httpResponse;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.ht.DefaultHttpService", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                return httpResponse;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.ht.DefaultHttpService", "dore", "java/lang/Throwable", ProfileManager.VERSION);
                                IOUtils.closeQuietly(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                        return null;
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.framwork.co.sdklib.apm6.ht.DefaultHttpService", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                        return null;
                                    }
                                }
                                return null;
                            } catch (Throwable th2) {
                                IOUtils.closeQuietly(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                        throw th2;
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.framwork.co.sdklib.apm6.ht.DefaultHttpService", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    HttpResponse httpResponse2 = new HttpResponse(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, null);
                    IOUtils.closeQuietly(null);
                    try {
                        httpURLConnection.disconnect();
                        return httpResponse2;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.framwork.co.sdklib.apm6.ht.DefaultHttpService", "dore", "java/lang/Exception", ProfileManager.VERSION);
                        return httpResponse2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
            }
        } else {
            throw new IllegalArgumentException("request method is not null");
        }
    }
}
