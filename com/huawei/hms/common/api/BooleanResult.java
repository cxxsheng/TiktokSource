package com.huawei.hms.common.api;

import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;
import com.ss.android.ugc.aweme.services.NitaOptAB;

/* loaded from: classes3.dex */
public class BooleanResult extends Result {
    public final Status myStatus;
    public final boolean resultValue;

    @Override // com.huawei.hms.support.api.client.Result
    public Status getStatus() {
        return this.myStatus;
    }

    public boolean getValue() {
        return this.resultValue;
    }

    public final int hashCode() {
        boolean z = this.resultValue;
        return (z ? 1 : 0) + ((this.myStatus.hashCode() + NitaOptAB.OPEN_ALL) * 77);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BooleanResult)) {
            return false;
        }
        BooleanResult booleanResult = (BooleanResult) obj;
        if (this.resultValue == booleanResult.getValue() && this.myStatus.equals(booleanResult.getStatus())) {
            return true;
        }
        return false;
    }

    public BooleanResult(Status status, boolean z) {
        Preconditions.checkNotNull(status, "status cannot be null");
        this.myStatus = status;
        this.resultValue = z;
    }
}
