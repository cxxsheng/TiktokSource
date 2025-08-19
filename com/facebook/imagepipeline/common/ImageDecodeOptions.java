package com.facebook.imagepipeline.common;

import X.InterfaceC1886110z4Y;
import X.InterfaceC1888990z9C;
import android.graphics.Bitmap;
import android.graphics.Rect;

/* loaded from: classes32.dex */
public class ImageDecodeOptions {
    public static final ImageDecodeOptions DEFAULTS = newBuilder().build();
    public boolean animatedHeifIndividualCacheEnabled;
    public Bitmap.Config bitmapConfig;
    public final InterfaceC1888990z9C bitmapTransformation;
    public final InterfaceC1886110z4Y customImageDecoder;
    public final boolean decodeAllFrames;
    public final Object decodeContext;
    public final boolean decodePreviewFrame;
    public final boolean forceStaticImage;
    public boolean forceUseARGB8888;
    public boolean isSelectBitmapConfig;
    public final int minDecodeIntervalMs;
    public final int preDecodeFrameCount;
    public final Rect regionToDecode;
    public final boolean transformToSRGB;
    public final boolean useLastFrameForPreview;
    public final boolean useSmartCrop;

    public static ImageDecodeOptions defaults() {
        return DEFAULTS;
    }

    public static ImageDecodeOptionsBuilder newBuilder() {
        return new ImageDecodeOptionsBuilder();
    }

    public String toOptKeyString() {
        return String.format(null, "%b-%s-%s-%s-%b", Boolean.valueOf(this.forceStaticImage), this.bitmapConfig.name(), this.bitmapTransformation, this.regionToDecode, Boolean.valueOf(this.animatedHeifIndividualCacheEnabled));
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iOrdinal = ((((((((((((this.minDecodeIntervalMs * 31) + (this.decodePreviewFrame ? 1 : 0)) * 31) + (this.useLastFrameForPreview ? 1 : 0)) * 31) + (this.decodeAllFrames ? 1 : 0)) * 31) + (this.forceStaticImage ? 1 : 0)) * 31) + (this.transformToSRGB ? 1 : 0)) * 31) + this.bitmapConfig.ordinal()) * 31;
        InterfaceC1886110z4Y interfaceC1886110z4Y = this.customImageDecoder;
        int iHashCode4 = 0;
        if (interfaceC1886110z4Y != null) {
            iHashCode = interfaceC1886110z4Y.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iOrdinal + iHashCode) * 31;
        InterfaceC1888990z9C interfaceC1888990z9C = this.bitmapTransformation;
        if (interfaceC1888990z9C != null) {
            iHashCode2 = interfaceC1888990z9C.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Object obj = this.decodeContext;
        if (obj != null) {
            iHashCode3 = obj.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (((((i2 + iHashCode3) * 31) + (this.isSelectBitmapConfig ? 1 : 0)) * 31) + (this.useSmartCrop ? 1 : 0)) * 31;
        Rect rect = this.regionToDecode;
        if (rect != null) {
            iHashCode4 = rect.hashCode();
        }
        return ((i3 + iHashCode4) * 31) + (this.animatedHeifIndividualCacheEnabled ? 1 : 0);
    }

    public String toString() {
        return String.format(null, "%d-%b-%b-%b-%b-%b-%s-%s-%s-%s-%b-%b-%s-%b", Integer.valueOf(this.minDecodeIntervalMs), Boolean.valueOf(this.decodePreviewFrame), Boolean.valueOf(this.useLastFrameForPreview), Boolean.valueOf(this.decodeAllFrames), Boolean.valueOf(this.forceStaticImage), Boolean.valueOf(this.transformToSRGB), this.bitmapConfig.name(), this.customImageDecoder, this.bitmapTransformation, this.decodeContext, Boolean.valueOf(this.isSelectBitmapConfig), Boolean.valueOf(this.useSmartCrop), this.regionToDecode, Boolean.valueOf(this.animatedHeifIndividualCacheEnabled));
    }

    public ImageDecodeOptions(ImageDecodeOptionsBuilder imageDecodeOptionsBuilder) {
        this.minDecodeIntervalMs = imageDecodeOptionsBuilder.getMinDecodeIntervalMs();
        this.decodePreviewFrame = imageDecodeOptionsBuilder.getDecodePreviewFrame();
        this.preDecodeFrameCount = imageDecodeOptionsBuilder.getPreDecodeFrameCount();
        this.useLastFrameForPreview = imageDecodeOptionsBuilder.getUseLastFrameForPreview();
        this.decodeAllFrames = imageDecodeOptionsBuilder.getDecodeAllFrames();
        this.forceStaticImage = imageDecodeOptionsBuilder.getForceStaticImage();
        this.bitmapConfig = imageDecodeOptionsBuilder.getBitmapConfig();
        this.forceUseARGB8888 = imageDecodeOptionsBuilder.isForceUseARGB8888();
        this.customImageDecoder = imageDecodeOptionsBuilder.getCustomImageDecoder();
        this.transformToSRGB = imageDecodeOptionsBuilder.getTransformToSRGB();
        this.bitmapTransformation = imageDecodeOptionsBuilder.getBitmapTransformation();
        this.decodeContext = imageDecodeOptionsBuilder.getDecodeContext();
        this.isSelectBitmapConfig = imageDecodeOptionsBuilder.isSelectBitmapConfig();
        this.useSmartCrop = imageDecodeOptionsBuilder.isUseSmartCrop();
        this.regionToDecode = imageDecodeOptionsBuilder.getRegionToDecode();
        this.animatedHeifIndividualCacheEnabled = imageDecodeOptionsBuilder.isAnimatedHeifIndividualCacheEnabled();
    }

    public boolean equals(Object obj) {
        Rect rect;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageDecodeOptions imageDecodeOptions = (ImageDecodeOptions) obj;
        if (this.decodePreviewFrame != imageDecodeOptions.decodePreviewFrame || this.useLastFrameForPreview != imageDecodeOptions.useLastFrameForPreview || this.decodeAllFrames != imageDecodeOptions.decodeAllFrames || this.forceStaticImage != imageDecodeOptions.forceStaticImage || this.transformToSRGB != imageDecodeOptions.transformToSRGB || this.bitmapConfig != imageDecodeOptions.bitmapConfig || this.customImageDecoder != imageDecodeOptions.customImageDecoder || this.bitmapTransformation != imageDecodeOptions.bitmapTransformation || this.decodeContext != imageDecodeOptions.decodeContext || this.isSelectBitmapConfig != imageDecodeOptions.isSelectBitmapConfig || this.useSmartCrop != imageDecodeOptions.useSmartCrop || this.animatedHeifIndividualCacheEnabled != imageDecodeOptions.animatedHeifIndividualCacheEnabled) {
            return false;
        }
        Rect rect2 = this.regionToDecode;
        if ((rect2 == null || rect2.equals(imageDecodeOptions.regionToDecode)) && ((rect = imageDecodeOptions.regionToDecode) == null || rect.equals(this.regionToDecode))) {
            return true;
        }
        return false;
    }
}
