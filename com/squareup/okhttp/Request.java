package com.squareup.okhttp;

import X.C1292090jcS;
import X.C1A7O;
import X.C1A7S;
import X.C1A87;
import X.C2178441A7j;
import X.C2178511A7q;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.List;

/* loaded from: classes41.dex */
public final class Request {
    public final C1A87 body;
    public volatile CacheControl cacheControl;
    public final C1A7S headers;
    public volatile URI javaNetUri;
    public volatile URL javaNetUrl;
    public final String method;
    public final Object tag;
    public final HttpUrl url;

    public C1A87 body() {
        return this.body;
    }

    public C1A7S headers() {
        return this.headers;
    }

    public HttpUrl httpUrl() {
        return this.url;
    }

    public String method() {
        return this.method;
    }

    public Object tag() {
        return this.tag;
    }

    public static class Builder {
        public C1A87 body;
        public C1A7O headers;
        public String method;
        public Object tag;
        public HttpUrl url;

        public Builder get() {
            method("GET", null);
            return this;
        }

        public Builder head() {
            method("HEAD", null);
            return this;
        }

        public Builder() {
            this.method = "GET";
            this.headers = new C1A7O();
        }

        public Request build() {
            if (this.url != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }

        public Builder delete() {
            long j = 0;
            C1292090jcS.LIZ(j, j, j);
            delete(new C2178511A7q(0, new byte[0]));
            return this;
        }

        public Builder tag(Object obj) {
            this.tag = obj;
            return this;
        }

        public Builder delete(C1A87 c1a87) {
            method("DELETE", c1a87);
            return this;
        }

        public Builder headers(C1A7S c1a7s) {
            this.headers = c1a7s.LIZJ();
            return this;
        }

        public Builder patch(C1A87 c1a87) {
            method("PATCH", c1a87);
            return this;
        }

        public Builder post(C1A87 c1a87) {
            method("POST", c1a87);
            return this;
        }

        public Builder put(C1A87 c1a87) {
            method("PUT", c1a87);
            return this;
        }

        public Builder removeHeader(String str) {
            this.headers.LJFF(str);
            return this;
        }

        public Builder url(HttpUrl httpUrl) {
            if (httpUrl != null) {
                this.url = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("url == null");
        }

        public Builder(Request request) {
            this.url = request.url;
            this.method = request.method;
            this.body = request.body;
            this.tag = request.tag;
            this.headers = request.headers.LIZJ();
        }

        public Builder cacheControl(CacheControl cacheControl) {
            String string = cacheControl.toString();
            if (string.isEmpty()) {
                removeHeader("Cache-Control");
                return this;
            }
            header("Cache-Control", string);
            return this;
        }

        public Builder url(URL url) {
            HttpUrl httpUrlLIZ;
            if (url != null) {
                String string = url.toString();
                HttpUrl.Builder builder = new HttpUrl.Builder();
                if (builder.LIZJ(null, string) == HttpUrl.Builder.ParseResult.SUCCESS && (httpUrlLIZ = builder.LIZ()) != null) {
                    url(httpUrlLIZ);
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected url: ");
                sb.append(url);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new IllegalArgumentException("url == null");
        }

        public Builder url(String str) {
            HttpUrl httpUrlLIZ;
            String strRelease = str;
            if (strRelease != null) {
                if (strRelease.regionMatches(true, 0, "ws:", 0, 3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("http:");
                    sb.append(strRelease.substring(3));
                    strRelease = StringBuilderCache.release(sb);
                } else if (strRelease.regionMatches(true, 0, "wss:", 0, 4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("https:");
                    sb2.append(strRelease.substring(4));
                    strRelease = StringBuilderCache.release(sb2);
                }
                HttpUrl.Builder builder = new HttpUrl.Builder();
                if (builder.LIZJ(null, strRelease) == HttpUrl.Builder.ParseResult.SUCCESS && (httpUrlLIZ = builder.LIZ()) != null) {
                    url(httpUrlLIZ);
                    return this;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("unexpected url: ");
                sb3.append(strRelease);
                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
            }
            throw new IllegalArgumentException("url == null");
        }

        public Builder addHeader(String str, String str2) {
            this.headers.LIZ(str, str2);
            return this;
        }

        public Builder header(String str, String str2) {
            C1A7O c1a7o = this.headers;
            c1a7o.getClass();
            C1A7O.LJ(str, str2);
            c1a7o.LJFF(str);
            c1a7o.LIZJ(str, str2);
            return this;
        }

        public Builder method(String str, C1A87 c1a87) {
            if (str != null && str.length() != 0) {
                if (c1a87 != null) {
                    if (!C2178441A7j.LIZIZ(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("method ");
                        sb.append(str);
                        sb.append(" must not have a request body.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else if (C2178441A7j.LIZJ(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("method ");
                    sb2.append(str);
                    sb2.append(" must have a request body.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                this.method = str;
                this.body = c1a87;
                return this;
            }
            throw new IllegalArgumentException("method == null || method.length() == 0");
        }
    }

    public Builder newBuilder() {
        return new Builder();
    }

    public String urlString() {
        return this.url.LJIIIIZZ;
    }

    public CacheControl cacheControl() throws NumberFormatException {
        CacheControl cacheControl = this.cacheControl;
        if (cacheControl == null) {
            CacheControl cacheControl2 = CacheControl.parse(this.headers);
            this.cacheControl = cacheControl2;
            return cacheControl2;
        }
        return cacheControl;
    }

    public boolean isHttps() {
        return this.url.LIZ.equals("https");
    }

    public URI uri() throws IOException {
        try {
            URI uri = this.javaNetUri;
            if (uri == null) {
                URI uriLJIILL = this.url.LJIILL();
                this.javaNetUri = uriLJIILL;
                return uriLJIILL;
            }
            return uri;
        } catch (IllegalStateException e) {
            throw new IOException(e.getMessage());
        }
    }

    public URL url() {
        URL url = this.javaNetUrl;
        if (url == null) {
            HttpUrl httpUrl = this.url;
            httpUrl.getClass();
            try {
                URL url2 = new URL(httpUrl.LJIIIIZZ);
                this.javaNetUrl = url2;
                return url2;
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
        return url;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", tag=");
        Object obj = this.tag;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String header(String str) {
        return this.headers.LIZ(str);
    }

    public List<String> headers(String str) {
        return this.headers.LJ(str);
    }

    public Request(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers.LIZLLL();
        this.body = builder.body;
        Object obj = builder.tag;
        this.tag = obj == null ? this : obj;
    }
}
