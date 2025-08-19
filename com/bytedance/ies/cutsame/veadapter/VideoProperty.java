package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoKeyframe;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class VideoProperty extends AbstractC2389101IXp {
    public final DoubleValue alpha;
    public final FloatArrayValue position;
    public final DoubleValue rotation;
    public final DoubleValue scale;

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

    public VideoProperty() {
        this(new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f)})), new DoubleValue(1.0d), C2389111IXq.LIZ, new DoubleValue(1.0d));
    }

    public VideoProperty(VideoKeyframe frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
        double d = 2;
        frame.LIZ();
        FloatArrayValue floatArrayValue = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) (VideoKeyframe.getPositionNative(frame.LIZJ).LIZIZ() * d)), Float.valueOf((float) (VideoKeyframe.getPositionNative(frame.LIZJ).LIZJ() * d))}));
        frame.LIZ();
        DoubleValue doubleValue = new DoubleValue(VideoKeyframe.getScaleNative(frame.LIZJ).LIZIZ());
        frame.LIZ();
        DoubleValue doubleValue2 = new DoubleValue(VideoKeyframe.getRotationNative(frame.LIZJ));
        frame.LIZ();
        this(floatArrayValue, doubleValue, doubleValue2, new DoubleValue(VideoKeyframe.getAlphaNative(frame.LIZJ)));
    }

    public VideoProperty(FloatArrayValue position, DoubleValue scale, DoubleValue rotation, DoubleValue alpha) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(alpha, "alpha");
        this.position = position;
        this.scale = scale;
        this.rotation = rotation;
        this.alpha = alpha;
    }
}
