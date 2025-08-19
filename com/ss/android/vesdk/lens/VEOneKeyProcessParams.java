package com.ss.android.vesdk.lens;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public class VEOneKeyProcessParams extends VEBaseRecorderLensParams {
    public int faceNum;
    public Rect[] faceRects;
    public boolean isFirstFrame;
    public int iso;
    public String lutTablePath = "";
    public int maxIso;
    public int minIso;

    public VEOneKeyProcessParams() {
        this.algorithmFlag = 28;
    }

    @Override // com.ss.android.vesdk.lens.VEBaseRecorderLensParams, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("Iso", this.iso);
        bundle.setInt("MinIso", this.minIso);
        bundle.setInt("MaxIso", this.maxIso);
        bundle.setBool("IsFirstFrame", this.isFirstFrame);
        bundle.setInt("FaceNum", this.faceNum);
        bundle.setString("LutTablePath", this.lutTablePath);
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
