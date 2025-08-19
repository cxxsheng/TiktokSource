package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CheckExtra implements Serializable {

    @SerializedName("status_code")
    public final int checkCode;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.checkCode)};
    }

    public final CheckExtra copy(int i) {
        return new CheckExtra(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckExtra) {
            return CheckNpe.checkEqual(((CheckExtra) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CheckExtra:%s", LIZ());
    }

    public final int getCheckCode() {
        return this.checkCode;
    }

    public CheckExtra() {
        this(0);
    }

    public CheckExtra(int i) {
        this.checkCode = i;
    }
}
