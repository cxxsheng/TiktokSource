package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AppLogDBExceptionOptConfig {
    public final boolean batchSessionTransactionOpt;
    public final boolean batchSessionWindowErrorOpt;
    public final boolean queueTableWindowErrorOpt;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.batchSessionTransactionOpt), Boolean.valueOf(this.batchSessionWindowErrorOpt), Boolean.valueOf(this.queueTableWindowErrorOpt)};
    }

    public final AppLogDBExceptionOptConfig copy(boolean z, boolean z2, boolean z3) {
        return new AppLogDBExceptionOptConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppLogDBExceptionOptConfig) {
            return CheckNpe.checkEqual(((AppLogDBExceptionOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AppLogDBExceptionOptConfig:%s,%s,%s", getObjects());
    }

    public final boolean getBatchSessionTransactionOpt() {
        return this.batchSessionTransactionOpt;
    }

    public final boolean getBatchSessionWindowErrorOpt() {
        return this.batchSessionWindowErrorOpt;
    }

    public final boolean getQueueTableWindowErrorOpt() {
        return this.queueTableWindowErrorOpt;
    }

    public AppLogDBExceptionOptConfig() {
        this(false, false, false);
    }

    public AppLogDBExceptionOptConfig(boolean z, boolean z2, boolean z3) {
        this.batchSessionTransactionOpt = z;
        this.batchSessionWindowErrorOpt = z2;
        this.queueTableWindowErrorOpt = z3;
    }
}
