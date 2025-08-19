package com.ss.android.ugc.aweme.local_test.model.livetest;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RequestData {
    public String body;
    public String content;
    public int contentLength;
    public String contentType;
    public String method;
    public String path;

    public final RequestData copy(String path, String method, String str, String str2, int i, String contentType) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return new RequestData(path, method, str, str2, i, contentType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestData)) {
            return false;
        }
        RequestData requestData = (RequestData) obj;
        return Intrinsics.areEqual(this.path, requestData.path) && Intrinsics.areEqual(this.method, requestData.method) && Intrinsics.areEqual(this.body, requestData.body) && Intrinsics.areEqual(this.content, requestData.content) && this.contentLength == requestData.contentLength && Intrinsics.areEqual(this.contentType, requestData.contentType);
    }

    public int hashCode() {
        int iHashCode = ((this.path.hashCode() * 31) + this.method.hashCode()) * 31;
        String str = this.body;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.contentLength) * 31) + this.contentType.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestData(path=");
        sb.append(this.path);
        sb.append(", method=");
        sb.append(this.method);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", contentLength=");
        sb.append(this.contentLength);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getContentLength() {
        return this.contentLength;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPath() {
        return this.path;
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setContentLength(int i) {
        this.contentLength = i;
    }

    public final void setContentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentType = str;
    }

    public final void setMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.method = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public RequestData(String path, String method, String str, String str2, int i, String contentType) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.path = path;
        this.method = method;
        this.body = str;
        this.content = str2;
        this.contentLength = i;
        this.contentType = contentType;
    }
}
