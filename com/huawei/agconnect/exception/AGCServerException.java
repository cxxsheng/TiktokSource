package com.huawei.agconnect.exception;

/* loaded from: classes37.dex */
public class AGCServerException extends AGCException {
    public int retCode;

    public AGCServerException(String str, int i) {
        super(str, i);
    }

    public AGCServerException(String str, int i, int i2) {
        this(str, i);
        this.retCode = i2;
    }

    public int getRetCode() {
        return this.retCode;
    }
}
