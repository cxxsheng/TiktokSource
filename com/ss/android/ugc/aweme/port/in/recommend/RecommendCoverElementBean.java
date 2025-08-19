package com.ss.android.ugc.aweme.port.in.recommend;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes11.dex */
public final class RecommendCoverElementBean {

    @SerializedName("crop_box")
    public List<Float> cropBox;
    public RectF cropRect;

    @SerializedName("frame_index")
    public int frameIndex = -1;
    public Object ratioAspect;
    public Bitmap thumbBitmap;
    public int thumbBitmapHeight;
    public String thumbBitmapPath;
    public int thumbBitmapWidth;
    public long timeStampMs;

    public final List<Float> getCropBox() {
        return this.cropBox;
    }

    public final int getFrameIndex() {
        return this.frameIndex;
    }

    public final Object getRatioAspect() {
        return this.ratioAspect;
    }

    public final Bitmap getThumbBitmap() {
        return this.thumbBitmap;
    }

    public final int getThumbBitmapHeight() {
        return this.thumbBitmapHeight;
    }

    public final String getThumbBitmapPath() {
        return this.thumbBitmapPath;
    }

    public final int getThumbBitmapWidth() {
        return this.thumbBitmapWidth;
    }

    public final long getTimeStampMs() {
        return this.timeStampMs;
    }

    public final boolean isValid() {
        RectF rectF;
        RectF rectF2;
        if (this.frameIndex < 0 || this.timeStampMs < 0 || getCropRect() == null || (rectF = this.cropRect) == null || rectF.width() <= 0.001f || (rectF2 = this.cropRect) == null || rectF2.height() <= 0.001f) {
            return false;
        }
        return true;
    }

    public final RectF getCropRect() {
        RectF rectF = this.cropRect;
        if (rectF != null) {
            return rectF;
        }
        List<Float> list = this.cropBox;
        if (list != null && list.size() == 4) {
            this.cropRect = new RectF(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue(), list.get(3).floatValue());
        }
        return this.cropRect;
    }

    public final void setCropBox(List<Float> list) {
        this.cropBox = list;
    }

    public final void setFrameIndex(int i) {
        this.frameIndex = i;
    }

    public final void setRatioAspect(Object obj) {
        this.ratioAspect = obj;
    }

    public final void setThumbBitmap(Bitmap bitmap) {
        this.thumbBitmap = bitmap;
    }

    public final void setThumbBitmapHeight(int i) {
        this.thumbBitmapHeight = i;
    }

    public final void setThumbBitmapPath(String str) {
        this.thumbBitmapPath = str;
    }

    public final void setThumbBitmapWidth(int i) {
        this.thumbBitmapWidth = i;
    }

    public final void setTimeStampMs(long j) {
        this.timeStampMs = j;
    }
}
