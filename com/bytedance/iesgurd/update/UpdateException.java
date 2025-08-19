package com.bytedance.iesgurd.update;

/* loaded from: classes26.dex */
public final class UpdateException extends RuntimeException {
    public final int code;

    public final int getCode() {
        return this.code;
    }

    public UpdateException(int i, String str) {
        super(str);
        this.code = i;
    }

    public UpdateException(ErrorCode errorCode, String str) {
        this(errorCode.getCode(), str == null ? "" : str);
    }
}
