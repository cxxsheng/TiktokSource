package okhttp3;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpDate;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes21.dex */
public final class Cookie {
    public final String domain;
    public final long expiresAt;
    public final boolean hostOnly;
    public final boolean httpOnly;
    public final String name;
    public final String path;
    public final boolean persistent;
    public final boolean secure;
    public final String value;
    public static final Pattern YEAR_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d{2,4})[^\\d]*");
    public static final Pattern MONTH_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern DAY_OF_MONTH_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d{1,2})[^\\d]*");
    public static final Pattern TIME_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public String domain() {
        return this.domain;
    }

    public long expiresAt() {
        return this.expiresAt;
    }

    public boolean hostOnly() {
        return this.hostOnly;
    }

    public boolean httpOnly() {
        return this.httpOnly;
    }

    public String name() {
        return this.name;
    }

    public String path() {
        return this.path;
    }

    public boolean persistent() {
        return this.persistent;
    }

    public boolean secure() {
        return this.secure;
    }

    public String value() {
        return this.value;
    }

    public static final class Builder {
        public String domain;
        public boolean hostOnly;
        public boolean httpOnly;
        public String name;
        public boolean persistent;
        public boolean secure;
        public String value;
        public long expiresAt = 253402300799999L;
        public String path = "/";

        public Builder httpOnly() {
            this.httpOnly = true;
            return this;
        }

        public Builder secure() {
            this.secure = true;
            return this;
        }

        public Cookie build() {
            return new Cookie(this);
        }

        public Builder domain(String str) {
            domain(str, false);
            return this;
        }

        public Builder hostOnlyDomain(String str) {
            domain(str, true);
            return this;
        }

        public Builder expiresAt(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            } else if (j > 253402300799999L) {
                j = 253402300799999L;
            }
            this.expiresAt = j;
            this.persistent = true;
            return this;
        }

        public Builder name(String str) {
            if (str != null) {
                if (str.trim().equals(str)) {
                    this.name = str;
                    return this;
                }
                throw new IllegalArgumentException("name is not trimmed");
            }
            throw new NullPointerException("name == null");
        }

        public Builder path(String str) {
            if (str.startsWith("/")) {
                this.path = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        public Builder value(String str) {
            if (str != null) {
                if (str.trim().equals(str)) {
                    this.value = str;
                    return this;
                }
                throw new IllegalArgumentException("value is not trimmed");
            }
            throw new NullPointerException("value == null");
        }

        private Builder domain(String str, boolean z) {
            if (str != null) {
                String strCanonicalizeHost = Util.canonicalizeHost(str);
                if (strCanonicalizeHost != null) {
                    this.domain = strCanonicalizeHost;
                    this.hostOnly = z;
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected domain: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("domain == null");
        }
    }

    public String toString() {
        return toString(false);
    }

    public int hashCode() {
        int iHashCode = (((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31;
        long j = this.expiresAt;
        return ((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.secure ? 1 : 0)) * 31) + (!this.httpOnly ? 1 : 0)) * 31) + (!this.persistent ? 1 : 0)) * 31) + (!this.hostOnly ? 1 : 0);
    }

    public static String parseDomain(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String strCanonicalizeHost = Util.canonicalizeHost(str);
            if (strCanonicalizeHost != null) {
                return strCanonicalizeHost;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static long parseMaxAge(String str) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                if (str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                    return Long.MIN_VALUE;
                }
                return Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public boolean matches(HttpUrl httpUrl) {
        boolean zDomainMatch;
        if (this.hostOnly) {
            zDomainMatch = httpUrl.host().equals(this.domain);
        } else {
            zDomainMatch = domainMatch(httpUrl.host(), this.domain);
        }
        if (!zDomainMatch || !pathMatch(httpUrl, this.path)) {
            return false;
        }
        if (this.secure && !httpUrl.isHttps()) {
            return false;
        }
        return true;
    }

    public Cookie(Builder builder) {
        String str = builder.name;
        if (str != null) {
            String str2 = builder.value;
            if (str2 != null) {
                String str3 = builder.domain;
                if (str3 != null) {
                    this.name = str;
                    this.value = str2;
                    this.expiresAt = builder.expiresAt;
                    this.domain = str3;
                    this.path = builder.path;
                    this.secure = builder.secure;
                    this.httpOnly = builder.httpOnly;
                    this.persistent = builder.persistent;
                    this.hostOnly = builder.hostOnly;
                    return;
                }
                throw new NullPointerException("builder.domain == null");
            }
            throw new NullPointerException("builder.value == null");
        }
        throw new NullPointerException("builder.name == null");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        if (!cookie.name.equals(this.name) || !cookie.value.equals(this.value) || !cookie.domain.equals(this.domain) || !cookie.path.equals(this.path) || cookie.expiresAt != this.expiresAt || cookie.secure != this.secure || cookie.httpOnly != this.httpOnly || cookie.persistent != this.persistent || cookie.hostOnly != this.hostOnly) {
            return false;
        }
        return true;
    }

    public String toString(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append('=');
        sb.append(this.value);
        if (this.persistent) {
            if (this.expiresAt == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.format(new Date(this.expiresAt)));
            }
        }
        if (!this.hostOnly) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.domain);
        }
        sb.append("; path=");
        sb.append(this.path);
        if (this.secure) {
            sb.append("; secure");
        }
        if (this.httpOnly) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public static Cookie parse(HttpUrl httpUrl, String str) {
        return parse(System.currentTimeMillis(), httpUrl, str);
    }

    public static boolean domainMatch(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.verifyAsIpAddress(str)) {
            return true;
        }
        return false;
    }

    public static List<Cookie> parseAll(HttpUrl httpUrl, Headers headers) {
        List<String> listValues = headers.values("Set-Cookie");
        int size = listValues.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Cookie cookie = parse(httpUrl, listValues.get(i));
            if (cookie != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cookie);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public static boolean pathMatch(HttpUrl httpUrl, String str) {
        String strEncodedPath = httpUrl.encodedPath();
        if (strEncodedPath.equals(str)) {
            return true;
        }
        if (strEncodedPath.startsWith(str)) {
            if (str.endsWith("/") || strEncodedPath.charAt(str.length()) == '/') {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Cookie parse(long j, HttpUrl httpUrl, String str) throws NumberFormatException {
        Cookie cookie;
        long j2;
        String strTrimSubstring;
        int length = str.length();
        char c = ';';
        int iDelimiterOffset = Util.delimiterOffset(str, 0, length, ';');
        char c2 = '=';
        int iDelimiterOffset2 = Util.delimiterOffset(str, 0, iDelimiterOffset, '=');
        String domain = null;
        if (iDelimiterOffset2 == iDelimiterOffset) {
            return null;
        }
        String strTrimSubstring2 = Util.trimSubstring(str, 0, iDelimiterOffset2);
        if (strTrimSubstring2.isEmpty() || Util.indexOfControlOrNonAscii(strTrimSubstring2) != -1) {
            return null;
        }
        String strTrimSubstring3 = Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset);
        if (Util.indexOfControlOrNonAscii(strTrimSubstring3) != -1) {
            return null;
        }
        int i = iDelimiterOffset + 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = true;
        long maxAge = -1;
        long expires = 253402300799999L;
        String str2 = null;
        while (i < length) {
            int iDelimiterOffset3 = Util.delimiterOffset(str, i, length, c);
            int iDelimiterOffset4 = Util.delimiterOffset(str, i, iDelimiterOffset3, c2);
            String strTrimSubstring4 = Util.trimSubstring(str, i, iDelimiterOffset4);
            if (iDelimiterOffset4 < iDelimiterOffset3) {
                strTrimSubstring = Util.trimSubstring(str, iDelimiterOffset4 + 1, iDelimiterOffset3);
            } else {
                strTrimSubstring = "";
            }
            if (strTrimSubstring4.equalsIgnoreCase("expires")) {
                try {
                    expires = parseExpires(strTrimSubstring, 0, strTrimSubstring.length());
                    z3 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (strTrimSubstring4.equalsIgnoreCase("max-age")) {
                maxAge = parseMaxAge(strTrimSubstring);
                z3 = true;
            } else if (strTrimSubstring4.equalsIgnoreCase("domain")) {
                domain = parseDomain(strTrimSubstring);
                z4 = false;
            } else if (strTrimSubstring4.equalsIgnoreCase(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
                str2 = strTrimSubstring;
            } else if (strTrimSubstring4.equalsIgnoreCase("secure")) {
                z = true;
            } else if (strTrimSubstring4.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = iDelimiterOffset3 + 1;
            c = ';';
            c2 = '=';
        }
        long j3 = Long.MIN_VALUE;
        if (maxAge != Long.MIN_VALUE) {
            if (maxAge != -1) {
                if (maxAge <= 9223372036854775L) {
                    j2 = maxAge * 1000;
                } else {
                    j2 = Long.MAX_VALUE;
                }
                j3 = j + j2;
                if (j3 < j || j3 > 253402300799999L) {
                    j3 = 253402300799999L;
                }
            } else {
                j3 = expires;
            }
        }
        String strHost = httpUrl.host();
        if (domain == null) {
            domain = strHost;
            cookie = null;
        } else {
            if (!domainMatch(strHost, domain)) {
                return null;
            }
            cookie = null;
        }
        if (strHost.length() != domain.length() && PublicSuffixDatabase.get().getEffectiveTldPlusOne(domain) == null) {
            return cookie;
        }
        String strSubstring = "/";
        if (str2 != null && str2.startsWith("/")) {
            strSubstring = str2;
        } else {
            String strEncodedPath = httpUrl.encodedPath();
            int iLastIndexOf = strEncodedPath.lastIndexOf(47);
            if (iLastIndexOf != 0) {
                strSubstring = strEncodedPath.substring(0, iLastIndexOf);
            }
        }
        return new Cookie(strTrimSubstring2, strTrimSubstring3, j3, domain, strSubstring, z, z2, z4, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long parseExpires(java.lang.String r15, int r16, int r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cookie.parseExpires(java.lang.String, int, int):long");
    }

    public static int dateCharacterOffset(String str, int i, int i2, boolean z) {
        boolean z2;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= ' ' ? !(cCharAt >= 127 || (cCharAt >= '0' && (cCharAt <= '9' || (cCharAt < 'a' ? !(cCharAt < 'A' ? cCharAt != ':' : cCharAt > 'Z') : cCharAt <= 'z')))) : cCharAt == '\t') {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.name = str;
        this.value = str2;
        this.expiresAt = j;
        this.domain = str3;
        this.path = str4;
        this.secure = z;
        this.httpOnly = z2;
        this.hostOnly = z3;
        this.persistent = z4;
    }
}
