package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import com.bytedance.ies.cutsameconsumer.templatemodel.AudioKeyframe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class AudioProperty extends AbstractC2389101IXp {
    public final String curve;
    public final double volume;

    public final String getCurve() {
        return this.curve;
    }

    public final double getVolume() {
        return this.volume;
    }

    public AudioProperty() {
        this(1.0d, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioProperty(AudioKeyframe frame) {
        this(AudioKeyframe.getVolumeNative(frame.LIZJ), "");
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
    }

    public AudioProperty(double d, String curve) {
        Intrinsics.checkNotNullParameter(curve, "curve");
        this.volume = d;
        this.curve = curve;
    }
}
