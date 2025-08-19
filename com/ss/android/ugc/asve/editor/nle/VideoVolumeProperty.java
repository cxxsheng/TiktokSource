package com.ss.android.ugc.asve.editor.nle;

import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoVolumeProperty {
    public final String curve;
    public final double volume;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.volume), this.curve};
    }

    public final VideoVolumeProperty copy(double d, String curve) {
        Intrinsics.checkNotNullParameter(curve, "curve");
        return new VideoVolumeProperty(d, curve);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoVolumeProperty) {
            return CheckNpe.checkEqual(((VideoVolumeProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoVolumeProperty:%s,%s", getObjects());
    }

    public final String getCurve() {
        return this.curve;
    }

    public final double getVolume() {
        return this.volume;
    }

    public VideoVolumeProperty() {
        this(1.0d, "");
    }

    public VideoVolumeProperty(double d, String curve) {
        Intrinsics.checkNotNullParameter(curve, "curve");
        this.volume = d;
        this.curve = curve;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoVolumeProperty(NLESegmentAudio segment, NLETrackSlot slot, NLEMatrix nLEMatrix) {
        this(segment.getVolume(), "");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
    }
}
