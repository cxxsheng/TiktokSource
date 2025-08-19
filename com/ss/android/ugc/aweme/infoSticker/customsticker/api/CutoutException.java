package com.ss.android.ugc.aweme.infoSticker.customsticker.api;

/* loaded from: classes42.dex */
public final class CutoutException extends Exception {
    public final int errCode;
    public final String errMsg;
    public final String message;

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public CutoutException(String str, int i, String str2) {
        this.message = str;
        this.errCode = i;
        this.errMsg = str2;
    }
}
