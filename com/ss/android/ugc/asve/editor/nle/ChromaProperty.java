package com.ss.android.ugc.asve.editor.nle;

import X.C1096060eWH;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentChromaChannel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ChromaProperty {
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
        this(C1096060eWH.LIZ, C1096060eWH.LIZ);
    }

    public ChromaProperty(DoubleValue intensity, DoubleValue shadow) {
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        Intrinsics.checkNotNullParameter(shadow, "shadow");
        this.intensity = intensity;
        this.shadow = shadow;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChromaProperty(NLESegmentChromaChannel segment, NLETrackSlot slot, NLEMatrix nLEMatrix) {
        this(new DoubleValue(segment.LIZJ()), new DoubleValue(segment.LIZLLL()));
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
    }
}
