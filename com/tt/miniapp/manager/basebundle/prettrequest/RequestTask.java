package com.tt.miniapp.manager.basebundle.prettrequest;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public final class RequestTask {
    public final String data;
    public final ExtraParam extraParam;
    public final Map<String, String> headers;
    public final String method;
    public final String responseType;
    public Uri uri;
    public final String url;

    public static final class ExtraParam {
        public static final ExtraParam DEFAULT = new ExtraParam(false, false, false);
        public final boolean appendHostCommonParams;
        public final boolean appendHostCookie;
        public final boolean usePrefetchCache;

        public static final class Builder {
            public boolean appendHostCommonParams;
            public boolean appendHostCookie;
            public boolean usePrefetchCache;

            public static Builder create() {
                return new Builder();
            }

            public ExtraParam build() {
                return new ExtraParam(this.usePrefetchCache, this.appendHostCookie, this.appendHostCommonParams);
            }

            public Builder appendHostCommonParams(boolean z) {
                this.appendHostCommonParams = z;
                return this;
            }

            public Builder appendHostCookie(boolean z) {
                this.appendHostCookie = z;
                return this;
            }

            public Builder usePrefetchCache(boolean z) {
                this.usePrefetchCache = z;
                return this;
            }
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{usePrefetchCache: ");
            sb.append(this.usePrefetchCache);
            sb.append(", appendHostCookie: ");
            sb.append(this.appendHostCookie);
            sb.append(", appendHostCommonParams: ");
            sb.append(this.appendHostCommonParams);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public ExtraParam(boolean z, boolean z2, boolean z3) {
            this.usePrefetchCache = z;
            this.appendHostCookie = z2;
            this.appendHostCommonParams = z3;
        }
    }

    public final ExtraParam getExtraParam() {
        ExtraParam extraParam = this.extraParam;
        if (extraParam == null) {
            return ExtraParam.DEFAULT;
        }
        return extraParam;
    }

    private Uri getUri() {
        if (this.uri == null) {
            this.uri = Uri.parse(this.url);
        }
        return this.uri;
    }

    public String getHost() {
        return getUri().getHost();
    }

    public String getPath() {
        return getUri().getPath();
    }

    public static final class Builder {
        public String data;
        public ExtraParam extraParam;
        public Map<String, String> headers;
        public final String method;
        public String responseType;
        public final String url;

        public RequestTask build() {
            return new RequestTask(this.url, this.method, this.responseType, this.headers, this.data, this.extraParam);
        }

        public Builder data(String str) {
            this.data = str;
            return this;
        }

        public Builder extraParam(ExtraParam extraParam) {
            this.extraParam = extraParam;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            this.headers = map;
            return this;
        }

        public Builder responseType(String str) {
            this.responseType = str;
            return this;
        }

        public Builder(String str, String str2) {
            this.url = str;
            this.method = str2;
        }

        public static Builder create(String str, String str2) {
            return new Builder(str, str2);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{url: ");
        sb.append(this.url);
        sb.append(", method: ");
        sb.append(this.method);
        sb.append(", data: ");
        sb.append(this.data);
        sb.append(", header: ");
        sb.append(this.headers);
        sb.append(", responseType: ");
        sb.append(this.responseType);
        sb.append(", extraParam: ");
        sb.append(this.extraParam);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RequestTask(String str, String str2, String str3, Map<String, String> map, String str4, ExtraParam extraParam) {
        this.url = str;
        this.method = str2;
        this.responseType = str3;
        this.headers = map == null ? new HashMap<>() : map;
        this.data = str4;
        this.extraParam = extraParam;
    }
}
