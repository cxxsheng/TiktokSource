package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextareaSelectionChangeEventDetail {
    public String direction;
    public int end;
    public int start;

    public final String getDirection() {
        return this.direction;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public final void setDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.direction = str;
    }

    public TextareaSelectionChangeEventDetail(int i, int i2, String direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.start = i;
        this.end = i2;
        this.direction = direction;
    }
}
