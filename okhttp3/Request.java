package okhttp3;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* loaded from: classes21.dex */
public final class Request {
    public final RequestBody body;
    public volatile CacheControl cacheControl;
    public final Headers headers;
    public final String method;
    public final HttpUrl originUrl;
    public final Map<Class<?>, Object> tags;
    public final HttpUrl url;

    public RequestBody body() {
        return this.body;
    }

    public Headers headers() {
        return this.headers;
    }

    public String method() {
        return this.method;
    }

    public HttpUrl originUrl() {
        return this.originUrl;
    }

    public HttpUrl url() {
        return this.url;
    }

    public static class Builder {
        public RequestBody body;
        public Headers.Builder headers;
        public String method;
        public HttpUrl originUrl;
        public Map<Class<?>, Object> tags;
        public HttpUrl url;

        public Builder delete() {
            delete(Util.EMPTY_REQUEST);
            return this;
        }

        public Builder get() {
            method("GET", null);
            return this;
        }

        public Builder head() {
            method("HEAD", null);
            return this;
        }

        public Builder() {
            this.tags = Collections.emptyMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public Request build() {
            if (this.url != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }

        public Builder headers(Headers headers) {
            this.headers = headers.newBuilder();
            return this;
        }

        public Builder patch(RequestBody requestBody) {
            method("PATCH", requestBody);
            return this;
        }

        public Builder post(RequestBody requestBody) {
            method("POST", requestBody);
            return this;
        }

        public Builder put(RequestBody requestBody) {
            method("PUT", requestBody);
            return this;
        }

        public Builder removeHeader(String str) {
            this.headers.removeAll(str);
            return this;
        }

        public Builder tag(Object obj) {
            tag(Object.class, obj);
            return this;
        }

        public Builder delete(RequestBody requestBody) {
            method("DELETE", requestBody);
            return this;
        }

        public Builder originUrl(HttpUrl httpUrl) {
            if (httpUrl != null) {
                this.originUrl = httpUrl;
                return this;
            }
            throw new NullPointerException("originUrl == null");
        }

        public Builder url(HttpUrl httpUrl) {
            if (httpUrl != null) {
                this.url = httpUrl;
                return this;
            }
            throw new NullPointerException("url == null");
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
            if (url != null) {
                url(HttpUrl.get(url.toString()));
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public Builder(Request request) {
            Map<Class<?>, Object> linkedHashMap;
            this.tags = Collections.emptyMap();
            this.url = request.url;
            this.method = request.method;
            this.body = request.body;
            if (request.tags.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(request.tags);
            }
            this.tags = linkedHashMap;
            this.headers = request.headers.newBuilder();
            this.originUrl = request.originUrl;
        }

        public Builder originUrl(String str) {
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
                originUrl(HttpUrl.get(strRelease));
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public Builder url(String str) {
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
                url(HttpUrl.get(strRelease));
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public Builder addHeader(String str, String str2) {
            this.headers.add(str, str2);
            return this;
        }

        public Builder header(String str, String str2) {
            this.headers.set(str, str2);
            return this;
        }

        public <T> Builder tag(Class<? super T> cls, T t2) {
            if (cls != null) {
                if (t2 == null) {
                    this.tags.remove(cls);
                    return this;
                }
                if (this.tags.isEmpty()) {
                    this.tags = new LinkedHashMap();
                }
                this.tags.put(cls, cls.cast(t2));
                return this;
            }
            throw new NullPointerException("type == null");
        }

        public Builder method(String str, RequestBody requestBody) {
            if (str != null) {
                if (str.length() != 0) {
                    if (requestBody != null) {
                        if (!HttpMethod.permitsRequestBody(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("method ");
                            sb.append(str);
                            sb.append(" must not have a request body.");
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else if (HttpMethod.requiresRequestBody(str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("method ");
                        sb2.append(str);
                        sb2.append(" must have a request body.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                    this.method = str;
                    this.body = requestBody;
                    return this;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }
    }

    public boolean isHttps() {
        return this.url.isHttps();
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public Object tag() {
        return tag(Object.class);
    }

    public CacheControl cacheControl() {
        CacheControl cacheControl = this.cacheControl;
        if (cacheControl == null) {
            CacheControl cacheControl2 = CacheControl.parse(this.headers);
            this.cacheControl = cacheControl2;
            return cacheControl2;
        }
        return cacheControl;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String header(String str) {
        return this.headers.get(str);
    }

    public List<String> headers(String str) {
        return this.headers.values(str);
    }

    public <T> T tag(Class<? extends T> cls) {
        return cls.cast(this.tags.get(cls));
    }

    public Request(Builder builder) {
        this.url = builder.url;
        this.originUrl = builder.originUrl;
        this.method = builder.method;
        this.headers = builder.headers.build();
        this.body = builder.body;
        this.tags = Util.immutableMap(builder.tags);
    }
}
