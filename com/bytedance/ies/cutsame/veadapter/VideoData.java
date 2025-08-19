package com.bytedance.ies.cutsame.veadapter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VETransitionFilterParam;
import java.util.Arrays;

/* loaded from: classes45.dex */
public class VideoData {
    public int[] aTrimIn;
    public int[] aTrimOut;
    public String[] audioFileInfos;
    public String[] audioFilePaths;
    public String[] segmentIds;
    public float[] speed;
    public int[] vTrimIn;
    public int[] vTrimOut;
    public CanvasParam[] veCanvasFilterParams;
    public VETransitionFilterParam[] veTransitionFilterParams;
    public String[] videoFileInfos;
    public String[] videoFilePaths;

    public VideoData() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoData{segmentIds=");
        sb.append(Arrays.toString(this.segmentIds));
        sb.append(", videoFilePaths=");
        sb.append(Arrays.toString(this.videoFilePaths));
        sb.append(", vTrimIn=");
        sb.append(Arrays.toString(this.vTrimIn));
        sb.append(", vTrimOut=");
        sb.append(Arrays.toString(this.vTrimOut));
        sb.append(", veCanvasFilterParams=");
        sb.append(Arrays.toString(this.veCanvasFilterParams));
        sb.append(", veTransitionFilterParams=");
        sb.append(Arrays.toString(this.veTransitionFilterParams));
        sb.append(", speed=");
        sb.append(Arrays.toString(this.speed));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VideoData(String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, CanvasParam[] canvasParamArr, VETransitionFilterParam[] vETransitionFilterParamArr, float[] fArr) {
        this.segmentIds = strArr;
        this.videoFilePaths = strArr2;
        this.vTrimIn = iArr;
        this.vTrimOut = iArr2;
        this.veCanvasFilterParams = canvasParamArr;
        this.veTransitionFilterParams = vETransitionFilterParamArr;
        this.speed = fArr;
    }
}
