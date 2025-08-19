package com.ss.android.ugc.aweme.innerpush.tools;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class NinePatchDiv implements Serializable {

    @SerializedName("end")
    public final int end;

    @SerializedName("start")
    public final int start;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.start), Integer.valueOf(this.end)};
    }

    public final NinePatchDiv copy(int i, int i2) {
        return new NinePatchDiv(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NinePatchDiv) {
            return CheckNpe.checkEqual(((NinePatchDiv) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NinePatchDiv:%s,%s", getObjects());
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public NinePatchDiv() {
        this(0, 0);
    }

    public NinePatchDiv(int i, int i2) {
        this.start = i;
        this.end = i2;
    }
}
