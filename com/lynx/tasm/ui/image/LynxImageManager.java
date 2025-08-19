package com.lynx.tasm.ui.image;

import X.C1884780z2P;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.lynx.config.LynxLiteConfigs;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.ImageDelegate;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.ContextUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class LynxImageManager {
    public static Handler sUIHandler;
    public boolean isPixelated;
    public Animatable mAnimatable;
    public Bitmap mAsyncBitmap;
    public CloseableReference<?> mAsyncDrawImage;
    public boolean mAutoPlay;
    public boolean mBitmapFromCache;
    public BorderRadius mBorderRadii;
    public CacheKey mCacheKey;
    public final Object mCallerContext;
    public CloseableReference<CloseableImage> mCloseableImage;
    public ColorFilter mColorFilter;
    public final Context mContext;
    public ControllerListener mControllerListener;
    public ImageRequest mCurImageRequest;
    public C1884780z2P mDefaultDrawableFactory;
    public volatile boolean mDeferInvalidation;
    public DrawableReadyListener mDrawableReadyListener;
    public final AbstractDraweeControllerBuilder mDraweeControllerBuilder;
    public DraweeHolder<GenericDraweeHierarchy> mDraweeHolder;
    public boolean mEnableAsyncCallback;
    public boolean mEnableAsyncRequestImage;
    public int mFadeDurationMs;
    public GenericDraweeHierarchy mGenericDraweeHierarchy;
    public int mHeight;
    public ImageDelegate mImageDelegate;
    public int mImageOrigin;
    public ImageRequestBuilderHook mImageRequestBuilderHook;
    public View mImageSrSizeView;
    public boolean mIsAttached;
    public boolean mIsBorderRadiusDirty;
    public boolean mIsDirty;
    public boolean mIsUsedForBackgroundImage;
    public ImageLoaderCallback mLoaderCallback;
    public LynxBaseUI mLynxBaseUI;
    public LynxContext mLynxContext;
    public LynxDraweeControllerBuilder mLynxDraweeControllerBuilder;
    public LynxDraweeHolder<GenericDraweeHierarchy> mLynxDraweeHolder;
    public MemoryCache<CacheKey, CloseableImage> mMemoryCache;
    public boolean mNeedExtraLoadInfo;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public CloseableReference<?> mPreAsyncDrawImage;
    public DraweeHolder<GenericDraweeHierarchy> mPreDraweeHolder;
    public LynxDraweeHolder<GenericDraweeHierarchy> mPreLynxDraweeHolder;
    public TemporaryDraweeHolder mPreTemporaryDraweeHolder;
    public CloseableReference<?> mRef;
    public RoundingParams mRoundingParams;
    public ScalingUtils.ScaleType mScaleType;
    public boolean mScaleTypeDirty;
    public long mStartTimeStamp;
    public boolean mSyncAttach;
    public TemporaryDraweeHolder mTemporaryDraweeHolder;
    public boolean mUseImagePostProcessor;
    public WeakImageOriginListener mWeakImageOriginListener;
    public WeakReference<FlattenUIImage> mWeakUI;
    public int mWidth;

    public interface DrawableReadyListener {
        void onCloseableRefReady(CloseableReference<?> closeableReference);

        void onDrawableReady(Drawable drawable);

        void onImageLoaded();
    }

    public void onImageRequestLoaded() {
    }

    public void onPostprocessorPreparing(List<Postprocessor> list) {
    }

    public void setFadeDuration(int i) {
    }

    public ImageRequest getCurImageRequest() {
        return this.mCurImageRequest;
    }

    public DraweeHolder getDraweeHolder() {
        return this.mDraweeHolder;
    }

    public ScalingUtils.ScaleType getFrescoScaleType() {
        return this.mScaleType;
    }

    public ScalingUtils.ScaleType getScaleType() {
        return this.mScaleType;
    }

    public boolean isEnableAsyncRequest() {
        return this.mEnableAsyncRequestImage;
    }

    public int getLoopCount() {
        return this.mImageDelegate.getLoopCount();
    }

    public String getRawSrc() {
        return this.mImageDelegate.getRawSrc();
    }

    public void onNodeReady() {
        this.mImageDelegate.onNodeReady();
    }

    public void clearAsyncCache() {
        CloseableReference.closeSafely(this.mCloseableImage);
        this.mCloseableImage = null;
    }

    public void closeDrawImage() {
        CloseableReference<?> closeableReference = this.mAsyncDrawImage;
        if (closeableReference != null) {
            CloseableReference.closeSafely(closeableReference);
            this.mAsyncDrawImage = null;
        }
    }

    public void detachHolder() {
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.mDraweeHolder;
        if (draweeHolder != null) {
            draweeHolder.onDetach();
        }
        TemporaryDraweeHolder temporaryDraweeHolder = this.mTemporaryDraweeHolder;
        if (temporaryDraweeHolder != null) {
            temporaryDraweeHolder.onDetach();
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxImageManager_<clinit>_sUIHandler");
        sUIHandler = transmitHandler;
    }

    public String getSrc() {
        if (this.mImageDelegate.getImageSource() != null) {
            return this.mImageDelegate.getImageSource().getUri().toString();
        }
        return null;
    }

    public boolean isAnimated() {
        if (this.mEnableAsyncRequestImage) {
            if (this.mAnimatable != null) {
                return true;
            }
            return false;
        }
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.mDraweeHolder;
        if (draweeHolder != null && draweeHolder.getController() != null && this.mDraweeHolder.getController().getAnimatable() != null) {
            return true;
        }
        return false;
    }

    public boolean isAsyncBitmapInValid() {
        Bitmap bitmap = this.mAsyncBitmap;
        if (bitmap != null && bitmap.isRecycled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bitmap has recycled and bitmap from cache is ");
            sb.append(this.mBitmapFromCache);
            LLog.e("Lynx-Image", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public void onAttach() {
        this.mIsAttached = true;
        if (this.mEnableAsyncRequestImage) {
            this.mStartTimeStamp = System.currentTimeMillis();
            this.mLynxDraweeHolder.onAttach();
        } else {
            if (this.mDraweeHolder == null) {
                return;
            }
            this.mStartTimeStamp = System.currentTimeMillis();
            this.mDraweeHolder.onAttach();
        }
    }

    public void onDetach() {
        this.mIsAttached = false;
        if (this.mEnableAsyncRequestImage) {
            if (this.mCloseableImage != null) {
                clearAsyncCache();
            }
            LynxDraweeHolder<GenericDraweeHierarchy> lynxDraweeHolder = this.mLynxDraweeHolder;
            if (lynxDraweeHolder != null) {
                lynxDraweeHolder.onDetach();
            }
            this.mAsyncBitmap = null;
            closeDrawImage();
            GenericDraweeHierarchy genericDraweeHierarchy = this.mGenericDraweeHierarchy;
            if (genericDraweeHierarchy != null) {
                genericDraweeHierarchy.reset();
            }
        } else {
            detachHolder();
        }
        this.mImageDelegate.onDetach();
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null) {
            closeableReference.close();
            this.mRef = null;
        }
    }

    public void startAnimate() {
        if (isAnimated()) {
            if (this.mEnableAsyncRequestImage) {
                this.mAnimatable.stop();
                this.mAnimatable.start();
            } else {
                getDraweeHolder().getController().getAnimatable().stop();
                getDraweeHolder().getController().getAnimatable().start();
            }
        }
    }

    private void initAsyncRequestHolder() {
        this.mMemoryCache = Fresco.getImagePipeline().getBitmapMemoryCache();
        this.mDefaultDrawableFactory = new C1884780z2P(this.mContext.getResources(), Fresco.getImagePipelineFactory().getAnimatedDrawableFactory(this.mContext));
        this.mLynxDraweeControllerBuilder = new LynxDraweeControllerBuilder(this.mContext, this.mDefaultDrawableFactory);
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(this.mContext.getResources());
        genericDraweeHierarchyBuilder.setActualImageScaleType(ImageResizeMode.getRealScaleType(this.mScaleType));
        genericDraweeHierarchyBuilder.setFadeDuration(0);
        GenericDraweeHierarchy genericDraweeHierarchyBuild = genericDraweeHierarchyBuilder.build();
        this.mGenericDraweeHierarchy = genericDraweeHierarchyBuild;
        this.mLynxDraweeHolder = LynxDraweeHolder.create(genericDraweeHierarchyBuild);
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(72, lynxContext.getInstanceId());
        }
        this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.LynxImageManager.2
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFailure(String str, Throwable th) {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                lynxImageManager.mBitmapFromCache = false;
                lynxImageManager.updateHierarchyProps();
                LynxImageManager.this.handlerFailure(th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                LynxImageManager.this.updateHierarchyProps();
                if (LynxImageManager.this.mDeferInvalidation) {
                    LynxImageManager.sUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.LynxImageManager.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            LynxImageManager lynxImageManager = LynxImageManager.this;
                            DrawableReadyListener drawableReadyListener = lynxImageManager.mDrawableReadyListener;
                            if (drawableReadyListener != null) {
                                drawableReadyListener.onDrawableReady(lynxImageManager.mLynxDraweeHolder.getTopLevelDrawable());
                            }
                            LynxDraweeHolder<GenericDraweeHierarchy> lynxDraweeHolder = LynxImageManager.this.mPreLynxDraweeHolder;
                            if (lynxDraweeHolder != null) {
                                lynxDraweeHolder.onDetach();
                                LynxImageManager.this.mPreLynxDraweeHolder = null;
                            }
                            CloseableReference<?> closeableReference = LynxImageManager.this.mPreAsyncDrawImage;
                            if (closeableReference != null) {
                                CloseableReference.closeSafely(closeableReference);
                                LynxImageManager.this.mPreAsyncDrawImage = null;
                            }
                        }
                    });
                }
                LynxImageManager lynxImageManager = LynxImageManager.this;
                lynxImageManager.mAnimatable = animatable;
                lynxImageManager.mBitmapFromCache = false;
                if (imageInfo instanceof CloseableStaticBitmap) {
                    CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) imageInfo;
                    lynxImageManager.mAsyncBitmap = closeableStaticBitmap.getUnderlyingBitmap();
                    if (!LynxImageManager.this.mDeferInvalidation) {
                        LynxImageManager.this.closeDrawImage();
                    } else {
                        LynxImageManager lynxImageManager2 = LynxImageManager.this;
                        lynxImageManager2.mPreAsyncDrawImage = lynxImageManager2.mAsyncDrawImage;
                    }
                    LynxImageManager.this.mAsyncDrawImage = closeableStaticBitmap.cloneUnderlyingBitmapReference();
                }
                LynxImageManager lynxImageManager3 = LynxImageManager.this;
                if (lynxImageManager3.mCloseableImage != null) {
                    lynxImageManager3.clearAsyncCache();
                }
                LynxImageManager lynxImageManager4 = LynxImageManager.this;
                lynxImageManager4.mImageDelegate.handleImageSuccessCallback(lynxImageManager4.mWidth, lynxImageManager4.mHeight, imageInfo, animatable, lynxImageManager4.mStartTimeStamp, true, lynxImageManager4.mImageOrigin, lynxImageManager4.mLoaderCallback);
            }
        };
        this.mWeakImageOriginListener = new WeakImageOriginListener(this);
        this.mImageDelegate.setHierarchy(this.mGenericDraweeHierarchy);
    }

    public void updateHierarchyProps() {
        BorderRadius borderRadius;
        if (this.mUseImagePostProcessor) {
            this.mScaleTypeDirty = false;
            this.mIsBorderRadiusDirty = false;
            return;
        }
        if (this.mScaleTypeDirty) {
            this.mGenericDraweeHierarchy.setActualImageScaleType(ImageResizeMode.getRealScaleType(this.mScaleType));
            this.mScaleTypeDirty = false;
        }
        if (this.mIsBorderRadiusDirty && (borderRadius = this.mBorderRadii) != null) {
            if (borderRadius.getArray() != null) {
                this.mRoundingParams = RoundingParams.fromCornersRadii(this.mBorderRadii.getArray());
            } else {
                this.mRoundingParams = null;
            }
            this.mGenericDraweeHierarchy.setRoundingParams(this.mRoundingParams);
            this.mIsBorderRadiusDirty = false;
        }
    }

    /* renamed from: com.lynx.tasm.ui.image.LynxImageManager$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ ImageRequest val$imageRequest;
        public final /* synthetic */ ImageRequest val$placeholderImageRequest;

        @Override // java.lang.Runnable
        public void run() {
            LynxImageManager lynxImageManager;
            TemporaryDraweeHolder temporaryDraweeHolder;
            boolean z;
            TraceEvent.beginSection("LynxImageManager.ImageRequestJobScheduler");
            LynxImageManager lynxImageManager2 = LynxImageManager.this;
            ColorFilter colorFilter = lynxImageManager2.mColorFilter;
            if (colorFilter != null) {
                lynxImageManager2.mGenericDraweeHierarchy.setActualImageColorFilter(colorFilter);
            }
            LynxImageManager lynxImageManager3 = LynxImageManager.this;
            if (lynxImageManager3.mDraweeHolder == null || lynxImageManager3.mDeferInvalidation) {
                LynxImageManager lynxImageManager4 = LynxImageManager.this;
                DraweeHolder<GenericDraweeHierarchy> draweeHolder = lynxImageManager4.mDraweeHolder;
                if (draweeHolder != null) {
                    lynxImageManager4.mPreDraweeHolder = draweeHolder;
                }
                if (lynxImageManager4.mDeferInvalidation && (temporaryDraweeHolder = (lynxImageManager = LynxImageManager.this).mTemporaryDraweeHolder) != null) {
                    lynxImageManager.mPreTemporaryDraweeHolder = temporaryDraweeHolder;
                    lynxImageManager.mTemporaryDraweeHolder = null;
                }
                LynxImageManager lynxImageManager5 = LynxImageManager.this;
                lynxImageManager5.mDraweeHolder = DraweeHolder.create(lynxImageManager5.mGenericDraweeHierarchy, lynxImageManager5.mContext);
            }
            LynxImageManager.this.mDraweeControllerBuilder.reset();
            ImageRequest imageRequest = this.val$placeholderImageRequest;
            LynxImageManager.this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.LynxImageManager.3.1
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFailure(String str, Throwable th) {
                    LynxImageManager.this.handlerFailure(th);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    GenericDraweeHierarchy genericDraweeHierarchy;
                    System.currentTimeMillis();
                    LynxImageManager lynxImageManager6 = LynxImageManager.this;
                    if ((imageInfo instanceof CloseableStaticBitmap) && lynxImageManager6.mDraweeHolder.hasHierarchy() && (genericDraweeHierarchy = (GenericDraweeHierarchy) LynxImageManager.this.mDraweeHolder.getHierarchy()) != null) {
                        genericDraweeHierarchy.setFadeDuration(LynxImageManager.this.mFadeDurationMs);
                    }
                    if (LynxImageManager.this.mDeferInvalidation) {
                        LynxImageManager.sUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.LynxImageManager.3.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                LynxImageManager lynxImageManager7 = LynxImageManager.this;
                                DrawableReadyListener drawableReadyListener = lynxImageManager7.mDrawableReadyListener;
                                if (drawableReadyListener != null) {
                                    drawableReadyListener.onDrawableReady(lynxImageManager7.mDraweeHolder.getTopLevelDrawable());
                                }
                                DraweeHolder<GenericDraweeHierarchy> draweeHolder2 = LynxImageManager.this.mPreDraweeHolder;
                                if (draweeHolder2 != null) {
                                    draweeHolder2.onDetach();
                                    LynxImageManager.this.mPreDraweeHolder = null;
                                }
                                TemporaryDraweeHolder temporaryDraweeHolder2 = LynxImageManager.this.mPreTemporaryDraweeHolder;
                                if (temporaryDraweeHolder2 != null) {
                                    temporaryDraweeHolder2.onDetach();
                                    LynxImageManager.this.mPreTemporaryDraweeHolder = null;
                                }
                            }
                        });
                    }
                    LynxImageManager lynxImageManager7 = LynxImageManager.this;
                    lynxImageManager7.mImageDelegate.handleImageSuccessCallback(lynxImageManager7.mWidth, lynxImageManager7.mHeight, imageInfo, animatable, lynxImageManager7.mStartTimeStamp, true, lynxImageManager7.mImageOrigin, lynxImageManager7.mLoaderCallback);
                }
            };
            LynxImageManager lynxImageManager6 = LynxImageManager.this;
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = lynxImageManager6.mDraweeControllerBuilder;
            abstractDraweeControllerBuilder.setAutoPlayAnimations(lynxImageManager6.mAutoPlay);
            abstractDraweeControllerBuilder.setCallerContext(LynxImageManager.this.mCallerContext);
            abstractDraweeControllerBuilder.setControllerListener(LynxImageManager.this.mControllerListener);
            if (imageRequest != null) {
                z = true;
            } else {
                z = false;
            }
            abstractDraweeControllerBuilder.setRetainImageOnFailure(z);
            abstractDraweeControllerBuilder.setImageRequest(this.val$imageRequest);
            abstractDraweeControllerBuilder.setOldController(LynxImageManager.this.mDraweeHolder.getController());
            abstractDraweeControllerBuilder.setLowResImageRequest(imageRequest);
            LynxImageManager.this.mWeakImageOriginListener = new WeakImageOriginListener(LynxImageManager.this);
            if (LynxLiteConfigs.LIZ()) {
                LynxImageManager lynxImageManager7 = LynxImageManager.this;
                AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = lynxImageManager7.mDraweeControllerBuilder;
                if (abstractDraweeControllerBuilder2 instanceof PipelineDraweeControllerBuilder) {
                    ((PipelineDraweeControllerBuilder) abstractDraweeControllerBuilder2).setImageOriginListener(lynxImageManager7.mWeakImageOriginListener);
                }
            }
            LynxImageManager lynxImageManager8 = LynxImageManager.this;
            lynxImageManager8.mDraweeHolder.setController(lynxImageManager8.mDraweeControllerBuilder.build());
            LynxImageManager.this.mDraweeControllerBuilder.reset();
            LynxImageManager lynxImageManager9 = LynxImageManager.this;
            if (!lynxImageManager9.mUseImagePostProcessor && lynxImageManager9.mDraweeHolder.hasHierarchy()) {
                LynxImageManager lynxImageManager10 = LynxImageManager.this;
                lynxImageManager10.mGenericDraweeHierarchy.setRoundingParams(lynxImageManager10.mRoundingParams);
                ((GenericDraweeHierarchy) LynxImageManager.this.mDraweeHolder.getHierarchy()).setActualImageScaleType(ImageResizeMode.getRealScaleType(LynxImageManager.this.mScaleType));
            }
            LynxImageManager lynxImageManager11 = LynxImageManager.this;
            if (lynxImageManager11.mIsUsedForBackgroundImage && lynxImageManager11.mDraweeHolder.hasHierarchy()) {
                ((GenericDraweeHierarchy) LynxImageManager.this.mDraweeHolder.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            }
            Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.LynxImageManager.3.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxImageManager lynxImageManager12;
                    DrawableReadyListener drawableReadyListener;
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    ImageRequest imageRequest2 = anonymousClass3.val$imageRequest;
                    LynxImageManager lynxImageManager13 = LynxImageManager.this;
                    if (imageRequest2 != lynxImageManager13.mCurImageRequest) {
                        return;
                    }
                    if (!lynxImageManager13.mDeferInvalidation && (drawableReadyListener = (lynxImageManager12 = LynxImageManager.this).mDrawableReadyListener) != null) {
                        drawableReadyListener.onDrawableReady(lynxImageManager12.mDraweeHolder.getTopLevelDrawable());
                    }
                    TraceEvent.beginSection("LynxImageManager.onAttach");
                    LynxImageManager.this.detachHolder();
                    LynxImageManager lynxImageManager14 = LynxImageManager.this;
                    if (lynxImageManager14.mIsAttached) {
                        lynxImageManager14.mDraweeHolder.onAttach();
                    }
                    TraceEvent.endSection("LynxImageManager.onAttach");
                }
            };
            if (LynxImageManager.this.mSyncAttach && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                runnable.run();
            } else {
                LynxImageManager.sUIHandler.post(runnable);
            }
            TraceEvent.endSection("LynxImageManager.ImageRequestJobScheduler");
        }

        public AnonymousClass3(ImageRequest imageRequest, ImageRequest imageRequest2) {
            this.val$placeholderImageRequest = imageRequest;
            this.val$imageRequest = imageRequest2;
        }
    }

    private boolean tryFetchImageFromCache() {
        MemoryCache<CacheKey, CloseableImage> memoryCache;
        CloseableReference<CloseableImage> closeableReference;
        int height;
        int width;
        CacheKey cacheKey = this.mCacheKey;
        if (cacheKey != null && (memoryCache = this.mMemoryCache) != null && (closeableReference = memoryCache.get(cacheKey)) != null && closeableReference.get() != null) {
            if (!closeableReference.get().getQualityInfo().isOfFullQuality()) {
                CloseableReference.closeSafely(closeableReference);
                return false;
            }
            CloseableImage closeableImage = closeableReference.get();
            if (closeableImage instanceof CloseableBitmap) {
                this.mAsyncBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
            }
            try {
                Drawable drawableCreateDrawable = this.mDefaultDrawableFactory.createDrawable(closeableImage);
                if (!this.mUseImagePostProcessor) {
                    this.mGenericDraweeHierarchy.setImage(drawableCreateDrawable, 1.0f, true);
                }
                if (this.mLoaderCallback != null) {
                    if (this.mImageDelegate.getImageSource() != null && ImageDelegate.sUrlImageSizeMap.containsKey(this.mImageDelegate.getImageSource().getUri().toString())) {
                        FrescoImageView.ImageSize imageSize = ImageDelegate.sUrlImageSizeMap.get(this.mImageDelegate.getImageSource().getUri().toString());
                        width = imageSize.getWidth();
                        height = imageSize.getHeight();
                    } else {
                        width = closeableImage.getWidth();
                        height = closeableImage.getHeight();
                    }
                    if (this.mNeedExtraLoadInfo) {
                        this.mImageDelegate.sendLoadEventWithExtraInfo(this.mWidth, this.mHeight, width, height, this.mStartTimeStamp, System.currentTimeMillis(), true);
                    } else {
                        this.mLoaderCallback.onImageLoadSuccess(width, height);
                    }
                } else {
                    height = 0;
                    width = 0;
                }
                if (this.mImageDelegate.isNeedAutoSize()) {
                    this.mImageDelegate.setImageHeight(height);
                    this.mImageDelegate.setImageWidth(width);
                    this.mImageDelegate.justSizeIfNeeded();
                }
                updateHierarchyProps();
                ColorFilter colorFilter = this.mColorFilter;
                if (colorFilter != null && this.mUseImagePostProcessor && drawableCreateDrawable != null) {
                    drawableCreateDrawable.setColorFilter(colorFilter);
                }
                DrawableReadyListener drawableReadyListener = this.mDrawableReadyListener;
                if (!this.mUseImagePostProcessor) {
                    drawableCreateDrawable = this.mLynxDraweeHolder.getTopLevelDrawable();
                }
                drawableReadyListener.onDrawableReady(drawableCreateDrawable);
                if (this.mCloseableImage != null) {
                    clearAsyncCache();
                }
                this.mCloseableImage = closeableReference;
                this.mIsDirty = false;
                this.mBitmapFromCache = true;
                this.mImageDelegate.reportImageEvent(getRawSrc(), 0, true, 5, this.mStartTimeStamp, System.currentTimeMillis(), true, width, height);
                return true;
            } catch (Exception unused) {
                CloseableReference.closeSafely(closeableReference);
            }
        }
        return false;
    }

    public void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
    }

    public void setDeferInvalidation(boolean z) {
        this.mDeferInvalidation = z;
    }

    public void setDirty(boolean z) {
        this.mIsDirty = z;
    }

    public void setImageRequestBuilderHook(ImageRequestBuilderHook imageRequestBuilderHook) {
        this.mImageRequestBuilderHook = imageRequestBuilderHook;
    }

    public void setAsyncRedirect(boolean z) {
        this.mImageDelegate.setEnableAsyncRedirect(z);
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

    public void setCapInsets(String str) {
        this.mImageDelegate.setCapInsets(str);
    }

    public void setCapInsetsScale(String str) {
        this.mImageDelegate.setCapInsetsScale(str);
    }

    public void setEnableCustomGifDecoder(boolean z) {
        this.mImageDelegate.setEnableCustomGifDecoder(z);
    }

    public void setEnableResourceHint(boolean z) {
        this.mImageDelegate.setEnableResourceHint(z);
    }

    public void setExtraLoadInfo(boolean z) {
        this.mNeedExtraLoadInfo = z;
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
        this.isPixelated = z;
        this.mIsDirty = true;
    }

    public void setLoopCount(int i) {
        this.mImageDelegate.setLoopCount(i);
    }

    public void setPlaceholder(String str) {
        this.mImageDelegate.setPlaceholder(str, true);
    }

    public void setProgressiveRenderingEnabled(boolean z) {
        this.mImageDelegate.setProgressiveRenderingEnabled(z);
    }

    public void setResizeMethod(ImageResizeMethod imageResizeMethod) {
        this.mImageDelegate.setResizeMethod(imageResizeMethod);
    }

    public void setScaleType(ScalingUtils.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mScaleTypeDirty = true;
        this.mIsDirty = true;
    }

    public void setSimpleCacheKey(boolean z) {
        this.mImageDelegate.setSimpleCacheKey(z);
    }

    public void setSrc(String str) {
        this.mImageDelegate.setSrc(str);
    }

    public void setSrcSkippingRedirection(String str) {
        this.mImageDelegate.setSrcSkippingRedirection(str);
    }

    public void setUseLocalCache(boolean z) {
        this.mImageDelegate.setUseLocalCache(z);
    }

    public static class WeakImageOriginListener implements ImageOriginListener {
        public final WeakReference<LynxImageManager> mImageManagerRef;

        public WeakImageOriginListener(LynxImageManager lynxImageManager) {
            this.mImageManagerRef = new WeakReference<>(lynxImageManager);
        }

        @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
        public void onImageLoaded(String str, int i, boolean z) {
            LynxImageManager lynxImageManager = this.mImageManagerRef.get();
            if (lynxImageManager != null) {
                lynxImageManager.mImageOrigin = i;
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

    public void setAutoSize(boolean z) {
        this.mImageDelegate.setAutoSize(z);
        this.mUseImagePostProcessor = !z;
    }

    public void setBorderRadius(BorderRadius borderRadius) {
        if (this.mBorderRadii == borderRadius) {
            if (borderRadius == null || !borderRadius.hasArray()) {
                this.mIsDirty = true;
            }
        } else {
            this.mBorderRadii = borderRadius;
            this.mIsDirty = true;
        }
        this.mIsBorderRadiusDirty = true;
    }

    public void setEnableImageSR(boolean z) {
        if (z && this.mImageSrSizeView == null) {
            this.mImageSrSizeView = new View(this.mLynxContext);
        }
        this.mImageDelegate.setEnableImageSR(z);
    }

    public void setImageTransitionStyle(String str) {
        if ("fadeIn".equals(str)) {
            this.mFadeDurationMs = 300;
        } else {
            this.mFadeDurationMs = 0;
        }
        GenericDraweeHierarchy genericDraweeHierarchy = this.mGenericDraweeHierarchy;
        if (genericDraweeHierarchy != null) {
            genericDraweeHierarchy.setFadeDuration(this.mFadeDurationMs);
        }
    }

    public void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
        this.mLynxBaseUI = lynxBaseUI;
        if (this.mEnableAsyncRequestImage) {
            this.mWeakUI = new WeakReference<>(this.mLynxBaseUI);
        }
        this.mImageDelegate.setLynxBaseUI(lynxBaseUI);
    }

    public void resumeAnimation(Callback callback) {
        Animatable animatable;
        if (isAnimated()) {
            if (this.mEnableAsyncRequestImage) {
                animatable = this.mAnimatable;
            } else {
                animatable = getDraweeHolder().getController().getAnimatable();
            }
            animatable.start();
            callback.invoke(0, "Animation resumed.");
        }
    }

    public void setAsyncRequest(boolean z) {
        this.mEnableAsyncRequestImage = z;
        this.mImageDelegate.setEnableAsyncRequestImage(z);
        if (this.mEnableAsyncRequestImage) {
            detachHolder();
            if (this.mLynxDraweeHolder == null) {
                initAsyncRequestHolder();
            }
            if (this.mWeakUI == null) {
                this.mWeakUI = new WeakReference<>(this.mLynxBaseUI);
            }
        } else {
            if (this.mCloseableImage != null) {
                clearAsyncCache();
            }
            LynxDraweeHolder<GenericDraweeHierarchy> lynxDraweeHolder = this.mLynxDraweeHolder;
            if (lynxDraweeHolder != null) {
                lynxDraweeHolder.onDetach();
            }
            this.mAsyncBitmap = null;
            closeDrawImage();
        }
        this.mIsDirty = true;
    }

    public void stopAnimation(Callback callback) {
        Animatable animatable;
        if (isAnimated()) {
            if (this.mEnableAsyncRequestImage) {
                animatable = this.mAnimatable;
            } else {
                animatable = getDraweeHolder().getController().getAnimatable();
            }
            animatable.stop();
            callback.invoke(0, "Animation stopped.");
        }
    }

    public void pauseAnimation(Callback callback) {
        Animatable animatable;
        if (isAnimated()) {
            if (this.mEnableAsyncRequestImage) {
                animatable = this.mAnimatable;
            } else {
                animatable = getDraweeHolder().getController().getAnimatable();
            }
            if (animatable instanceof AnimatedDrawable2) {
                if (ByteDanceFrescoUtils.pauseAnimation((AnimatedDrawable2) animatable)) {
                    callback.invoke(0, "Animation paused.");
                } else {
                    callback.invoke(4, "Not support pause yet");
                }
            }
        }
    }

    public void setTintColor(String str) {
        if (!ColorUtils.isValid(str)) {
            this.mColorFilter = null;
        } else {
            this.mColorFilter = new PorterDuffColorFilter(ColorUtils.parse(str), PorterDuff.Mode.SRC_IN);
        }
        if (this.mEnableAsyncRequestImage) {
            this.mGenericDraweeHierarchy.setActualImageColorFilter(this.mColorFilter);
            return;
        }
        TemporaryDraweeHolder temporaryDraweeHolder = this.mTemporaryDraweeHolder;
        if (temporaryDraweeHolder != null) {
            temporaryDraweeHolder.setColorFilter(this.mColorFilter);
        }
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.mDraweeHolder;
        if (draweeHolder == null || draweeHolder.getHierarchy() == null) {
            return;
        }
        ((GenericDraweeHierarchy) this.mDraweeHolder.getHierarchy()).setActualImageColorFilter(this.mColorFilter);
    }

    private boolean tryFetchImageFromPostProcessorCache(ImageRequest imageRequest) {
        int height;
        int width;
        CloseableReference<CloseableImage> closeableReferenceTryTemporaryDraweeHolder = TemporaryDraweeHolder.tryTemporaryDraweeHolder(imageRequest);
        if (closeableReferenceTryTemporaryDraweeHolder == null || closeableReferenceTryTemporaryDraweeHolder.get() == null) {
            return false;
        }
        detachHolder();
        TemporaryDraweeHolder temporaryDraweeHolder = new TemporaryDraweeHolder(closeableReferenceTryTemporaryDraweeHolder);
        this.mTemporaryDraweeHolder = temporaryDraweeHolder;
        ColorFilter colorFilter = this.mColorFilter;
        if (colorFilter != null) {
            temporaryDraweeHolder.setColorFilter(colorFilter);
        }
        if (this.mLoaderCallback != null) {
            if (this.mImageDelegate.getImageSource() != null && ImageDelegate.sUrlImageSizeMap.containsKey(this.mImageDelegate.getImageSource().getUri().toString())) {
                FrescoImageView.ImageSize imageSize = ImageDelegate.sUrlImageSizeMap.get(this.mImageDelegate.getImageSource().getUri().toString());
                width = imageSize.getWidth();
                height = imageSize.getHeight();
            } else {
                CloseableImage closeableImage = closeableReferenceTryTemporaryDraweeHolder.get();
                width = closeableImage.getWidth();
                height = closeableImage.getHeight();
            }
            if (this.mNeedExtraLoadInfo) {
                this.mImageDelegate.sendLoadEventWithExtraInfo(this.mWidth, this.mHeight, width, height, this.mStartTimeStamp, System.currentTimeMillis(), true);
            } else {
                this.mLoaderCallback.onImageLoadSuccess(width, height);
            }
        } else {
            height = 0;
            width = 0;
        }
        if (this.mImageDelegate.isNeedAutoSize()) {
            this.mImageDelegate.setImageHeight(height);
            this.mImageDelegate.setImageWidth(width);
            this.mImageDelegate.justSizeIfNeeded();
        }
        this.mDrawableReadyListener.onDrawableReady(this.mTemporaryDraweeHolder.getTopLevelDrawable());
        this.mImageDelegate.reportImageEvent(getRawSrc(), 0, true, 5, this.mStartTimeStamp, System.currentTimeMillis(), true, width, height);
        this.mIsDirty = false;
        return true;
    }

    public void handlerFailure(Throwable th) {
        ImageDelegate imageDelegate = this.mImageDelegate;
        if (imageDelegate.retryWithRawSrc(imageDelegate.getRawSrc())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed src:");
        sb.append(this.mImageDelegate.getRawSrc());
        sb.append("with reason");
        sb.append(th.getMessage());
        LLog.e("FrescoImageView", StringBuilderCache.release(sb));
        int iCheckImageException = ImageErrorCodeUtils.checkImageException(th);
        int iCheckImageExceptionCategory = ImageErrorCodeUtils.checkImageExceptionCategory(iCheckImageException);
        this.mImageOrigin = -1;
        if (this.mLoaderCallback != null) {
            String message = th.getMessage();
            int nodeIndex = 0;
            if (TextUtils.isEmpty(message) && (message = Log.getStackTraceString(th)) != null && message.length() > 200) {
                message = message.substring(0, CameraPositionSearchWaitTime.DEFAULT);
            }
            LynxError lynxError = new LynxError(iCheckImageExceptionCategory, "Android LynxImageManager loading image failed", "", "error");
            lynxError.setRootCause(message);
            LynxBaseUI lynxBaseUI = this.mLynxBaseUI;
            if (lynxBaseUI != null) {
                nodeIndex = lynxBaseUI.getNodeIndex();
            }
            lynxError.addCustomInfo("node_index", Integer.toString(nodeIndex));
            this.mLoaderCallback.onImageLoadFailed(lynxError, iCheckImageExceptionCategory, iCheckImageException);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageDelegate imageDelegate2 = this.mImageDelegate;
        imageDelegate2.monitorReporter(imageDelegate2.getRawSrc(), false, false, this.mStartTimeStamp, jCurrentTimeMillis, 0, null);
        ImageDelegate imageDelegate3 = this.mImageDelegate;
        imageDelegate3.reportImageInfo(imageDelegate3.getRawSrc(), false, false, this.mStartTimeStamp, jCurrentTimeMillis, iCheckImageException, 0);
        ImageDelegate imageDelegate4 = this.mImageDelegate;
        imageDelegate4.reportImageEvent(imageDelegate4.getRawSrc(), iCheckImageException, false, this.mImageOrigin, this.mStartTimeStamp, jCurrentTimeMillis, true, 0, 0);
    }

    public void setRedirectImageSource(String str, String str2) {
        this.mImageDelegate.setRedirectImageSource(str, str2);
    }

    public void setBounds(int i, int i2) {
        if (this.mWidth != i || this.mHeight != i2) {
            this.mWidth = i;
            this.mHeight = i2;
            this.mIsDirty = true;
        }
    }

    public void setPlaceholder(String str, boolean z) {
        this.mImageDelegate.setPlaceholder(str, z);
    }

    private void doAsyncFrescoImageRequest(final ImageRequest imageRequest, final ImageRequest imageRequest2) {
        DrawableReadyListener drawableReadyListener;
        TraceEvent.beginSection("LynxImageManager.doAsyncFrescoImageRequest");
        if (this.mDeferInvalidation) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(null);
            genericDraweeHierarchyBuilder.setRoundingParams(this.mRoundingParams);
            genericDraweeHierarchyBuilder.setFadeDuration(this.mFadeDurationMs);
            this.mGenericDraweeHierarchy = genericDraweeHierarchyBuilder.build();
        } else {
            this.mGenericDraweeHierarchy.reset();
        }
        if (this.mDeferInvalidation) {
            LynxDraweeHolder<GenericDraweeHierarchy> lynxDraweeHolder = this.mLynxDraweeHolder;
            if (lynxDraweeHolder != null) {
                this.mPreLynxDraweeHolder = lynxDraweeHolder;
            }
            this.mLynxDraweeHolder = LynxDraweeHolder.create(this.mGenericDraweeHierarchy);
        }
        if (this.mIsAttached) {
            this.mLynxDraweeHolder.onAttach();
        }
        if (!this.mDeferInvalidation && (drawableReadyListener = this.mDrawableReadyListener) != null) {
            drawableReadyListener.onDrawableReady(this.mLynxDraweeHolder.getTopLevelDrawable());
        }
        final String rawSrc = this.mImageDelegate.getRawSrc();
        LynxThreadPool.getImageRequestExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.LynxImageManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                LynxImageManager lynxImageManager = LynxImageManager.this;
                LynxDraweeControllerBuilder lynxDraweeControllerBuilder = lynxImageManager.mLynxDraweeControllerBuilder;
                lynxDraweeControllerBuilder.setAutoPlayAnimations(lynxImageManager.mAutoPlay);
                lynxDraweeControllerBuilder.setCallerContext(LynxImageManager.this.mCallerContext);
                lynxDraweeControllerBuilder.setControllerListener(LynxImageManager.this.mControllerListener);
                boolean z2 = true;
                if (imageRequest2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                lynxDraweeControllerBuilder.setRetainImageOnFailure(z);
                lynxDraweeControllerBuilder.setImageRequest(imageRequest);
                lynxDraweeControllerBuilder.setOldController(LynxImageManager.this.mLynxDraweeHolder.getController());
                LynxImageManager lynxImageManager2 = LynxImageManager.this;
                if (!lynxImageManager2.mEnableAsyncCallback || lynxImageManager2.mDeferInvalidation) {
                    z2 = false;
                }
                lynxDraweeControllerBuilder.setEnableAsyncCallback(z2);
                lynxDraweeControllerBuilder.setLowResImageRequest(imageRequest2);
                if (LynxLiteConfigs.LIZ()) {
                    LynxImageManager lynxImageManager3 = LynxImageManager.this;
                    lynxImageManager3.mLynxDraweeControllerBuilder.setImageOriginListener(lynxImageManager3.mWeakImageOriginListener);
                }
                LynxAbstractDraweeController lynxAbstractDraweeControllerBuild = LynxImageManager.this.mLynxDraweeControllerBuilder.build();
                lynxAbstractDraweeControllerBuild.setUI(LynxImageManager.this.mWeakUI);
                lynxAbstractDraweeControllerBuild.setRequestUrl(rawSrc);
                LynxImageManager.this.mLynxDraweeHolder.setController(lynxAbstractDraweeControllerBuild);
                LynxImageManager.this.mLynxDraweeControllerBuilder.reset();
            }
        });
        TraceEvent.endSection("LynxImageManager.doAsyncFrescoImageRequest");
    }

    public void updateRedirectCheckResult(String str, String str2, boolean z, boolean z2) {
        this.mImageDelegate.updateRedirectCheckResult(str, str2, z, z2);
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        this.mPaddingLeft = i;
        this.mPaddingRight = i3;
        this.mPaddingTop = i2;
        this.mPaddingBottom = i4;
    }

    public void onLayoutUpdated(int i, int i2, int i3, int i4) {
        View view = this.mImageSrSizeView;
        if (view != null) {
            view.setLeft(i);
            this.mImageSrSizeView.setTop(i2);
            this.mImageSrSizeView.setRight(i3);
            this.mImageSrSizeView.setBottom(i4);
        }
    }

    public LynxImageManager(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, DrawableReadyListener drawableReadyListener) {
        boolean z;
        this.mAutoPlay = true;
        this.mImageOrigin = -1;
        this.mContext = context;
        this.mScaleType = ImageResizeMode.defaultValue();
        this.mDraweeControllerBuilder = abstractDraweeControllerBuilder;
        this.mCallerContext = obj;
        this.mDrawableReadyListener = drawableReadyListener;
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        this.mLynxContext = lynxContext;
        if (lynxContext != null) {
            this.mSyncAttach = lynxContext.isSyncImageAttach();
            this.mEnableAsyncCallback = this.mLynxContext.isEnableAsyncImageCallback();
            if (!this.mLynxContext.isEnableAsyncRequestImage() && !this.mEnableAsyncCallback && !this.mLynxContext.isForceImageAsyncRequest() && !LynxEnv.inst().enableImageAsyncRequest()) {
                z = false;
            } else {
                z = true;
            }
            this.mEnableAsyncRequestImage = z;
        }
        this.mUseImagePostProcessor = !LynxEnv.inst().disableImagePostProcessor();
        ImageDelegate imageDelegate = new ImageDelegate(context, new ImageDelegate.ImageResourceOperation() { // from class: com.lynx.tasm.ui.image.LynxImageManager.1
            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void clear() {
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onPostprocessorPreparing(List<Postprocessor> list) {
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public boolean isUseImagePostProcessor() {
                return LynxImageManager.this.mUseImagePostProcessor;
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void markDirty() {
                LynxImageManager.this.setDirty(true);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onSourceSet() {
                CloseableReference<?> closeableReference = LynxImageManager.this.mRef;
                if (closeableReference != null) {
                    closeableReference.close();
                    LynxImageManager.this.mRef = null;
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void maybeUpdateView() {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                lynxImageManager.maybeUpdateView(lynxImageManager.mWidth, lynxImageManager.mHeight, lynxImageManager.mPaddingLeft, lynxImageManager.mPaddingTop, lynxImageManager.mPaddingRight, lynxImageManager.mPaddingBottom);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void fetchFrescoResource() {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mEnableAsyncRequestImage) {
                    lynxImageManager.tryFetchImageFromFrescoAsync(lynxImageManager.mWidth, lynxImageManager.mHeight, lynxImageManager.mPaddingLeft, lynxImageManager.mPaddingTop, lynxImageManager.mPaddingRight, lynxImageManager.mPaddingBottom);
                } else {
                    lynxImageManager.tryFetchImageFromFresco(lynxImageManager.mWidth, lynxImageManager.mHeight, lynxImageManager.mPaddingLeft, lynxImageManager.mPaddingTop, lynxImageManager.mPaddingRight, lynxImageManager.mPaddingBottom);
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
                return LynxImageManager.this.createImageRequestBuilder(uri);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onLocalCacheGet(CloseableReference<?> closeableReference) {
                CloseableReference<?> closeableReference2;
                Bitmap underlyingBitmap;
                CloseableReference<?> closeableReference3 = LynxImageManager.this.mRef;
                if (closeableReference3 != null) {
                    closeableReference3.close();
                    LynxImageManager.this.mRef = null;
                }
                LynxImageManager.this.mRef = closeableReference.m680clone();
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mLoaderCallback != null && (closeableReference2 = lynxImageManager.mRef) != null) {
                    Object obj2 = closeableReference2.get();
                    if (obj2 instanceof CloseableBitmap) {
                        underlyingBitmap = ((CloseableBitmap) obj2).getUnderlyingBitmap();
                    } else {
                        if (obj2 instanceof Bitmap) {
                            underlyingBitmap = (Bitmap) obj2;
                        }
                        LLog.e("LynxImageManager", "onLocalCacheGet error bitmap is null or recycled");
                    }
                    if (underlyingBitmap != null && !underlyingBitmap.isRecycled()) {
                        LynxImageManager.this.mLoaderCallback.onImageLoadSuccess(underlyingBitmap.getWidth(), underlyingBitmap.getHeight());
                    } else {
                        LLog.e("LynxImageManager", "onLocalCacheGet error bitmap is null or recycled");
                    }
                }
                LynxImageManager lynxImageManager2 = LynxImageManager.this;
                lynxImageManager2.mDrawableReadyListener.onCloseableRefReady(lynxImageManager2.mRef);
            }
        });
        this.mImageDelegate = imageDelegate;
        imageDelegate.setEnableAsyncRequestImage(this.mEnableAsyncRequestImage);
        if (this.mEnableAsyncRequestImage) {
            initAsyncRequestHolder();
        }
    }

    public LynxImageManager(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, DrawableReadyListener drawableReadyListener, boolean z) {
        this(context, abstractDraweeControllerBuilder, globalImageLoadListener, obj, drawableReadyListener);
        this.mIsUsedForBackgroundImage = z;
        this.mImageDelegate.setIsUsedForBackgroundImage(z);
    }

    private void updatePostProcessorValue(int i, int i2, int i3, int i4, float[] fArr, ScalingUtils.ScaleType scaleType) {
        if (this.mImageDelegate.setEnableResourceHint()) {
            this.mUseImagePostProcessor = false;
            return;
        }
        if (this.isPixelated) {
            this.mUseImagePostProcessor = false;
            return;
        }
        if (this.mImageDelegate.getEnableImageSR()) {
            this.mUseImagePostProcessor = false;
            return;
        }
        if (this.mUseImagePostProcessor) {
            return;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (this.mImageDelegate.getCapInsets() != null) {
                this.mUseImagePostProcessor = true;
                return;
            }
            if (this.mImageDelegate.getIterativeBoxBlurPostProcessor() != null) {
                this.mUseImagePostProcessor = true;
                return;
            } else {
                if (fArr != null && scaleType != ScalingUtils.ScaleType.CENTER_CROP && scaleType != ScalingUtils.ScaleType.FOCUS_CROP && scaleType != ScalingUtils.ScaleType.FIT_XY) {
                    this.mUseImagePostProcessor = true;
                    return;
                }
                return;
            }
        }
        this.mUseImagePostProcessor = true;
    }

    public void maybeUpdateView(int i, int i2, int i3, int i4, int i5, int i6) {
        CloseableReference<?> closeableReference;
        setBounds(i, i2);
        setPadding(i3, i4, i5, i6);
        if (!this.mIsDirty) {
            return;
        }
        if ((i <= 0 || i2 <= 0) && !this.mImageDelegate.isAutoSize()) {
            return;
        }
        if (this.mImageDelegate.getImageSource() == null && this.mImageDelegate.getImagePlaceholder() == null) {
            return;
        }
        ImageLoaderCallback imageLoaderCallback = this.mLoaderCallback;
        if (imageLoaderCallback != null) {
            imageLoaderCallback.onImageStartLoad();
        }
        TraceEvent.beginSection("LynxImageManager.maybeUpdateView");
        if (this.mImageDelegate.isUseLocalCache()) {
            if (this.mImageDelegate.enableGenericFetcher()) {
                if (this.mImageDelegate.tryFetchImageFromMediaFetcher(i, i2, true)) {
                    TraceEvent.endSection("LynxImageManager.maybeUpdateView");
                    return;
                }
            } else {
                this.mImageDelegate.tryFetchImageFromLocalCache(i, i2, true);
            }
        }
        this.mImageOrigin = -1;
        if (this.mImageDelegate.isUseLocalCache() && (((closeableReference = this.mRef) != null && closeableReference.isValid() && this.mRef.get() != null) || this.mImageDelegate.isAwaitLocalCache())) {
            TraceEvent.endSection("LynxImageManager.maybeUpdateView");
            return;
        }
        if (this.mEnableAsyncRequestImage) {
            tryFetchImageFromFrescoAsync(i, i2, i3, i4, i5, i6);
        } else {
            tryFetchImageFromFresco(i, i2, i3, i4, i5, i6);
        }
        TraceEvent.endSection("LynxImageManager.maybeUpdateView");
    }

    public void tryFetchImageFromFresco(int i, int i2, int i3, int i4, int i5, int i6) {
        float[] array;
        ILynxImageService iLynxImageService;
        View view;
        TraceEvent.beginSection("LynxImageManager.tryFetchImageFromFresco");
        ScalingUtils.ScaleType scaleType = this.mScaleType;
        BorderRadius borderRadius = this.mBorderRadii;
        if (borderRadius != null) {
            borderRadius.updateSize(i, i2);
            array = this.mBorderRadii.getArray();
        } else {
            array = null;
        }
        updatePostProcessorValue(i3, i4, i5, i6, array, scaleType);
        if (this.mGenericDraweeHierarchy != null && !this.mDeferInvalidation) {
            this.mGenericDraweeHierarchy.reset();
        } else {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(this.mContext.getResources());
            genericDraweeHierarchyBuilder.setRoundingParams(null);
            this.mGenericDraweeHierarchy = genericDraweeHierarchyBuilder.build();
        }
        this.mImageDelegate.setHierarchy(this.mGenericDraweeHierarchy);
        ImageRequest imageRequestCreateImageRequest = createImageRequest(this.mImageDelegate.getImageSource(), i, i2, i3, i4, i5, i6, array, scaleType);
        if (this.mImageDelegate.getEnableImageSR() && (iLynxImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class)) != null && (view = this.mImageSrSizeView) != null) {
            iLynxImageService.setImageSRSize(imageRequestCreateImageRequest, view);
        }
        this.mCurImageRequest = imageRequestCreateImageRequest;
        this.mStartTimeStamp = System.currentTimeMillis();
        if (this.mUseImagePostProcessor) {
            if (tryFetchImageFromPostProcessorCache(imageRequestCreateImageRequest)) {
                TraceEvent.endSection("LynxImageManager.tryFetchImageFromFresco");
                return;
            }
            this.mRoundingParams = null;
        } else if (array != null && array.length == 8) {
            this.mRoundingParams = RoundingParams.fromCornersRadii(array);
        }
        this.mImageDelegate.getRawSrc();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(createImageRequest(this.mImageDelegate.getImagePlaceholder(), i, i2, i3, i4, i5, i6, array, scaleType), imageRequestCreateImageRequest);
        if (this.mSyncAttach && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            anonymousClass3.run();
        } else {
            ImageRequestJobScheduler.instance().schedule(anonymousClass3);
        }
        this.mIsDirty = false;
        this.mImageDelegate.setLastWidth(i);
        this.mImageDelegate.setLastHeight(i2);
        TraceEvent.endSection("LynxImageManager.tryFetchImageFromFresco");
    }

    public void tryFetchImageFromFrescoAsync(int i, int i2, int i3, int i4, int i5, int i6) {
        float[] array;
        TraceEvent.beginSection("LynxImageManager.tryFetchImageFromFrescoAsync");
        ScalingUtils.ScaleType scaleType = this.mScaleType;
        BorderRadius borderRadius = this.mBorderRadii;
        if (borderRadius != null) {
            if (borderRadius.updateSize(i + i3 + i5, i2 + i4 + i6)) {
                this.mIsBorderRadiusDirty = true;
            }
            array = this.mBorderRadii.getArray();
        } else {
            array = null;
        }
        this.mUseImagePostProcessor = false;
        updatePostProcessorValue(i3, i4, i5, i6, array, scaleType);
        ImageRequest imageRequestCreateImageRequest = createImageRequest(this.mImageDelegate.getImageSource(), i, i2, i3, i4, i5, i6, array, scaleType);
        this.mCurImageRequest = imageRequestCreateImageRequest;
        this.mCacheKey = ImageUtils.getCacheKey(imageRequestCreateImageRequest, this.mCallerContext);
        this.mStartTimeStamp = System.currentTimeMillis();
        if (tryFetchImageFromCache()) {
            TraceEvent.endSection("LynxImageManager.tryFetchImageFromFrescoAsync");
            return;
        }
        doAsyncFrescoImageRequest(imageRequestCreateImageRequest, createImageRequest(this.mImageDelegate.getImagePlaceholder(), i, i2, i3, i4, i5, i6, array, scaleType));
        this.mIsDirty = false;
        this.mImageDelegate.setLastWidth(i);
        this.mImageDelegate.setLastHeight(i2);
        TraceEvent.endSection("LynxImageManager.tryFetchImageFromFrescoAsync");
    }

    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        return this.mImageDelegate.createImageRequest(imageSource, i, i2, i3, i4, i5, i6, fArr, scaleType);
    }
}
