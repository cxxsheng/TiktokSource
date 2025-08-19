package com.ss.android.vesdk.lens;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public class VELumaDetectParams extends VEBaseRecorderLensParams {
    public float ecStep;
    public int faceNum;
    public Rect[] faceRects;
    public int iso;
    public int minIso;
    public int maxIso = 6400;
    public int exposureTime = 1;
    public int minExposureTime = 1;
    public int maxExposureTime = 1;
    public int detectFrames = 3;

    public VELumaDetectParams() {
        this.algorithmFlag = 27;
    }

    @Override // com.ss.android.vesdk.lens.VEBaseRecorderLensParams, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("Iso", this.iso);
        bundle.setInt("MinIso", this.minIso);
        bundle.setInt("MaxIso", this.maxIso);
        bundle.setInt("ExposureTime", this.exposureTime);
        bundle.setInt("MinExposureTime", this.minExposureTime);
        bundle.setInt("MaxExposureTime", this.maxExposureTime);
        bundle.setFloat("EcStep", this.ecStep);
        bundle.setInt("DetectFrames", this.detectFrames);
        bundle.setInt("FaceNum", this.faceNum);
        if (this.faceNum == 0) {
            return bundle;
        }
        for (int i = 0; i < this.faceNum; i++) {
            Rect rect = this.faceRects[i];
            int[] iArr = {rect.bottom, rect.left, rect.right, rect.top};
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FaceRect_");
            sb.append(i);
            bundle.setIntArray(StringBuilderCache.release(sb), iArr);
        }
        return bundle;
    }
}
