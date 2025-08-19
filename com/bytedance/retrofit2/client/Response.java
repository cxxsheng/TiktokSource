package com.bytedance.retrofit2.client;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes21.dex */
public final class Response {
    public final TypedInput body;
    public Object extraInfo;
    public final List<Header> headers;
    public String message;
    public final String reason;
    public final int status;
    public String traceCode;
    public final String url;

    public TypedInput getBody() {
        return this.body;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public List<Header> getHeaders() {
        return this.headers;
    }

    public String getReason() {
        return this.reason;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTraceCode() {
        return this.traceCode;
    }

    public String getUrl() {
        return this.url;
    }

    public String message() {
        return this.message;
    }

    public boolean isSuccessful() {
        int i = this.status;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setTraceCode(String str) {
        this.traceCode = str;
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

    public Response(String str, int i, String str2, List<Header> list, TypedInput typedInput) {
        if (str != null) {
            if (i >= 200) {
                if (str2 != null) {
                    if (list != null) {
                        this.url = str;
                        this.status = i;
                        this.reason = str2;
                        this.headers = Collections.unmodifiableList(new ArrayList(list));
                        this.body = typedInput;
                        return;
                    }
                    throw new IllegalArgumentException("headers == null");
                }
                throw new IllegalArgumentException("reason == null");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid status code: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("url == null");
    }
}
