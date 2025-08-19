package com.bytedance.ott.sourceui.api.common.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes26.dex */
public final class CastUrlRedirectResult {
    public String failMsg;
    public String originUrl;
    public String redirectUrl;
    public Integer httpCode = -1;
    public int errorCode = -1;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getFailMsg() {
        return this.failMsg;
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final String getOriginUrl() {
        return this.originUrl;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CastUrlRedirectResult{httpCode=");
        sb.append(this.httpCode);
        sb.append(", erroCode=");
        sb.append(this.errorCode);
        sb.append(", failMsg=");
        sb.append(this.failMsg);
        sb.append(", redirectUrl=");
        sb.append(this.redirectUrl);
        sb.append('\'');
        sb.append(", originUrl=");
        sb.append(this.originUrl);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setFailMsg(String str) {
        this.failMsg = str;
    }

    public final void setHttpCode(Integer num) {
        this.httpCode = num;
    }

    public final void setOriginUrl(String str) {
        this.originUrl = str;
    }

    public final void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }
}
