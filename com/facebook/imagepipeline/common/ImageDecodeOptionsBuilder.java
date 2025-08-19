package com.facebook.imagepipeline.common;

import X.InterfaceC1886110z4Y;
import X.InterfaceC1888990z9C;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.facebook.imagepipeline.animated.factory.AnimatedFactoryProvider;

/* loaded from: classes32.dex */
public class ImageDecodeOptionsBuilder {
    public boolean isSelectBitmapConfig;
    public boolean mAnimatedHeifIndividualCacheEnabled;
    public InterfaceC1888990z9C mBitmapTransformation;
    public InterfaceC1886110z4Y mCustomImageDecoder;
    public boolean mDecodeAllFrames;
    public Object mDecodeContext;
    public boolean mDecodePreviewFrame;
    public boolean mForceStaticImage;
    public Rect mRegionToDecode;
    public boolean mTransformToSRGB;
    public boolean mUseLastFrameForPreview;
    public boolean mUseSmartCrop;
    public int mMinDecodeIntervalMs = 100;
    public int mPreDecodeFrameCount = AnimatedFactoryProvider.getDefaultPreDecodeCount();
    public Bitmap.Config mBitmapConfig = Bitmap.Config.ARGB_8888;
    public boolean mForceUseARGB8888 = false;

    public Bitmap.Config getBitmapConfig() {
        return this.mBitmapConfig;
    }

    public InterfaceC1888990z9C getBitmapTransformation() {
        return this.mBitmapTransformation;
    }

    public InterfaceC1886110z4Y getCustomImageDecoder() {
        return this.mCustomImageDecoder;
    }

    public boolean getDecodeAllFrames() {
        return this.mDecodeAllFrames;
    }

    public Object getDecodeContext() {
        return this.mDecodeContext;
    }

    public boolean getDecodePreviewFrame() {
        return this.mDecodePreviewFrame;
    }

    public boolean getForceStaticImage() {
        return this.mForceStaticImage;
    }

    public int getMinDecodeIntervalMs() {
        return this.mMinDecodeIntervalMs;
    }

    public int getPreDecodeFrameCount() {
        return this.mPreDecodeFrameCount;
    }

    public Rect getRegionToDecode() {
        return this.mRegionToDecode;
    }

    public boolean getTransformToSRGB() {
        return this.mTransformToSRGB;
    }

    public boolean getUseLastFrameForPreview() {
        return this.mUseLastFrameForPreview;
    }

    public boolean isAnimatedHeifIndividualCacheEnabled() {
        return this.mAnimatedHeifIndividualCacheEnabled;
    }

    public boolean isForceUseARGB8888() {
        return this.mForceUseARGB8888;
    }

    public boolean isSelectBitmapConfig() {
        return this.isSelectBitmapConfig;
    }

    public boolean isUseSmartCrop() {
        return this.mUseSmartCrop;
    }

    public ImageDecodeOptions build() {
        return new ImageDecodeOptions(this);
    }

    public ImageDecodeOptionsBuilder setAnimatedHeifIndividualCacheEnabled(boolean z) {
        this.mAnimatedHeifIndividualCacheEnabled = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setBitmapTransformation(InterfaceC1888990z9C interfaceC1888990z9C) {
        this.mBitmapTransformation = interfaceC1888990z9C;
        return this;
    }

    public ImageDecodeOptionsBuilder setCustomImageDecoder(InterfaceC1886110z4Y interfaceC1886110z4Y) {
        this.mCustomImageDecoder = interfaceC1886110z4Y;
        return this;
    }

    public ImageDecodeOptionsBuilder setDecodeAllFrames(boolean z) {
        this.mDecodeAllFrames = z;
        return this;
    }

    public void setDecodeContext(Object obj) {
        this.mDecodeContext = obj;
    }

    public ImageDecodeOptionsBuilder setDecodePreviewFrame(boolean z) {
        this.mDecodePreviewFrame = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setForceStaticImage(boolean z) {
        this.mForceStaticImage = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setForceUseARGB8888(boolean z) {
        this.mForceUseARGB8888 = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setMinDecodeIntervalMs(int i) {
        this.mMinDecodeIntervalMs = i;
        return this;
    }

    public ImageDecodeOptionsBuilder setPreDecodeFrameCount(int i) {
        this.mPreDecodeFrameCount = i;
        return this;
    }

    public ImageDecodeOptionsBuilder setRegionToDecode(Rect rect) {
        this.mRegionToDecode = rect;
        return this;
    }

    public ImageDecodeOptionsBuilder setTransformToSRGB(boolean z) {
        this.mTransformToSRGB = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setUseLastFrameForPreview(boolean z) {
        this.mUseLastFrameForPreview = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setUseSmartCrop(boolean z) {
        this.mUseSmartCrop = z;
        return this;
    }

    public ImageDecodeOptionsBuilder setBitmapConfig(Bitmap.Config config) {
        this.mBitmapConfig = config;
        this.isSelectBitmapConfig = true;
        return this;
    }

    public ImageDecodeOptionsBuilder setFrom(ImageDecodeOptions imageDecodeOptions) {
        this.mMinDecodeIntervalMs = imageDecodeOptions.minDecodeIntervalMs;
        this.mDecodePreviewFrame = imageDecodeOptions.decodePreviewFrame;
        this.mPreDecodeFrameCount = imageDecodeOptions.preDecodeFrameCount;
        this.mUseLastFrameForPreview = imageDecodeOptions.useLastFrameForPreview;
        this.mDecodeAllFrames = imageDecodeOptions.decodeAllFrames;
        this.mForceStaticImage = imageDecodeOptions.forceStaticImage;
        this.mBitmapConfig = imageDecodeOptions.bitmapConfig;
        this.mForceUseARGB8888 = imageDecodeOptions.forceUseARGB8888;
        this.mCustomImageDecoder = imageDecodeOptions.customImageDecoder;
        this.mTransformToSRGB = imageDecodeOptions.transformToSRGB;
        this.mBitmapTransformation = imageDecodeOptions.bitmapTransformation;
        this.mDecodeContext = imageDecodeOptions.decodeContext;
        this.isSelectBitmapConfig = imageDecodeOptions.isSelectBitmapConfig;
        this.mUseSmartCrop = imageDecodeOptions.useSmartCrop;
        this.mRegionToDecode = imageDecodeOptions.regionToDecode;
        this.mAnimatedHeifIndividualCacheEnabled = imageDecodeOptions.animatedHeifIndividualCacheEnabled;
        return this;
    }
}
