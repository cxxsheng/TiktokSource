package com.lynx.tasm.service;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable;
import com.lynx.tasm.image.model.AnimationListener;
import com.lynx.tasm.image.model.ImageLoadListener;
import com.lynx.tasm.image.model.ImageRequestInfo;

/* loaded from: classes32.dex */
public interface ILynxImageService extends IServiceProvider {
    boolean canParseUrl(String str);

    BackgroundLayerDrawable createBackgroundImageDrawable(Context context, String str);

    void fetchImage(ImageRequestInfo imageRequestInfo, ImageLoadListener imageLoadListener, AnimationListener animationListener, Context context);

    Object getImageSRPostProcessor();

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void onLynxEnvSetup();

    boolean pauseAnimation(Drawable drawable);

    void prefetchImage(String str, Object obj, ReadableMap readableMap);

    void releaseAnimDrawable(Drawable drawable);

    void releaseImage(ImageRequestInfo imageRequestInfo);

    boolean resumeAnimation(Drawable drawable);

    void setCustomImageDecoder(Object obj);

    void setImageCacheChoice(String str, Object obj);

    void setImagePlaceHolderHash(Object obj, Object obj2, Object obj3, String str, String str2, int i, int i2, int i3, int i4, boolean z);

    void setImageSRSize(Object obj, View view);

    boolean startAnimation(Drawable drawable);

    boolean stopAnimation(Drawable drawable);

    /* renamed from: com.lynx.tasm.service.ILynxImageService$-CC, reason: invalid class name */
    /* loaded from: classes26.dex */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxImageService iLynxImageService) {
            return ILynxImageService.class;
        }
    }
}
