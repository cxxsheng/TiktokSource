package com.bytedance.frameworks.baselib.network.http.parser;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class CacheControlParser {
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\s*([\\w\\-]+)\\s*(=)?\\s*(\\d+|\\\"([^\"\\\\]*(\\\\.[^\"\\\\]*)*)+\\\")?\\s*");
    public final HashMap<Directive, String> LIZ = new HashMap<>();

    public enum Directive {
        MAXAGE,
        MAXSTALE,
        MINFRESH,
        NOCACHE,
        NOSTORE,
        NOTRANSFORM,
        ONLYIFCACHED,
        MUSTREVALIDATE,
        PRIVATE,
        PROXYREVALIDATE,
        PUBLIC,
        SMAXAGE,
        UNKNOWN;

        public static Directive select(String str) {
            try {
                return valueOf(str.toUpperCase().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.CacheControlParser$Directive", "sel", "java/lang/Exception", ProfileManager.VERSION);
                return UNKNOWN;
            }
        }
    }

    public CacheControlParser(String str) {
        try {
            Matcher matcher = LIZIZ.matcher(str);
            while (matcher.find()) {
                Directive directiveSelect = Directive.select(matcher.group(1));
                if (directiveSelect != Directive.UNKNOWN) {
                    this.LIZ.put(directiveSelect, matcher.group(3));
                }
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.CacheControlParser", "<i", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
    }
}
