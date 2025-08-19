package com.bytedance.retrofit2.http.ext;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes.dex */
public class QueryParamObjectUtils {
    public static void addQuery(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        char c;
        try {
            if (str != null) {
                if (sb.length() > 0) {
                    c = '&';
                } else {
                    c = '?';
                }
                sb.append(c);
                String strEncode = URLEncoder.encode(str, "UTF-8");
                String strEncode2 = URLEncoder.encode(str2, "UTF-8");
                if (strEncode2 != null && !strEncode2.isEmpty()) {
                    sb.append(strEncode);
                    sb.append('=');
                    sb.append(strEncode2);
                    return;
                }
                sb.append(strEncode);
                return;
            }
            throw new IllegalArgumentException("Query param name must not be null.");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.ht.ext2.QueryParamObjectUtils", "addQuery", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new RuntimeException("Unable to convert query parameter \"" + str + "\" value to UTF-8: " + str2, e);
        }
    }
}
