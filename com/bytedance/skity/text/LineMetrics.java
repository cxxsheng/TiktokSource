package com.bytedance.skity.text;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class LineMetrics {
    public final float ascent;
    public final float baseline;
    public final float descent;
    public final int end;
    public final float height;
    public final int lineNumber;
    public final int start;
    public final float width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.start), Integer.valueOf(this.end), Float.valueOf(this.ascent), Float.valueOf(this.descent), Float.valueOf(this.baseline), Integer.valueOf(this.lineNumber), Float.valueOf(this.width), Float.valueOf(this.height)};
    }

    public final LineMetrics copy(int i, int i2, float f, float f2, float f3, int i3, float f4, float f5) {
        return new LineMetrics(i, i2, f, f2, f3, i3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LineMetrics) {
            return CheckNpe.checkEqual(((LineMetrics) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LineMetrics:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getAscent() {
        return this.ascent;
    }

    public final float getBaseline() {
        return this.baseline;
    }

    public final float getDescent() {
        return this.descent;
    }

    public final int getEnd() {
        return this.end;
    }

    public final float getHeight() {
        return this.height;
    }

    public final int getLineNumber() {
        return this.lineNumber;
    }

    public final int getStart() {
        return this.start;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getLineHeight() {
        return (float) Math.rint(this.ascent + this.descent);
    }

    public LineMetrics(int i, int i2, float f, float f2, float f3, int i3, float f4, float f5) {
        this.start = i;
        this.end = i2;
        this.ascent = f;
        this.descent = f2;
        this.baseline = f3;
        this.lineNumber = i3;
        this.width = f4;
        this.height = f5;
    }
}
