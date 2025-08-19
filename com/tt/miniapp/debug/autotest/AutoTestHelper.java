package com.tt.miniapp.debug.autotest;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class AutoTestHelper {
    public static Map<String, String> getQueryMap(String str) {
        HashMap map = new HashMap();
        if (str == null) {
            return map;
        }
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        return map;
    }
}
