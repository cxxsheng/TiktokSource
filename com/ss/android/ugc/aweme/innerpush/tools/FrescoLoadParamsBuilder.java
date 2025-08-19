package com.ss.android.ugc.aweme.innerpush.tools;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.lighten.core.CircleOptions;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FrescoLoadParamsBuilder {
    public FrescoLoadParams params;
    public ImageView view;

    public final FrescoLoadParams build() {
        return this.params;
    }

    public final ImageView getView() {
        return this.view;
    }

    public final void setView(ImageView imageView) {
        this.view = imageView;
    }

    public final FrescoLoadParamsBuilder setActualImageScaleType(ScalingUtils.ScaleType scaleType) {
        this.params.setActualImageScaleType(scaleType);
        return this;
    }

    public final FrescoLoadParamsBuilder setAutoPlay(boolean z) {
        this.params.setAutoPlayAnimations(z);
        return this;
    }

    public final FrescoLoadParamsBuilder setCircleOptions(CircleOptions circleOptions) {
        this.params.setCircleOptions(circleOptions);
        return this;
    }

    public final FrescoLoadParamsBuilder setConfig(Bitmap.Config config) {
        this.params.setConfig(config);
        return this;
    }

    public final FrescoLoadParamsBuilder setFailureDrawable(Drawable drawable) {
        this.params.setFailureImageDrawable(drawable);
        return this;
    }

    public final FrescoLoadParamsBuilder setFailureScaleType(ScalingUtils.ScaleType scaleType) {
        this.params.setFailureScaleType(scaleType);
        return this;
    }

    public final FrescoLoadParamsBuilder setFrescoDisplayListener(BaseControllerListener<ImageInfo> baseControllerListener) {
        this.params.setFrescoDisplayListener(baseControllerListener);
        return this;
    }

    public final FrescoLoadParamsBuilder setHeight(int i) {
        this.params.setHeight(i);
        return this;
    }

    public final FrescoLoadParamsBuilder setIsAvatar(boolean z) {
        this.params.setAvatar(z);
        return this;
    }

    public final FrescoLoadParamsBuilder setLightenDisplayListener(ImLightenDisplayListener imLightenDisplayListener) {
        this.params.setLightenDisplayListener(imLightenDisplayListener);
        return this;
    }

    public final FrescoLoadParamsBuilder setLowUrl(String str) {
        this.params.setLowUrl(str);
        return this;
    }

    public final FrescoLoadParamsBuilder setMaxBitmapSize(float f) {
        this.params.setMaxBitmapSize(f);
        return this;
    }

    public final FrescoLoadParamsBuilder setPlaceDrawable(Drawable drawable) {
        this.params.setPlaceDrawable(drawable);
        return this;
    }

    public final FrescoLoadParamsBuilder setPlaceScaleType(ScalingUtils.ScaleType scaleType) {
        this.params.setPlaceScaleType(scaleType);
        return this;
    }

    public final FrescoLoadParamsBuilder setPostprocessor(Postprocessor postprocessor) {
        this.params.setPostprocessor(postprocessor);
        return this;
    }

    public final FrescoLoadParamsBuilder setResId(int i) {
        this.params.setResId(i);
        return this;
    }

    public final FrescoLoadParamsBuilder setUrl(String str) {
        this.params.setUrl(str);
        return this;
    }

    public final FrescoLoadParamsBuilder setUrlModel(UrlModel urlModel) {
        this.params.setUrlModel(urlModel);
        return this;
    }

    public final FrescoLoadParamsBuilder setUseEncrypt(boolean z) {
        this.params.setUseEncrypt(z);
        return this;
    }

    public final FrescoLoadParamsBuilder setUsePrivate(boolean z) {
        this.params.setUsePrivate(z);
        return this;
    }

    public final FrescoLoadParamsBuilder setWidth(int i) {
        this.params.setWidth(i);
        return this;
    }

    public FrescoLoadParamsBuilder(ImageView imageView) {
        this.view = imageView;
        this.params = new FrescoLoadParams(imageView);
    }

    public final FrescoLoadParamsBuilder setCallerId(String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        this.params.setCallerId(callerId);
        return this;
    }

    public final FrescoLoadParamsBuilder setPriority(Priority priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.params.setPriority(priority);
        return this;
    }
}
