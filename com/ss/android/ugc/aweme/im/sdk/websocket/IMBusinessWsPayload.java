package com.ss.android.ugc.aweme.im.sdk.websocket;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class IMBusinessWsPayload implements Serializable {

    @SerializedName("action")
    public final int action;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.action)};
    }

    public final IMBusinessWsPayload copy(int i) {
        return new IMBusinessWsPayload(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMBusinessWsPayload) {
            return CheckNpe.checkEqual(((IMBusinessWsPayload) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMBusinessWsPayload:%s", LIZ());
    }

    public final int getAction() {
        return this.action;
    }

    public IMBusinessWsPayload(int i) {
        this.action = i;
    }
}
