package com.ss.edgeai;

/* loaded from: classes41.dex */
public class EdgeAiException extends Exception {
    public final int errorCode;

    public static class ErrorCode {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return String.format("EdgeAIException: code = %d, msg = %s", Integer.valueOf(this.errorCode), getMessage());
    }

    public EdgeAiException(int i, String str) {
        super(str);
        this.errorCode = i;
    }
}
