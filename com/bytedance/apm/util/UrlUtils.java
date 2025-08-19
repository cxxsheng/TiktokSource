package com.bytedance.apm.util;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;

/* loaded from: classes3.dex */
public class UrlUtils {
    public static String sanitizeUrl(String str) {
        if (str == null) {
            return null;
        }
        try {
            URL url = new URL(str);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(url.getProtocol());
            stringBuffer.append("://");
            stringBuffer.append(url.getHost());
            if (url.getPort() != -1) {
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(url.getPort());
            }
            stringBuffer.append(url.getPath());
            return stringBuffer.toString();
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.url6", "sanitizeUrl", "java/net/MalformedURLException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static String addParamsToURL(String str, Map<String, String> map) {
        if (!TextUtils.isDigitsOnly(str) && map != null && !map.isEmpty()) {
            if (str.indexOf("?") < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("?");
                str = StringBuilderCache.release(sb);
            }
            if (str.endsWith("?")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(encode("sdk_version", "UTF-8"));
                sb2.append("=");
                sb2.append(encode(String.valueOf(400), "UTF-8"));
                str = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append("&");
                sb3.append(encode("sdk_version", "UTF-8"));
                sb3.append("=");
                sb3.append(encode(String.valueOf(400), "UTF-8"));
                str = StringBuilderCache.release(sb3);
            }
            if (map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (map.get(entry.getKey()) != null) {
                        if (str.endsWith("?")) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str);
                            sb4.append(encode(entry.getKey().toString(), "UTF-8"));
                            sb4.append("=");
                            String str2 = map.get(entry.getKey());
                            str2.toString();
                            sb4.append(encode(str2, "UTF-8"));
                            str = StringBuilderCache.release(sb4);
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append("&");
                            sb5.append(encode(entry.getKey().toString(), "UTF-8"));
                            sb5.append("=");
                            String str3 = map.get(entry.getKey());
                            str3.toString();
                            sb5.append(encode(str3, "UTF-8"));
                            str = StringBuilderCache.release(sb5);
                        }
                    }
                }
            }
        }
        return str;
    }
}
