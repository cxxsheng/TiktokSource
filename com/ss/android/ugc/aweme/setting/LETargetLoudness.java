package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class LETargetLoudness implements Serializable {

    @SerializedName("edit_target_lufs")
    public final int editTargetLufs;

    @SerializedName("record_target_lufs")
    public final int recordTargetLufs;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.recordTargetLufs), Integer.valueOf(this.editTargetLufs)};
    }

    public final LETargetLoudness copy(int i, int i2) {
        return new LETargetLoudness(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LETargetLoudness) {
            return CheckNpe.checkEqual(((LETargetLoudness) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LETargetLoudness:%s,%s", getObjects());
    }

    public final int getEditTargetLufs() {
        return this.editTargetLufs;
    }

    public final int getRecordTargetLufs() {
        return this.recordTargetLufs;
    }

    public LETargetLoudness() {
        this(-12, -18);
    }

    public LETargetLoudness(int i, int i2) {
        this.recordTargetLufs = i;
        this.editTargetLufs = i2;
    }
}
