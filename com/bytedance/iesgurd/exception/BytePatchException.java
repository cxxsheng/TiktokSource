package com.bytedance.iesgurd.exception;

/* loaded from: classes26.dex */
public final class BytePatchException extends RuntimeException {
    public final int code;

    public final int getCode() {
        return this.code;
    }

    public BytePatchException(int i, String str) {
        super(str);
        this.code = i;
    }
}
