package com.facebook.imagepipeline.image;

import X.C1664940tJp;
import android.graphics.Rect;
import com.facebook.imageformat.ImageFormat;

/* loaded from: classes32.dex */
public interface ImageInfo {
    C1664940tJp getCalculateColorInfo();

    int getHeight();

    int getImageCount();

    ImageFormat getImageFormat();

    QualityInfo getQualityInfo();

    Rect getRegionToDecode();

    int getSampleSize();

    Rect getSmartCrop();

    int getWidth();

    void setCalculateColorInfo(C1664940tJp c1664940tJp);
}
