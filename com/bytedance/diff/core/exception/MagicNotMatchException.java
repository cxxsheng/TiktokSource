package com.bytedance.diff.core.exception;

/* loaded from: classes35.dex */
public class MagicNotMatchException extends PatchException {
    @Override // com.bytedance.diff.core.exception.PatchException
    public int getErrorCode() {
        return 1001;
    }

    public MagicNotMatchException(String str) {
        super(str);
    }
}
