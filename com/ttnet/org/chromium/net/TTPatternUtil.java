package com.ttnet.org.chromium.net;

import com.GlobalProxyLancet;

/* loaded from: classes.dex */
public class TTPatternUtil {
    public static boolean isPatternStringValid(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
