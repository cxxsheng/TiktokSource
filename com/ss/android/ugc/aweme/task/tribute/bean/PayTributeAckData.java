package com.ss.android.ugc.aweme.task.tribute.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes19.dex */
public final class PayTributeAckData {

    @SerializedName("acked_ts")
    public int ackedTs;

    @SerializedName("do_action")
    public boolean doAction;

    @SerializedName("expire_state")
    public boolean expire;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.expire), Integer.valueOf(this.ackedTs), Boolean.valueOf(this.doAction)};
    }

    public final PayTributeAckData copy(boolean z, int i, boolean z2) {
        return new PayTributeAckData(z, i, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PayTributeAckData) {
            return CheckNpe.checkEqual(((PayTributeAckData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PayTributeAckData:%s,%s,%s", getObjects());
    }

    public final int getAckedTs() {
        return this.ackedTs;
    }

    public final boolean getDoAction() {
        return this.doAction;
    }

    public final boolean getExpire() {
        return this.expire;
    }

    public PayTributeAckData() {
        this(false, 0, false);
    }

    public final void setAckedTs(int i) {
        this.ackedTs = i;
    }

    public final void setDoAction(boolean z) {
        this.doAction = z;
    }

    public final void setExpire(boolean z) {
        this.expire = z;
    }

    public PayTributeAckData(boolean z, int i, boolean z2) {
        this.expire = z;
        this.ackedTs = i;
        this.doAction = z2;
    }
}
