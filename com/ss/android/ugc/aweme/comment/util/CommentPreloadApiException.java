package com.ss.android.ugc.aweme.comment.util;

/* loaded from: classes18.dex */
public final class CommentPreloadApiException extends RuntimeException {
    public int errorCode;
    public String errorMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public CommentPreloadApiException(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }
}
