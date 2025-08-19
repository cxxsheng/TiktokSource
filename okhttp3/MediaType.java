package okhttp3;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes21.dex */
public final class MediaType {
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

    public static MediaType parse(String str) {
        try {
            return get(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public Charset charset(Charset charset) {
        try {
            String str = this.charset;
            if (str != null) {
                return Charset.forName(str);
            }
            return charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof MediaType) && ((MediaType) obj).mediaType.equals(this.mediaType)) {
            return true;
        }
        return false;
    }

    public static MediaType get(String str) {
        Matcher matcher = TYPE_SUBTYPE.matcher(str);
        if (matcher.lookingAt()) {
            String strGroup = matcher.group(1);
            Locale locale = Locale.US;
            String lowerCase = strGroup.toLowerCase(locale);
            String lowerCase2 = matcher.group(2).toLowerCase(locale);
            Matcher matcher2 = PARAMETER.matcher(str);
            String str2 = null;
            for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
                matcher2.region(iEnd, str.length());
                if (matcher2.lookingAt()) {
                    String strGroup2 = matcher2.group(1);
                    if (strGroup2 != null && strGroup2.equalsIgnoreCase("charset")) {
                        String strGroup3 = matcher2.group(2);
                        if (strGroup3 != null) {
                            if (strGroup3.startsWith("'") && strGroup3.endsWith("'") && strGroup3.length() > 2) {
                                strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                            }
                        } else {
                            strGroup3 = matcher2.group(3);
                        }
                        if (str2 != null && !strGroup3.equalsIgnoreCase(str2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Multiple charsets defined: \"");
                            sb.append(str2);
                            sb.append("\" and: \"");
                            sb.append(strGroup3);
                            sb.append("\" for: \"");
                            sb.append(str);
                            sb.append('\"');
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                        str2 = strGroup3;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Parameter is not formatted correctly: \"");
                    sb2.append(str.substring(iEnd));
                    sb2.append("\" for: \"");
                    sb2.append(str);
                    sb2.append('\"');
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
            }
            return new MediaType(str, lowerCase, lowerCase2, str2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("No subtype found for: \"");
        sb3.append(str);
        sb3.append('\"');
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public MediaType(String str, String str2, String str3, String str4) {
        this.mediaType = str;
        this.type = str2;
        this.subtype = str3;
        this.charset = str4;
    }
}
