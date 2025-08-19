package com.tt.miniapp.debug.devtool;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BdpDebugHttpResponse {
    public final String body;
    public final int code;
    public final String contentType;
    public final Map<String, String> headers;
    public final String reason;

    public final BdpDebugHttpResponse copy(int i, String reason, Map<String, String> headers, String str, String str2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new BdpDebugHttpResponse(i, reason, headers, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpDebugHttpResponse)) {
            return false;
        }
        BdpDebugHttpResponse bdpDebugHttpResponse = (BdpDebugHttpResponse) obj;
        return this.code == bdpDebugHttpResponse.code && Intrinsics.areEqual(this.reason, bdpDebugHttpResponse.reason) && Intrinsics.areEqual(this.headers, bdpDebugHttpResponse.headers) && Intrinsics.areEqual(this.body, bdpDebugHttpResponse.body) && Intrinsics.areEqual(this.contentType, bdpDebugHttpResponse.contentType);
    }

    public int hashCode() {
        int iHashCode = ((((this.code * 31) + this.reason.hashCode()) * 31) + this.headers.hashCode()) * 31;
        String str = this.body;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getReason() {
        return this.reason;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpDebugHttpResponse(code=");
        sb.append(this.code);
        sb.append(", reason='");
        sb.append(this.reason);
        sb.append("', headers=");
        sb.append(this.headers);
        sb.append(", body='");
        sb.append(this.body);
        sb.append("', contentType='");
        sb.append(this.contentType);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public BdpDebugHttpResponse(int i, String reason, Map<String, String> headers, String str, String str2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.code = i;
        this.reason = reason;
        this.headers = headers;
        this.body = str;
        this.contentType = str2;
    }
}
