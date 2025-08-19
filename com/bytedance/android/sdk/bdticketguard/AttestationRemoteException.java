package com.bytedance.android.sdk.bdticketguard;

import X.C813300Vob;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class AttestationRemoteException extends NonRetryableException {
    public final int errorCode;
    public final String logId;
    public final C813300Vob snapshot;

    public final Object[] LIZ() {
        return new Object[]{this.snapshot, Integer.valueOf(this.errorCode), this.logId};
    }

    public final AttestationRemoteException copy(C813300Vob c813300Vob, int i, String str) {
        return new AttestationRemoteException(c813300Vob, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AttestationRemoteException) {
            return CheckNpe.checkEqual(((AttestationRemoteException) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return CheckNpe.toStringFormat("AttestationRemoteException:%s,%s,%s", LIZ());
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final C813300Vob getSnapshot() {
        return this.snapshot;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Attestation failed, error code: ");
        sb.append(this.errorCode);
        sb.append(", logId: ");
        sb.append(this.logId);
        return StringBuilderCache.release(sb);
    }

    public AttestationRemoteException(C813300Vob c813300Vob, int i, String str) {
        this.snapshot = c813300Vob;
        this.errorCode = i;
        this.logId = str;
    }
}
