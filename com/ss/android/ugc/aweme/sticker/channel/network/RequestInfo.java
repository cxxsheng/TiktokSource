package com.ss.android.ugc.aweme.sticker.channel.network;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class RequestInfo {
    public long contentLength;
    public String errorMsg;
    public boolean needAddCommonParams;
    public JSONObject paramsMap;
    public String requestType;
    public long timeOut;
    public final String url;

    public final long getContentLength() {
        return this.contentLength;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final boolean getNeedAddCommonParams() {
        return this.needAddCommonParams;
    }

    public final JSONObject getParamsMap() {
        return this.paramsMap;
    }

    public final String getRequestType() {
        return this.requestType;
    }

    public final long getTimeOut() {
        return this.timeOut;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setContentLength(long j) {
        this.contentLength = j;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setNeedAddCommonParams(boolean z) {
        this.needAddCommonParams = z;
    }

    public final void setParamsMap(JSONObject jSONObject) {
        this.paramsMap = jSONObject;
    }

    public final void setRequestType(String str) {
        this.requestType = str;
    }

    public final void setTimeOut(long j) {
        this.timeOut = j;
    }

    public RequestInfo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.contentLength = -1L;
    }
}
