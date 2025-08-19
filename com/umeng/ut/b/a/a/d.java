package com.umeng.ut.b.a.a;

import com.GlobalProxyLancet;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class d {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([\t\r\n])+");

    public static boolean a(String str) {
        if (str != null && str.length() > 0) {
            return false;
        }
        return true;
    }

    public static Map<String, String> a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            TreeMap treeMap = new TreeMap(new e());
            treeMap.putAll(map);
            return treeMap;
        }
        return null;
    }

    public static int b(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i = 0;
        for (char c : str.toCharArray()) {
            i = (i * 31) + c;
        }
        return i;
    }

    public static String c(String str) {
        if (str != null && !"".equals(str)) {
            return a.matcher(str).replaceAll("");
        }
        return str;
    }
}
