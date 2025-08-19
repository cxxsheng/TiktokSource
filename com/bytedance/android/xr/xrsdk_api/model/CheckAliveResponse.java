package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CheckAliveResponse {

    @SerializedName("alive")
    public final boolean alive;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.alive)};
    }

    public final CheckAliveResponse copy(boolean z) {
        return new CheckAliveResponse(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckAliveResponse) {
            return CheckNpe.checkEqual(((CheckAliveResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CheckAliveResponse:%s", getObjects());
    }

    public final boolean getAlive() {
        return this.alive;
    }

    public CheckAliveResponse() {
        this(false);
    }

    public CheckAliveResponse(boolean z) {
        this.alive = z;
    }
}
