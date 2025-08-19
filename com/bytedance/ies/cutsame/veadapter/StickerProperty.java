package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.StickerKeyframe;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class StickerProperty extends AbstractC2389101IXp {
    public FloatArrayValue boundingBoxWithoutRotate;
    public final FloatArrayValue position;
    public final DoubleValue rotation;
    public final FloatArrayValue scale;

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
        this(new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f)})), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(1.0f)})), C2389111IXq.LIZ, new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void setBoundingBoxWithoutRotate(FloatArrayValue floatArrayValue) {
        Intrinsics.checkNotNullParameter(floatArrayValue, "<set-?>");
        this.boundingBoxWithoutRotate = floatArrayValue;
    }

    public StickerProperty(StickerKeyframe frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
        frame.LIZ();
        FloatArrayValue floatArrayValue = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) StickerKeyframe.getPositionNative(frame.LIZJ).LIZIZ()), Float.valueOf((float) StickerKeyframe.getPositionNative(frame.LIZJ).LIZJ())}));
        frame.LIZ();
        frame.LIZ();
        FloatArrayValue floatArrayValue2 = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) StickerKeyframe.getScaleNative(frame.LIZJ).LIZIZ()), Float.valueOf((float) StickerKeyframe.getScaleNative(frame.LIZJ).LIZJ())}));
        frame.LIZ();
        this(floatArrayValue, floatArrayValue2, new DoubleValue(-StickerKeyframe.getRotationNative(frame.LIZJ)), new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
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
