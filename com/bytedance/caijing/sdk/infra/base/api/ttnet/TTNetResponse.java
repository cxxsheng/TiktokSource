package com.bytedance.caijing.sdk.infra.base.api.ttnet;

import java.io.InputStream;
import java.util.Map;

/* loaded from: classes35.dex */
public final class TTNetResponse {
    public String body;
    public Map<String, String> headers;
    public InputStream inputSteam;
    public String reason;
    public String url;
    public int code = -999999;
    public int status = -999999;

    public final String getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final InputStream getInputSteam() {
        return this.inputSteam;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setBody(String str) {
        this.body = str;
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

    public final void setReason(String str) {
        this.reason = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
