package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FakeExceptionConfig {

    @SerializedName("enable_upload")
    public final int enableUpload;

    @SerializedName("exception_probability")
    public final double exProbability;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.enableUpload), Double.valueOf(this.exProbability)};
    }

    public final FakeExceptionConfig copy(int i, double d) {
        return new FakeExceptionConfig(i, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FakeExceptionConfig) {
            return CheckNpe.checkEqual(((FakeExceptionConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FakeExceptionConfig:%s,%s", getObjects());
    }

    public final int getEnableUpload() {
        return this.enableUpload;
    }

    public final double getExProbability() {
        return this.exProbability;
    }

    public FakeExceptionConfig() {
        this(0, 0.5d);
    }

    public FakeExceptionConfig(int i, double d) {
        this.enableUpload = i;
        this.exProbability = d;
    }
}
