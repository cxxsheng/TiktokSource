package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DispatchRequest {
    public final String dispatch_data;
    public final int dispatch_type;
    public final long room_id;
    public final int room_type;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.room_id), Integer.valueOf(this.room_type), Integer.valueOf(this.dispatch_type), this.dispatch_data};
    }

    public final DispatchRequest copy(long j, int i, int i2, String dispatch_data) {
        Intrinsics.checkNotNullParameter(dispatch_data, "dispatch_data");
        return new DispatchRequest(j, i, i2, dispatch_data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DispatchRequest) {
            return CheckNpe.checkEqual(((DispatchRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DispatchRequest:%s,%s,%s,%s", getObjects());
    }

    public final String getDispatch_data() {
        return this.dispatch_data;
    }

    public final int getDispatch_type() {
        return this.dispatch_type;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final int getRoom_type() {
        return this.room_type;
    }

    public DispatchRequest(long j, int i, int i2, String dispatch_data) {
        Intrinsics.checkNotNullParameter(dispatch_data, "dispatch_data");
        this.room_id = j;
        this.room_type = i;
        this.dispatch_type = i2;
        this.dispatch_data = dispatch_data;
    }
}
