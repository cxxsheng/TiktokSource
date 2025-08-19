package com.bytedance.retrofit2.client;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.OptConfig;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public final class Request {
    public final boolean addCommonParam;
    public final TypedOutput body;
    public final int commonParamLevel;
    public Object extraInfo;
    public final List<Header> headers;
    public boolean isBodyEncryptEnabled;
    public boolean isQueryEncryptEnabled;
    public final int maxLength;
    public final String method;
    public RetrofitMetrics metrics;
    public final int priorityLevel;
    public int queryFilterPriority;
    public final RequestBody requestBody;
    public final int requestPriorityLevel;
    public final boolean responseStreaming;
    public final String serviceType;
    public final Map<Class<?>, Object> tags;
    public URI uri;
    public final String url;

    public int getCommonParamLevel() {
        return this.commonParamLevel;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public List<Header> getHeaders() {
        return this.headers;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public String getMethod() {
        return this.method;
    }

    public RetrofitMetrics getMetrics() {
        return this.metrics;
    }

    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    public int getQueryFilterPriority() {
        return this.queryFilterPriority;
    }

    public RequestBody getRequestBody() {
        return this.requestBody;
    }

    public int getRequestPriorityLevel() {
        return this.requestPriorityLevel;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isAddCommonParam() {
        return this.addCommonParam;
    }

    public boolean isBodyEncryptEnabled() {
        return this.isBodyEncryptEnabled;
    }

    public boolean isQueryEncryptEnabled() {
        return this.isQueryEncryptEnabled;
    }

    public boolean isResponseStreaming() {
        return this.responseStreaming;
    }

    public static class Builder {
        public boolean addCommonParam;
        public TypedOutput body;
        public int commonParamLevel;
        public Object extraInfo;
        public List<Header> headers;
        public boolean isBodyEncryptEnabled;
        public boolean isQueryEncryptEnabled;
        public int maxLength;
        public String method;
        public RetrofitMetrics metrics;
        public int priorityLevel;
        public RequestBody requestBody;
        public int requestPriorityLevel;
        public boolean responseStreaming;
        public String serviceType;
        public Map<Class<?>, Object> tags;
        public String url;

        public Builder() {
            this.method = "GET";
        }

        public Builder get() {
            method("GET", null);
            return this;
        }

        public Builder head() {
            method("HEAD", null);
            return this;
        }

        public Request build() {
            if (this.url != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }

        public Builder headers(List<Header> list) {
            this.headers = list;
            return this;
        }

        public Builder maxLength(int i) {
            this.maxLength = i;
            return this;
        }

        public Builder priorityLevel(int i) {
            this.priorityLevel = i;
            return this;
        }

        public Builder requestPriorityLevel(int i) {
            this.requestPriorityLevel = i;
            return this;
        }

        public Builder responseStreaming(boolean z) {
            this.responseStreaming = z;
            return this;
        }

        public Builder serviceType(String str) {
            this.serviceType = str;
            return this;
        }

        public Builder setExtraInfo(Object obj) {
            this.extraInfo = obj;
            return this;
        }

        public Builder delete(TypedOutput typedOutput) {
            method("DELETE", typedOutput);
            return this;
        }

        public Builder patch(TypedOutput typedOutput) {
            method("PATCH", typedOutput);
            return this;
        }

        public Builder post(TypedOutput typedOutput) {
            method("POST", typedOutput);
            return this;
        }

        public Builder put(TypedOutput typedOutput) {
            method("PUT", typedOutput);
            return this;
        }

        public Builder tag(Object obj) {
            tag(Object.class, obj);
            return this;
        }

        public Builder url(String str) {
            if (str != null) {
                this.url = str;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public Builder(Request request) {
            this.method = request.method;
            this.url = request.url;
            LinkedList linkedList = new LinkedList();
            this.headers = linkedList;
            linkedList.addAll(request.headers);
            this.body = request.body;
            this.requestBody = request.requestBody;
            this.priorityLevel = request.priorityLevel;
            this.requestPriorityLevel = request.requestPriorityLevel;
            this.responseStreaming = request.responseStreaming;
            this.maxLength = request.maxLength;
            this.addCommonParam = request.addCommonParam;
            this.commonParamLevel = request.commonParamLevel;
            this.extraInfo = request.extraInfo;
            this.serviceType = request.serviceType;
            this.metrics = request.metrics;
            this.tags = request.tags;
            this.isQueryEncryptEnabled = request.isQueryEncryptEnabled;
            this.isBodyEncryptEnabled = request.isBodyEncryptEnabled;
        }

        public <T> Builder tag(Class<? super T> cls, T t2) {
            if (cls != null) {
                if (this.tags == null) {
                    this.tags = new HashMap();
                }
                if (t2 == null) {
                    this.tags.remove(cls);
                    return this;
                }
                this.tags.put(cls, cls.cast(t2));
                return this;
            }
            throw new NullPointerException("type == null");
        }

        public Builder method(String str, TypedOutput typedOutput) {
            TypedOutput typedOutput2;
            if (str != null) {
                if (str.length() != 0) {
                    if (typedOutput != null) {
                        typedOutput2 = typedOutput;
                        if (!Utils.permitsRequestBody(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("method ");
                            sb.append(str);
                            sb.append(" must not have a request body.");
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else {
                        typedOutput2 = typedOutput;
                        if (Utils.requiresRequestBody(str)) {
                            FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
                            formUrlEncodedTypedOutput.addField("body", "null");
                            typedOutput2 = formUrlEncodedTypedOutput;
                        }
                    }
                    this.method = str;
                    this.body = typedOutput2;
                    return this;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public Object tag() {
        return tag(Object.class);
    }

    public TypedOutput getBody() {
        RequestBody requestBody = this.requestBody;
        if (requestBody != null) {
            return Utils.convert(requestBody);
        }
        return this.body;
    }

    public String getHost() {
        URI uri = getUri();
        if (uri == null) {
            return null;
        }
        return uri.getHost();
    }

    public String getPath() {
        URI uri = getUri();
        if (uri == null) {
            return null;
        }
        return uri.getPath();
    }

    private URI getUri() {
        if (OptConfig.isEnableRequestOpt()) {
            if (this.uri == null) {
                synchronized (this) {
                    if (this.uri == null) {
                        this.uri = safeCreateUri(this.url);
                    }
                }
            }
            return this.uri;
        }
        return safeCreateUri(this.url);
    }

    public boolean isBypassDispatch() {
        List<Header> listHeaders = headers("x-tt-bypass-dp");
        if (listHeaders == null || listHeaders.size() <= 0 || !ProfileManager.VERSION.equals(listHeaders.get(0).getValue())) {
            return false;
        }
        return true;
    }

    public boolean isPureRequest() {
        List<Header> listHeaders = headers("x-metasec-bypass-ttnet-features");
        if (listHeaders == null || listHeaders.size() <= 0 || !ProfileManager.VERSION.equals(listHeaders.get(0).getValue())) {
            return false;
        }
        return true;
    }

    public void setBodyEncryptEnabled(boolean z) {
        this.isBodyEncryptEnabled = z;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public void setMetrics(RetrofitMetrics retrofitMetrics) {
        this.metrics = retrofitMetrics;
    }

    public void setQueryEncryptEnabled(boolean z) {
        this.isQueryEncryptEnabled = z;
    }

    public void setQueryFilterPriority(int i) {
        this.queryFilterPriority = i;
    }

    public <T> T tag(Class<? extends T> cls) {
        Map<Class<?>, Object> map = this.tags;
        if (map == null) {
            return null;
        }
        return cls.cast(map.get(cls));
    }

    public static URI createUriWithOutQuery(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                int iIndexOf = str.indexOf("?");
                if (iIndexOf > 0) {
                    str = str.substring(0, iIndexOf);
                }
                return URI.create(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.cli.Request", "curiwouq", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public static URI safeCreateUri(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return new URI(str);
            } catch (URISyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.cli.Request", "safcuri", "java/net/URISyntaxException", ProfileManager.VERSION);
                try {
                    return URI.create(str.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ret.cli.Request", "safcuri", "java/lang/Exception", ProfileManager.VERSION);
                    return createUriWithOutQuery(str);
                }
            }
        }
        return null;
    }

    public Header getFirstHeader(String str) {
        List<Header> list;
        if (str != null && (list = this.headers) != null) {
            for (Header header : list) {
                if (str.equalsIgnoreCase(header.getName())) {
                    return header;
                }
            }
        }
        return null;
    }

    public List<Header> headers(String str) {
        List<Header> list;
        ArrayList arrayList = null;
        if (str != null && (list = this.headers) != null) {
            for (Header header : list) {
                if (str.equalsIgnoreCase(header.getName())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(header);
                }
            }
        }
        return arrayList;
    }

    public Request(Builder builder) {
        String str = builder.url;
        if (str != null) {
            this.url = str;
            String str2 = builder.method;
            if (str2 != null) {
                this.method = str2;
                if (builder.headers == null) {
                    this.headers = Collections.emptyList();
                } else {
                    this.headers = Collections.unmodifiableList(new ArrayList(builder.headers));
                }
                this.body = builder.body;
                this.requestBody = builder.requestBody;
                this.priorityLevel = builder.priorityLevel;
                this.requestPriorityLevel = builder.requestPriorityLevel;
                this.responseStreaming = builder.responseStreaming;
                this.maxLength = builder.maxLength;
                this.addCommonParam = builder.addCommonParam;
                this.commonParamLevel = builder.commonParamLevel;
                this.extraInfo = builder.extraInfo;
                this.serviceType = builder.serviceType;
                this.metrics = builder.metrics;
                this.tags = builder.tags;
                this.isQueryEncryptEnabled = builder.isQueryEncryptEnabled;
                this.isBodyEncryptEnabled = builder.isBodyEncryptEnabled;
                return;
            }
            throw new NullPointerException("Method must not be null.");
        }
        throw new NullPointerException("URL must not be null.");
    }

    public Request(String str, String str2, List<Header> list, TypedOutput typedOutput, int i, boolean z, int i2, boolean z2, Object obj) {
        this(str, str2, list, typedOutput, null, i, 3, z, i2, z2, 0, obj, "", null);
    }

    public Request(String str, String str2, List<Header> list, TypedOutput typedOutput, RequestBody requestBody, int i, int i2, boolean z, int i3, boolean z2, int i4, Object obj, String str3, Map<Class<?>, Object> map) {
        if (str != null) {
            if (str2 != null) {
                this.method = str;
                this.url = str2;
                if (list == null) {
                    this.headers = Collections.emptyList();
                } else {
                    this.headers = Collections.unmodifiableList(new ArrayList(list));
                }
                this.body = typedOutput;
                this.requestBody = requestBody;
                this.priorityLevel = i;
                this.requestPriorityLevel = i2;
                this.responseStreaming = z;
                this.maxLength = i3;
                this.addCommonParam = z2;
                this.commonParamLevel = i4;
                this.extraInfo = obj;
                this.serviceType = str3;
                this.tags = map;
                return;
            }
            throw new NullPointerException("URL must not be null.");
        }
        throw new NullPointerException("Method must not be null.");
    }
}
