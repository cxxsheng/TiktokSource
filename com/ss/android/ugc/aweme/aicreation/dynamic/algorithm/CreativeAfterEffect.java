package com.ss.android.ugc.aweme.aicreation.dynamic.algorithm;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class CreativeAfterEffect {

    @SerializedName("faceScore")
    public final float faceScore;

    @SerializedName("meanlessScore")
    public final float meaningLessScore;

    @SerializedName("portraitScore")
    public final float portraitScore;

    @SerializedName("qualityScore")
    public final float qualityScore;

    @SerializedName("score")
    public final float score;

    @SerializedName("sharpnessScore")
    public final float sharpnessScore;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.score), Float.valueOf(this.faceScore), Float.valueOf(this.qualityScore), Float.valueOf(this.sharpnessScore), Float.valueOf(this.meaningLessScore), Float.valueOf(this.portraitScore)};
    }

    public final CreativeAfterEffect copy(float f, float f2, float f3, float f4, float f5, float f6) {
        return new CreativeAfterEffect(f, f2, f3, f4, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreativeAfterEffect) {
            return CheckNpe.checkEqual(((CreativeAfterEffect) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreativeAfterEffect:%s,%s,%s,%s,%s,%s", getObjects());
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

    public CreativeAfterEffect() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public CreativeAfterEffect(float f, float f2, float f3, float f4, float f5, float f6) {
        this.score = f;
        this.faceScore = f2;
        this.qualityScore = f3;
        this.sharpnessScore = f4;
        this.meaningLessScore = f5;
        this.portraitScore = f6;
    }
}
