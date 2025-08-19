package com.relax.relaxframework;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NeedsChildrenLayoutInfoEventDetail {
    public ArrayList<Double> height;
    public ArrayList<Double> width;

    public final ArrayList<Double> getHeight() {
        return this.height;
    }

    public final ArrayList<Double> getWidth() {
        return this.width;
    }

    public final void setHeight(ArrayList<Double> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.height = arrayList;
    }

    public final void setWidth(ArrayList<Double> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.width = arrayList;
    }

    public NeedsChildrenLayoutInfoEventDetail(ArrayList<Double> width, ArrayList<Double> height) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.width = width;
        this.height = height;
    }
}
