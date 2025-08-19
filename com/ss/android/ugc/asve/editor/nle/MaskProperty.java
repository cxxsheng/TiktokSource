package com.ss.android.ugc.asve.editor.nle;

import X.C1096060eWH;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentMask;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MaskProperty {
    public final DoubleValue centerX;
    public final DoubleValue centerY;
    public final DoubleValue feather;
    public final DoubleValue height;
    public final DoubleValue rotation;
    public final DoubleValue roundCorner;
    public final DoubleValue width;

    private Object[] getObjects() {
        return new Object[]{this.width, this.height, this.centerX, this.centerY, this.rotation, this.feather, this.roundCorner};
    }

    public final MaskProperty copy(DoubleValue width, DoubleValue height, DoubleValue centerX, DoubleValue centerY, DoubleValue rotation, DoubleValue feather, DoubleValue roundCorner) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(centerX, "centerX");
        Intrinsics.checkNotNullParameter(centerY, "centerY");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(feather, "feather");
        Intrinsics.checkNotNullParameter(roundCorner, "roundCorner");
        return new MaskProperty(width, height, centerX, centerY, rotation, feather, roundCorner);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MaskProperty) {
            return CheckNpe.checkEqual(((MaskProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MaskProperty:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final DoubleValue getCenterX() {
        return this.centerX;
    }

    public final DoubleValue getCenterY() {
        return this.centerY;
    }

    public final DoubleValue getFeather() {
        return this.feather;
    }

    public final DoubleValue getHeight() {
        return this.height;
    }

    public final DoubleValue getRotation() {
        return this.rotation;
    }

    public final DoubleValue getRoundCorner() {
        return this.roundCorner;
    }

    public final DoubleValue getWidth() {
        return this.width;
    }

    public MaskProperty() {
        this(C1096060eWH.LIZ, C1096060eWH.LIZ, C1096060eWH.LIZ, C1096060eWH.LIZ, C1096060eWH.LIZ, C1096060eWH.LIZ, C1096060eWH.LIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskProperty(NLESegmentMask segment, NLETrackSlot slot, NLEMatrix nLEMatrix) {
        this(new DoubleValue(segment.LJIIIIZZ()), new DoubleValue(segment.LJFF()), new DoubleValue(segment.LIZIZ()), new DoubleValue(segment.LIZJ()), new DoubleValue(segment.LJI()), new DoubleValue(segment.LJ()), new DoubleValue(segment.LJII()));
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
    }

    public MaskProperty(DoubleValue width, DoubleValue height, DoubleValue centerX, DoubleValue centerY, DoubleValue rotation, DoubleValue feather, DoubleValue roundCorner) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(centerX, "centerX");
        Intrinsics.checkNotNullParameter(centerY, "centerY");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(feather, "feather");
        Intrinsics.checkNotNullParameter(roundCorner, "roundCorner");
        this.width = width;
        this.height = height;
        this.centerX = centerX;
        this.centerY = centerY;
        this.rotation = rotation;
        this.feather = feather;
        this.roundCorner = roundCorner;
    }
}
