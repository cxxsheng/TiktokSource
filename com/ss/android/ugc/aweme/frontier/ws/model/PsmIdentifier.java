package com.ss.android.ugc.aweme.frontier.ws.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class PsmIdentifier {
    public final int method;
    public final int service;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.service), Integer.valueOf(this.method)};
    }

    public final PsmIdentifier copy(int i, int i2) {
        return new PsmIdentifier(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PsmIdentifier) {
            return CheckNpe.checkEqual(((PsmIdentifier) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PsmIdentifier:%s,%s", getObjects());
    }

    public final int getMethod() {
        return this.method;
    }

    public final int getService() {
        return this.service;
    }

    public PsmIdentifier(int i, int i2) {
        this.service = i;
        this.method = i2;
    }
}
