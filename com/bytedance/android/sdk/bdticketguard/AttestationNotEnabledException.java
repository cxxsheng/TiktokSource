package com.bytedance.android.sdk.bdticketguard;

/* loaded from: classes13.dex */
public final class AttestationNotEnabledException extends NonRetryableException {
    @Override // java.lang.Throwable
    public String getMessage() {
        return "Attestation is disabled";
    }
}
