package com.bytedance.lynx.service.image;

import X.C1886010z4O;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable;
import com.lynx.tasm.image.model.AnimationListener;
import com.lynx.tasm.image.model.ImageLoadListener;
import com.lynx.tasm.image.model.ImageRequestInfo;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.IServiceProvider;

/* loaded from: classes32.dex */
public class LynxImageServiceProvider implements ILynxImageService {
    @Override // com.lynx.tasm.service.ILynxImageService, com.lynx.tasm.service.IServiceProvider
    public Class<? extends IServiceProvider> getServiceClass() {
        return ILynxImageService.class;
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void onLynxEnvSetup() {
        C1886010z4O.LIZ().onLynxEnvSetup();
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public Object getImageSRPostProcessor() {
        return C1886010z4O.LIZ().getImageSRPostProcessor();
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void releaseAnimDrawable(Drawable drawable) {
        C1886010z4O.LIZ().releaseAnimDrawable(drawable);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void releaseImage(ImageRequestInfo imageRequestInfo) {
        C1886010z4O.LIZ().releaseImage(imageRequestInfo);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void setCustomImageDecoder(Object obj) {
        C1886010z4O.LIZ().setCustomImageDecoder(obj);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public boolean canParseUrl(String str) {
        return C1886010z4O.LIZ().canParseUrl(str);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public boolean pauseAnimation(Drawable drawable) {
        return C1886010z4O.LIZ().pauseAnimation(drawable);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public boolean resumeAnimation(Drawable drawable) {
        return C1886010z4O.LIZ().resumeAnimation(drawable);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public boolean startAnimation(Drawable drawable) {
        return C1886010z4O.LIZ().startAnimation(drawable);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public boolean stopAnimation(Drawable drawable) {
        return C1886010z4O.LIZ().stopAnimation(drawable);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void setImageCacheChoice(String str, Object obj) {
        C1886010z4O.LIZ().setImageCacheChoice(str, obj);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void setImageSRSize(Object obj, View view) {
        C1886010z4O.LIZ().setImageSRSize(obj, view);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public BackgroundLayerDrawable createBackgroundImageDrawable(Context context, String str) {
        return C1886010z4O.LIZ().createBackgroundImageDrawable(context, str);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void prefetchImage(String str, Object obj, ReadableMap readableMap) {
        C1886010z4O.LIZ().prefetchImage(str, obj, readableMap);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void fetchImage(ImageRequestInfo imageRequestInfo, ImageLoadListener imageLoadListener, AnimationListener animationListener, Context context) {
        C1886010z4O.LIZ().fetchImage(imageRequestInfo, imageLoadListener, animationListener, context);
    }

    @Override // com.lynx.tasm.service.ILynxImageService
    public void setImagePlaceHolderHash(Object obj, Object obj2, Object obj3, String str, String str2, int i, int i2, int i3, int i4, boolean z) {
        C1886010z4O.LIZ().setImagePlaceHolderHash(obj, obj2, obj3, str, str2, i, i2, i3, i4, z);
    }
}
