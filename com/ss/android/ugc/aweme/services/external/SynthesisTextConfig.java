package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SynthesisTextConfig implements Serializable {
    public long duration;
    public String fontFilePath;
    public long outlineColor;
    public boolean outlineEnable;
    public float outlineSize;
    public int outputHeight;
    public int outputWidth;
    public String text;
    public long textColor;
    public float textSize;
    public float transformX;
    public float transformY;

    public final SynthesisTextConfig copy(String text, float f, long j, String str, long j2, boolean z, float f2, long j3, float f3, float f4, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new SynthesisTextConfig(text, f, j, str, j2, z, f2, j3, f3, f4, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SynthesisTextConfig)) {
            return false;
        }
        SynthesisTextConfig synthesisTextConfig = (SynthesisTextConfig) obj;
        return Intrinsics.areEqual(this.text, synthesisTextConfig.text) && Float.compare(this.textSize, synthesisTextConfig.textSize) == 0 && this.textColor == synthesisTextConfig.textColor && Intrinsics.areEqual(this.fontFilePath, synthesisTextConfig.fontFilePath) && this.duration == synthesisTextConfig.duration && this.outlineEnable == synthesisTextConfig.outlineEnable && Float.compare(this.outlineSize, synthesisTextConfig.outlineSize) == 0 && this.outlineColor == synthesisTextConfig.outlineColor && Float.compare(this.transformX, synthesisTextConfig.transformX) == 0 && Float.compare(this.transformY, synthesisTextConfig.transformY) == 0 && this.outputWidth == synthesisTextConfig.outputWidth && this.outputHeight == synthesisTextConfig.outputHeight;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + Float.floatToIntBits(this.textSize)) * 31;
        long j = this.textColor;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.fontFilePath;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j2 = this.duration;
        int iFloatToIntBits = (((((((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.outlineEnable ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.outlineSize)) * 31;
        long j3 = this.outlineColor;
        return ((((((((iFloatToIntBits + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Float.floatToIntBits(this.transformX)) * 31) + Float.floatToIntBits(this.transformY)) * 31) + this.outputWidth) * 31) + this.outputHeight;
    }

    public String toString() {
        return "SynthesisTextConfig(text=" + this.text + ", textSize=" + this.textSize + ", textColor=" + this.textColor + ", fontFilePath=" + this.fontFilePath + ", duration=" + this.duration + ", outlineEnable=" + this.outlineEnable + ", outlineSize=" + this.outlineSize + ", outlineColor=" + this.outlineColor + ", transformX=" + this.transformX + ", transformY=" + this.transformY + ", outputWidth=" + this.outputWidth + ", outputHeight=" + this.outputHeight + ')';
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getFontFilePath() {
        return this.fontFilePath;
    }

    public final long getOutlineColor() {
        return this.outlineColor;
    }

    public final boolean getOutlineEnable() {
        return this.outlineEnable;
    }

    public final float getOutlineSize() {
        return this.outlineSize;
    }

    public final int getOutputHeight() {
        return this.outputHeight;
    }

    public final int getOutputWidth() {
        return this.outputWidth;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final float getTransformX() {
        return this.transformX;
    }

    public final float getTransformY() {
        return this.transformY;
    }

    public SynthesisTextConfig() {
        this("", 25.5f, EnvExperiment.NORMAL_THREAD_COUNT_MASK, null, 3000000L, false, 0.0f, 4294967295L, 0.0f, 0.0f, 300, 300);
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setFontFilePath(String str) {
        this.fontFilePath = str;
    }

    public final void setOutlineColor(long j) {
        this.outlineColor = j;
    }

    public final void setOutlineEnable(boolean z) {
        this.outlineEnable = z;
    }

    public final void setOutlineSize(float f) {
        this.outlineSize = f;
    }

    public final void setOutputHeight(int i) {
        this.outputHeight = i;
    }

    public final void setOutputWidth(int i) {
        this.outputWidth = i;
    }

    public final void setTextColor(long j) {
        this.textColor = j;
    }

    public final void setTextSize(float f) {
        this.textSize = f;
    }

    public final void setTransformX(float f) {
        this.transformX = f;
    }

    public final void setTransformY(float f) {
        this.transformY = f;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public SynthesisTextConfig(String text, float f, long j, String str, long j2, boolean z, float f2, long j3, float f3, float f4, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.textSize = f;
        this.textColor = j;
        this.fontFilePath = str;
        this.duration = j2;
        this.outlineEnable = z;
        this.outlineSize = f2;
        this.outlineColor = j3;
        this.transformX = f3;
        this.transformY = f4;
        this.outputWidth = i;
        this.outputHeight = i2;
    }
}
