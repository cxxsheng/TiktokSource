package com.edu.onetex.latex;

import X.C2220051Bo0;
import X.C2220061Bo1;
import androidx.core.view.ViewCompat;
import com.edu.onetex.latex.graphic.FontStyle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class LaTeXParam {
    public int alignValue;
    public final TexAlignment alignment;
    public final boolean autoSpliteFormular;
    public final int backgroundColor;
    public final String content;
    public final float density;
    public final boolean enablePhysicsFormula;
    public final boolean enableRollbackAnalysis;
    public final int fontStyle;
    public final int foregroundColor;
    public final double lineHeightMultiple;
    public final TextSplitStyle splitStyle;
    public int splitStyleValue;
    public int texWidth;
    public final C2220051Bo0 texWidthSize;
    public float textSize;
    public final C2220051Bo0 textSizeSize;

    public final int getAlignValue() {
        return this.alignValue;
    }

    public final TexAlignment getAlignment() {
        return this.alignment;
    }

    public final boolean getAutoSpliteFormular() {
        return this.autoSpliteFormular;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getContent() {
        return this.content;
    }

    public final float getDensity() {
        return this.density;
    }

    public final boolean getEnablePhysicsFormula() {
        return this.enablePhysicsFormula;
    }

    public final boolean getEnableRollbackAnalysis() {
        return this.enableRollbackAnalysis;
    }

    public final int getFontStyle() {
        return this.fontStyle;
    }

    public final int getForegroundColor() {
        return this.foregroundColor;
    }

    public final double getLineHeightMultiple() {
        return this.lineHeightMultiple;
    }

    public final TextSplitStyle getSplitStyle() {
        return this.splitStyle;
    }

    public final int getSplitStyleValue() {
        return this.splitStyleValue;
    }

    public final int getTexWidth() {
        return this.texWidth;
    }

    public final C2220051Bo0 getTexWidthSize() {
        return this.texWidthSize;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final C2220051Bo0 getTextSizeSize() {
        return this.textSizeSize;
    }

    public final void setAlignValue(int i) {
        this.alignValue = i;
    }

    public final void setSplitStyleValue(int i) {
        this.splitStyleValue = i;
    }

    public final void setTexWidth(int i) {
        this.texWidth = i;
    }

    public final void setTextSize(float f) {
        this.textSize = f;
    }

    public final float getSize(C2220051Bo0 texSize) {
        Intrinsics.checkNotNullParameter(texSize, "texSize");
        int i = texSize.LIZJ;
        if (i != 0) {
            if (i != 1 && i != 2) {
                return texSize.LIZIZ;
            }
            float f = texSize.LIZIZ;
            float f2 = this.density;
            return f * f2;
        }
        return texSize.LIZIZ;
    }

    public LaTeXParam(String content, C2220051Bo0 texWidthSize, C2220051Bo0 textSizeSize, float f, int i, double d, TexAlignment alignment, int i2, int i3, boolean z, boolean z2, TextSplitStyle splitStyle, boolean z3) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(texWidthSize, "texWidthSize");
        Intrinsics.checkNotNullParameter(textSizeSize, "textSizeSize");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(splitStyle, "splitStyle");
        this.content = content;
        this.texWidthSize = texWidthSize;
        this.textSizeSize = textSizeSize;
        this.density = f;
        this.fontStyle = i;
        this.lineHeightMultiple = d;
        this.alignment = alignment;
        this.foregroundColor = i2;
        this.backgroundColor = i3;
        this.enablePhysicsFormula = z;
        this.enableRollbackAnalysis = z2;
        this.splitStyle = splitStyle;
        this.autoSpliteFormular = z3;
        this.texWidth = (int) getSize(texWidthSize);
        this.textSize = getSize(textSizeSize);
        this.alignValue = alignment.getValue();
        this.splitStyleValue = splitStyle.getValue();
        texWidthSize.LIZ = f;
        textSizeSize.LIZ = f;
    }

    public LaTeXParam(String str, C2220051Bo0 c2220051Bo0, C2220051Bo0 c2220051Bo02, float f, int i, double d, TexAlignment texAlignment, int i2, int i3, boolean z, boolean z2, TextSplitStyle textSplitStyle, boolean z3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, c2220051Bo0, c2220051Bo02, (i4 & 8) != 0 ? C2220061Bo1.LIZ.getDisplayMetrics().density : f, (i4 & 16) != 0 ? FontStyle.Regular.getValue() : i, (i4 & 32) != 0 ? 1.14d : d, (i4 & 64) != 0 ? TexAlignment.JUSTIFIED : texAlignment, (i4 & 128) != 0 ? ViewCompat.MEASURED_STATE_MASK : i2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? true : z, (i4 & 1024) != 0 ? false : z2, (i4 & 2048) != 0 ? TextSplitStyle.SPLIT_STYLE_CHAR : textSplitStyle, (i4 & 4096) != 0 ? false : z3);
    }
}
