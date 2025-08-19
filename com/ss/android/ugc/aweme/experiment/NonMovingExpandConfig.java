package com.ss.android.ugc.aweme.experiment;

import com.coremedia.iso.boxes.FreeBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class NonMovingExpandConfig {

    @SerializedName(FreeBox.TYPE)
    public int freeThreshold;

    @SerializedName("gc")
    public int gcThreshold;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.freeThreshold), Integer.valueOf(this.gcThreshold)};
    }

    public final NonMovingExpandConfig copy(int i, int i2) {
        return new NonMovingExpandConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NonMovingExpandConfig) {
            return CheckNpe.checkEqual(((NonMovingExpandConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NonMovingExpandConfig:%s,%s", getObjects());
    }

    public final int getFreeThreshold() {
        return this.freeThreshold;
    }

    public final int getGcThreshold() {
        return this.gcThreshold;
    }

    public NonMovingExpandConfig() {
        this(0, 0);
    }

    public final void setFreeThreshold(int i) {
        this.freeThreshold = i;
    }

    public final void setGcThreshold(int i) {
        this.gcThreshold = i;
    }

    public NonMovingExpandConfig(int i, int i2) {
        this.freeThreshold = i;
        this.gcThreshold = i2;
    }
}
