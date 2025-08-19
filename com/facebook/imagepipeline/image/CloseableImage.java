package com.facebook.imagepipeline.image;

import X.C1664940tJp;
import X.InterfaceC1889460z9x;
import android.graphics.Rect;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.ImageFormat;
import java.io.Closeable;
import java.util.Map;

/* loaded from: classes32.dex */
public abstract class CloseableImage implements Closeable, ImageInfo, InterfaceC1889460z9x {
    public boolean isHitBitmapMemoryCache;
    public boolean isHitDiskCache;
    public boolean isHitEncodeMemoryCache;
    public boolean isRequestInternet;
    public boolean isThumbCache;
    public C1664940tJp mCalculateColorInfo;
    public Map<String, String> mExtraMap;
    public int mFileSize;
    public ImageFormat mImageFormat;

    public CloseableImage cloneOrNull() {
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public Rect getRegionToDecode() {
        return null;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public int getSampleSize() {
        return -1;
    }

    public abstract int getSizeInBytes();

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public Rect getSmartCrop() {
        return null;
    }

    public String getSourceUri() {
        return null;
    }

    public abstract boolean isClosed();

    public boolean isStateful() {
        return false;
    }

    public void setSourceUri(String str) {
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public C1664940tJp getCalculateColorInfo() {
        return this.mCalculateColorInfo;
    }

    public Map<String, String> getExtraMap() {
        return this.mExtraMap;
    }

    public int getFileSize() {
        return this.mFileSize;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public QualityInfo getQualityInfo() {
        return ImmutableQualityInfo.FULL_QUALITY;
    }

    public boolean isHitBitmapMemoryCache() {
        return this.isHitBitmapMemoryCache;
    }

    public boolean isHitDiskCache() {
        return this.isHitDiskCache;
    }

    public boolean isHitEncodeMemoryCache() {
        return this.isHitEncodeMemoryCache;
    }

    public boolean isRequestInternet() {
        return this.isRequestInternet;
    }

    public boolean isThumbCache() {
        return this.isThumbCache;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public ImageFormat getImageFormat() {
        ImageFormat imageFormat = this.mImageFormat;
        if (imageFormat == null) {
            return ImageFormat.UNKNOWN;
        }
        return imageFormat;
    }

    @Override // X.InterfaceC1889460z9x
    public void hitBitmapMemoryCache() {
        this.isHitBitmapMemoryCache = true;
        this.isHitEncodeMemoryCache = false;
        this.isHitDiskCache = false;
        this.isRequestInternet = false;
    }

    @Override // X.InterfaceC1889460z9x
    public void hitEncodeMemoryCache() {
        this.isHitEncodeMemoryCache = true;
        this.isHitBitmapMemoryCache = false;
        this.isHitDiskCache = false;
        this.isRequestInternet = false;
    }

    public boolean isHitMemoryCache() {
        if (!this.isHitEncodeMemoryCache && !this.isHitBitmapMemoryCache) {
            return false;
        }
        return true;
    }

    public void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        FLog.d("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public void setCalculateColorInfo(C1664940tJp c1664940tJp) {
        this.mCalculateColorInfo = c1664940tJp;
    }

    public void setExtraMap(Map<String, String> map) {
        this.mExtraMap = map;
    }

    public void setFileSize(int i) {
        this.mFileSize = i;
    }

    public void setThumbCache(boolean z) {
        this.isThumbCache = z;
    }

    public void copyImageFromTrace(EncodedImage encodedImage) {
        this.isRequestInternet = encodedImage.isRequestNetwork();
        this.isHitDiskCache = encodedImage.isHitDiskCache();
        this.isHitEncodeMemoryCache = encodedImage.isHitEncodeMemoryCache();
        this.isHitBitmapMemoryCache = encodedImage.isHitBitmapMemoryCache();
    }

    public void setImageFrom(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        hitBitmapMemoryCache();
                        return;
                    }
                    return;
                } else {
                    this.isHitEncodeMemoryCache = false;
                    this.isHitBitmapMemoryCache = false;
                    this.isHitDiskCache = true;
                    this.isRequestInternet = false;
                    return;
                }
            }
            hitEncodeMemoryCache();
            return;
        }
        this.isHitEncodeMemoryCache = false;
        this.isHitBitmapMemoryCache = false;
        this.isHitDiskCache = false;
        this.isRequestInternet = true;
    }
}
