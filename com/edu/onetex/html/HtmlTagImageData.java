package com.edu.onetex.html;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HtmlTagImageData {
    public double conversion;
    public double height;
    public String src = "";
    public double width;

    public final double getConversion() {
        return this.conversion;
    }

    public final double getHeight() {
        return this.height;
    }

    public final String getSrc() {
        return this.src;
    }

    public final double getWidth() {
        return this.width;
    }

    public final void setConversion(double d) {
        this.conversion = d;
    }

    public final void setHeight(double d) {
        this.height = d;
    }

    public final void setWidth(double d) {
        this.width = d;
    }

    public final void setSrc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.src = str;
    }
}
