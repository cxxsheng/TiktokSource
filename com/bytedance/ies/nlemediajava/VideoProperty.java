package com.bytedance.ies.nlemediajava;

import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoProperty {
    public final DoubleValue alpha;
    public final FloatArrayValue position;
    public final DoubleValue rotation;
    public final DoubleValue scale;

    private Object[] getObjects() {
        return new Object[]{this.alpha, this.position, this.rotation, this.scale};
    }

    public final VideoProperty copy(DoubleValue alpha, FloatArrayValue position, DoubleValue rotation, DoubleValue scale) {
        Intrinsics.checkNotNullParameter(alpha, "alpha");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(scale, "scale");
        return new VideoProperty(alpha, position, rotation, scale);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoProperty) {
            return CheckNpe.checkEqual(((VideoProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoProperty:%s,%s,%s,%s", getObjects());
    }

    public final DoubleValue getAlpha() {
        return this.alpha;
    }

    public final FloatArrayValue getPosition() {
        return this.position;
    }

    public final DoubleValue getRotation() {
        return this.rotation;
    }

    public final DoubleValue getScale() {
        return this.scale;
    }

    public VideoProperty(DoubleValue alpha, FloatArrayValue position, DoubleValue rotation, DoubleValue scale) {
        Intrinsics.checkNotNullParameter(alpha, "alpha");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(scale, "scale");
        this.alpha = alpha;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
    }

    public VideoProperty(NLESegmentVideo segment, NLETrackSlot slot, NLEMatrix nLEMatrix, boolean z) {
        float fLJIIL;
        int i;
        float fLJIILIIL;
        Float fValueOf;
        Float fValueOf2;
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
        DoubleValue doubleValue = new DoubleValue(segment.getAlpha());
        Float[] fArr = new Float[2];
        if (nLEMatrix != null && (fValueOf2 = Float.valueOf(nLEMatrix.LIZJ())) != null) {
            fLJIIL = fValueOf2.floatValue();
        } else {
            fLJIIL = slot.LJIIL();
        }
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        fArr[0] = Float.valueOf(fLJIIL * i);
        if (nLEMatrix != null && (fValueOf = Float.valueOf(nLEMatrix.LIZLLL())) != null) {
            fLJIILIIL = fValueOf.floatValue();
        } else {
            fLJIILIIL = slot.LJIILIIL();
        }
        fArr[1] = Float.valueOf(fLJIILIIL * (z ? 2 : 1));
        this(doubleValue, new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) fArr)), new DoubleValue(-slot.LJIIIZ()), new DoubleValue(slot.LJIIJ()));
    }
}
