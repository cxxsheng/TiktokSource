package com.facebook.imagepipeline.image;

import X.C1889790zAU;
import X.C1889800zAV;
import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class CloseableAnimatedImage extends CloseableImage {
    public C1889790zAU mImageResult;
    public final ImageDecodeOptions mOptions;

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public boolean isStateful() {
        return true;
    }

    public ImageDecodeOptions getOptions() {
        return this.mOptions;
    }

    public synchronized C1889790zAU getImageResult() {
        return this.mImageResult;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public synchronized int getImageCount() {
        return this.mImageResult.getImage().getFrameCount();
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public String getSourceUri() {
        C1889790zAU c1889790zAU = this.mImageResult;
        if (c1889790zAU != null) {
            return c1889790zAU.getSourceUri();
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public synchronized boolean isClosed() {
        boolean z;
        if (this.mImageResult != null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public CloseableImage cloneOrNull() {
        AnimatedImage animatedImageCloneOrNull;
        AnimatedImage image = getImage();
        if (image == null || (animatedImageCloneOrNull = image.cloneOrNull()) == null) {
            return null;
        }
        return getCloseableImage(this.mOptions, animatedImageCloneOrNull, getImageFormat());
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            C1889790zAU c1889790zAU = this.mImageResult;
            if (c1889790zAU == null) {
                return;
            }
            this.mImageResult = null;
            c1889790zAU.dispose();
        }
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public synchronized int getHeight() {
        int height;
        if (!isClosed()) {
            height = this.mImageResult.getImage().getHeight();
        } else {
            height = 0;
        }
        return height;
    }

    public synchronized AnimatedImage getImage() {
        AnimatedImage image;
        if (!isClosed()) {
            image = this.mImageResult.getImage();
        } else {
            image = null;
        }
        return image;
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public synchronized int getSizeInBytes() {
        int sizeInBytes;
        if (!isClosed()) {
            sizeInBytes = this.mImageResult.getImage().getSizeInBytes();
        } else {
            sizeInBytes = 0;
        }
        return sizeInBytes;
    }

    @Override // com.facebook.imagepipeline.image.ImageInfo
    public synchronized int getWidth() {
        int width;
        if (!isClosed()) {
            width = this.mImageResult.getImage().getWidth();
        } else {
            width = 0;
        }
        return width;
    }

    @Override // com.facebook.imagepipeline.image.CloseableImage
    public void setSourceUri(String str) {
        C1889790zAU c1889790zAU = this.mImageResult;
        if (c1889790zAU != null) {
            c1889790zAU.setSourceUri(str);
        }
    }

    public CloseableAnimatedImage(C1889790zAU c1889790zAU, ImageDecodeOptions imageDecodeOptions) {
        this.mImageResult = c1889790zAU;
        this.mOptions = imageDecodeOptions;
    }

    public CloseableAnimatedImage(C1889790zAU c1889790zAU, ImageDecodeOptions imageDecodeOptions, ImageFormat imageFormat) {
        this.mImageResult = c1889790zAU;
        this.mOptions = imageDecodeOptions;
        this.mImageFormat = imageFormat;
    }

    private CloseableImage getCloseableImage(ImageDecodeOptions imageDecodeOptions, AnimatedImage animatedImage, ImageFormat imageFormat) {
        C1889790zAU imageResult = getImageResult();
        int frameForPreview = imageResult.getFrameForPreview();
        CloseableReference<Bitmap> previewBitmap = imageResult.getPreviewBitmap();
        ArrayList arrayList = new ArrayList(frameForPreview);
        for (int i = 0; i < frameForPreview; i++) {
            try {
                arrayList.add(imageResult.getDecodedFrame(i));
            } finally {
                CloseableReference.closeSafely(previewBitmap);
                CloseableReference.closeSafely(arrayList);
            }
        }
        C1889800zAV c1889800zAVNewBuilder = C1889790zAU.newBuilder(animatedImage);
        c1889800zAVNewBuilder.setPreviewBitmap(previewBitmap);
        c1889800zAVNewBuilder.setFrameForPreview(frameForPreview);
        c1889800zAVNewBuilder.setDecodedFrames(arrayList);
        c1889800zAVNewBuilder.setAnimHeifIndividualCacheForCurrentRequestEnabled(imageDecodeOptions.animatedHeifIndividualCacheEnabled);
        return new CloseableAnimatedImage(c1889800zAVNewBuilder.build(), imageDecodeOptions, imageFormat);
    }
}
