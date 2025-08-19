package com.bytedance.android.sdk.bdticketguard;

import X.C813300Vob;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public final class AttestationLocalException extends RuntimeException {
    public final String errorMessage;
    public final int localErrorCode;
    public final C813300Vob snapshot;

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getLocalErrorCode() {
        return this.localErrorCode;
    }

    public final C813300Vob getSnapshot() {
        return this.snapshot;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Attestation local exception, error code: ");
        sb.append(this.localErrorCode);
        sb.append(", error message: ");
        sb.append(this.errorMessage);
        return StringBuilderCache.release(sb);
    }

    public AttestationLocalException(int i, String str, Throwable th) {
        this(null, i, str, th);
    }

    public AttestationLocalException(C813300Vob c813300Vob, int i, String str, Throwable th) {
        super(str, th);
        this.snapshot = c813300Vob;
        this.localErrorCode = i;
        this.errorMessage = str;
    }
}
