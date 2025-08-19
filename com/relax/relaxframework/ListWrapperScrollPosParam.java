package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListWrapperScrollPosParam {
    public String align;
    public String id;
    public double offset;
    public int position;
    public boolean smooth;

    public final String getAlign() {
        return this.align;
    }

    public final String getId() {
        return this.id;
    }

    public final double getOffset() {
        return this.offset;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getSmooth() {
        return this.smooth;
    }

    public final void setOffset(double d) {
        this.offset = d;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setSmooth(boolean z) {
        this.smooth = z;
    }

    public final void setAlign(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.align = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public ListWrapperScrollPosParam(boolean z, int i, double d, String align, String id) {
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(id, "id");
        this.smooth = z;
        this.position = i;
        this.offset = d;
        this.align = align;
        this.id = id;
    }
}
