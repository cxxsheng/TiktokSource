package com.huawei.secure.android.common.webview;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.util.LogsUtil;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes3.dex */
public class UriUtil {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            LogsUtil.i("UriUtil", "whiteListUrl is null");
            return null;
        }
        if (!URLUtil.isNetworkUrl(str)) {
            return str;
        }
        return getHostByURI(str);
    }

    public static String getHostByURI(String str) {
        if (TextUtils.isEmpty(str)) {
            LogsUtil.i("UriUtil", "url is null");
            return str;
        }
        try {
            if (!URLUtil.isNetworkUrl(str)) {
                LogsUtil.e("UriUtil", "url don't starts with http or https");
                return "";
            }
            return new URL(str.replaceAll("[\\\\#]", "/")).getHost();
        } catch (MalformedURLException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHostByURI error  MalformedURLException : ");
            sb.append(e.getMessage());
            LogsUtil.e("UriUtil", StringBuilderCache.release(sb));
            return "";
        }
    }

    public static boolean isUrlHostSameWhitelist(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return TextUtils.equals(getHostByURI(str), a(str2));
        }
        return false;
    }

    public static boolean isUrlHostAndPathInWhitelist(String str, String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (isUrlHostAndPathMatchWhitelist(str, str2)) {
                    return true;
                }
            }
            return false;
        }
        LogsUtil.e("UriUtil", "whitelist is null");
        return false;
    }

    public static boolean isUrlHostInWhitelist(String str, String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (isUrlHostMatchWhitelist(str, str2)) {
                    return true;
                }
            }
            return false;
        }
        LogsUtil.e("UriUtil", "whitelist is null");
        return false;
    }

    public static boolean isUrlHostSameWhitelist(String str, String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (isUrlHostSameWhitelist(str, str2)) {
                    return true;
                }
            }
            return false;
        }
        LogsUtil.e("UriUtil", "whitelist is null");
        return false;
    }

    public static boolean isUrlHostAndPathMatchWhitelist(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.contains("..") || str.contains("@")) {
            return false;
        }
        if (str2.equals(str) || str.startsWith(str2.concat("?")) || str.startsWith(str2.concat("#"))) {
            return true;
        }
        if (!str2.endsWith("/")) {
            return false;
        }
        if (Uri.parse(str).getPathSegments().size() - Uri.parse(str2).getPathSegments().size() != 1) {
            return false;
        }
        return str.startsWith(str2);
    }

    public static boolean isUrlHostMatchWhitelist(String str, String str2) {
        String hostByURI = getHostByURI(str);
        if (!TextUtils.isEmpty(hostByURI) && !TextUtils.isEmpty(str2)) {
            String strA = a(str2);
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            if (strA.equals(hostByURI)) {
                return true;
            }
            if (hostByURI.endsWith(strA)) {
                try {
                    String strSubstring = hostByURI.substring(0, hostByURI.length() - strA.length());
                    if (!strSubstring.endsWith(".")) {
                        return false;
                    }
                    return strSubstring.matches("^[A-Za-z0-9.-]+$");
                } catch (IndexOutOfBoundsException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IndexOutOfBoundsException");
                    sb.append(e.getMessage());
                    LogsUtil.e("UriUtil", StringBuilderCache.release(sb));
                } catch (Exception e2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception : ");
                    sb2.append(e2.getMessage());
                    LogsUtil.e("UriUtil", StringBuilderCache.release(sb2));
                    return false;
                }
            }
            return false;
        }
        LogsUtil.e("UriUtil", "url or whitelist is null");
        return false;
    }
}
