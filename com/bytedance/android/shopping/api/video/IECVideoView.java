package com.bytedance.android.shopping.api.video;

/* loaded from: classes53.dex */
public interface IECVideoView {
    void LIZ(ScaleType scaleType, CropParam cropParam);

    public static final class DefaultImpls {
        public static /* synthetic */ void setScaleType$default(IECVideoView iECVideoView, ScaleType scaleType, CropParam cropParam, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    cropParam = null;
                }
                iECVideoView.LIZ(scaleType, cropParam);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setScaleType");
        }
    }
}
