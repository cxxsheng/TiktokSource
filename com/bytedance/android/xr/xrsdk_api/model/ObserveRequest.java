package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ObserveRequest {
    public int observe;
    public long room_id;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.observe), Long.valueOf(this.room_id)};
    }

    public final ObserveRequest copy(int i, long j) {
        return new ObserveRequest(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ObserveRequest) {
            return CheckNpe.checkEqual(((ObserveRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ObserveRequest:%s,%s", getObjects());
    }

    public final int getObserve() {
        return this.observe;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final void setObserve(int i) {
        this.observe = i;
    }

    public final void setRoom_id(long j) {
        this.room_id = j;
    }

    public ObserveRequest(int i, long j) {
        this.observe = i;
        this.room_id = j;
    }
}
