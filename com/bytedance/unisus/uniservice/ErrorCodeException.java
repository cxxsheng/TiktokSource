package com.bytedance.unisus.uniservice;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class ErrorCodeException extends IOException {
    public final int code;
    public final int subCode;

    public ErrorCodeException(int i, int i2, String str) {
        super(str);
        this.code = i;
        this.subCode = i2;
    }
}
