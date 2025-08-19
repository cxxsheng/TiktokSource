package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class CutImageData implements Serializable {

    @SerializedName("source_height")
    public int sourceHeight;

    @SerializedName("source_width")
    public int sourceWidth;

    @SerializedName("x1")
    public double x1;

    @SerializedName("x2")
    public double x2;

    @SerializedName("y1")
    public double y1;

    @SerializedName("y2")
    public double y2;

    public final int getSourceHeight() {
        return this.sourceHeight;
    }

    public final int getSourceWidth() {
        return this.sourceWidth;
    }

    public final double getX1() {
        return this.x1;
    }

    public final double getX2() {
        return this.x2;
    }

    public final double getY1() {
        return this.y1;
    }

    public final double getY2() {
        return this.y2;
    }

    public final void setSourceHeight(int i) {
        this.sourceHeight = i;
    }

    public final void setSourceWidth(int i) {
        this.sourceWidth = i;
    }

    public final void setX1(double d) {
        this.x1 = d;
    }

    public final void setX2(double d) {
        this.x2 = d;
    }

    public final void setY1(double d) {
        this.y1 = d;
    }

    public final void setY2(double d) {
        this.y2 = d;
    }
}
