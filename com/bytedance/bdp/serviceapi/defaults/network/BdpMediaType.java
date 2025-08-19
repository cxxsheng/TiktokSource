package com.bytedance.bdp.serviceapi.defaults.network;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes21.dex */
public final class BdpMediaType {
    public final String charset;
    public final String mediaType;
    public final String subtype;
    public final String type;
    public static final Pattern TYPE_SUBTYPE = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern PARAMETER = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public String subtype() {
        return this.subtype;
    }

    public String toString() {
        return this.mediaType;
    }

    public String type() {
        return this.type;
    }

    public Charset charset() {
        return charset(null);
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }

    public Charset charset(Charset charset) {
        try {
            String str = this.charset;
            if (str != null) {
                charset = Charset.forName(str);
                return charset;
            }
            return charset;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.n.bdp32", "cha9", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return charset;
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof BdpMediaType) && ((BdpMediaType) obj).mediaType.equals(this.mediaType)) {
            return true;
        }
        return false;
    }

    public static BdpMediaType parse(String str) {
        try {
            Matcher matcher = TYPE_SUBTYPE.matcher(str);
            if (!matcher.lookingAt()) {
                return null;
            }
            String strGroup = matcher.group(1);
            Locale locale = Locale.US;
            String lowerCase = strGroup.toLowerCase(locale);
            String lowerCase2 = matcher.group(2).toLowerCase(locale);
            try {
                Matcher matcher2 = PARAMETER.matcher(str);
                String str2 = null;
                for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
                    matcher2.region(iEnd, str.length());
                    if (!matcher2.lookingAt()) {
                        return null;
                    }
                    String strGroup2 = matcher2.group(1);
                    if (strGroup2 != null && "charset".equalsIgnoreCase(strGroup2)) {
                        String strGroup3 = matcher2.group(2);
                        if (strGroup3 != null) {
                            if (strGroup3.startsWith("'") && strGroup3.endsWith("'") && strGroup3.length() > 2) {
                                strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                            }
                        } else {
                            strGroup3 = matcher2.group(3);
                        }
                        if (str2 != null && !strGroup3.equalsIgnoreCase(str2)) {
                            return null;
                        }
                        str2 = strGroup3;
                    }
                }
                return new BdpMediaType(str, lowerCase, lowerCase2, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.n.bdp32", "pa", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ser2.def.n.bdp32", "pa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public BdpMediaType(String str, String str2, String str3, String str4) {
        this.mediaType = str;
        this.type = str2;
        this.subtype = str3;
        this.charset = str4;
    }
}
