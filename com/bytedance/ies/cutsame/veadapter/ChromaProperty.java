package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoKeyframe;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class ChromaProperty extends AbstractC2389101IXp {
    public final DoubleValue intensity;
    public final DoubleValue shadow;

    private Object[] getObjects() {
        return new Object[]{this.intensity, this.shadow};
    }

    public final ChromaProperty copy(DoubleValue intensity, DoubleValue shadow) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        Intrinsics.checkNotNullParameter(shadow, "shadow");
        return new ChromaProperty(intensity, shadow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChromaProperty) {
            return CheckNpe.checkEqual(((ChromaProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChromaProperty:%s,%s", getObjects());
    }

    public final DoubleValue getIntensity() {
        return this.intensity;
    }

    public final DoubleValue getShadow() {
        return this.shadow;
    }

    public ChromaProperty() {
        this(C2389111IXq.LIZ, C2389111IXq.LIZ);
    }

    public ChromaProperty(VideoKeyframe frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
        DoubleValue doubleValue = new DoubleValue(VideoKeyframe.getChromaIntensityNative(frame.LIZJ));
        frame.LIZ();
        this(doubleValue, new DoubleValue(VideoKeyframe.getChromaShadowNative(frame.LIZJ)));
    }

    public ChromaProperty(DoubleValue intensity, DoubleValue shadow) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        Intrinsics.checkNotNullParameter(shadow, "shadow");
        this.intensity = intensity;
        this.shadow = shadow;
    }
}
