package com.ss.android.ugc.asve.editor.nle;

import X.C1096060eWH;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IntensityProperty {
    public final DoubleValue intensity;

    private Object[] getObjects() {
        return new Object[]{this.intensity};
    }

    public final IntensityProperty copy(DoubleValue intensity) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        return new IntensityProperty(intensity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntensityProperty) {
            return CheckNpe.checkEqual(((IntensityProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IntensityProperty:%s", getObjects());
    }

    public final DoubleValue getIntensity() {
        return this.intensity;
    }

    public IntensityProperty() {
        this(C1096060eWH.LIZ);
    }

    public IntensityProperty(DoubleValue intensity) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        this.intensity = intensity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntensityProperty(NLESegmentFilter segment, NLETrackSlot slot, NLEMatrix nLEMatrix) {
        this(new DoubleValue(segment.LJFF()));
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
    }
}
