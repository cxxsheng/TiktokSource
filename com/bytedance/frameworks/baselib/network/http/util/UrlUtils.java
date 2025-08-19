package com.bytedance.frameworks.baselib.network.http.util;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class UrlUtils {
    public static final Pattern WEB_URL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(((?:(?i:http|https|rtsp|ws|wss)://(?:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,64}(?:\\:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,25})?\\@)?)?(?:(([a-zA-Z0-9[ -\ud7ff豈-\ufdcfﷰ-\uffef𐀀-\u1fffd𠀀-\u2fffd𰀀-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^ [\u2000-\u200a]\u2028\u2029 \u3000]]](?:[a-zA-Z0-9[ -\ud7ff豈-\ufdcfﷰ-\uffef𐀀-\u1fffd𠀀-\u2fffd𰀀-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^ [\u2000-\u200a]\u2028\u2029 \u3000]]_\\-]{0,61}[a-zA-Z0-9[ -\ud7ff豈-\ufdcfﷰ-\uffef𐀀-\u1fffd𠀀-\u2fffd𰀀-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^ [\u2000-\u200a]\u2028\u2029 \u3000]]]){0,1}\\.)+(xn\\-\\-[\\w\\-]{0,58}\\w|[a-zA-Z[ -\ud7ff豈-\ufdcfﷰ-\uffef𐀀-\u1fffd𠀀-\u2fffd𰀀-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^ [\u2000-\u200a]\u2028\u2029 \u3000]]]{2,63})|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))))(?:\\:\\d{1,5})?)([/\\?](?:(?:[a-zA-Z0-9[ -\ud7ff豈-\ufdcfﷰ-\uffef𐀀-\u1fffd𠀀-\u2fffd𰀀-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^ [\u2000-\u200a]\u2028\u2029 \u3000]];/\\?:@&=#~\\-\\.\\+!\\*'\\(\\),_\\$])|(?:%[a-fA-F0-9]{2}))*)?(?:\\b|$|^))");

    public static boolean isWhitespace(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n';
    }

    public static boolean isHttpUrl(String str) {
        if (str == null || str.length() <= 6 || !str.substring(0, 7).equalsIgnoreCase("http://")) {
            return false;
        }
        return true;
    }

    public static boolean isHttpsUrl(String str) {
        if (str == null || str.length() <= 7 || !str.substring(0, 8).equalsIgnoreCase("https://")) {
            return false;
        }
        return true;
    }

    public static boolean isWsUrl(String str) {
        if (str == null || str.length() <= 4 || !str.substring(0, 5).equalsIgnoreCase("ws://")) {
            return false;
        }
        return true;
    }

    public static boolean isWssUrl(String str) {
        if (str == null || str.length() <= 5 || !str.substring(0, 6).equalsIgnoreCase("wss://")) {
            return false;
        }
        return true;
    }

    public static URI createUriWithOutQuery(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                int iIndexOf = str.indexOf("?");
                if (iIndexOf > 0) {
                    str = str.substring(0, iIndexOf);
                }
                return URI.create(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.url6", "curiwouq", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public static boolean isValidUrl(String str) {
        boolean zMatches = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!isHttpsUrl(str) && !isHttpUrl(str) && !isWssUrl(str) && !isWsUrl(str)) {
            return false;
        }
        try {
            zMatches = WEB_URL.matcher(str).matches();
            return zMatches;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.url6", "isvalur", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return zMatches;
        }
    }

    public static String replacePlusInEncodeUrl(String str) {
        int iIndexOf = str.indexOf("?");
        if (iIndexOf > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            String strReplaceAll = str.substring(iIndexOf).replaceAll("\\+", "%20");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append(strReplaceAll);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static URI safeCreateUri(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return new URI(str);
            } catch (URISyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.url6", "safcuri", "java/net/URISyntaxException", ProfileManager.VERSION);
                try {
                    return URI.create(str.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.uti.url6", "safcuri", "java/lang/Exception", ProfileManager.VERSION);
                    return createUriWithOutQuery(str);
                }
            }
        }
        return null;
    }

    public static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static String format(Map<String, List<String>> map, String str) {
        String strEncode;
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String strEncode2 = encode(entry.getKey(), str);
            List<String> value = entry.getValue();
            if (value != null && value.size() > 0) {
                for (String str2 : value) {
                    if (str2 != null) {
                        strEncode = encode(str2, str);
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
        }
        return sb.toString();
    }

    public static boolean matchPattern(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        int length = str.length();
        int length2 = str2.length();
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (i < length) {
            if (i2 < length2 && (str2.charAt(i2) == '?' || str2.charAt(i2) == str.charAt(i))) {
                i++;
                i2++;
            } else if (i2 < length2 && str2.charAt(i2) == '*') {
                i4 = i;
                i3 = i2;
                i2++;
            } else {
                if (i3 == -1) {
                    return false;
                }
                i2 = i3 + 1;
                i4++;
                i = i4;
            }
        }
        while (i2 < length2) {
            if (str2.charAt(i2) != '*') {
                return false;
            }
            i2++;
        }
        return true;
    }

    public static Pair<String, String> parseUrl(String str, Map<String, String> map) {
        String encodedQuery;
        if (!StringUtils.isEmpty(str)) {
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
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.uti.url6", "paur", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new IOException("parseUrl url is fail !!!");
            }
        }
        throw new IOException("parseUrl url is null !!!");
    }

    public static Pair<String, String> parseUrlWithValueList(String str, Map<String, List<String>> map) throws IOException {
        String encodedQuery;
        if (!StringUtils.isEmpty(str)) {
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
                            String strDecode = URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8");
                            List<String> linkedList = map.get(strDecode);
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                            }
                            linkedList.add(URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8"));
                            map.put(strDecode, linkedList);
                        } else {
                            String strDecode2 = URLDecoder.decode(str2, "UTF-8");
                            List<String> linkedList2 = map.get(strDecode2);
                            if (linkedList2 == null) {
                                linkedList2 = new LinkedList<>();
                            }
                            linkedList2.add("");
                            map.put(strDecode2, linkedList2);
                        }
                    }
                }
                return new Pair<>(string, encodedPath);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.uti.url6", "paurwvali", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new IOException("parseUrl url is fail !!!");
            }
        }
        throw new IOException("parseUrl url is null !!!");
    }
}
