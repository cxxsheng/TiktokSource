package com.bytedance.vmsdk.worker;

/* loaded from: classes39.dex */
public class VmSdkException extends Exception {
    public int mCode;
    public String mMessage;

    public int getCode() {
        return this.mCode;
    }

    public VmSdkException(int i, String str) {
        super(str);
        this.mCode = i;
    }

    public static void throwVmSdkException(int i, String str) throws VmSdkException {
        throw new VmSdkException(i, str);
    }
}
