package com.bytedance.creationkit.domainservice.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class ILAAfterEffect {
    public final float faceScore;
    public final float meaningLessScore;
    public final float portraitScore;
    public final float qualityScore;
    public final float score;
    public final float sharpnessScore;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.score), Float.valueOf(this.faceScore), Float.valueOf(this.qualityScore), Float.valueOf(this.sharpnessScore), Float.valueOf(this.meaningLessScore), Float.valueOf(this.portraitScore)};
    }

    public final ILAAfterEffect copy(float f, float f2, float f3, float f4, float f5, float f6) {
        return new ILAAfterEffect(f, f2, f3, f4, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAAfterEffect) {
            return CheckNpe.checkEqual(((ILAAfterEffect) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAAfterEffect:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getFaceScore() {
        return this.faceScore;
    }

    public final float getMeaningLessScore() {
        return this.meaningLessScore;
    }

    public final float getPortraitScore() {
        return this.portraitScore;
    }

    public final float getQualityScore() {
        return this.qualityScore;
    }

    public final float getScore() {
        return this.score;
    }

    public final float getSharpnessScore() {
        return this.sharpnessScore;
    }

    public ILAAfterEffect() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public ILAAfterEffect(float f, float f2, float f3, float f4, float f5, float f6) {
        this.score = f;
        this.faceScore = f2;
        this.qualityScore = f3;
        this.sharpnessScore = f4;
        this.meaningLessScore = f5;
        this.portraitScore = f6;
    }
}
