package com.ss.android.ugc.music_legacy;

/* loaded from: classes44.dex */
public class DownloadException extends Exception {
    public int errorCode;
    public String errorMsg;
    public String errorUrl;

    public DownloadException() {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getErrorUrl() {
        return this.errorUrl;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setErrorUrl(String str) {
        this.errorUrl = str;
    }

    public DownloadException(int i, String str) {
        super(str);
        this.errorCode = i;
        this.errorMsg = str;
    }

    public DownloadException(int i, String str, String str2) {
        super(str);
        this.errorCode = i;
        this.errorMsg = str;
        this.errorUrl = str2;
    }
}
