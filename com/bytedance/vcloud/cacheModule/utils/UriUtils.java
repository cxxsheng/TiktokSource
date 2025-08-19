package com.bytedance.vcloud.cacheModule.utils;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class UriUtils {
    public static String TruncateUrlPage(String str) {
        String str2;
        String strTrim = str.trim();
        String[] strArrSplit = strTrim.split("[?]");
        if (strTrim.length() > 1 && strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            return str2;
        }
        return null;
    }

    public static Map<String, String> parseURLParam(String str) {
        HashMap map = new HashMap();
        String strTruncateUrlPage = TruncateUrlPage(str);
        if (strTruncateUrlPage == null) {
            return map;
        }
        for (String str2 : strTruncateUrlPage.split("[&]")) {
            String[] strArrSplit = str2.split("[=]");
            if (strArrSplit.length > 1) {
                map.put(strArrSplit[0], strArrSplit[1]);
            } else if (!strArrSplit[0].equals("")) {
                map.put(strArrSplit[0], "");
            }
        }
        return map;
    }
}
