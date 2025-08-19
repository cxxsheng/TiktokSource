package com.bytedance.bdp.bdpbase.util;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class UrlUtils {
    public static String format(Map<String, List<String>> map, String str) throws UnsupportedEncodingException {
        String str2;
        String strEncode;
        String str3;
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (str == null) {
                str2 = "ISO-8859-1";
            } else {
                str2 = str;
            }
            try {
                String strEncode2 = URLEncoder.encode(key, str2);
                List<String> value = entry.getValue();
                if (value != null && value.size() > 0) {
                    for (String str4 : value) {
                        if (str4 != null) {
                            if (str == null) {
                                str3 = "ISO-8859-1";
                            } else {
                                str3 = str;
                            }
                            try {
                                strEncode = URLEncoder.encode(str4, str3);
                            } catch (UnsupportedEncodingException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                throw new IllegalArgumentException(e);
                            }
                        } else {
                            strEncode = "";
                        }
                        if (sb.length() > 0) {
                            sb.append("&");
                        }
                        sb.append(strEncode2);
                        if (!strEncode.isEmpty()) {
                            sb.append("=");
                            sb.append(strEncode);
                        }
                    }
                }
            } catch (UnsupportedEncodingException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new IllegalArgumentException(e2);
            }
        }
        return sb.toString();
    }

    public static Pair<String, String> parseUrl(String str, Map<String, String> map) throws IOException {
        String encodedQuery;
        if (!TextUtils.isEmpty(str)) {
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
                CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.url6", "paur", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new IOException("parseUrl url is fail !!!");
            }
        }
        throw new IOException("parseUrl url is null !!!");
    }
}
