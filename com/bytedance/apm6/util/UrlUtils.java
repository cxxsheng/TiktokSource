package com.bytedance.apm6.util;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* loaded from: classes.dex */
public class UrlUtils {
    public static String LIZ(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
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
                sb2.append(LIZ("sdk_version"));
                sb2.append("=");
                sb2.append(LIZ(String.valueOf(1)));
                str = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append("&");
                sb3.append(LIZ("sdk_version"));
                sb3.append("=");
                sb3.append(LIZ(String.valueOf(1)));
                str = StringBuilderCache.release(sb3);
            }
            if (map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (map.get(entry.getKey()) != null) {
                        if (str.endsWith("?")) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str);
                            sb4.append(LIZ(entry.getKey().toString()));
                            sb4.append("=");
                            String str2 = map.get(entry.getKey());
                            str2.toString();
                            sb4.append(LIZ(str2));
                            str = StringBuilderCache.release(sb4);
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append("&");
                            sb5.append(LIZ(entry.getKey().toString()));
                            sb5.append("=");
                            String str3 = map.get(entry.getKey());
                            str3.toString();
                            sb5.append(LIZ(str3));
                            str = StringBuilderCache.release(sb5);
                        }
                    }
                }
            }
        }
        return str;
    }
}
