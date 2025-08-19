package com.bytedance.android.shopping.api.video;

import android.view.Surface;
import android.view.TextureView;
import kotlin.Pair;

/* loaded from: classes36.dex */
public interface IECVideoViewHelper {
    void LIZ(ScaleType scaleType, CropParam cropParam);

    void LIZIZ();

    void LIZJ(CopyBitmapFromSurfaceListener copyBitmapFromSurfaceListener);

    Pair<Integer, Integer> LIZLLL(int i, int i2);

    CropParam LJ();

    Pair<Integer, Integer> LJFF();

    void LJI(boolean z);

    void LJII(String str);

    ScaleType getScaleType();

    Surface getSurface();

    TextureView getTextureView();

    void setVideoSize(int i, int i2);
}
