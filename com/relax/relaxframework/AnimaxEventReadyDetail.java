package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AnimaxEventReadyDetail {
    public String animationID;
    public double current;
    public String elementID;
    public int loopIndex;
    public double total;

    public final String getAnimationID() {
        return this.animationID;
    }

    public final double getCurrent() {
        return this.current;
    }

    public final String getElementID() {
        return this.elementID;
    }

    public final int getLoopIndex() {
        return this.loopIndex;
    }

    public final double getTotal() {
        return this.total;
    }

    public final void setCurrent(double d) {
        this.current = d;
    }

    public final void setLoopIndex(int i) {
        this.loopIndex = i;
    }

    public final void setTotal(double d) {
        this.total = d;
    }

    public final void setAnimationID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.animationID = str;
    }

    public final void setElementID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.elementID = str;
    }

    public AnimaxEventReadyDetail(String animationID, double d, double d2, int i, String elementID) {
        Intrinsics.checkNotNullParameter(animationID, "animationID");
        Intrinsics.checkNotNullParameter(elementID, "elementID");
        this.animationID = animationID;
        this.current = d;
        this.total = d2;
        this.loopIndex = i;
        this.elementID = elementID;
    }
}
