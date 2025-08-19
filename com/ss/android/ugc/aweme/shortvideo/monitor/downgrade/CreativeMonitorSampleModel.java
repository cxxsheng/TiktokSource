package com.ss.android.ugc.aweme.shortvideo.monitor.downgrade;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CreativeMonitorSampleModel {

    @SerializedName("samples")
    public final ArrayList<SampleMobs> samples;

    private Object[] getObjects() {
        return new Object[]{this.samples};
    }

    public final CreativeMonitorSampleModel copy(ArrayList<SampleMobs> samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        return new CreativeMonitorSampleModel(samples);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreativeMonitorSampleModel) {
            return CheckNpe.checkEqual(((CreativeMonitorSampleModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreativeMonitorSampleModel:%s", getObjects());
    }

    public final ArrayList<SampleMobs> getSamples() {
        return this.samples;
    }

    public CreativeMonitorSampleModel() {
        this(new ArrayList());
    }

    public CreativeMonitorSampleModel(ArrayList<SampleMobs> samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        this.samples = samples;
    }
}
