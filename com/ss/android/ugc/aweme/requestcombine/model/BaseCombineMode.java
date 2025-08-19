package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class BaseCombineMode {

    @SerializedName("content_type")
    public String contentType;

    @SerializedName("http_code")
    public int httpCode;

    public final String getContentType() {
        return this.contentType;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setHttpCode(int i) {
        this.httpCode = i;
    }
}
