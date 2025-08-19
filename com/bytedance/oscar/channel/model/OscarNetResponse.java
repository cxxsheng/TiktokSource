package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public final class OscarNetResponse {
    public int resHttpStatusCode;
    public int resType;
    public String resURL = "";
    public Map<String, String> resHeaders = new LinkedHashMap();

    @SerializedName("HTTPBodyBase64")
    public String httpBodyBase64 = "";

    public final String getHttpBodyBase64() {
        return this.httpBodyBase64;
    }

    public final Map<String, String> getResHeaders() {
        return this.resHeaders;
    }

    public final int getResHttpStatusCode() {
        return this.resHttpStatusCode;
    }

    public final int getResType() {
        return this.resType;
    }

    public final String getResURL() {
        return this.resURL;
    }

    public final void setHttpBodyBase64(String str) {
        this.httpBodyBase64 = str;
    }

    public final void setResHeaders(Map<String, String> map) {
        this.resHeaders = map;
    }

    public final void setResHttpStatusCode(int i) {
        this.resHttpStatusCode = i;
    }

    public final void setResType(int i) {
        this.resType = i;
    }

    public final void setResURL(String str) {
        this.resURL = str;
    }
}
