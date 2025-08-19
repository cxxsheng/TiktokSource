package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ListWrapperVisibleCellsDict {
    public int bottom;
    public String id;
    public int left;
    public int position;
    public int right;
    public int top;

    public final int getBottom() {
        return this.bottom;
    }

    public final String getId() {
        return this.id;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public final void setBottom(int i) {
        this.bottom = i;
    }

    public final void setLeft(int i) {
        this.left = i;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRight(int i) {
        this.right = i;
    }

    public final void setTop(int i) {
        this.top = i;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public ListWrapperVisibleCellsDict(String id, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.position = i;
        this.top = i2;
        this.bottom = i3;
        this.left = i4;
        this.right = i5;
    }
}
