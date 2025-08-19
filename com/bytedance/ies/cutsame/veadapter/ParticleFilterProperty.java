package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoKeyframe;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class ParticleFilterProperty extends AbstractC2389101IXp {
    public final DoubleValue intensity;

    private Object[] getObjects() {
        return new Object[]{this.intensity};
    }

    public final ParticleFilterProperty copy(DoubleValue intensity) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        return new ParticleFilterProperty(intensity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ParticleFilterProperty) {
            return CheckNpe.checkEqual(((ParticleFilterProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ParticleFilterProperty:%s", getObjects());
    }

    public final DoubleValue getIntensity() {
        return this.intensity;
    }

    public ParticleFilterProperty() {
        this(C2389111IXq.LIZ);
    }

    public ParticleFilterProperty(DoubleValue intensity) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        this.intensity = intensity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParticleFilterProperty(VideoKeyframe frame) {
        this(new DoubleValue(VideoKeyframe.getParticleValueNative(frame.LIZJ)));
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
    }
}
