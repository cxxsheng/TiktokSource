package com.bytedance.bdp.bdpbase.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class StringUtils {
    public static String newString(byte[] bArr) {
        return newString(bArr, "UTF-8");
    }

    public static Map<String, String> parseCookieStringToMap(String str) {
        String[] strArrSplit;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] strArrSplit2 = str.split(";");
        if (strArrSplit2 == null) {
            return linkedHashMap;
        }
        for (String str2 : strArrSplit2) {
            String strTrim = str2.trim();
            if (!TextUtils.isEmpty(strTrim) && (strArrSplit = strTrim.split("=")) != null) {
                int length = strArrSplit.length;
                if (length == 1) {
                    linkedHashMap.put(strArrSplit[0], "");
                } else if (length == 2) {
                    linkedHashMap.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return linkedHashMap;
    }

    public static String newString(byte[] bArr, Charset charset) {
        if (charset == null) {
            charset = StandardCharsets.UTF_8;
        }
        return newString(bArr, charset.name());
    }

    public static String newString(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return "";
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.StringUtils", "newString", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String append(Collection<String> collection, String str) {
        String str2 = "";
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : collection) {
            if (!TextUtils.isEmpty(str3)) {
                sb.append(str2);
                sb.append(str3);
                str2 = str;
            }
        }
        return sb.toString();
    }

    public static Map<String, String> stringToMap(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                        map.put(next, string);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.StringUtils", "strtma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }
}
