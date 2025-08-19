package com.ss.android.ugc.aweme.services.external.draft.exception;

/* loaded from: classes2.dex */
public final class DraftQueryException extends Throwable {
    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public DraftQueryException(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
