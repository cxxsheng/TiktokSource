package com.ttnet.org.chromium.base;

import android.text.TextUtils;
import android.util.Patterns;
import com.GlobalProxyLancet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class PiiElider {
    public static final Pattern WEB_URL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\b|^)(((((http|https|Http|Https|rtsp|Rtsp)://(([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,64}(:([a-zA-Z0-9$_.+!*'(),;?&=-]|(%[a-fA-F0-9]{2})){1,25})?@)?)?(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef-]{0,61}[a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef]){0,1}\\.)+[a-zA-Z -\ud7ff豈-\ufdcfﷰ-\uffef]{2,63}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))(:\\d{1,5})?)|([a-zA-Z][a-zA-Z0-9+.-]+://((([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))+))))(/(([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef;/?:@&=#~.+!*'(),_-])|(%[a-fA-F0-9]{2}))*)?(\\b|$)");
    public static final Pattern LIKELY_EXCEPTION_LOG = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\sat\\sorg\\.chromium\\.[^ ]+.|Caused by: java.lang.(ClassNotFoundException|NoClassDefFoundError):");
    public static final Pattern MAC_ADDRESS = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9a-fA-F]{2}[-:]+){5}[0-9a-fA-F]{2}");
    public static final Pattern CONSOLE_MSG = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[\\w*:CONSOLE.*\\].*");
    public static final String[] APP_NAMESPACE = {"com.ttnet.org.chromium.", "com.google.", "com.chrome."};
    public static final String[] SYSTEM_NAMESPACE = {"android.", "com.android.", "dalvik.", "java.", "javax.", "org.apache.", "org.json.", "org.w3c.dom.", "org.xml.", "org.xmlpull."};

    public static String elideConsole(String str) {
        try {
            return CONSOLE_MSG.matcher(str).replaceAll("[ELIDED:CONSOLE(0)] ELIDED CONSOLE MESSAGE");
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static String elideEmail(String str) {
        try {
            return Patterns.EMAIL_ADDRESS.matcher(str).replaceAll("XXX@EMAIL.ELIDED");
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static String elideIp(String str) {
        try {
            return Patterns.IP_ADDRESS.matcher(str).replaceAll("1.2.3.4");
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static String elideMac(String str) {
        try {
            return MAC_ADDRESS.matcher(str).replaceAll("01:23:45:67:89:AB");
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static boolean isClassName(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, ContextUtils.getApplicationContext().getClassLoader());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean likelyToBeAppNamespace(String str) {
        for (String str2 : APP_NAMESPACE) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean likelyToBeClassOrMethodName(String str) {
        if (isClassName(str)) {
            return true;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return false;
        }
        return isClassName(str.substring(0, iLastIndexOf));
    }

    public static boolean likelyToBeSystemNamespace(String str) {
        for (String str2 : SYSTEM_NAMESPACE) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String sanitizeStacktrace(String str) {
        String[] strArrSplit = str.split("\\n");
        strArrSplit[0] = elideUrl(strArrSplit[0]);
        for (int i = 1; i < strArrSplit.length; i++) {
            if (strArrSplit[i].startsWith("Caused by:")) {
                strArrSplit[i] = elideUrl(strArrSplit[i]);
            }
        }
        return TextUtils.join("\n", strArrSplit);
    }

    public static String elideUrl(String str) {
        try {
            if (LIKELY_EXCEPTION_LOG.matcher(str).find()) {
                return str;
            }
            StringBuilder sb = new StringBuilder(str);
            Matcher matcher = WEB_URL.matcher(sb);
            int iEnd = 0;
            while (matcher.find(iEnd)) {
                int iStart = matcher.start();
                iEnd = matcher.end();
                String strSubstring = sb.substring(iStart, iEnd);
                if (!likelyToBeAppNamespace(strSubstring) && !likelyToBeSystemNamespace(strSubstring) && !likelyToBeClassOrMethodName(strSubstring)) {
                    sb.replace(iStart, iEnd, "HTTP://WEBADDRESS.ELIDED");
                    iEnd = iStart + 24;
                    matcher = WEB_URL.matcher(sb);
                }
            }
            return sb.toString();
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }
}
