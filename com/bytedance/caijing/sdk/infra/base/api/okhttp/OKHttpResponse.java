package com.bytedance.caijing.sdk.infra.base.api.okhttp;

import java.io.InputStream;
import java.util.Map;

/* loaded from: classes43.dex */
public final class OKHttpResponse {
    public int code;
    public Map<String, String> headers;
    public InputStream inputSteam;
    public String message;

    public final int getCode() {
        return this.code;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final InputStream getInputSteam() {
        return this.inputSteam;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setInputSteam(InputStream inputStream) {
        this.inputSteam = inputStream;
    }

    public final void setMessage(String str) {
        this.message = str;
    }
}
