package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class XrGamePrepareData {
    public long owner;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.owner)};
    }

    public final XrGamePrepareData copy(long j) {
        return new XrGamePrepareData(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrGamePrepareData) {
            return CheckNpe.checkEqual(((XrGamePrepareData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrGamePrepareData:%s", getObjects());
    }

    public final long getOwner() {
        return this.owner;
    }

    public XrGamePrepareData() {
        this(-1L);
    }

    public final void setOwner(long j) {
        this.owner = j;
    }

    public XrGamePrepareData(long j) {
        this.owner = j;
    }
}
