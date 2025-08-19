package com.bytedance.ies.dmt.ui.interpolator;

import android.graphics.PointF;

/* loaded from: classes19.dex */
public class EaseOutInterpolator extends EaseCubicInterpolator {
    public EaseOutInterpolator() {
        PointF pointF = this.mControlPoint1;
        pointF.x = 0.35f;
        pointF.y = 0.0f;
        PointF pointF2 = this.mControlPoint2;
        pointF2.x = 0.25f;
        pointF2.y = 1.0f;
    }
}
