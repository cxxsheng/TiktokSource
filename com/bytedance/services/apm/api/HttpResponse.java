package com.bytedance.services.apm.api;

import java.util.Map;

/* loaded from: classes3.dex */
public class HttpResponse {
    public Map<String, String> headers;
    public byte[] responseBytes;
    public int statusCode;

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public byte[] getResponseBytes() {
        return this.responseBytes;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public HttpResponse(int i, byte[] bArr) {
        this.statusCode = i;
        this.responseBytes = bArr;
    }

    public HttpResponse(int i, Map<String, String> map, byte[] bArr) {
        this.statusCode = i;
        this.headers = map;
        this.responseBytes = bArr;
    }
}
