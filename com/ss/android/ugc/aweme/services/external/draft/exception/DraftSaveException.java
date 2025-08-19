package com.ss.android.ugc.aweme.services.external.draft.exception;

/* loaded from: classes.dex */
public final class DraftSaveException extends Throwable {
    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public DraftSaveException(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
