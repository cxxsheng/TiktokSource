package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class CmdData implements Serializable {

    @SerializedName("cmd_type")
    public final int cmdType;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.cmdType)};
    }

    public final CmdData copy(int i) {
        return new CmdData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CmdData) {
            return CheckNpe.checkEqual(((CmdData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CmdData:%s", LIZ());
    }

    public final int getCmdType() {
        return this.cmdType;
    }

    public CmdData() {
        this(0);
    }

    public CmdData(int i) {
        this.cmdType = i;
    }
}
