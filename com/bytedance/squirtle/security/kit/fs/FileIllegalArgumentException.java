package com.bytedance.squirtle.security.kit.fs;

/* loaded from: classes21.dex */
public final class FileIllegalArgumentException extends IllegalArgumentException {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    public FileIllegalArgumentException(String str) {
        super(str);
        this.msg = str;
    }
}
