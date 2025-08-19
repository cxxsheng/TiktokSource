package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoKeyframe;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class BrightnessFilterProperty extends AbstractC2389101IXp {
    public final DoubleValue intensity;

    private Object[] getObjects() {
        return new Object[]{this.intensity};
    }

    public final BrightnessFilterProperty copy(DoubleValue intensity) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        return new BrightnessFilterProperty(intensity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BrightnessFilterProperty) {
            return CheckNpe.checkEqual(((BrightnessFilterProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BrightnessFilterProperty:%s", getObjects());
    }

    public final DoubleValue getIntensity() {
        return this.intensity;
    }

    public BrightnessFilterProperty() {
        this(C2389111IXq.LIZ);
    }

    public BrightnessFilterProperty(DoubleValue intensity) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        this.intensity = intensity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrightnessFilterProperty(VideoKeyframe frame) {
        this(new DoubleValue(VideoKeyframe.getBrightnessValueNative(frame.LIZJ)));
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
    }
}
