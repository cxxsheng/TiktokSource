package com.bytedance.android.sdk.bdticketguard;

/* loaded from: classes13.dex */
public final class AttestationAlreadyFinishedException extends NonRetryableException {
    public final AttestationResult lastResult;

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Attestation already finished";
    }

    public final AttestationResult getLastResult() {
        return this.lastResult;
    }

    public AttestationAlreadyFinishedException(AttestationResult attestationResult) {
        this.lastResult = attestationResult;
    }
}
