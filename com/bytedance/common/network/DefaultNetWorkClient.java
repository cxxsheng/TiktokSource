package com.bytedance.common.network;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class DefaultNetWorkClient extends NetworkClient {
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

    public static Pair<String, String> parseContentType(String str) {
        String baseType;
        String parameter = null;
        if (str == null) {
            return null;
        }
        try {
            MimeType mimeType = new MimeType(str);
            baseType = mimeType.getBaseType();
            try {
                parameter = mimeType.getParameter("charset");
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.com.n.DefaultNetWorkClient", "parseContentType", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return new Pair<>(baseType, parameter);
            }
        } catch (Throwable th2) {
            th = th2;
            baseType = null;
        }
        return new Pair<>(baseType, parameter);
    }

    public static String getRequest(String str, Map<String, String> map) {
        if (TextUtils.isDigitsOnly(str)) {
            return null;
        }
        return excuteRequest(str, null, map, "GET", false);
    }

    @Override // com.bytedance.common.utility.NetworkClient
    public String get(String str, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException {
        try {
            return getRequest(str, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.n.DefaultNetWorkClient", "g", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof HttpResponseException) {
                throw new CommonHttpException(th.getStatusCode(), th.getMessage());
            }
            throw new CommonHttpException(0, th.getMessage());
        }
    }

    @Override // com.bytedance.common.utility.NetworkClient
    public String post(String str, byte[] bArr, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException {
        try {
            return excuteRequest(str, bArr, map, "POST", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.n.DefaultNetWorkClient", "po", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof HttpResponseException) {
                throw new CommonHttpException(th.getStatusCode(), th.getMessage());
            }
            throw new CommonHttpException(0, th.getMessage());
        }
    }

    @Override // com.bytedance.common.utility.NetworkClient
    public String post(String str, List<Pair<String, String>> list, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException, UnsupportedEncodingException {
        try {
            StringBuilder sb = new StringBuilder("");
            for (int i = 0; i < list.size(); i++) {
                Pair<String, String> pair = list.get(i);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) pair.first);
                sb2.append("=");
                sb2.append(URLEncoder.encode((String) pair.second, "UTF-8"));
                sb.append(StringBuilderCache.release(sb2));
                if (i < list.size() - 1) {
                    sb.append("&");
                }
            }
            byte[] bytes = sb.toString().getBytes("UTF-8");
            HashMap map2 = new HashMap();
            reqContext.addCommonParams = true;
            return post(str, bytes, map2, reqContext);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.n.DefaultNetWorkClient", "po", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new CommonHttpException(0, e.getMessage());
        }
    }

    public static String excuteRequest(final String str, byte[] bArr, Map<String, String> map, String str2, boolean z) {
        final HttpURLConnection httpURLConnection;
        String str3;
        int i;
        Object obj;
        HttpURLConnection httpURLConnection2 = null;
        try {
            ToolUtils.LIZJ(str, new HashMap());
            httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod(str2);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Encoding", "gzip");
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!entry.getKey().isEmpty() && !entry.getValue().isEmpty()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                    }
                }
            }
            if (z) {
                httpURLConnection.setDoOutput(true);
            } else {
                httpURLConnection.setDoOutput(false);
            }
            if (str2 != null) {
                if (bArr != null && bArr.length > 0) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                    boolean zEquals = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"));
                    String headerField = httpURLConnection.getHeaderField("Content-Type");
                    boolean zTestIsSSBinary = StreamParser.testIsSSBinary(headerField);
                    Pair<String, String> contentType = parseContentType(headerField);
                    if (contentType != null && (obj = contentType.second) != null && Charset.isSupported((String) obj)) {
                        str3 = (String) contentType.second;
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = "UTF-8";
                    }
                    int[] iArr = {0};
                    byte[] bArrResponse2buf = StreamParser.response2buf(zEquals, -1, inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream, iArr, new RequestHandler() { // from class: com.bytedance.common.network.DefaultNetWorkClient.1
                        @Override // com.bytedance.common.network.RequestHandler
                        public URI getURI() {
                            return URI.create(str);
                        }

                        @Override // com.bytedance.common.network.RequestHandler
                        public void abort() {
                            try {
                                HttpURLConnection httpURLConnection3 = httpURLConnection;
                                if (httpURLConnection3 != null) {
                                    httpURLConnection3.disconnect();
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.com.n.DefaultNetWorkClient$1", "abort", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    });
                    if (bArrResponse2buf != null && (i = iArr[0]) > 0 && i <= bArrResponse2buf.length) {
                        if (zTestIsSSBinary) {
                            StreamParser.decodeSSBinary(bArrResponse2buf, i);
                        }
                        String str4 = new String(bArrResponse2buf, 0, iArr[0], str3);
                        try {
                            httpURLConnection.disconnect();
                            return str4;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.n.DefaultNetWorkClient", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                            return str4;
                        }
                    }
                    try {
                        httpURLConnection.disconnect();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.com.n.DefaultNetWorkClient", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                throw new HttpResponseException(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, httpURLConnection.getResponseMessage());
            }
            throw new IllegalArgumentException("request method is not null");
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            try {
                CatcherTrace.reportThrowable(th, "c.b.com.n.DefaultNetWorkClient", "excuteRequest", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            } catch (Throwable th3) {
                if (httpURLConnection2 != null) {
                    try {
                        httpURLConnection2.disconnect();
                        throw th3;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.com.n.DefaultNetWorkClient", "excuteRequest", "java/lang/Exception", ProfileManager.VERSION);
                        throw th3;
                    }
                }
                throw th3;
            }
        }
    }
}
