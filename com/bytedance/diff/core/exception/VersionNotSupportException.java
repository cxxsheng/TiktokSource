package com.bytedance.diff.core.exception;

/* loaded from: classes35.dex */
public class VersionNotSupportException extends PatchException {
    @Override // com.bytedance.diff.core.exception.PatchException
    public int getErrorCode() {
        return 1002;
    }

    public VersionNotSupportException(String str) {
        super(str);
    }
}
