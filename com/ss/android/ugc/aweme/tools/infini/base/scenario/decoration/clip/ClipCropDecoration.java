package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import X.C712020Rpd;
import X.C714040Rst;
import X.C730310Se2;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipCropDecoration implements IClipDecoration, Serializable {

    @SerializedName("leftBottomPoint")
    public final Pair<Float, Float> leftBottomPoint;

    @SerializedName("leftTopPoint")
    public final Pair<Float, Float> leftTopPoint;

    @SerializedName("ratio")
    public final Pair<Integer, Integer> ratio;

    @SerializedName("rightBottomPoint")
    public final Pair<Float, Float> rightBottomPoint;

    @SerializedName("rightTopPoint")
    public final Pair<Float, Float> rightTopPoint;

    public final Pair<Float, Float> getLeftBottomPoint() {
        return this.leftBottomPoint;
    }

    public final Pair<Float, Float> getLeftTopPoint() {
        return this.leftTopPoint;
    }

    public final Pair<Integer, Integer> getRatio() {
        return this.ratio;
    }

    public final Pair<Float, Float> getRightBottomPoint() {
        return this.rightBottomPoint;
    }

    public final Pair<Float, Float> getRightTopPoint() {
        return this.rightTopPoint;
    }

    public final float getCroppedHeightRatio() {
        Float first;
        Pair<Float, Float> pair = this.rightBottomPoint;
        if (pair != null) {
            first = pair.getSecond();
        } else {
            first = C730310Se2.LIZ.getFirst();
        }
        float fFloatValue = first.floatValue();
        Pair<Float, Float> pair2 = this.rightTopPoint;
        if (pair2 == null) {
            pair2 = C730310Se2.LIZ;
        }
        return fFloatValue - pair2.getSecond().floatValue();
    }

    public final float getCroppedWidthRatio() {
        Pair<Float, Float> pair = this.rightBottomPoint;
        if (pair == null) {
            pair = C730310Se2.LIZ;
        }
        float fFloatValue = pair.getFirst().floatValue();
        Pair<Float, Float> pair2 = this.leftBottomPoint;
        if (pair2 == null) {
            pair2 = C730310Se2.LIZ;
        }
        return fFloatValue - pair2.getFirst().floatValue();
    }

    public ClipCropDecoration() {
        this.ratio = new Pair<>(0, 0);
        Float fValueOf = Float.valueOf(0.0f);
        this.leftTopPoint = TuplesKt.to(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(1.0f);
        this.rightBottomPoint = TuplesKt.to(fValueOf2, fValueOf2);
        this.leftBottomPoint = TuplesKt.to(fValueOf, fValueOf2);
        this.rightTopPoint = TuplesKt.to(fValueOf2, fValueOf);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(clip);
        if (nLESegmentVideoLIZ != null) {
            NLEStyClip nLEStyClip = new NLEStyClip();
            Pair<Float, Float> pair = this.leftTopPoint;
            if (pair != null && !Intrinsics.areEqual(pair, C730310Se2.LIZ)) {
                nLEStyClip.LIZJ().LIZLLL(C714040Rst.LIZ(this.leftTopPoint.getFirst().floatValue()));
                nLEStyClip.LIZJ().LJ(C714040Rst.LIZIZ(this.leftTopPoint.getSecond().floatValue()));
            }
            Pair<Float, Float> pair2 = this.leftBottomPoint;
            if (pair2 != null && !Intrinsics.areEqual(pair2, C730310Se2.LIZ)) {
                nLEStyClip.LIZIZ().LIZLLL(C714040Rst.LIZ(this.leftBottomPoint.getFirst().floatValue()));
                nLEStyClip.LIZIZ().LJ(C714040Rst.LIZIZ(this.leftBottomPoint.getSecond().floatValue()));
            }
            Pair<Float, Float> pair3 = this.rightTopPoint;
            if (pair3 != null && !Intrinsics.areEqual(pair3, C730310Se2.LIZ)) {
                nLEStyClip.LJ().LIZLLL(C714040Rst.LIZ(this.rightTopPoint.getFirst().floatValue()));
                nLEStyClip.LJ().LJ(C714040Rst.LIZIZ(this.rightTopPoint.getSecond().floatValue()));
            }
            Pair<Float, Float> pair4 = this.rightBottomPoint;
            if (pair4 != null && !Intrinsics.areEqual(pair4, C730310Se2.LIZ)) {
                nLEStyClip.LIZLLL().LIZLLL(C714040Rst.LIZ(this.rightBottomPoint.getFirst().floatValue()));
                nLEStyClip.LIZLLL().LJ(C714040Rst.LIZIZ(this.rightBottomPoint.getSecond().floatValue()));
            }
            nLESegmentVideoLIZ.setClip(nLEStyClip);
        }
    }

    public ClipCropDecoration(Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint) {
        Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
        Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
        this.ratio = new Pair<>(0, 0);
        this.leftTopPoint = leftTopPoint;
        this.rightBottomPoint = rightBottomPoint;
        this.leftBottomPoint = TuplesKt.to(leftTopPoint.getFirst(), rightBottomPoint.getSecond());
        this.rightTopPoint = TuplesKt.to(rightBottomPoint.getFirst(), leftTopPoint.getSecond());
    }

    public ClipCropDecoration(Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint, Pair<Float, Float> leftBottomPoint, Pair<Float, Float> rightTopPoint) {
        Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
        Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
        Intrinsics.checkNotNullParameter(leftBottomPoint, "leftBottomPoint");
        Intrinsics.checkNotNullParameter(rightTopPoint, "rightTopPoint");
        this.ratio = new Pair<>(0, 0);
        this.leftTopPoint = leftTopPoint;
        this.rightBottomPoint = rightBottomPoint;
        this.leftBottomPoint = leftBottomPoint;
        this.rightTopPoint = rightTopPoint;
    }
}
