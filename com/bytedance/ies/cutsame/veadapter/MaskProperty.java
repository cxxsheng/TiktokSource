package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.MaskConfig;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoKeyframe;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MaskProperty extends AbstractC2389101IXp {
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
        this(C2389111IXq.LIZ, C2389111IXq.LIZ, C2389111IXq.LIZ, C2389111IXq.LIZ, C2389111IXq.LIZ, C2389111IXq.LIZ, C2389111IXq.LIZ);
    }

    public MaskProperty(VideoKeyframe frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        MaskConfig maskConfigLIZIZ = frame.LIZIZ();
        maskConfigLIZIZ.LIZ();
        DoubleValue doubleValue = new DoubleValue(MaskConfig.getWidthNative(maskConfigLIZIZ.LIZ));
        MaskConfig maskConfigLIZIZ2 = frame.LIZIZ();
        maskConfigLIZIZ2.LIZ();
        DoubleValue doubleValue2 = new DoubleValue(MaskConfig.getHeightNative(maskConfigLIZIZ2.LIZ));
        MaskConfig maskConfigLIZIZ3 = frame.LIZIZ();
        maskConfigLIZIZ3.LIZ();
        DoubleValue doubleValue3 = new DoubleValue(MaskConfig.getCenterXNative(maskConfigLIZIZ3.LIZ));
        MaskConfig maskConfigLIZIZ4 = frame.LIZIZ();
        maskConfigLIZIZ4.LIZ();
        DoubleValue doubleValue4 = new DoubleValue(MaskConfig.getCenterYNative(maskConfigLIZIZ4.LIZ));
        MaskConfig maskConfigLIZIZ5 = frame.LIZIZ();
        maskConfigLIZIZ5.LIZ();
        DoubleValue doubleValue5 = new DoubleValue(MaskConfig.getRotationNative(maskConfigLIZIZ5.LIZ));
        MaskConfig maskConfigLIZIZ6 = frame.LIZIZ();
        maskConfigLIZIZ6.LIZ();
        DoubleValue doubleValue6 = new DoubleValue(MaskConfig.getFeatherNative(maskConfigLIZIZ6.LIZ));
        MaskConfig maskConfigLIZIZ7 = frame.LIZIZ();
        maskConfigLIZIZ7.LIZ();
        this(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, new DoubleValue(MaskConfig.getRoundCornerNative(maskConfigLIZIZ7.LIZ)));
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
