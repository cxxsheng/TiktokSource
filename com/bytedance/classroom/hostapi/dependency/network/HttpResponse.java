package com.bytedance.classroom.hostapi.dependency.network;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class HttpResponse {
    public final byte[] body;
    public final List<NameValuePair> headers;
    public final String mimeType;
    public final String reason;
    public final Integer statusCode;
    public final InputStream stream;
    public final String url;

    public final HttpResponse copy(String str, Integer num, List<NameValuePair> list, String str2, byte[] bArr, InputStream inputStream, String str3) {
        return new HttpResponse(str, num, list, str2, bArr, inputStream, str3);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpResponse(url=");
        sb.append(this.url);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", mimeType=");
        sb.append(this.mimeType);
        sb.append(", body=");
        sb.append(Arrays.toString(this.body));
        sb.append(", stream=");
        sb.append(this.stream);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final List<NameValuePair> getHeaders() {
        return this.headers;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final InputStream getStream() {
        return this.stream;
    }

    public final String getUrl() {
        return this.url;
    }

    public HttpResponse() {
        this(null, null, null, null, null, null, null);
    }

    public int hashCode() {
        int iHashCode;
        int iIntValue;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String str = this.url;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Integer num = this.statusCode;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i2 = (i + iIntValue) * 31;
        List<NameValuePair> list = this.headers;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        String str2 = this.mimeType;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        byte[] bArr = this.body;
        if (bArr != null) {
            iHashCode4 = Arrays.hashCode(bArr);
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        InputStream inputStream = this.stream;
        if (inputStream != null) {
            iHashCode5 = inputStream.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (i5 + iHashCode5) * 31;
        String str3 = this.reason;
        if (str3 != null) {
            iHashCode6 = str3.hashCode();
        }
        return i6 + iHashCode6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        if (!Intrinsics.areEqual(this.url, httpResponse.url) || !Intrinsics.areEqual(this.statusCode, httpResponse.statusCode) || !Intrinsics.areEqual(this.headers, httpResponse.headers) || !Intrinsics.areEqual(this.mimeType, httpResponse.mimeType)) {
            return false;
        }
        byte[] bArr = this.body;
        if (bArr != null) {
            byte[] bArr2 = httpResponse.body;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (httpResponse.body != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.stream, httpResponse.stream) && Intrinsics.areEqual(this.reason, httpResponse.reason)) {
            return true;
        }
        return false;
    }

    public HttpResponse(String str, Integer num, List<NameValuePair> list, String str2, byte[] bArr, InputStream inputStream, String str3) {
        this.url = str;
        this.statusCode = num;
        this.headers = list;
        this.mimeType = str2;
        this.body = bArr;
        this.stream = inputStream;
        this.reason = str3;
    }
}
