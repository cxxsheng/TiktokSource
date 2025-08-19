package com.ss.android.ugc.aweme.im.format.base.network;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes29.dex */
public final class CustomApiServerException extends Exception {
    public final int errorCode;
    public String errorMsg;
    public String extra;
    public String logId;
    public String prompt;
    public String url;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = CustomApiServerException, url = ");
        sb.append(this.url);
        sb.append(", logId = ");
        sb.append(this.logId);
        sb.append(", errorCode = ");
        sb.append(this.errorCode);
        sb.append(", errorMsg = ");
        sb.append(this.errorMsg);
        sb.append(", prompt = ");
        sb.append(this.prompt);
        sb.append(", extra = ");
        sb.append(this.extra);
        return StringBuilderCache.release(sb);
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setPrompt(String str) {
        this.prompt = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public CustomApiServerException(int i, String str, String str2) {
        boolean z;
        this.errorCode = i;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.url = "";
        } else {
            this.url = str;
        }
        if (str2 != null && str2.length() != 0) {
            this.logId = str2;
        } else {
            this.logId = "";
        }
    }
}
