package com.lynx.tasm.ui.image;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.controller.ForwardingControllerListener;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.lynx.config.LynxLiteConfigs;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.ui.image.ImageDelegate;
import com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor;
import com.lynx.tasm.ui.image.helper.BigImageDrawingHelper;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.ui.image.helper.ImageResizeUtils;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class FrescoImageView extends SimpleDraweeView {
    public boolean mAutoPlay;
    public BigImageDrawingHelper mBigImageHelper;
    public BorderRadius mBorderRadii;
    public final Object mCallerContext;
    public boolean mConsumeHoverEvent;
    public ControllerListener mControllerForTesting;
    public ControllerListener mControllerListener;
    public boolean mCoverStart;
    public ImageRequest mCurImageRequest;
    public boolean mDeferInvalidation;
    public boolean mDisableDefaultPlaceholder;
    public final AbstractDraweeControllerBuilder mDraweeControllerBuilder;
    public int mFadeDurationMs;
    public boolean mFixFrescoBug;
    public boolean mFrescoNinePatch;
    public GlobalImageLoadListener mGlobalImageLoadListener;
    public ImageDelegate mImageDelegate;
    public int mImageOrigin;
    public ImageRequestBuilderHook mImageRequestBuilderHook;
    public boolean mIsBorderRadiusDirty;
    public boolean mIsDirty;
    public boolean mIsFrescoAttach;
    public boolean mIsFrescoVisible;
    public boolean mIsNoSubSampleMode;
    public boolean mIsPixelated;
    public ImageLoaderCallback mLoaderCallback;
    public LynxBaseUI mLynxBaseUI;
    public int mOverlayColor;
    public float mPreFetchHeight;
    public float mPreFetchWidth;
    public CloseableReference<?> mRef;
    public boolean mRepeat;
    public ScalingUtils.ScaleType mScaleType;
    public int mShowCnt;
    public int mSourceImageHeight;
    public int mSourceImageWidth;
    public long mStartTimeStamp;
    public CloseableReference<Bitmap> mTempPlaceHolder;
    public boolean mUsePostprocessorScaling;
    public WeakImageOriginListener mWeakImageOriginListener;

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public void markDirty() {
        this.mIsDirty = true;
    }

    public void onImageRequestLoaded() {
    }

    public void onPostprocessorPreparing(List<Postprocessor> list) {
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_ui_image_FrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static class ImageSize {
        public int mHeight;
        public int mWidth;

        public int getHeight() {
            return this.mHeight;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public ImageSize(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }
    }

    public ScalingUtils.ScaleType getFrescoScaleType() {
        return this.mScaleType;
    }

    public void setFrescoAttach() {
        doAttach();
    }

    public int getLoopCount() {
        return this.mImageDelegate.getLoopCount();
    }

    public void onNodeReady() {
        this.mImageDelegate.onNodeReady();
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void onAttach() {
        this.mStartTimeStamp = System.currentTimeMillis();
        super.onAttach();
    }

    public void onSourceSetted() {
        int i = this.mShowCnt + 1;
        this.mShowCnt = i;
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.setCnt(i);
        }
    }

    public void setFrescoVisible() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(true, false);
        }
    }

    public String getSrc() {
        if (this.mImageDelegate.getImageSource() != null) {
            return this.mImageDelegate.getImageSource().getUri().toString();
        }
        return null;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mIsFrescoVisible) {
            setFrescoVisible();
        }
        if (this.mIsFrescoAttach) {
            setFrescoAttach();
        }
    }

    public void startAnimate() {
        if (getController() != null && getController().getAnimatable() != null) {
            getController().getAnimatable().start();
        }
    }

    public void stopAnimate() {
        if (getController() != null && getController().getAnimatable() != null) {
            getController().getAnimatable().stop();
        }
    }

    public void destroy() {
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.destroy();
        }
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null) {
            closeableReference.close();
            this.mRef = null;
        }
        this.mImageDelegate.onDetach();
        if (this.mTempPlaceHolder != null) {
            GenericDraweeHierarchy hierarchy = getHierarchy();
            if (hierarchy != null) {
                hierarchy.setPlaceholderImage((Drawable) null);
            }
            this.mTempPlaceHolder.close();
            this.mTempPlaceHolder = null;
        }
    }

    public boolean pauseAnimate() {
        if (getController() != null && getController().getAnimatable() != null) {
            Animatable animatable = getController().getAnimatable();
            if (animatable instanceof AnimatedDrawable2) {
                return ByteDanceFrescoUtils.pauseAnimation((AnimatedDrawable2) animatable);
            }
            return false;
        }
        return false;
    }

    public void maybeUpdateView() {
        if ((!this.mIsDirty || ((getWidth() <= 0 || getHeight() <= 0) && !this.mImageDelegate.isAutoSize())) && this.mPreFetchWidth <= 0.0f && this.mPreFetchHeight <= 0.0f) {
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            maybeUpdateViewInternal(getWidth(), getHeight(), getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        } else {
            tryFetchImage((int) this.mPreFetchWidth, (int) this.mPreFetchHeight, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public void fixFrescoWebPBug(boolean z) {
        this.mFixFrescoBug = z;
    }

    public void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
    }

    public void setConsumeHoverEvent(boolean z) {
        this.mConsumeHoverEvent = z;
    }

    public void setDeferInvalidation(boolean z) {
        this.mDeferInvalidation = z;
    }

    public void setDisableDefaultPlaceHolder(boolean z) {
        this.mDisableDefaultPlaceholder = z;
    }

    public void setFadeDuration(int i) {
        this.mFadeDurationMs = i;
    }

    public void setFrescoNinePatch(boolean z) {
        this.mFrescoNinePatch = z;
    }

    public void setImageLoaderCallback(ImageLoaderCallback imageLoaderCallback) {
        this.mLoaderCallback = imageLoaderCallback;
    }

    public void setImageRequestBuilderHook(ImageRequestBuilderHook imageRequestBuilderHook) {
        this.mImageRequestBuilderHook = imageRequestBuilderHook;
    }

    public void setNoSubSampleMode(boolean z) {
        this.mIsNoSubSampleMode = z;
    }

    public void setPreFetchHeight(float f) {
        this.mPreFetchHeight = f;
    }

    public void setPreFetchWidth(float f) {
        this.mPreFetchWidth = f;
    }

    public void setRepeat(boolean z) {
        this.mRepeat = z;
    }

    public class ImageHelperCallback implements BigImageDrawingHelper.ImageLoaderCallback {
        @Override // com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.ImageLoaderCallback
        public void onImageLoadFailed(String str) {
        }

        public ImageHelperCallback() {
        }

        @Override // com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.ImageLoaderCallback
        public void onImageLoadSuccess(BigImageDrawingHelper.Tile tile) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                FrescoImageView.this.invalidate();
            } else {
                FrescoImageView.this.postInvalidate();
            }
        }
    }

    public void setAsyncRedirect(boolean z) {
        this.mImageDelegate.setEnableAsyncRedirect(z);
    }

    public void setAutoSize(boolean z) {
        this.mImageDelegate.setAutoSize(z);
    }

    public void setAwaitLocalCache(boolean z) {
        this.mImageDelegate.setAwaitLocalCache(z);
    }

    public void setBitmapConfig(Bitmap.Config config) {
        this.mImageDelegate.setBitmapConfig(config);
    }

    public void setBlurRadius(int i) {
        this.mImageDelegate.setBlurRadius(i);
    }

    public void setBorderRadius(BorderRadius borderRadius) {
        this.mBorderRadii = borderRadius;
        this.mIsDirty = true;
        this.mIsBorderRadiusDirty = true;
    }

    public void setCapInsets(String str) {
        this.mImageDelegate.setCapInsets(str);
    }

    public void setCapInsetsScale(String str) {
        this.mImageDelegate.setCapInsetsScale(str);
    }

    public void setCoverStart(boolean z) {
        this.mCoverStart = z;
        this.mIsDirty = true;
    }

    public void setEnableCustomGifDecoder(boolean z) {
        this.mImageDelegate.setEnableCustomGifDecoder(z);
    }

    public void setEnableImageSR(boolean z) {
        this.mImageDelegate.setEnableImageSR(z);
    }

    public void setEnableResourceHint(boolean z) {
        this.mImageDelegate.setEnableResourceHint(z);
    }

    public void setExtraLoadInfo(boolean z) {
        this.mImageDelegate.setExtraLoadInfo(z);
    }

    public void setHeaders(ReadableMap readableMap) {
        this.mImageDelegate.setHeaders(readableMap);
    }

    public void setImageCacheChoice(String str) {
        this.mImageDelegate.setImageCacheChoice(str);
    }

    public void setImageCustomParams(ReadableMap readableMap) {
        this.mImageDelegate.setImageCustomParams(readableMap);
    }

    public void setImageEvents(Map<String, EventsListener> map) {
        this.mImageDelegate.setImageEvents(map);
    }

    public void setImagePlaceHolderHashConfig(ReadableMap readableMap) {
        this.mImageDelegate.setImagePlaceHolderHashConfig(readableMap);
    }

    public void setImageRedirectListener(ImageAsyncRedirectListener imageAsyncRedirectListener) {
        this.mImageDelegate.setImageRedirectListener(imageAsyncRedirectListener);
    }

    public void setImageRequestPriority(String str) {
        this.mImageDelegate.setImageRequestPriority(str);
    }

    public void setIsPixelated(boolean z) {
        this.mIsPixelated = z;
        this.mIsDirty = true;
    }

    public void setLocalCache(boolean z) {
        this.mImageDelegate.setUseLocalCache(z);
    }

    public void setLoopCount(int i) {
        this.mImageDelegate.setLoopCount(i);
    }

    public void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
        this.mLynxBaseUI = lynxBaseUI;
        this.mImageDelegate.setLynxBaseUI(lynxBaseUI);
    }

    public void setOverlayColor(int i) {
        this.mOverlayColor = i;
        this.mIsDirty = true;
    }

    public void setPlaceholder(String str) {
        this.mImageDelegate.setPlaceholder(str);
    }

    public void setProgressiveRenderingEnabled(boolean z) {
        this.mImageDelegate.setProgressiveRenderingEnabled(z);
    }

    public void setResizeMethod(ImageResizeMethod imageResizeMethod) {
        this.mImageDelegate.setResizeMethod(imageResizeMethod);
    }

    public void setScaleType(ScalingUtils.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mIsDirty = true;
    }

    public void setSimpleCacheKey(boolean z) {
        this.mImageDelegate.setSimpleCacheKey(z);
    }

    public void setSource(String str) {
        this.mImageDelegate.setSrcInternal(str);
    }

    public void setSrc(String str) {
        this.mImageDelegate.setSrc(str);
    }

    public void setSrcSkippingRedirection(String str) {
        this.mImageDelegate.setSrcSkippingRedirection(str);
    }

    public static class WeakImageOriginListener implements ImageOriginListener {
        public final WeakReference<FrescoImageView> mImageViewRef;

        public WeakImageOriginListener(FrescoImageView frescoImageView) {
            this.mImageViewRef = new WeakReference<>(frescoImageView);
        }

        @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
        public void onImageLoaded(String str, int i, boolean z) {
            FrescoImageView frescoImageView = this.mImageViewRef.get();
            if (frescoImageView != null) {
                frescoImageView.mImageOrigin = i;
            }
        }
    }

    public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
        ImageRequestBuilder imageRequestBuilderCreateImageRequestBuilder = this.mImageDelegate.createImageRequestBuilder(uri);
        ImageRequestBuilderHook imageRequestBuilderHook = this.mImageRequestBuilderHook;
        if (imageRequestBuilderHook != null) {
            return imageRequestBuilderHook.hookImageRequestBuilder(imageRequestBuilderCreateImageRequestBuilder);
        }
        return imageRequestBuilderCreateImageRequestBuilder;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (!super.onHoverEvent(motionEvent) && !this.mConsumeHoverEvent) {
            return false;
        }
        return true;
    }

    public void setControllerListener(ControllerListener controllerListener) {
        this.mControllerForTesting = controllerListener;
        this.mIsDirty = true;
        maybeUpdateView();
    }

    public static GenericDraweeHierarchy buildHierarchy(Context context) {
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setRoundingParams(null);
        return genericDraweeHierarchyBuilder.build();
    }

    public void setImageTransitionStyle(String str) {
        if ("fadeIn".equals(str)) {
            this.mFadeDurationMs = 300;
        } else {
            this.mFadeDurationMs = 0;
        }
    }

    public boolean com_lynx_tasm_ui_image_FrescoImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("catch onTouchEvent exception: ");
            sb.append(th.toString());
            LLog.e("Lynx FrescoImageView", StringBuilderCache.release(sb));
            return false;
        }
    }

    public void setTintColor(String str) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!ColorUtils.isValid(str)) {
            porterDuffColorFilter = null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(ColorUtils.parse(str), PorterDuff.Mode.SRC_IN);
        }
        if (getHierarchy() != null) {
            getHierarchy().setActualImageColorFilter(porterDuffColorFilter);
        }
    }

    private float[] adjustBorderRadiusArrayWithPadding(float[] fArr) {
        if (fArr != null && fArr.length == 8) {
            float[] fArr2 = new float[8];
            int i = 0;
            fArr2[0] = getPaddingLeft();
            fArr2[1] = getPaddingTop();
            fArr2[2] = getPaddingRight();
            fArr2[3] = getPaddingTop();
            fArr2[4] = getPaddingRight();
            fArr2[5] = getPaddingBottom();
            fArr2[6] = getPaddingLeft();
            fArr2[7] = getPaddingBottom();
            do {
                fArr2[i] = Math.max(0.0f, fArr[i] - fArr2[i]);
                i++;
            } while (i < 8);
            return fArr2;
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        DisplayMetrics screenMetrics;
        Bitmap underlyingBitmap;
        ImageLoaderCallback imageLoaderCallback = this.mLoaderCallback;
        if (imageLoaderCallback != null) {
            imageLoaderCallback.onImageDstSize(getWidth(), getHeight());
            if (this.mLoaderCallback.isPendingLoad()) {
                return;
            }
        }
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null && closeableReference.isValid() && this.mImageDelegate.isUseLocalCache()) {
            Object obj = this.mRef.get();
            if (obj instanceof CloseableBitmap) {
                underlyingBitmap = ((CloseableBitmap) obj).getUnderlyingBitmap();
            } else if (obj instanceof Bitmap) {
                underlyingBitmap = (Bitmap) obj;
            }
            if (underlyingBitmap != null) {
                LLog.i("Lynx Android Image", "draw image from local cache");
                if (BaseRoundedCornerPostprocessor.customDraw(canvas.getWidth(), canvas.getHeight(), underlyingBitmap.getWidth(), underlyingBitmap.getHeight(), this.mScaleType, this.mImageDelegate.getCapInsets(), this.mImageDelegate.getCapInsetsScale(), canvas, underlyingBitmap)) {
                    return;
                }
            }
        }
        if (!this.mFrescoNinePatch && this.mImageDelegate.getCapInsets() != null) {
            LLog.i("Lynx Android Image", "load origin bitmap to draw image with cap-insets");
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new BigImageDrawingHelper(new ImageHelperCallback(), this.mShowCnt);
            }
            if (this.mBigImageHelper.drawImageWithCapInsets(getContext(), canvas, this.mCurImageRequest, new BigImageDrawingHelper.ImageBaseData(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, getSrc(), BigImageDrawingHelper.getMaxBitmapDimensions(canvas), this.mImageDelegate.getCapInsets(), this.mImageDelegate.getCapInsetsScale()))) {
                return;
            }
        }
        if (TraceEvent.enableTrace()) {
            HashMap map = new HashMap();
            LynxBaseUI lynxBaseUI = this.mLynxBaseUI;
            if (lynxBaseUI != null && lynxBaseUI.getLynxContext() != null) {
                map.put("instance_id", String.valueOf(this.mLynxBaseUI.getLynxContext().getInstanceId()));
            }
            TraceEvent.beginSection("FrescoImageView.onDraw", map);
        }
        if (this.mIsNoSubSampleMode || (getController() != null && getController().getAnimatable() == null && this.mImageDelegate.getCapInsets() == null)) {
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new BigImageDrawingHelper(new ImageHelperCallback(), this.mShowCnt);
            }
            BigImageDrawingHelper.ImageBaseData imageBaseData = new BigImageDrawingHelper.ImageBaseData(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, getSrc(), BigImageDrawingHelper.getMaxBitmapDimensions(canvas), this.mImageDelegate.getCapInsets(), this.mImageDelegate.getCapInsetsScale());
            if (this.mIsNoSubSampleMode && this.mBigImageHelper.drawImageWithoutSubSample(getContext(), canvas, this.mCurImageRequest, imageBaseData)) {
                TraceEvent.endSection("FrescoImageView.onDraw");
                return;
            }
            LynxBaseUI lynxBaseUI2 = this.mLynxBaseUI;
            if (lynxBaseUI2 == null) {
                screenMetrics = DisplayMetricsHolder.getRealScreenDisplayMetrics(getContext());
            } else {
                screenMetrics = lynxBaseUI2.getLynxContext().getScreenMetrics();
            }
            if (this.mBigImageHelper.drawBigImage(getContext(), canvas, this.mCurImageRequest, imageBaseData, screenMetrics)) {
                TraceEvent.endSection("FrescoImageView.onDraw");
                return;
            }
        }
        try {
            super.onDraw(canvas);
        } catch (OutOfMemoryError e) {
            LLog.e("FrescoImageView", e.getMessage());
        }
        TraceEvent.endSection("FrescoImageView.onDraw");
    }

    public void setRedirectImageSource(String str, String str2) {
        this.mImageDelegate.setRedirectImageSource(str, str2);
    }

    public void setPlaceholder(String str, boolean z) {
        this.mImageDelegate.setPlaceholder(str, z);
    }

    public static boolean com_lynx_tasm_ui_image_FrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FrescoImageView frescoImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(frescoImageView.com_lynx_tasm_ui_image_FrescoImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, frescoImageView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void updateRedirectCheckResult(String str, String str2, boolean z, boolean z2) {
        this.mImageDelegate.updateRedirectCheckResult(str, str2, z, z2);
    }

    public FrescoImageView(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj) {
        this(context, abstractDraweeControllerBuilder, globalImageLoadListener, obj, null);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            maybeUpdateView();
        }
    }

    public FrescoImageView(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, LynxBaseUI lynxBaseUI) {
        super(context, buildHierarchy(context));
        this.mUsePostprocessorScaling = false;
        this.mSourceImageWidth = 0;
        this.mSourceImageHeight = 0;
        this.mPreFetchWidth = -1.0f;
        this.mPreFetchHeight = -1.0f;
        this.mIsFrescoVisible = false;
        this.mIsFrescoAttach = false;
        this.mFrescoNinePatch = false;
        this.mAutoPlay = true;
        this.mIsPixelated = false;
        this.mFadeDurationMs = 0;
        this.mBorderRadii = null;
        this.mIsNoSubSampleMode = false;
        this.mRef = null;
        this.mDisableDefaultPlaceholder = false;
        this.mTempPlaceHolder = null;
        this.mConsumeHoverEvent = false;
        this.mLynxBaseUI = null;
        this.mImageOrigin = -1;
        this.mScaleType = ImageResizeMode.defaultValue();
        this.mDraweeControllerBuilder = abstractDraweeControllerBuilder;
        this.mGlobalImageLoadListener = globalImageLoadListener;
        this.mCallerContext = obj;
        this.mShowCnt = 0;
        this.mRepeat = false;
        this.mCoverStart = false;
        ImageDelegate imageDelegate = new ImageDelegate(context, new ImageDelegate.ImageResourceOperation() { // from class: com.lynx.tasm.ui.image.FrescoImageView.1
            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void clear() {
                FrescoImageView.this.setController(null);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public boolean isUseImagePostProcessor() {
                return FrescoImageView.this.mUsePostprocessorScaling;
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void markDirty() {
                FrescoImageView.this.markDirty();
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void maybeUpdateView() {
                FrescoImageView.this.maybeUpdateView();
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void fetchFrescoResource() {
                FrescoImageView frescoImageView = FrescoImageView.this;
                frescoImageView.tryFetchImageFromFresco(frescoImageView.getWidth(), FrescoImageView.this.getHeight(), FrescoImageView.this.getPaddingLeft(), FrescoImageView.this.getPaddingTop(), FrescoImageView.this.getPaddingRight(), FrescoImageView.this.getPaddingBottom());
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onSourceSet() {
                FrescoImageView.this.onSourceSetted();
                CloseableReference<?> closeableReference = FrescoImageView.this.mRef;
                if (closeableReference != null) {
                    closeableReference.close();
                    FrescoImageView.this.mRef = null;
                }
                FrescoImageView frescoImageView = FrescoImageView.this;
                if (frescoImageView.mTempPlaceHolder != null) {
                    GenericDraweeHierarchy hierarchy = frescoImageView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setPlaceholderImage((Drawable) null);
                    }
                    FrescoImageView.this.mTempPlaceHolder.close();
                    FrescoImageView.this.mTempPlaceHolder = null;
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
                return FrescoImageView.this.createImageRequestBuilder(uri);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onPostprocessorPreparing(List<Postprocessor> list) {
                FrescoImageView.this.onPostprocessorPreparing(list);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onLocalCacheGet(CloseableReference<?> closeableReference) {
                CloseableReference<?> closeableReference2;
                Bitmap underlyingBitmap;
                CloseableReference<?> closeableReference3 = FrescoImageView.this.mRef;
                if (closeableReference3 != null) {
                    closeableReference3.close();
                    FrescoImageView.this.mRef = null;
                }
                FrescoImageView.this.mRef = closeableReference.m680clone();
                FrescoImageView frescoImageView = FrescoImageView.this;
                if (frescoImageView.mLoaderCallback != null && (closeableReference2 = frescoImageView.mRef) != null) {
                    Object obj2 = closeableReference2.get();
                    if (obj2 instanceof CloseableBitmap) {
                        underlyingBitmap = ((CloseableBitmap) obj2).getUnderlyingBitmap();
                    } else {
                        if (obj2 instanceof Bitmap) {
                            underlyingBitmap = (Bitmap) obj2;
                        }
                        LLog.e("FrescoImageView", "onLocalCacheGet error bitmap is null or recycled");
                    }
                    if (underlyingBitmap != null && !underlyingBitmap.isRecycled()) {
                        FrescoImageView.this.mLoaderCallback.onImageLoadSuccess(underlyingBitmap.getWidth(), underlyingBitmap.getHeight());
                    } else {
                        LLog.e("FrescoImageView", "onLocalCacheGet error bitmap is null or recycled");
                    }
                }
                FrescoImageView.this.postInvalidate();
            }
        });
        this.mImageDelegate = imageDelegate;
        imageDelegate.setHierarchy(getHierarchy());
        setLynxBaseUI(lynxBaseUI);
    }

    public void tryFetchImage(int i, int i2, int i3, int i4, int i5, int i6) {
        maybeUpdateViewInternal(i, i2, i3, i4, i5, i6);
    }

    private void maybeUpdateViewInternal(int i, int i2, int i3, int i4, int i5, int i6) {
        CloseableReference<?> closeableReference;
        if (this.mImageDelegate.getImageSource() == null && this.mImageDelegate.getImagePlaceholder() == null) {
            return;
        }
        if (ImageResizeUtils.shouldResize(this.mImageDelegate.getImageSource(), this.mImageDelegate.getResizeMethod()) && !this.mImageDelegate.isAutoSize() && (i <= 0 || i2 <= 0)) {
            return;
        }
        this.mImageOrigin = -1;
        ImageLoaderCallback imageLoaderCallback = this.mLoaderCallback;
        if (imageLoaderCallback != null) {
            imageLoaderCallback.onImageStartLoad();
        }
        TraceEvent.beginSection("FrescoImageView.maybeUpdateViewInternal");
        if (this.mImageDelegate.isUseLocalCache()) {
            if (this.mImageDelegate.enableGenericFetcher()) {
                if (this.mImageDelegate.tryFetchImageFromMediaFetcher(i, i2, false)) {
                    TraceEvent.endSection("FrescoImageView.maybeUpdateViewInternal");
                    return;
                }
            } else {
                this.mImageDelegate.tryFetchImageFromLocalCache(i, i2, false);
            }
        }
        if (this.mImageDelegate.isUseLocalCache() && (((closeableReference = this.mRef) != null && closeableReference.isValid() && this.mRef.get() != null) || this.mImageDelegate.isAwaitLocalCache())) {
            TraceEvent.endSection("FrescoImageView.maybeUpdateViewInternal");
        } else {
            tryFetchImageFromFresco(i, i2, i3, i4, i5, i6);
            TraceEvent.endSection("FrescoImageView.maybeUpdateViewInternal");
        }
    }

    public void tryFetchImageFromFresco(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z;
        float[] fArrAdjustBorderRadiusArrayWithPadding;
        boolean z2;
        ScalingUtils.ScaleType scaleType;
        TraceEvent.beginSection("LynxImageManager.tryFetchImageFromFresco");
        GenericDraweeHierarchy hierarchy = getHierarchy();
        if (!this.mFixFrescoBug) {
            hierarchy.setActualImageScaleType(this.mScaleType);
        }
        ScalingUtils.ScaleType scaleType2 = this.mScaleType;
        ScalingUtils.ScaleType scaleType3 = ScalingUtils.ScaleType.CENTER_CROP;
        if (scaleType2 == scaleType3 && this.mCoverStart) {
            LynxCoverStartScaleType lynxCoverStartScaleType = new LynxCoverStartScaleType();
            this.mScaleType = lynxCoverStartScaleType;
            hierarchy.setActualImageScaleType(lynxCoverStartScaleType);
        }
        if (!this.mImageDelegate.getEnableImageSR() && (scaleType = this.mScaleType) != scaleType3 && scaleType != ScalingUtils.ScaleType.FOCUS_CROP && !this.mImageDelegate.isAutoSize() && !this.mIsPixelated && !this.mImageDelegate.setEnableResourceHint()) {
            z = true;
        } else {
            z = false;
        }
        this.mUsePostprocessorScaling = z;
        BorderRadius borderRadius = this.mBorderRadii;
        RoundingParams roundingParamsFromCornersRadii = null;
        if (borderRadius != null) {
            if (borderRadius.updateSize(i + i3 + i5, i2 + i4 + i6)) {
                this.mIsBorderRadiusDirty = true;
            }
            fArrAdjustBorderRadiusArrayWithPadding = adjustBorderRadiusArrayWithPadding(this.mBorderRadii.getArray());
        } else {
            fArrAdjustBorderRadiusArrayWithPadding = null;
        }
        if (this.mIsBorderRadiusDirty) {
            if (!this.mUsePostprocessorScaling && fArrAdjustBorderRadiusArrayWithPadding != null) {
                roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(fArrAdjustBorderRadiusArrayWithPadding);
                int i7 = this.mOverlayColor;
                if (i7 != 0) {
                    roundingParamsFromCornersRadii.setOverlayColor(i7);
                } else {
                    roundingParamsFromCornersRadii.setRoundingMethod(RoundingParams.RoundingMethod.BITMAP_ONLY);
                }
            }
            hierarchy.setRoundingParams(roundingParamsFromCornersRadii);
            this.mIsBorderRadiusDirty = true;
        }
        int i8 = this.mFadeDurationMs;
        if (i8 < 0) {
            i8 = 0;
        }
        hierarchy.setFadeDuration(i8);
        ImageRequest imageRequestCreateImageRequest = createImageRequest(this.mImageDelegate.getImageSource(), i, i2, 0, 0, 0, 0, fArrAdjustBorderRadiusArrayWithPadding, this.mScaleType);
        ImageRequest imageRequest = this.mCurImageRequest;
        this.mCurImageRequest = imageRequestCreateImageRequest;
        ImageRequest imageRequestCreateImageRequest2 = createImageRequest(this.mImageDelegate.getImagePlaceholder(), i, i2, 0, 0, 0, 0, fArrAdjustBorderRadiusArrayWithPadding, this.mScaleType);
        if (this.mDeferInvalidation) {
            imageRequestCreateImageRequest2 = imageRequest;
        }
        if (this.mGlobalImageLoadListener != null && this.mImageDelegate.getImageSource() != null) {
            this.mGlobalImageLoadListener.onLoadAttempt(this.mImageDelegate.getImageSource().getUri());
        }
        this.mDraweeControllerBuilder.reset();
        final WeakReference weakReference = new WeakReference(this);
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.mDraweeControllerBuilder;
        abstractDraweeControllerBuilder.setAutoPlayAnimations(this.mAutoPlay);
        abstractDraweeControllerBuilder.setCallerContext(this.mCallerContext);
        abstractDraweeControllerBuilder.setOldController(getController());
        abstractDraweeControllerBuilder.setImageRequest(imageRequestCreateImageRequest);
        if (imageRequestCreateImageRequest2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        abstractDraweeControllerBuilder.setRetainImageOnFailure(z2);
        abstractDraweeControllerBuilder.setLowResImageRequest(imageRequestCreateImageRequest2);
        final String rawSrc = this.mImageDelegate.getRawSrc();
        this.mStartTimeStamp = System.currentTimeMillis();
        this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.FrescoImageView.2
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onSubmit(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFailure(String str, Throwable th) {
                int nodeIndex;
                if (FrescoImageView.this.mImageDelegate.retryWithRawSrc(rawSrc)) {
                    return;
                }
                FrescoImageView.this.mIsDirty = true;
                int iCheckImageException = ImageErrorCodeUtils.checkImageException(th);
                int iCheckImageExceptionCategory = ImageErrorCodeUtils.checkImageExceptionCategory(iCheckImageException);
                if (FrescoImageView.this.mLoaderCallback != null) {
                    LynxError lynxError = new LynxError(iCheckImageExceptionCategory, "Android FrescoImageView loading image failed", "", "error");
                    if (th != null) {
                        lynxError.setRootCause(th.getMessage());
                    }
                    LynxBaseUI lynxBaseUI = FrescoImageView.this.mLynxBaseUI;
                    if (lynxBaseUI != null) {
                        nodeIndex = lynxBaseUI.getNodeIndex();
                    } else {
                        nodeIndex = 0;
                    }
                    lynxError.addCustomInfo("node_index", Integer.toString(nodeIndex));
                    FrescoImageView.this.mLoaderCallback.onImageLoadFailed(lynxError, iCheckImageExceptionCategory, iCheckImageException);
                }
                FrescoImageView.this.mImageOrigin = -1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ImageDelegate imageDelegate = FrescoImageView.this.mImageDelegate;
                imageDelegate.monitorReporter(imageDelegate.getRawSrc(), false, false, FrescoImageView.this.mStartTimeStamp, jCurrentTimeMillis, 0, null);
                ImageDelegate imageDelegate2 = FrescoImageView.this.mImageDelegate;
                imageDelegate2.reportImageInfo(imageDelegate2.getRawSrc(), false, false, FrescoImageView.this.mStartTimeStamp, jCurrentTimeMillis, iCheckImageException, 0);
                ImageDelegate imageDelegate3 = FrescoImageView.this.mImageDelegate;
                String rawSrc2 = imageDelegate3.getRawSrc();
                FrescoImageView frescoImageView = FrescoImageView.this;
                imageDelegate3.reportImageEvent(rawSrc2, iCheckImageException, false, frescoImageView.mImageOrigin, frescoImageView.mStartTimeStamp, jCurrentTimeMillis, false, 0, 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailed src:");
                sb.append(rawSrc);
                sb.append("with reason");
                sb.append(th.getMessage());
                LLog.e("FrescoImageView", StringBuilderCache.release(sb));
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                CloseableReference<Bitmap> closeableReference;
                if (weakReference.get() != null) {
                    ((FrescoImageView) weakReference.get()).onImageRequestLoaded();
                }
                FrescoImageView frescoImageView = FrescoImageView.this;
                if (frescoImageView.mDisableDefaultPlaceholder && (imageInfo instanceof CloseableStaticBitmap)) {
                    frescoImageView.mTempPlaceHolder = ((CloseableStaticBitmap) imageInfo).cloneUnderlyingBitmapReference();
                    GenericDraweeHierarchy hierarchy2 = FrescoImageView.this.getHierarchy();
                    if (hierarchy2 != null && (closeableReference = FrescoImageView.this.mTempPlaceHolder) != null && closeableReference.get() != null) {
                        hierarchy2.setPlaceholderImage(new ScaleTypeDrawable(new BitmapDrawable(FrescoImageView.this.getResources(), FrescoImageView.this.mTempPlaceHolder.get()), FrescoImageView.this.mScaleType));
                    }
                }
                FrescoImageView frescoImageView2 = FrescoImageView.this;
                if (frescoImageView2.mIsPixelated && frescoImageView2.getTopLevelDrawable() != null) {
                    FrescoImageView.this.getTopLevelDrawable().setFilterBitmap(false);
                }
                FrescoImageView frescoImageView3 = FrescoImageView.this;
                ImageDelegate imageDelegate = frescoImageView3.mImageDelegate;
                int width = frescoImageView3.getWidth();
                int height = FrescoImageView.this.getHeight();
                FrescoImageView frescoImageView4 = FrescoImageView.this;
                imageDelegate.handleImageSuccessCallback(width, height, imageInfo, animatable, frescoImageView4.mStartTimeStamp, false, frescoImageView4.mImageOrigin, frescoImageView4.mLoaderCallback);
            }
        };
        this.mWeakImageOriginListener = new WeakImageOriginListener(this);
        if (this.mControllerForTesting == null) {
            this.mDraweeControllerBuilder.setControllerListener(this.mControllerListener);
        } else {
            ForwardingControllerListener forwardingControllerListener = new ForwardingControllerListener();
            forwardingControllerListener.addListener(this.mControllerListener);
            forwardingControllerListener.addListener(this.mControllerForTesting);
            this.mDraweeControllerBuilder.setControllerListener(forwardingControllerListener);
        }
        if (LynxLiteConfigs.LIZ()) {
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = this.mDraweeControllerBuilder;
            if (abstractDraweeControllerBuilder2 instanceof PipelineDraweeControllerBuilder) {
                ((PipelineDraweeControllerBuilder) abstractDraweeControllerBuilder2).setImageOriginListener(this.mWeakImageOriginListener);
            }
        }
        setController(this.mDraweeControllerBuilder.build());
        this.mIsDirty = false;
        this.mImageDelegate.setLastWidth(i);
        this.mImageDelegate.setLastHeight(i2);
        this.mDraweeControllerBuilder.reset();
        TraceEvent.endSection("LynxImageManager.tryFetchImageFromFresco");
    }

    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        return this.mImageDelegate.createImageRequest(imageSource, i, i2, i3, i4, i5, i6, fArr, scaleType);
    }
}
