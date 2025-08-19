package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class ImImageViewOpt {

    @SerializedName("gone_recycle")
    public boolean goneRecycle;

    @SerializedName("open")
    public boolean open;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.open), Boolean.valueOf(this.goneRecycle)};
    }

    public final ImImageViewOpt copy(boolean z, boolean z2) {
        return new ImImageViewOpt(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImImageViewOpt) {
            return CheckNpe.checkEqual(((ImImageViewOpt) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImImageViewOpt:%s,%s", getObjects());
    }

    public final boolean getGoneRecycle() {
        return this.goneRecycle;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public ImImageViewOpt() {
        this(false, false);
    }

    public final void setGoneRecycle(boolean z) {
        this.goneRecycle = z;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }

    public ImImageViewOpt(boolean z, boolean z2) {
        this.open = z;
        this.goneRecycle = z2;
    }
}
