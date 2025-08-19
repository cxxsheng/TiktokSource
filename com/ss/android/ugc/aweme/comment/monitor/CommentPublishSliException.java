package com.ss.android.ugc.aweme.comment.monitor;

/* loaded from: classes18.dex */
public final class CommentPublishSliException extends Exception {
    public final long errorCode;
    public final String errorMsg;

    public final long getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public CommentPublishSliException(String str, long j) {
        super(str);
        this.errorMsg = str;
        this.errorCode = j;
    }
}
