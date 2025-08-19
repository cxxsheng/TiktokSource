package okhttp3;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okhttp3.ttnet.TTConfigManager;
import okio.Buffer;

/* loaded from: classes21.dex */
public final class HttpUrl {
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String fragment;
    public final String host;
    public final String password;
    public final List<String> pathSegments;
    public final int port;
    public final List<String> queryNamesAndValues;
    public final String scheme;
    public final String url;
    public final String username;

    public String fragment() {
        return this.fragment;
    }

    public String host() {
        return this.host;
    }

    public String password() {
        return this.password;
    }

    public List<String> pathSegments() {
        return this.pathSegments;
    }

    public int port() {
        return this.port;
    }

    public String scheme() {
        return this.scheme;
    }

    public String toString() {
        return this.url;
    }

    public String username() {
        return this.username;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public int pathSize() {
        return this.pathSegments.size();
    }

    public static final class Builder {
        public String encodedFragment;
        public final List<String> encodedPathSegments;
        public List<String> encodedQueryNamesAndValues;
        public String host;
        public String scheme;
        public String encodedUsername = "";
        public String encodedPassword = "";
        public int port = -1;

        public int effectivePort() {
            int i = this.port;
            if (i == -1) {
                return HttpUrl.defaultPort(this.scheme);
            }
            return i;
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }

        public HttpUrl build() {
            if (this.scheme != null) {
                if (this.host != null) {
                    return new HttpUrl(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private void pop() {
            if (this.encodedPathSegments.remove(r1.size() - 1).isEmpty() && !this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.set(r1.size() - 1, "");
            } else {
                this.encodedPathSegments.add("");
            }
        }

        public Builder reencodeForUri() {
            int size = this.encodedPathSegments.size();
            for (int i = 0; i < size; i++) {
                this.encodedPathSegments.set(i, HttpUrl.canonicalize(this.encodedPathSegments.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.encodedQueryNamesAndValues;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.encodedQueryNamesAndValues.get(i2);
                    if (str != null) {
                        this.encodedQueryNamesAndValues.set(i2, HttpUrl.canonicalize(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.encodedFragment;
            if (str2 != null) {
                this.encodedFragment = HttpUrl.canonicalize(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.encodedUsername.isEmpty() || !this.encodedPassword.isEmpty()) {
                sb.append(this.encodedUsername);
                if (!this.encodedPassword.isEmpty()) {
                    sb.append(':');
                    sb.append(this.encodedPassword);
                }
                sb.append('@');
            }
            String str2 = this.host;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.host);
                    sb.append(']');
                } else {
                    sb.append(this.host);
                }
            }
            if (this.port != -1 || this.scheme != null) {
                int iEffectivePort = effectivePort();
                String str3 = this.scheme;
                if (str3 == null || iEffectivePort != HttpUrl.defaultPort(str3)) {
                    sb.append(':');
                    sb.append(iEffectivePort);
                }
            }
            HttpUrl.pathSegmentsToString(sb, this.encodedPathSegments);
            if (this.encodedQueryNamesAndValues != null) {
                sb.append('?');
                HttpUrl.namesAndValuesToQueryString(sb, this.encodedQueryNamesAndValues);
            }
            if (this.encodedFragment != null) {
                sb.append('#');
                sb.append(this.encodedFragment);
            }
            return sb.toString();
        }

        public Builder addEncodedPathSegments(String str) {
            if (str != null) {
                addPathSegments(str, true);
                return this;
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public Builder addPathSegments(String str) {
            if (str != null) {
                addPathSegments(str, false);
                return this;
            }
            throw new NullPointerException("pathSegments == null");
        }

        private boolean isDot(String str) {
            if (!str.equals(".") && !str.equalsIgnoreCase("%2e")) {
                return false;
            }
            return true;
        }

        public Builder addEncodedPathSegment(String str) {
            if (str != null) {
                push(str, 0, str.length(), false, true);
                return this;
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        public Builder addPathSegment(String str) {
            if (str != null) {
                push(str, 0, str.length(), false, false);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        public Builder encodedFragment(String str) {
            String strCanonicalize;
            if (str != null) {
                strCanonicalize = HttpUrl.canonicalize(str, "", true, false, false, false);
            } else {
                strCanonicalize = null;
            }
            this.encodedFragment = strCanonicalize;
            return this;
        }

        public Builder encodedPassword(String str) {
            if (str != null) {
                this.encodedPassword = HttpUrl.canonicalize(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedPassword == null");
        }

        public Builder encodedQuery(String str) {
            List<String> listQueryStringToNamesAndValues;
            if (str != null) {
                listQueryStringToNamesAndValues = HttpUrl.queryStringToNamesAndValues(HttpUrl.canonicalize(str, " \"'<>#", true, false, true, true));
            } else {
                listQueryStringToNamesAndValues = null;
            }
            this.encodedQueryNamesAndValues = listQueryStringToNamesAndValues;
            return this;
        }

        public Builder encodedUsername(String str) {
            if (str != null) {
                this.encodedUsername = HttpUrl.canonicalize(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedUsername == null");
        }

        public Builder fragment(String str) {
            String strCanonicalize;
            if (str != null) {
                strCanonicalize = HttpUrl.canonicalize(str, "", false, false, false, false);
            } else {
                strCanonicalize = null;
            }
            this.encodedFragment = strCanonicalize;
            return this;
        }

        public Builder password(String str) {
            if (str != null) {
                this.encodedPassword = HttpUrl.canonicalize(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        public Builder port(int i) {
            if (i > 0 && i <= 65535) {
                this.port = i;
                return this;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unexpected port: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public Builder query(String str) {
            List<String> listQueryStringToNamesAndValues;
            if (str != null) {
                listQueryStringToNamesAndValues = HttpUrl.queryStringToNamesAndValues(HttpUrl.canonicalize(str, " \"'<>#", false, false, true, true));
            } else {
                listQueryStringToNamesAndValues = null;
            }
            this.encodedQueryNamesAndValues = listQueryStringToNamesAndValues;
            return this;
        }

        public Builder removeAllEncodedQueryParameters(String str) {
            if (str != null) {
                if (this.encodedQueryNamesAndValues == null) {
                    return this;
                }
                removeAllCanonicalQueryParameters(HttpUrl.canonicalize(str, " \"'<>#&=", true, false, true, true));
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public Builder removeAllQueryParameters(String str) {
            if (str != null) {
                if (this.encodedQueryNamesAndValues == null) {
                    return this;
                }
                removeAllCanonicalQueryParameters(HttpUrl.canonicalize(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
                return this;
            }
            throw new NullPointerException("name == null");
        }

        public Builder removePathSegment(int i) {
            this.encodedPathSegments.remove(i);
            if (this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add("");
            }
            return this;
        }

        public Builder username(String str) {
            if (str != null) {
                this.encodedUsername = HttpUrl.canonicalize(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        private boolean isDotDot(String str) {
            if (!str.equals("..") && !str.equalsIgnoreCase("%2e.") && !str.equalsIgnoreCase(".%2e") && !str.equalsIgnoreCase("%2e%2e")) {
                return false;
            }
            return true;
        }

        private void removeAllCanonicalQueryParameters(String str) {
            for (int size = this.encodedQueryNamesAndValues.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.encodedQueryNamesAndValues.get(size))) {
                    this.encodedQueryNamesAndValues.remove(size + 1);
                    this.encodedQueryNamesAndValues.remove(size);
                    if (this.encodedQueryNamesAndValues.isEmpty()) {
                        this.encodedQueryNamesAndValues = null;
                        return;
                    }
                }
            }
        }

        public Builder encodedPath(String str) {
            if (str != null) {
                if (str.startsWith("/")) {
                    resolvePath(str, 0, str.length());
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected encodedPath: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("encodedPath == null");
        }

        public Builder host(String str) {
            if (str != null) {
                String strCanonicalizeHost = canonicalizeHost(str, 0, str.length());
                if (strCanonicalizeHost != null) {
                    this.host = strCanonicalizeHost;
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected host: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("host == null");
        }

        public Builder scheme(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.scheme = "http";
                    return this;
                }
                if (str.equalsIgnoreCase("https")) {
                    this.scheme = "https";
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected scheme: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("scheme == null");
        }

        public Builder setEncodedQueryParameter(String str, String str2) {
            removeAllEncodedQueryParameters(str);
            addEncodedQueryParameter(str, str2);
            return this;
        }

        public Builder setQueryParameter(String str, String str2) {
            removeAllQueryParameters(str);
            addQueryParameter(str, str2);
            return this;
        }

        private Builder addPathSegments(String str, boolean z) {
            boolean z2;
            int i = 0;
            do {
                int iDelimiterOffset = Util.delimiterOffset(str, i, str.length(), "/\\");
                if (iDelimiterOffset < str.length()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                push(str, i, iDelimiterOffset, z2, z);
                i = iDelimiterOffset + 1;
            } while (i <= str.length());
            return this;
        }

        public static boolean shouldParseAuthority(int i, String str) {
            if (i < 2) {
                return false;
            }
            if (!TTConfigManager.isIgnoreSlashEnabled()) {
                return true;
            }
            if (TextUtils.isEmpty(str) || (!str.startsWith("https://") && !str.startsWith("http://"))) {
                return false;
            }
            return true;
        }

        public Builder addEncodedQueryParameter(String str, String str2) {
            String strCanonicalize;
            if (str != null) {
                if (this.encodedQueryNamesAndValues == null) {
                    this.encodedQueryNamesAndValues = new ArrayList();
                }
                this.encodedQueryNamesAndValues.add(HttpUrl.canonicalize(str, " \"'<>#&=", true, false, true, true));
                List<String> list = this.encodedQueryNamesAndValues;
                if (str2 != null) {
                    strCanonicalize = HttpUrl.canonicalize(str2, " \"'<>#&=", true, false, true, true);
                } else {
                    strCanonicalize = null;
                }
                list.add(strCanonicalize);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public Builder addQueryParameter(String str, String str2) {
            String strCanonicalize;
            if (str != null) {
                if (this.encodedQueryNamesAndValues == null) {
                    this.encodedQueryNamesAndValues = new ArrayList();
                }
                this.encodedQueryNamesAndValues.add(HttpUrl.canonicalize(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
                List<String> list = this.encodedQueryNamesAndValues;
                if (str2 != null) {
                    strCanonicalize = HttpUrl.canonicalize(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true);
                } else {
                    strCanonicalize = null;
                }
                list.add(strCanonicalize);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        public Builder setEncodedPathSegment(int i, String str) {
            if (str != null) {
                String strCanonicalize = HttpUrl.canonicalize(str, 0, str.length(), " \"<>^`{}|/\\?#", true, false, false, true, null);
                this.encodedPathSegments.set(i, strCanonicalize);
                if (!isDot(strCanonicalize) && !isDotDot(strCanonicalize)) {
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected path segment: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        public Builder setPathSegment(int i, String str) {
            if (str != null) {
                String strCanonicalize = HttpUrl.canonicalize(str, 0, str.length(), " \"<>^`{}|/\\?#", false, false, false, true, null);
                if (!isDot(strCanonicalize) && !isDotDot(strCanonicalize)) {
                    this.encodedPathSegments.set(i, strCanonicalize);
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected path segment: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("pathSegment == null");
        }

        public Builder parse(HttpUrl httpUrl, String str) throws NumberFormatException {
            char cCharAt;
            String str2 = str;
            int iSkipLeadingAsciiWhitespace = Util.skipLeadingAsciiWhitespace(str2, 0, str2.length());
            int iSkipTrailingAsciiWhitespace = Util.skipTrailingAsciiWhitespace(str2, iSkipLeadingAsciiWhitespace, str2.length());
            int iSchemeDelimiterOffset = schemeDelimiterOffset(str2, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace);
            if (iSchemeDelimiterOffset != -1) {
                str2 = str2;
                if (str2.regionMatches(true, iSkipLeadingAsciiWhitespace, "https:", 0, 6)) {
                    this.scheme = "https";
                    iSkipLeadingAsciiWhitespace += 6;
                } else {
                    str2 = str2;
                    if (str2.regionMatches(true, iSkipLeadingAsciiWhitespace, "http:", 0, 5)) {
                        this.scheme = "http";
                        iSkipLeadingAsciiWhitespace += 5;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        sb.append(str2.substring(0, iSchemeDelimiterOffset));
                        sb.append("'");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            } else if (httpUrl != null) {
                this.scheme = httpUrl.scheme;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int iSlashCount = slashCount(str2, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace);
            char c = '?';
            char c2 = '#';
            if (!shouldParseAuthority(iSlashCount, str2) && httpUrl != null && httpUrl.scheme.equals(this.scheme)) {
                this.encodedUsername = httpUrl.encodedUsername();
                this.encodedPassword = httpUrl.encodedPassword();
                this.host = httpUrl.host;
                this.port = httpUrl.port;
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
                if (iSkipLeadingAsciiWhitespace == iSkipTrailingAsciiWhitespace || str2.charAt(iSkipLeadingAsciiWhitespace) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
            } else {
                int i = iSkipLeadingAsciiWhitespace + iSlashCount;
                boolean z = false;
                boolean z2 = false;
                int i2 = i;
                while (true) {
                    iSkipLeadingAsciiWhitespace = Util.delimiterOffset(str2, i2, iSkipTrailingAsciiWhitespace, "@/\\?#");
                    if (iSkipLeadingAsciiWhitespace == iSkipTrailingAsciiWhitespace || (cCharAt = str2.charAt(iSkipLeadingAsciiWhitespace)) == 65535 || cCharAt == c2 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (!z) {
                            int iDelimiterOffset = Util.delimiterOffset(str2, i2, iSkipLeadingAsciiWhitespace, ':');
                            String strCanonicalize = HttpUrl.canonicalize(str2, i2, iDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.encodedUsername);
                                sb2.append("%40");
                                sb2.append(strCanonicalize);
                                strCanonicalize = StringBuilderCache.release(sb2);
                            }
                            this.encodedUsername = strCanonicalize;
                            if (iDelimiterOffset != iSkipLeadingAsciiWhitespace) {
                                str2 = str2;
                                this.encodedPassword = HttpUrl.canonicalize(str2, iDelimiterOffset + 1, iSkipLeadingAsciiWhitespace, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(this.encodedPassword);
                            sb3.append("%40");
                            str2 = str2;
                            sb3.append(HttpUrl.canonicalize(str2, i2, iSkipLeadingAsciiWhitespace, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
                            this.encodedPassword = StringBuilderCache.release(sb3);
                        }
                        i2 = iSkipLeadingAsciiWhitespace + 1;
                    }
                    c = '?';
                    c2 = '#';
                }
                int iPortColonOffset = portColonOffset(str2, i2, iSkipLeadingAsciiWhitespace);
                int i3 = iPortColonOffset + 1;
                if (i3 < iSkipLeadingAsciiWhitespace) {
                    this.host = canonicalizeHost(str2, i2, iPortColonOffset);
                    int port = parsePort(str2, i3, iSkipLeadingAsciiWhitespace);
                    this.port = port;
                    if (port == -1) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Invalid URL port: \"");
                        sb4.append(str2.substring(i3, iSkipLeadingAsciiWhitespace));
                        sb4.append('\"');
                        throw new IllegalArgumentException(StringBuilderCache.release(sb4));
                    }
                } else {
                    this.host = canonicalizeHost(str2, i2, iPortColonOffset);
                    this.port = HttpUrl.defaultPort(this.scheme);
                }
                if (this.host == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Invalid URL host: \"");
                    sb5.append(str2.substring(i2, iPortColonOffset));
                    sb5.append('\"');
                    throw new IllegalArgumentException(StringBuilderCache.release(sb5));
                }
            }
            int iDelimiterOffset2 = Util.delimiterOffset(str2, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace, "?#");
            resolvePath(str2, iSkipLeadingAsciiWhitespace, iDelimiterOffset2);
            if (iDelimiterOffset2 < iSkipTrailingAsciiWhitespace && str2.charAt(iDelimiterOffset2) == '?') {
                int iDelimiterOffset3 = Util.delimiterOffset(str2, iDelimiterOffset2, iSkipTrailingAsciiWhitespace, c2);
                this.encodedQueryNamesAndValues = HttpUrl.queryStringToNamesAndValues(HttpUrl.canonicalize(str2, iDelimiterOffset2 + 1, iDelimiterOffset3, " \"'<>#", true, false, true, true, null));
                iDelimiterOffset2 = iDelimiterOffset3;
            }
            if (iDelimiterOffset2 < iSkipTrailingAsciiWhitespace && str2.charAt(iDelimiterOffset2) == c2) {
                this.encodedFragment = HttpUrl.canonicalize(str2, 1 + iDelimiterOffset2, iSkipTrailingAsciiWhitespace, "", true, false, false, false, null);
            }
            return this;
        }

        public static String canonicalizeHost(String str, int i, int i2) {
            return Util.canonicalizeHost(HttpUrl.percentDecode(str, i, i2, false));
        }

        public static int parsePort(String str, int i, int i2) throws NumberFormatException {
            int i3;
            try {
                i3 = Integer.parseInt(HttpUrl.canonicalize(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        public static int portColonOffset(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != ':') {
                    if (cCharAt == '[') {
                        do {
                            i++;
                            if (i < i2) {
                            }
                        } while (str.charAt(i) != ']');
                    }
                    i++;
                } else {
                    return i;
                }
            }
            return i2;
        }

        public static int slashCount(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        private void resolvePath(String str, int i, int i2) {
            boolean z;
            int iDelimiterOffset = i;
            if (iDelimiterOffset == i2) {
                return;
            }
            char cCharAt = str.charAt(iDelimiterOffset);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.encodedPathSegments;
                list.set(list.size() - 1, "");
            } else {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add("");
                iDelimiterOffset++;
            }
            while (true) {
                int i3 = iDelimiterOffset;
                if (iDelimiterOffset < i2) {
                    iDelimiterOffset = Util.delimiterOffset(str, i3, i2, "/\\");
                    if (iDelimiterOffset < i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    push(str, i3, iDelimiterOffset, z, true);
                    if (z) {
                        iDelimiterOffset++;
                    }
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x003b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0017 A[EDGE_INSN: B:36:0x0017->B:8:0x0017 BREAK  A[LOOP:0: B:12:0x001d->B:48:0x001d], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int schemeDelimiterOffset(java.lang.String r7, int r8, int r9) {
            /*
                int r1 = r9 - r8
                r0 = 2
                r6 = -1
                if (r1 >= r0) goto L7
                return r6
            L7:
                char r0 = r7.charAt(r8)
                r5 = 90
                r4 = 122(0x7a, float:1.71E-43)
                r3 = 65
                r2 = 97
                if (r0 < r2) goto L18
                if (r0 <= r4) goto L1d
            L17:
                return r6
            L18:
                if (r0 < r3) goto L17
                if (r0 <= r5) goto L1d
                return r6
            L1d:
                int r8 = r8 + 1
                if (r8 >= r9) goto L17
                char r1 = r7.charAt(r8)
                if (r1 < r2) goto L2a
                if (r1 <= r4) goto L1d
                return r6
            L2a:
                if (r1 < r3) goto L2f
                if (r1 <= r5) goto L1d
                return r6
            L2f:
                r0 = 48
                if (r1 < r0) goto L3c
                r0 = 57
                if (r1 <= r0) goto L1d
            L37:
                r0 = 58
                if (r1 != r0) goto L17
                return r8
            L3c:
                r0 = 43
                if (r1 == r0) goto L1d
                r0 = 45
                if (r1 == r0) goto L1d
                r0 = 46
                if (r1 != r0) goto L37
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.schemeDelimiterOffset(java.lang.String, int, int):int");
        }

        private void push(String str, int i, int i2, boolean z, boolean z2) {
            String strCanonicalize = HttpUrl.canonicalize(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (isDot(strCanonicalize)) {
                return;
            }
            if (isDotDot(strCanonicalize)) {
                pop();
                return;
            }
            if (this.encodedPathSegments.get(r1.size() - 1).isEmpty()) {
                this.encodedPathSegments.set(r1.size() - 1, strCanonicalize);
            } else {
                this.encodedPathSegments.add(strCanonicalize);
            }
            if (z) {
                this.encodedPathSegments.add("");
            }
        }
    }

    public boolean isHttps() {
        return this.scheme.equals("https");
    }

    public int querySize() {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public URL url() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        return this.url.substring(this.url.indexOf(35) + 1);
    }

    public String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        namesAndValuesToQueryString(sb, this.queryNamesAndValues);
        return sb.toString();
    }

    public String redact() {
        Builder builderNewBuilder = newBuilder("/...");
        builderNewBuilder.username("");
        builderNewBuilder.password("");
        return builderNewBuilder.build().toString();
    }

    public String topPrivateDomain() {
        if (Util.verifyAsIpAddress(this.host)) {
            return null;
        }
        return PublicSuffixDatabase.get().getEffectiveTldPlusOne(this.host);
    }

    public String encodedPassword() {
        if (this.password.isEmpty()) {
            return "";
        }
        return this.url.substring(this.url.indexOf(58, this.scheme.length() + 3) + 1, this.url.indexOf(64));
    }

    public String encodedPath() {
        int iIndexOf = this.url.indexOf(47, this.scheme.length() + 3);
        String str = this.url;
        return this.url.substring(iIndexOf, Util.delimiterOffset(str, iIndexOf, str.length(), "?#"));
    }

    public List<String> encodedPathSegments() {
        int iIndexOf = this.url.indexOf(47, this.scheme.length() + 3);
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iDelimiterOffset) {
            int i = iIndexOf + 1;
            iIndexOf = Util.delimiterOffset(this.url, i, iDelimiterOffset, '/');
            arrayList.add(this.url.substring(i, iIndexOf));
        }
        return arrayList;
    }

    public String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iIndexOf = this.url.indexOf(63) + 1;
        String str = this.url;
        return this.url.substring(iIndexOf, Util.delimiterOffset(str, iIndexOf, str.length(), '#'));
    }

    public String encodedUsername() {
        if (this.username.isEmpty()) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        return this.url.substring(length, Util.delimiterOffset(str, length, str.length(), ":@"));
    }

    public Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.queryNamesAndValues.size();
        for (int i = 0; i < size; i += 2) {
            linkedHashSet.add(this.queryNamesAndValues.get(i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public URI uri() {
        Builder builderNewBuilder = newBuilder();
        builderNewBuilder.reencodeForUri();
        String string = builderNewBuilder.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public Builder newBuilder() {
        int i;
        Builder builder = new Builder();
        builder.scheme = this.scheme;
        builder.encodedUsername = encodedUsername();
        builder.encodedPassword = encodedPassword();
        builder.host = this.host;
        if (this.port != defaultPort(this.scheme)) {
            i = this.port;
        } else {
            i = -1;
        }
        builder.port = i;
        builder.encodedPathSegments.clear();
        builder.encodedPathSegments.addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        builder.encodedFragment = encodedFragment();
        return builder;
    }

    public static HttpUrl parse(String str) {
        try {
            return get(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static HttpUrl get(String str) throws NumberFormatException {
        Builder builder = new Builder();
        builder.parse(null, str);
        return builder.build();
    }

    public Builder newBuilder(String str) {
        try {
            Builder builder = new Builder();
            builder.parse(this, str);
            return builder;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public HttpUrl resolve(String str) {
        Builder builderNewBuilder = newBuilder(str);
        if (builderNewBuilder != null) {
            return builderNewBuilder.build();
        }
        return null;
    }

    public static int defaultPort(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return 443;
        }
        return -1;
    }

    public static HttpUrl get(URI uri) {
        return parse(uri.toString());
    }

    public boolean equals(Object obj) {
        if ((obj instanceof HttpUrl) && ((HttpUrl) obj).url.equals(this.url)) {
            return true;
        }
        return false;
    }

    public String queryParameterName(int i) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get(i * 2);
        }
        throw new IndexOutOfBoundsException();
    }

    public String queryParameterValue(int i) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public static HttpUrl get(URL url) {
        return parse(url.toString());
    }

    public String queryParameter(String str) {
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.queryNamesAndValues.get(i))) {
                return this.queryNamesAndValues.get(i + 1);
            }
        }
        return null;
    }

    public List<String> queryParameterValues(String str) {
        if (this.queryNamesAndValues == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.queryNamesAndValues.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.queryNamesAndValues.get(i))) {
                arrayList.add(this.queryNamesAndValues.get(i + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public HttpUrl(Builder builder) {
        List<String> listPercentDecode;
        this.scheme = builder.scheme;
        this.username = percentDecode(builder.encodedUsername, false);
        this.password = percentDecode(builder.encodedPassword, false);
        this.host = builder.host;
        this.port = builder.effectivePort();
        this.pathSegments = percentDecode(builder.encodedPathSegments, false);
        List<String> list = builder.encodedQueryNamesAndValues;
        if (list != null) {
            listPercentDecode = percentDecode(list, true);
        } else {
            listPercentDecode = null;
        }
        this.queryNamesAndValues = listPercentDecode;
        String str = builder.encodedFragment;
        this.fragment = str != null ? percentDecode(str, false) : null;
        this.url = builder.toString();
    }

    public static List<String> queryStringToNamesAndValues(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static String percentDecode(String str, boolean z) {
        return percentDecode(str, 0, str.length(), z);
    }

    public static void pathSegmentsToString(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static void namesAndValuesToQueryString(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    private List<String> percentDecode(List<String> list, boolean z) {
        String strPercentDecode;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            if (str != null) {
                strPercentDecode = percentDecode(str, z);
            } else {
                strPercentDecode = null;
            }
            arrayList.add(strPercentDecode);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static boolean percentEncoded(String str, int i, int i2) {
        int i3 = i + 2;
        if (i3 < i2 && str.charAt(i) == '%' && Util.decodeHexDigit(str.charAt(i + 1)) != -1 && Util.decodeHexDigit(str.charAt(i3)) != -1) {
            return true;
        }
        return false;
    }

    public static String percentDecode(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, i3);
                percentDecode(buffer, str, i3, i2, z);
                return buffer.readUtf8();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void percentDecode(okio.Buffer r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r4 = r6.codePointAt(r7)
            r0 = 37
            if (r4 != r0) goto L32
            int r3 = r7 + 2
            if (r3 >= r8) goto L3e
            int r0 = r7 + 1
            char r0 = r6.charAt(r0)
            int r2 = okhttp3.internal.Util.decodeHexDigit(r0)
            char r0 = r6.charAt(r3)
            int r1 = okhttp3.internal.Util.decodeHexDigit(r0)
            r0 = -1
            if (r2 == r0) goto L3e
            if (r1 == r0) goto L3e
            int r0 = r2 << 4
            int r0 = r0 + r1
            r5.writeByte(r0)
            r7 = r3
        L2c:
            int r0 = java.lang.Character.charCount(r4)
            int r7 = r7 + r0
            goto L0
        L32:
            r0 = 43
            if (r4 != r0) goto L3e
            if (r9 == 0) goto L3e
            r0 = 32
            r5.writeByte(r0)
            goto L2c
        L3e:
            r5.writeUtf8CodePoint(r4)
            goto L2c
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.percentDecode(okio.Buffer, java.lang.String, int, int, boolean):void");
    }

    public static String canonicalize(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return canonicalize(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    public static String canonicalize(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return canonicalize(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    public static String canonicalize(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1)) {
                if (iCodePointAt == 37) {
                    if (z && (!z2 || percentEncoded(str, iCharCount, i2))) {
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                } else if (iCodePointAt != 43 || !z3) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            Buffer buffer = new Buffer();
            buffer.writeUtf8(str, i, iCharCount);
            canonicalize(buffer, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return buffer.readUtf8();
        }
        return str.substring(i, i2);
    }

    public static void canonicalize(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        String str3;
        Buffer buffer2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    if (z) {
                        str3 = "+";
                    } else {
                        str3 = "%2B";
                    }
                    buffer.writeUtf8(str3);
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !percentEncoded(str, i, i2)))))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    if (charset != null && !charset.equals(Util.UTF_8)) {
                        buffer2.writeString(str, i, Character.charCount(iCodePointAt) + i, charset);
                    } else {
                        buffer2.writeUtf8CodePoint(iCodePointAt);
                    }
                    while (!buffer2.exhausted()) {
                        int i3 = buffer2.readByte() & 255;
                        buffer.writeByte(37);
                        char[] cArr = HEX_DIGITS;
                        buffer.writeByte((int) cArr[(i3 >> 4) & 15]);
                        buffer.writeByte((int) cArr[i3 & 15]);
                    }
                } else {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }
}
