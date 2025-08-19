package com.googlecode.mp4parser.h264.model;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes41.dex */
public class ScalingMatrix {
    public ScalingList[] ScalingList4x4;
    public ScalingList[] ScalingList8x8;

    public String toString() {
        List listAsList;
        StringBuilder sb = new StringBuilder("ScalingMatrix{ScalingList4x4=");
        ScalingList[] scalingListArr = this.ScalingList4x4;
        List listAsList2 = null;
        if (scalingListArr == null) {
            listAsList = null;
        } else {
            listAsList = Arrays.asList(scalingListArr);
        }
        sb.append(listAsList);
        sb.append("\n, ScalingList8x8=");
        ScalingList[] scalingListArr2 = this.ScalingList8x8;
        if (scalingListArr2 != null) {
            listAsList2 = Arrays.asList(scalingListArr2);
        }
        sb.append(listAsList2);
        sb.append("\n}");
        return sb.toString();
    }
}
