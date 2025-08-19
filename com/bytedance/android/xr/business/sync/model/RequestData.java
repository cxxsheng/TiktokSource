package com.bytedance.android.xr.business.sync.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class RequestData {
    public final int requestType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.requestType)};
    }

    public final RequestData copy(int i) {
        return new RequestData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RequestData) {
            return CheckNpe.checkEqual(((RequestData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RequestData:%s", getObjects());
    }

    public final int getRequestType() {
        return this.requestType;
    }

    public RequestData() {
        this(0);
    }

    public RequestData(int i) {
        this.requestType = i;
    }
}
