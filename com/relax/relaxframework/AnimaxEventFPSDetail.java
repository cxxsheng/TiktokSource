package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AnimaxEventFPSDetail {
    public String animationID;
    public double current;
    public double fps;
    public int loopIndex;
    public double maxDropRate;
    public double total;

    public final String getAnimationID() {
        return this.animationID;
    }

    public final double getCurrent() {
        return this.current;
    }

    public final double getFps() {
        return this.fps;
    }

    public final int getLoopIndex() {
        return this.loopIndex;
    }

    public final double getMaxDropRate() {
        return this.maxDropRate;
    }

    public final double getTotal() {
        return this.total;
    }

    public final void setCurrent(double d) {
        this.current = d;
    }

    public final void setFps(double d) {
        this.fps = d;
    }

    public final void setLoopIndex(int i) {
        this.loopIndex = i;
    }

    public final void setMaxDropRate(double d) {
        this.maxDropRate = d;
    }

    public final void setTotal(double d) {
        this.total = d;
    }

    public final void setAnimationID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.animationID = str;
    }

    public AnimaxEventFPSDetail(double d, double d2, String animationID, double d3, double d4, int i) {
        Intrinsics.checkNotNullParameter(animationID, "animationID");
        this.fps = d;
        this.maxDropRate = d2;
        this.animationID = animationID;
        this.current = d3;
        this.total = d4;
        this.loopIndex = i;
    }
}
