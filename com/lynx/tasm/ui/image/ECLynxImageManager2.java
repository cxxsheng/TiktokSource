package com.lynx.tasm.ui.image;

import X.C1776740wE9;
import X.C1884780z2P;
import X.C1886270z4o;
import X.C1886380z4z;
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
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.lynx.tasm.ui.image.LynxImageManager;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.ContextUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class ECLynxImageManager2 {
    public static Handler sUIHandler;
    public Object ecCallerContext;
    public boolean isPixelated;
    public boolean isUseRadiusBitmap;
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
    public LynxImageManager.DrawableReadyListener mDrawableReadyListener;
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
    public String piercedSrc;
    public String rawSrc;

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

    private boolean canUseRGB565() {
        if (!this.isUseRadiusBitmap && this.mScaleType != ScalingUtils.ScaleType.CENTER_CROP) {
            return true;
        }
        return false;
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
        QmiHandler.setName2(transmitHandler, "ECLynxImageManager2_<clinit>_sUIHandler");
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
        this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.2
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFailure(String str, Throwable th) {
                ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                eCLynxImageManager2.mBitmapFromCache = false;
                eCLynxImageManager2.updateHierarchyProps();
                ECLynxImageManager2.this.handlerFailure(th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                ECLynxImageManager2.this.updateHierarchyProps();
                if (ECLynxImageManager2.this.mDeferInvalidation) {
                    ECLynxImageManager2.sUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                            LynxImageManager.DrawableReadyListener drawableReadyListener = eCLynxImageManager2.mDrawableReadyListener;
                            if (drawableReadyListener != null) {
                                drawableReadyListener.onDrawableReady(eCLynxImageManager2.mLynxDraweeHolder.getTopLevelDrawable());
                            }
                            LynxDraweeHolder<GenericDraweeHierarchy> lynxDraweeHolder = ECLynxImageManager2.this.mPreLynxDraweeHolder;
                            if (lynxDraweeHolder != null) {
                                lynxDraweeHolder.onDetach();
                                ECLynxImageManager2.this.mPreLynxDraweeHolder = null;
                            }
                            CloseableReference<?> closeableReference = ECLynxImageManager2.this.mPreAsyncDrawImage;
                            if (closeableReference != null) {
                                CloseableReference.closeSafely(closeableReference);
                                ECLynxImageManager2.this.mPreAsyncDrawImage = null;
                            }
                        }
                    });
                }
                ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                eCLynxImageManager2.mAnimatable = animatable;
                eCLynxImageManager2.mBitmapFromCache = false;
                if (imageInfo instanceof CloseableStaticBitmap) {
                    CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) imageInfo;
                    eCLynxImageManager2.mAsyncBitmap = closeableStaticBitmap.getUnderlyingBitmap();
                    if (!ECLynxImageManager2.this.mDeferInvalidation) {
                        ECLynxImageManager2.this.closeDrawImage();
                    } else {
                        ECLynxImageManager2 eCLynxImageManager22 = ECLynxImageManager2.this;
                        eCLynxImageManager22.mPreAsyncDrawImage = eCLynxImageManager22.mAsyncDrawImage;
                    }
                    ECLynxImageManager2.this.mAsyncDrawImage = closeableStaticBitmap.cloneUnderlyingBitmapReference();
                }
                ECLynxImageManager2 eCLynxImageManager23 = ECLynxImageManager2.this;
                if (eCLynxImageManager23.mCloseableImage != null) {
                    eCLynxImageManager23.clearAsyncCache();
                }
                ECLynxImageManager2 eCLynxImageManager24 = ECLynxImageManager2.this;
                eCLynxImageManager24.mImageDelegate.handleImageSuccessCallback(eCLynxImageManager24.mWidth, eCLynxImageManager24.mHeight, imageInfo, animatable, eCLynxImageManager24.mStartTimeStamp, true, eCLynxImageManager24.mImageOrigin, eCLynxImageManager24.mLoaderCallback);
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

    /* renamed from: com.lynx.tasm.ui.image.ECLynxImageManager2$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ ImageRequest val$imageRequest;
        public final /* synthetic */ ImageRequest val$placeholderImageRequest;

        @Override // java.lang.Runnable
        public void run() {
            ECLynxImageManager2 eCLynxImageManager2;
            TemporaryDraweeHolder temporaryDraweeHolder;
            boolean z;
            TraceEvent.beginSection("LynxImageManager.ImageRequestJobScheduler");
            ECLynxImageManager2 eCLynxImageManager22 = ECLynxImageManager2.this;
            ColorFilter colorFilter = eCLynxImageManager22.mColorFilter;
            if (colorFilter != null) {
                eCLynxImageManager22.mGenericDraweeHierarchy.setActualImageColorFilter(colorFilter);
            }
            ECLynxImageManager2 eCLynxImageManager23 = ECLynxImageManager2.this;
            if (eCLynxImageManager23.mDraweeHolder == null || eCLynxImageManager23.mDeferInvalidation) {
                ECLynxImageManager2 eCLynxImageManager24 = ECLynxImageManager2.this;
                DraweeHolder<GenericDraweeHierarchy> draweeHolder = eCLynxImageManager24.mDraweeHolder;
                if (draweeHolder != null) {
                    eCLynxImageManager24.mPreDraweeHolder = draweeHolder;
                }
                if (eCLynxImageManager24.mDeferInvalidation && (temporaryDraweeHolder = (eCLynxImageManager2 = ECLynxImageManager2.this).mTemporaryDraweeHolder) != null) {
                    eCLynxImageManager2.mPreTemporaryDraweeHolder = temporaryDraweeHolder;
                    eCLynxImageManager2.mTemporaryDraweeHolder = null;
                }
                ECLynxImageManager2 eCLynxImageManager25 = ECLynxImageManager2.this;
                eCLynxImageManager25.mDraweeHolder = DraweeHolder.create(eCLynxImageManager25.mGenericDraweeHierarchy, eCLynxImageManager25.mContext);
            }
            ECLynxImageManager2.this.mDraweeControllerBuilder.reset();
            ImageRequest imageRequest = this.val$placeholderImageRequest;
            ECLynxImageManager2.this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.3.1
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFailure(String str, Throwable th) {
                    ECLynxImageManager2.this.handlerFailure(th);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    GenericDraweeHierarchy genericDraweeHierarchy;
                    System.currentTimeMillis();
                    ECLynxImageManager2 eCLynxImageManager26 = ECLynxImageManager2.this;
                    if ((imageInfo instanceof CloseableStaticBitmap) && eCLynxImageManager26.mDraweeHolder.hasHierarchy() && (genericDraweeHierarchy = (GenericDraweeHierarchy) ECLynxImageManager2.this.mDraweeHolder.getHierarchy()) != null) {
                        genericDraweeHierarchy.setFadeDuration(ECLynxImageManager2.this.mFadeDurationMs);
                    }
                    if (ECLynxImageManager2.this.mDeferInvalidation) {
                        ECLynxImageManager2.sUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.3.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                ECLynxImageManager2 eCLynxImageManager27 = ECLynxImageManager2.this;
                                LynxImageManager.DrawableReadyListener drawableReadyListener = eCLynxImageManager27.mDrawableReadyListener;
                                if (drawableReadyListener != null) {
                                    drawableReadyListener.onDrawableReady(eCLynxImageManager27.mDraweeHolder.getTopLevelDrawable());
                                }
                                DraweeHolder<GenericDraweeHierarchy> draweeHolder2 = ECLynxImageManager2.this.mPreDraweeHolder;
                                if (draweeHolder2 != null) {
                                    draweeHolder2.onDetach();
                                    ECLynxImageManager2.this.mPreDraweeHolder = null;
                                }
                                TemporaryDraweeHolder temporaryDraweeHolder2 = ECLynxImageManager2.this.mPreTemporaryDraweeHolder;
                                if (temporaryDraweeHolder2 != null) {
                                    temporaryDraweeHolder2.onDetach();
                                    ECLynxImageManager2.this.mPreTemporaryDraweeHolder = null;
                                }
                            }
                        });
                    }
                    ECLynxImageManager2 eCLynxImageManager27 = ECLynxImageManager2.this;
                    eCLynxImageManager27.mImageDelegate.handleImageSuccessCallback(eCLynxImageManager27.mWidth, eCLynxImageManager27.mHeight, imageInfo, animatable, eCLynxImageManager27.mStartTimeStamp, true, eCLynxImageManager27.mImageOrigin, eCLynxImageManager27.mLoaderCallback);
                }
            };
            ECLynxImageManager2 eCLynxImageManager26 = ECLynxImageManager2.this;
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = eCLynxImageManager26.mDraweeControllerBuilder;
            abstractDraweeControllerBuilder.setAutoPlayAnimations(eCLynxImageManager26.mAutoPlay);
            abstractDraweeControllerBuilder.setCallerContext(ECLynxImageManager2.this.mCallerContext);
            abstractDraweeControllerBuilder.setControllerListener(ECLynxImageManager2.this.mControllerListener);
            if (imageRequest != null) {
                z = true;
            } else {
                z = false;
            }
            abstractDraweeControllerBuilder.setRetainImageOnFailure(z);
            abstractDraweeControllerBuilder.setImageRequest(this.val$imageRequest);
            abstractDraweeControllerBuilder.setOldController(ECLynxImageManager2.this.mDraweeHolder.getController());
            abstractDraweeControllerBuilder.setLowResImageRequest(imageRequest);
            ECLynxImageManager2.this.mWeakImageOriginListener = new WeakImageOriginListener(ECLynxImageManager2.this);
            if (LynxLiteConfigs.LIZ()) {
                ECLynxImageManager2 eCLynxImageManager27 = ECLynxImageManager2.this;
                AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = eCLynxImageManager27.mDraweeControllerBuilder;
                if (abstractDraweeControllerBuilder2 instanceof PipelineDraweeControllerBuilder) {
                    ((PipelineDraweeControllerBuilder) abstractDraweeControllerBuilder2).setImageOriginListener(eCLynxImageManager27.mWeakImageOriginListener);
                }
            }
            ECLynxImageManager2 eCLynxImageManager28 = ECLynxImageManager2.this;
            eCLynxImageManager28.hookSetControllerForEC(eCLynxImageManager28.mContext, eCLynxImageManager28.mCallerContext, eCLynxImageManager28.mDraweeControllerBuilder);
            ECLynxImageManager2 eCLynxImageManager29 = ECLynxImageManager2.this;
            eCLynxImageManager29.mDraweeHolder.setController(eCLynxImageManager29.mDraweeControllerBuilder.build());
            ECLynxImageManager2.this.mDraweeControllerBuilder.reset();
            ECLynxImageManager2 eCLynxImageManager210 = ECLynxImageManager2.this;
            if (!eCLynxImageManager210.mUseImagePostProcessor && eCLynxImageManager210.mDraweeHolder.hasHierarchy()) {
                ECLynxImageManager2 eCLynxImageManager211 = ECLynxImageManager2.this;
                eCLynxImageManager211.mGenericDraweeHierarchy.setRoundingParams(eCLynxImageManager211.mRoundingParams);
                ((GenericDraweeHierarchy) ECLynxImageManager2.this.mDraweeHolder.getHierarchy()).setActualImageScaleType(ImageResizeMode.getRealScaleType(ECLynxImageManager2.this.mScaleType));
            }
            ECLynxImageManager2 eCLynxImageManager212 = ECLynxImageManager2.this;
            if (eCLynxImageManager212.mIsUsedForBackgroundImage && eCLynxImageManager212.mDraweeHolder.hasHierarchy()) {
                ((GenericDraweeHierarchy) ECLynxImageManager2.this.mDraweeHolder.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            }
            Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.3.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ECLynxImageManager2 eCLynxImageManager213;
                    LynxImageManager.DrawableReadyListener drawableReadyListener;
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    ImageRequest imageRequest2 = anonymousClass3.val$imageRequest;
                    ECLynxImageManager2 eCLynxImageManager214 = ECLynxImageManager2.this;
                    if (imageRequest2 != eCLynxImageManager214.mCurImageRequest) {
                        return;
                    }
                    if (!eCLynxImageManager214.mDeferInvalidation && (drawableReadyListener = (eCLynxImageManager213 = ECLynxImageManager2.this).mDrawableReadyListener) != null) {
                        drawableReadyListener.onDrawableReady(eCLynxImageManager213.mDraweeHolder.getTopLevelDrawable());
                    }
                    TraceEvent.beginSection("LynxImageManager.onAttach");
                    ECLynxImageManager2.this.detachHolder();
                    ECLynxImageManager2 eCLynxImageManager215 = ECLynxImageManager2.this;
                    if (eCLynxImageManager215.mIsAttached) {
                        eCLynxImageManager215.mDraweeHolder.onAttach();
                    }
                    TraceEvent.endSection("LynxImageManager.onAttach");
                }
            };
            if (ECLynxImageManager2.this.mSyncAttach && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                runnable.run();
            } else {
                ECLynxImageManager2.sUIHandler.post(runnable);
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
                LynxImageManager.DrawableReadyListener drawableReadyListener = this.mDrawableReadyListener;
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

    public void recordUseRadiusBitmap(boolean z) {
        this.isUseRadiusBitmap = z;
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

    public void setUseLocalCache(boolean z) {
        this.mImageDelegate.setUseLocalCache(z);
    }

    public static class WeakImageOriginListener implements ImageOriginListener {
        public final WeakReference<ECLynxImageManager2> mImageManagerRef;

        public WeakImageOriginListener(ECLynxImageManager2 eCLynxImageManager2) {
            this.mImageManagerRef = new WeakReference<>(eCLynxImageManager2);
        }

        @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
        public void onImageLoaded(String str, int i, boolean z) {
            ECLynxImageManager2 eCLynxImageManager2 = this.mImageManagerRef.get();
            if (eCLynxImageManager2 != null) {
                eCLynxImageManager2.mImageOrigin = i;
            }
        }
    }

    public void setAutoSize(boolean z) {
        this.mImageDelegate.setAutoSize(z);
        this.mUseImagePostProcessor = !z;
    }

    public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
        ImageRequestBuilder imageRequestBuilderCreateImageRequestBuilder = this.mImageDelegate.createImageRequestBuilder(uri);
        ImageRequestBuilderHook imageRequestBuilderHook = this.mImageRequestBuilderHook;
        if (imageRequestBuilderHook != null) {
            imageRequestBuilderCreateImageRequestBuilder = imageRequestBuilderHook.hookImageRequestBuilder(imageRequestBuilderCreateImageRequestBuilder);
        }
        C1886270z4o.LIZIZ(imageRequestBuilderCreateImageRequestBuilder, uri, this.ecCallerContext, canUseRGB565());
        return imageRequestBuilderCreateImageRequestBuilder;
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

    public void setPiercedSrc(String str) {
        ImageDelegate imageDelegate;
        this.piercedSrc = str;
        if (str.equals(this.rawSrc) && (imageDelegate = this.mImageDelegate) != null) {
            imageDelegate.setSrcSkippingRedirection("");
        }
    }

    public void setSrc(String str) {
        this.rawSrc = str;
        if (str != null && str.equals(this.piercedSrc)) {
            this.mImageDelegate.setSrcSkippingRedirection("");
        } else {
            this.mImageDelegate.setSrc(str);
        }
    }

    public void setSrcSkippingRedirection(String str) {
        if (str != null && str.equals(this.piercedSrc)) {
            this.mImageDelegate.setSrcSkippingRedirection("");
        } else {
            this.mImageDelegate.setSrcSkippingRedirection(str);
        }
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
        LynxImageManager.DrawableReadyListener drawableReadyListener;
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
        LynxThreadPool.getImageRequestExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                LynxDraweeControllerBuilder lynxDraweeControllerBuilder = eCLynxImageManager2.mLynxDraweeControllerBuilder;
                lynxDraweeControllerBuilder.setAutoPlayAnimations(eCLynxImageManager2.mAutoPlay);
                lynxDraweeControllerBuilder.setCallerContext(ECLynxImageManager2.this.mCallerContext);
                lynxDraweeControllerBuilder.setControllerListener(ECLynxImageManager2.this.mControllerListener);
                boolean z2 = true;
                if (imageRequest2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                lynxDraweeControllerBuilder.setRetainImageOnFailure(z);
                lynxDraweeControllerBuilder.setImageRequest(imageRequest);
                lynxDraweeControllerBuilder.setOldController(ECLynxImageManager2.this.mLynxDraweeHolder.getController());
                ECLynxImageManager2 eCLynxImageManager22 = ECLynxImageManager2.this;
                if (!eCLynxImageManager22.mEnableAsyncCallback || eCLynxImageManager22.mDeferInvalidation) {
                    z2 = false;
                }
                lynxDraweeControllerBuilder.setEnableAsyncCallback(z2);
                lynxDraweeControllerBuilder.setLowResImageRequest(imageRequest2);
                if (LynxLiteConfigs.LIZ()) {
                    ECLynxImageManager2 eCLynxImageManager23 = ECLynxImageManager2.this;
                    eCLynxImageManager23.mLynxDraweeControllerBuilder.setImageOriginListener(eCLynxImageManager23.mWeakImageOriginListener);
                }
                ECLynxImageManager2 eCLynxImageManager24 = ECLynxImageManager2.this;
                eCLynxImageManager24.hookSetControllerForEC(eCLynxImageManager24.mContext, eCLynxImageManager24.mCallerContext, eCLynxImageManager24.mLynxDraweeControllerBuilder);
                LynxAbstractDraweeController lynxAbstractDraweeControllerBuild = ECLynxImageManager2.this.mLynxDraweeControllerBuilder.build();
                lynxAbstractDraweeControllerBuild.setUI(ECLynxImageManager2.this.mWeakUI);
                lynxAbstractDraweeControllerBuild.setRequestUrl(rawSrc);
                ECLynxImageManager2.this.mLynxDraweeHolder.setController(lynxAbstractDraweeControllerBuild);
                ECLynxImageManager2.this.mLynxDraweeControllerBuilder.reset();
            }
        });
        TraceEvent.endSection("LynxImageManager.doAsyncFrescoImageRequest");
    }

    public void hookSetControllerForEC(Context context, Object obj, LynxDraweeControllerBuilder lynxDraweeControllerBuilder) {
        ImageRequest imageRequest;
        ECImageLoadConfig value;
        if (context != null && (obj instanceof C1886380z4z) && (imageRequest = lynxDraweeControllerBuilder.getImageRequest()) != null && imageRequest.getSourceUri() != null) {
            String string = imageRequest.getSourceUri().toString();
            if (string.isEmpty()) {
                return;
            }
            float[] array = null;
            if (!canUseRGB565()) {
                value = ECImageLoadConfig.LIZIZ.getValue();
            } else {
                value = null;
            }
            C1886380z4z c1886380z4z = (C1886380z4z) obj;
            String strLIZLLL = C1886270z4o.LIZLLL(context, this.mWidth, this.mHeight, string, c1886380z4z, value);
            if (strLIZLLL != null && !strLIZLLL.isEmpty()) {
                BorderRadius borderRadius = this.mBorderRadii;
                if (borderRadius != null) {
                    array = borderRadius.getArray();
                }
                lynxDraweeControllerBuilder.setImageRequest(createImageRequest(new ImageSource(context, strLIZLLL), this.mWidth, this.mHeight, this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, array, this.mScaleType));
            }
            C1886270z4o.LIZ(c1886380z4z);
        }
    }

    public void hookSetControllerForEC(Context context, Object obj, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder) {
        ImageRequest imageRequest;
        ECImageLoadConfig value;
        float[] array;
        if (context != null && (obj instanceof C1886380z4z) && (abstractDraweeControllerBuilder instanceof PipelineDraweeControllerBuilder) && (imageRequest = (ImageRequest) abstractDraweeControllerBuilder.getImageRequest()) != null && imageRequest.getSourceUri() != null) {
            String string = imageRequest.getSourceUri().toString();
            if (string.isEmpty()) {
                return;
            }
            if (!canUseRGB565()) {
                value = ECImageLoadConfig.LIZIZ.getValue();
            } else {
                value = null;
            }
            C1886380z4z c1886380z4z = (C1886380z4z) obj;
            String strLIZLLL = C1886270z4o.LIZLLL(context, this.mWidth, this.mHeight, string, c1886380z4z, value);
            if (strLIZLLL != null && !strLIZLLL.isEmpty()) {
                BorderRadius borderRadius = this.mBorderRadii;
                if (borderRadius != null) {
                    array = borderRadius.getArray();
                } else {
                    array = null;
                }
                ImageRequest[] imageRequestArr = {createImageRequest(new ImageSource(context, strLIZLLL), this.mWidth, this.mHeight, this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, array, this.mScaleType), imageRequest};
                abstractDraweeControllerBuilder.setImageRequest(null);
                abstractDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
            }
            C1886270z4o.LIZ(c1886380z4z);
        }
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

    public ECLynxImageManager2(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, final Object obj, LynxImageManager.DrawableReadyListener drawableReadyListener) {
        boolean z;
        this.mAutoPlay = true;
        this.mImageOrigin = -1;
        this.isUseRadiusBitmap = true;
        this.ecCallerContext = obj;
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
        ImageDelegate imageDelegate = new ImageDelegate(context, new ImageDelegate.ImageResourceOperation() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager2.1
            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void clear() {
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public boolean isUseImagePostProcessor() {
                return ECLynxImageManager2.this.mUseImagePostProcessor;
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void markDirty() {
                ECLynxImageManager2.this.setDirty(true);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onSourceSet() {
                CloseableReference<?> closeableReference = ECLynxImageManager2.this.mRef;
                if (closeableReference != null) {
                    closeableReference.close();
                    ECLynxImageManager2.this.mRef = null;
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void maybeUpdateView() {
                ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                eCLynxImageManager2.maybeUpdateView(eCLynxImageManager2.mWidth, eCLynxImageManager2.mHeight, eCLynxImageManager2.mPaddingLeft, eCLynxImageManager2.mPaddingTop, eCLynxImageManager2.mPaddingRight, eCLynxImageManager2.mPaddingBottom);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void fetchFrescoResource() {
                ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                if (eCLynxImageManager2.mEnableAsyncRequestImage) {
                    eCLynxImageManager2.tryFetchImageFromFrescoAsync(eCLynxImageManager2.mWidth, eCLynxImageManager2.mHeight, eCLynxImageManager2.mPaddingLeft, eCLynxImageManager2.mPaddingTop, eCLynxImageManager2.mPaddingRight, eCLynxImageManager2.mPaddingBottom);
                } else {
                    eCLynxImageManager2.tryFetchImageFromFresco(eCLynxImageManager2.mWidth, eCLynxImageManager2.mHeight, eCLynxImageManager2.mPaddingLeft, eCLynxImageManager2.mPaddingTop, eCLynxImageManager2.mPaddingRight, eCLynxImageManager2.mPaddingBottom);
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
                return ECLynxImageManager2.this.createImageRequestBuilder(uri);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onLocalCacheGet(CloseableReference<?> closeableReference) {
                CloseableReference<?> closeableReference2;
                Bitmap underlyingBitmap;
                CloseableReference<?> closeableReference3 = ECLynxImageManager2.this.mRef;
                if (closeableReference3 != null) {
                    closeableReference3.close();
                    ECLynxImageManager2.this.mRef = null;
                }
                ECLynxImageManager2.this.mRef = closeableReference.m680clone();
                ECLynxImageManager2 eCLynxImageManager2 = ECLynxImageManager2.this;
                if (eCLynxImageManager2.mLoaderCallback != null && (closeableReference2 = eCLynxImageManager2.mRef) != null) {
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
                        ECLynxImageManager2.this.mLoaderCallback.onImageLoadSuccess(underlyingBitmap.getWidth(), underlyingBitmap.getHeight());
                    } else {
                        LLog.e("LynxImageManager", "onLocalCacheGet error bitmap is null or recycled");
                    }
                }
                ECLynxImageManager2 eCLynxImageManager22 = ECLynxImageManager2.this;
                eCLynxImageManager22.mDrawableReadyListener.onCloseableRefReady(eCLynxImageManager22.mRef);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onPostprocessorPreparing(List<Postprocessor> list) {
                String str;
                String str2;
                if (list == null) {
                    return;
                }
                Object obj2 = obj;
                if (obj2 instanceof C1886380z4z) {
                    C1886380z4z c1886380z4z = (C1886380z4z) obj2;
                    str = c1886380z4z.LIZ;
                    str2 = c1886380z4z.LIZIZ;
                } else {
                    str = null;
                    str2 = null;
                }
                if (ImageExtensionsKt.LIZJ(ECLynxImageManager2.this.getSrc(), str, str2)) {
                    ArrayList arrayList = new ArrayList(list);
                    arrayList.add(ImageExtensionsKt.LJIIJJI());
                    Postprocessor postprocessorLIZ = C1776740wE9.LIZ(arrayList);
                    if (postprocessorLIZ != null) {
                        list.clear();
                        list.add(postprocessorLIZ);
                    }
                    Object obj3 = obj;
                    if (obj3 instanceof C1886380z4z) {
                        ((C1886380z4z) obj3).LJ("use_image_sr", ProfileManager.VERSION);
                    }
                }
            }
        });
        this.mImageDelegate = imageDelegate;
        imageDelegate.setEnableAsyncRequestImage(this.mEnableAsyncRequestImage);
        if (this.mEnableAsyncRequestImage) {
            initAsyncRequestHolder();
        }
    }

    public ECLynxImageManager2(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, LynxImageManager.DrawableReadyListener drawableReadyListener, boolean z) {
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
        return this.mImageDelegate.createImageRequest(C1886270z4o.LIZJ(this.mContext, imageSource, this.ecCallerContext), i, i2, i3, i4, i5, i6, fArr, scaleType);
    }
}
