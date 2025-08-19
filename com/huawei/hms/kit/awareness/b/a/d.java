package com.huawei.hms.kit.awareness.b.a;

import com.GlobalProxyLancet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class d {
    public static final Pattern b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[a-zA-Z0-9]+-dr([a-zA-Z]+)\\.dt\\.(hicloud.com|dbankcloud.cn)");

    public static Matcher a(String str) {
        return b.matcher(str);
    }

    public static boolean a(String str, String str2) {
        String str3 = str == null ? str2 : str;
        if (str3 == null) {
            return true;
        }
        return str3.equals(str2) && str3.equals(str);
    }

    public static String b(String str) {
        Matcher matcherA = a(str);
        return matcherA.find() ? matcherA.group(1) : "";
    }
}
