package com.sina.weibo.sdk.auth;

/* loaded from: classes3.dex */
public class WbConnectErrorMessage {
    public String errorCode;
    public String errorMessage;

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public WbConnectErrorMessage() {
        this.errorMessage = "not install weibo client!!!!!";
        this.errorCode = "8000";
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public WbConnectErrorMessage(String str, String str2) {
        this.errorMessage = str;
        this.errorCode = str2;
    }
}
