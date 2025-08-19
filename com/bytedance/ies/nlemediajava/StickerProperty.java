package com.bytedance.ies.nlemediajava;

import X.C1096050eWG;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class StickerProperty {
    public FloatArrayValue boundingBoxWithoutRotate;
    public final FloatArrayValue position;
    public final DoubleValue rotation;
    public final FloatArrayValue scale;

    private Object[] getObjects() {
        return new Object[]{this.position, this.scale, this.rotation, this.boundingBoxWithoutRotate};
    }

    public final StickerProperty copy(FloatArrayValue position, FloatArrayValue scale, DoubleValue rotation, FloatArrayValue boundingBoxWithoutRotate) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(boundingBoxWithoutRotate, "boundingBoxWithoutRotate");
        return new StickerProperty(position, scale, rotation, boundingBoxWithoutRotate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerProperty) {
            return CheckNpe.checkEqual(((StickerProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickerProperty:%s,%s,%s,%s", getObjects());
    }

    public final FloatArrayValue getBoundingBoxWithoutRotate() {
        return this.boundingBoxWithoutRotate;
    }

    public final FloatArrayValue getPosition() {
        return this.position;
    }

    public final DoubleValue getRotation() {
        return this.rotation;
    }

    public final FloatArrayValue getScale() {
        return this.scale;
    }

    public StickerProperty() {
        this(new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f)})), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(1.0f)})), C1096050eWG.LIZ, new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void setBoundingBoxWithoutRotate(FloatArrayValue floatArrayValue) {
        Intrinsics.checkNotNullParameter(floatArrayValue, "<set-?>");
        this.boundingBoxWithoutRotate = floatArrayValue;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StickerProperty(NLESegmentSticker segment, NLETrackSlot slot, NLEMatrix nLEMatrix) {
        float fLJIIL;
        float fLJIILIIL;
        Float fValueOf;
        Float fValueOf2;
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Float[] fArr = new Float[2];
        if (nLEMatrix != null && (fValueOf2 = Float.valueOf(nLEMatrix.LIZJ())) != null) {
            fLJIIL = fValueOf2.floatValue();
        } else {
            fLJIIL = slot.LJIIL();
        }
        fArr[0] = Float.valueOf(fLJIIL);
        if (nLEMatrix != null && (fValueOf = Float.valueOf(nLEMatrix.LIZLLL())) != null) {
            fLJIILIIL = fValueOf.floatValue();
        } else {
            fLJIILIIL = slot.LJIILIIL();
        }
        fArr[1] = Float.valueOf(fLJIILIIL);
        this(new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) fArr)), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(slot.LJIIJ()), Float.valueOf(slot.LJIIJ())})), new DoubleValue(slot.LJIIIZ()), new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public StickerProperty(FloatArrayValue position, FloatArrayValue scale, DoubleValue rotation, FloatArrayValue boundingBoxWithoutRotate) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(boundingBoxWithoutRotate, "boundingBoxWithoutRotate");
        this.position = position;
        this.scale = scale;
        this.rotation = rotation;
        this.boundingBoxWithoutRotate = boundingBoxWithoutRotate;
    }
}
