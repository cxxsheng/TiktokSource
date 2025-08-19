package com.bytedance.apm.net;

import X.C1249450iVg;
import X.C1285410jRg;
import X.C444200HNf;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.FileUploadUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IMultipartUploader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public class DefaultHttpServiceImpl implements IHttpService {
    public static String METHOD_GET = "GET";
    public static String METHOD_POST = "POST";

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public HttpResponse doGet(String str, Map<String, String> map) {
        return doRequest(str, null, METHOD_GET, map);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public IMultipartUploader buildMultipartUpload(String str, String str2, boolean z) {
        return new C444200HNf(str, str2, null, z);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public HttpResponse doPost(String str, byte[] bArr, Map<String, String> map) {
        return doRequest(str, bArr, METHOD_POST, map);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public HttpResponse uploadFiles(String str, List<File> list, Map<String, String> map) {
        return FileUploadUtils.uploadFiles(str, list, map);
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public IMultipartUploader buildMultipartUpload(String str, String str2, boolean z, Map<String, String> map) {
        return new C444200HNf(str, str2, map, z);
    }

    private HttpResponse doRequest(String str, byte[] bArr, String str2, Map<String, String> map) throws IOException {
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
                    if (TextUtils.equals(str2, METHOD_POST)) {
                        httpURLConnection.setDoOutput(true);
                    } else {
                        httpURLConnection.setDoOutput(false);
                    }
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
                                byteArray = toByteArray(gZIPInputStream);
                                gZIPInputStream.close();
                            } else {
                                byteArray = toByteArray(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            }
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            HashMap map2 = new HashMap();
                            for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                                List<String> value = entry2.getValue();
                                String key = entry2.getKey();
                                if (value != null && !ListUtils.isEmpty(value)) {
                                    map2.put(key, value.get(0));
                                }
                            }
                            HttpResponse httpResponse = new HttpResponse(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, map2, byteArray);
                            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                try {
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            try {
                                httpURLConnection.disconnect();
                                return httpResponse;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                return httpResponse;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("http request msg: ");
                                sb.append(th.getMessage());
                                sb.append(" ,stack: ");
                                sb.append(C1249450iVg.LIZ(10, th));
                                C1285410jRg.LIZIZ("apm_debug", StringBuilderCache.release(sb));
                                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                    try {
                                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                        return null;
                                    } catch (Exception e4) {
                                        CatcherTrace.reportThrowable(e4, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                        return null;
                                    }
                                }
                                return null;
                            } catch (Throwable th2) {
                                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                    try {
                                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                    } catch (Exception e5) {
                                        CatcherTrace.reportThrowable(e5, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                        throw th2;
                                    } catch (Exception e6) {
                                        CatcherTrace.reportThrowable(e6, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    HttpResponse httpResponse2 = new HttpResponse(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, null);
                    try {
                        httpURLConnection.disconnect();
                        return httpResponse2;
                    } catch (Exception e7) {
                        CatcherTrace.reportThrowable(e7, "c.b.apm.ne.DefaultHttpServiceImpl", "dore", "java/lang/Exception", ProfileManager.VERSION);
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
