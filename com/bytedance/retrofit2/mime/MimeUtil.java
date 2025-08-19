package com.bytedance.retrofit2.mime;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class MimeUtil {
    public static final Pattern CHARSET = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\Wcharset=([^\\s;]+)", 2);

    public static String parseCharset(String str) {
        return parseCharset(str, "UTF-8");
    }

    public static String parseCharset(String str, String str2) {
        try {
            Matcher matcher = CHARSET.matcher(str);
            if (matcher.find()) {
                return matcher.group(1).replaceAll("[\"\\\\]", "");
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.mim.MimeUtil", "parseCharset", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        return str2;
    }
}
