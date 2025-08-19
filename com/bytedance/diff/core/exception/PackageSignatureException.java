package com.bytedance.diff.core.exception;

/* loaded from: classes35.dex */
public class PackageSignatureException extends PatchException {
    @Override // com.bytedance.diff.core.exception.PatchException
    public int getErrorCode() {
        return 1006;
    }

    public PackageSignatureException(String str) {
        super(str);
    }

    public PackageSignatureException(String str, Throwable th) {
        super(str, th);
    }
}
