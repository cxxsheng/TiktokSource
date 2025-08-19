package com.tt.miniapp.audio;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RecordError {
    public final int errCode;
    public final String errMsg;
    public final RecordErrorType errType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.errCode), this.errMsg, this.errType};
    }

    public final RecordError copy(int i, String errMsg, RecordErrorType errType) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errType, "errType");
        return new RecordError(i, errMsg, errType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordError) {
            return CheckNpe.checkEqual(((RecordError) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordError:%s,%s,%s", getObjects());
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final RecordErrorType getErrType() {
        return this.errType;
    }

    public RecordError(int i, String errMsg, RecordErrorType errType) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errType, "errType");
        this.errCode = i;
        this.errMsg = errMsg;
        this.errType = errType;
    }
}
