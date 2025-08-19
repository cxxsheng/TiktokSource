package com.ss.avframework.livestreamv2.utils;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* loaded from: classes3.dex */
public class UrlUtils {
    public static String DecodeUrl(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(47) + 1;
            String strSubstring = str.substring(iLastIndexOf);
            if (strSubstring.contains("%")) {
                strSubstring = URLDecoder.decode(strSubstring);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, iLastIndexOf));
            sb.append(strSubstring);
            return StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.url6", "DecodeUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    public static String EncodeUrl(String str) throws UnsupportedEncodingException {
        if (str != null) {
            String[] strArrSplit = str.split("/");
            String str2 = new String();
            if (strArrSplit != null && strArrSplit.length >= 2) {
                try {
                    str2 = URLEncoder.encode(strArrSplit[strArrSplit.length - 1], "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.url6", "EncodeUrl", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < strArrSplit.length - 1; i++) {
                sb.append(strArrSplit[i]);
                sb.append("/");
            }
            sb.append(str2);
            return sb.toString();
        }
        return null;
    }

    public static String AddParam(String str, String str2, String str3) {
        try {
            int length = str.length();
            String strC = "";
            if (str.lastIndexOf("?") >= 0) {
                length = str.lastIndexOf("?") + 1;
                boolean z = false;
                for (String str4 : str.substring(length).split("&")) {
                    String[] strArrSplit = str4.split("=");
                    if (strArrSplit.length != 2) {
                        new StringBuilder();
                        strC = O.C(strC, str4, "&");
                    } else {
                        if (strArrSplit[0].equals(str2)) {
                            strArrSplit[1] = str3;
                            z = true;
                        }
                        new StringBuilder();
                        strC = O.C(strC, strArrSplit[0], "=", strArrSplit[1], "&");
                    }
                }
                if (!z) {
                    new StringBuilder();
                    strC = O.C(strC, str2, "=", str3);
                }
                if (strC.endsWith("&")) {
                    strC = strC.substring(0, strC.length() - 1);
                }
            } else if (str.toLowerCase().lastIndexOf("%3f") >= 0) {
                length = str.toLowerCase().lastIndexOf("%3f") + 3;
                boolean z2 = false;
                for (String str5 : str.substring(length).split("%26")) {
                    String[] strArrSplit2 = str5.split("(%3d|%3D)");
                    if (strArrSplit2.length != 2) {
                        new StringBuilder();
                        strC = O.C(strC, str5, "%26");
                    } else {
                        if (strArrSplit2[0].equals(str2)) {
                            strArrSplit2[1] = str3;
                            z2 = true;
                        }
                        new StringBuilder();
                        strC = O.C(strC, strArrSplit2[0], "%3d", strArrSplit2[1], "%26");
                    }
                }
                if (!z2) {
                    new StringBuilder();
                    strC = O.C(strC, str2, "%3d", str3);
                }
                if (strC.endsWith("%26")) {
                    strC = strC.substring(0, strC.length() - 3);
                }
            } else {
                strC = O.C("?", str2, "=", str3);
            }
            new StringBuilder();
            return O.C(str.substring(0, length), strC);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.url6", "AddParam", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }
}
