package com.bytedance.diff.core.exception;

/* loaded from: classes35.dex */
public class PackageVerifyException extends PatchException {
    public final int mErrorCode;

    @Override // com.bytedance.diff.core.exception.PatchException
    public int getErrorCode() {
        return this.mErrorCode;
    }

    public PackageVerifyException(int i, String str) {
        super(str);
        this.mErrorCode = i;
    }
}
