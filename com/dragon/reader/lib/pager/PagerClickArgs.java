package com.dragon.reader.lib.pager;

import android.graphics.PointF;

/* loaded from: classes43.dex */
public class PagerClickArgs {
    public final FramePager LIZ;
    public PointF clickPoint;

    public final PointF LIZ() {
        return this.clickPoint;
    }

    public FramePager getPager() {
        return this.LIZ;
    }

    public void setClickPoint(PointF pointF) {
        this.clickPoint = pointF;
    }

    public PagerClickArgs(FramePager framePager) {
        this.LIZ = framePager;
    }
}
