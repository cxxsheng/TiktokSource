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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class ECLynxImageManager {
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
    public ImageOriginListener mImageOriginListener;
    public ImageRequestBuilderHook mImageRequestBuilderHook;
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
    public int mWidth;
    public String piercedSrc;
    public String rawSrc;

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
        QmiHandler.setName2(transmitHandler, "ECLynxImageManager_<clinit>_sUIHandler");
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
        this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.2
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFailure(String str, Throwable th) {
                ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                eCLynxImageManager.mBitmapFromCache = false;
                eCLynxImageManager.updateHierarchyProps();
                ECLynxImageManager.this.handlerFailure(th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                ECLynxImageManager.this.updateHierarchyProps();
                if (ECLynxImageManager.this.mDeferInvalidation) {
                    ECLynxImageManager.sUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                            DrawableReadyListener drawableReadyListener = eCLynxImageManager.mDrawableReadyListener;
                            if (drawableReadyListener != null) {
                                drawableReadyListener.onDrawableReady(eCLynxImageManager.mLynxDraweeHolder.getTopLevelDrawable());
                            }
                            LynxDraweeHolder<GenericDraweeHierarchy> lynxDraweeHolder = ECLynxImageManager.this.mPreLynxDraweeHolder;
                            if (lynxDraweeHolder != null) {
                                lynxDraweeHolder.onDetach();
                                ECLynxImageManager.this.mPreLynxDraweeHolder = null;
                            }
                            CloseableReference<?> closeableReference = ECLynxImageManager.this.mPreAsyncDrawImage;
                            if (closeableReference != null) {
                                CloseableReference.closeSafely(closeableReference);
                                ECLynxImageManager.this.mPreAsyncDrawImage = null;
                            }
                        }
                    });
                }
                ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                eCLynxImageManager.mAnimatable = animatable;
                eCLynxImageManager.mBitmapFromCache = false;
                if (imageInfo instanceof CloseableStaticBitmap) {
                    CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) imageInfo;
                    eCLynxImageManager.mAsyncBitmap = closeableStaticBitmap.getUnderlyingBitmap();
                    if (!ECLynxImageManager.this.mDeferInvalidation) {
                        ECLynxImageManager.this.closeDrawImage();
                    } else {
                        ECLynxImageManager eCLynxImageManager2 = ECLynxImageManager.this;
                        eCLynxImageManager2.mPreAsyncDrawImage = eCLynxImageManager2.mAsyncDrawImage;
                    }
                    ECLynxImageManager.this.mAsyncDrawImage = closeableStaticBitmap.cloneUnderlyingBitmapReference();
                }
                ECLynxImageManager eCLynxImageManager3 = ECLynxImageManager.this;
                if (eCLynxImageManager3.mCloseableImage != null) {
                    eCLynxImageManager3.clearAsyncCache();
                }
                ECLynxImageManager eCLynxImageManager4 = ECLynxImageManager.this;
                eCLynxImageManager4.mImageDelegate.handleImageSuccessCallback(eCLynxImageManager4.mWidth, eCLynxImageManager4.mHeight, imageInfo, animatable, eCLynxImageManager4.mStartTimeStamp, true, eCLynxImageManager4.mImageOrigin, eCLynxImageManager4.mLoaderCallback);
            }
        };
        this.mImageOriginListener = new ImageOriginListener() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.3
            @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
            public void onImageLoaded(String str, int i, boolean z) {
                ECLynxImageManager.this.mImageOrigin = i;
            }
        };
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

    /* renamed from: com.lynx.tasm.ui.image.ECLynxImageManager$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ int val$height;
        public final /* synthetic */ ImageRequest val$imageRequest;
        public final /* synthetic */ int val$paddingBottom;
        public final /* synthetic */ int val$paddingLeft;
        public final /* synthetic */ int val$paddingRight;
        public final /* synthetic */ int val$paddingTop;
        public final /* synthetic */ ImageRequest val$placeholderImageRequest;
        public final /* synthetic */ ScalingUtils.ScaleType val$scaleType;
        public final /* synthetic */ int val$width;

        @Override // java.lang.Runnable
        public void run() {
            ECLynxImageManager eCLynxImageManager;
            TemporaryDraweeHolder temporaryDraweeHolder;
            boolean z;
            TraceEvent.beginSection("ECLynxImageManager.ImageRequestJobScheduler");
            ECLynxImageManager eCLynxImageManager2 = ECLynxImageManager.this;
            float[] array = null;
            if (eCLynxImageManager2.mGenericDraweeHierarchy != null && !eCLynxImageManager2.mDeferInvalidation) {
                ECLynxImageManager.this.mGenericDraweeHierarchy.reset();
            } else {
                ECLynxImageManager eCLynxImageManager3 = ECLynxImageManager.this;
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(ECLynxImageManager.this.mContext.getResources());
                genericDraweeHierarchyBuilder.setRoundingParams(null);
                eCLynxImageManager3.mGenericDraweeHierarchy = genericDraweeHierarchyBuilder.build();
            }
            ECLynxImageManager eCLynxImageManager4 = ECLynxImageManager.this;
            ColorFilter colorFilter = eCLynxImageManager4.mColorFilter;
            if (colorFilter != null) {
                eCLynxImageManager4.mGenericDraweeHierarchy.setActualImageColorFilter(colorFilter);
            }
            ECLynxImageManager eCLynxImageManager5 = ECLynxImageManager.this;
            if (eCLynxImageManager5.mDraweeHolder == null || eCLynxImageManager5.mDeferInvalidation) {
                ECLynxImageManager eCLynxImageManager6 = ECLynxImageManager.this;
                DraweeHolder<GenericDraweeHierarchy> draweeHolder = eCLynxImageManager6.mDraweeHolder;
                if (draweeHolder != null) {
                    eCLynxImageManager6.mPreDraweeHolder = draweeHolder;
                }
                if (eCLynxImageManager6.mDeferInvalidation && (temporaryDraweeHolder = (eCLynxImageManager = ECLynxImageManager.this).mTemporaryDraweeHolder) != null) {
                    eCLynxImageManager.mPreTemporaryDraweeHolder = temporaryDraweeHolder;
                    eCLynxImageManager.mTemporaryDraweeHolder = null;
                }
                ECLynxImageManager eCLynxImageManager7 = ECLynxImageManager.this;
                eCLynxImageManager7.mDraweeHolder = DraweeHolder.create(eCLynxImageManager7.mGenericDraweeHierarchy, eCLynxImageManager7.mContext);
            }
            ECLynxImageManager.this.mDraweeControllerBuilder.reset();
            ImageRequest imageRequest = this.val$placeholderImageRequest;
            ECLynxImageManager.this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.4.1
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFailure(String str, Throwable th) {
                    ECLynxImageManager.this.handlerFailure(th);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    GenericDraweeHierarchy genericDraweeHierarchy;
                    System.currentTimeMillis();
                    ECLynxImageManager eCLynxImageManager8 = ECLynxImageManager.this;
                    if ((imageInfo instanceof CloseableStaticBitmap) && eCLynxImageManager8.mDraweeHolder.hasHierarchy() && (genericDraweeHierarchy = (GenericDraweeHierarchy) ECLynxImageManager.this.mDraweeHolder.getHierarchy()) != null) {
                        genericDraweeHierarchy.setFadeDuration(ECLynxImageManager.this.mFadeDurationMs);
                    }
                    if (ECLynxImageManager.this.mDeferInvalidation) {
                        ECLynxImageManager.sUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.4.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                ECLynxImageManager eCLynxImageManager9 = ECLynxImageManager.this;
                                DrawableReadyListener drawableReadyListener = eCLynxImageManager9.mDrawableReadyListener;
                                if (drawableReadyListener != null) {
                                    drawableReadyListener.onDrawableReady(eCLynxImageManager9.mDraweeHolder.getTopLevelDrawable());
                                }
                                DraweeHolder<GenericDraweeHierarchy> draweeHolder2 = ECLynxImageManager.this.mPreDraweeHolder;
                                if (draweeHolder2 != null) {
                                    draweeHolder2.onDetach();
                                    ECLynxImageManager.this.mPreDraweeHolder = null;
                                }
                                TemporaryDraweeHolder temporaryDraweeHolder2 = ECLynxImageManager.this.mPreTemporaryDraweeHolder;
                                if (temporaryDraweeHolder2 != null) {
                                    temporaryDraweeHolder2.onDetach();
                                    ECLynxImageManager.this.mPreTemporaryDraweeHolder = null;
                                }
                            }
                        });
                    }
                    ECLynxImageManager eCLynxImageManager9 = ECLynxImageManager.this;
                    eCLynxImageManager9.mImageDelegate.handleImageSuccessCallback(eCLynxImageManager9.mWidth, eCLynxImageManager9.mHeight, imageInfo, animatable, eCLynxImageManager9.mStartTimeStamp, true, eCLynxImageManager9.mImageOrigin, eCLynxImageManager9.mLoaderCallback);
                }
            };
            ECLynxImageManager eCLynxImageManager8 = ECLynxImageManager.this;
            AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = eCLynxImageManager8.mDraweeControllerBuilder;
            abstractDraweeControllerBuilder.setAutoPlayAnimations(eCLynxImageManager8.mAutoPlay);
            abstractDraweeControllerBuilder.setCallerContext(ECLynxImageManager.this.mCallerContext);
            abstractDraweeControllerBuilder.setControllerListener(ECLynxImageManager.this.mControllerListener);
            if (imageRequest != null) {
                z = true;
            } else {
                z = false;
            }
            abstractDraweeControllerBuilder.setRetainImageOnFailure(z);
            abstractDraweeControllerBuilder.setImageRequest(this.val$imageRequest);
            abstractDraweeControllerBuilder.setOldController(ECLynxImageManager.this.mDraweeHolder.getController());
            abstractDraweeControllerBuilder.setLowResImageRequest(imageRequest);
            ECLynxImageManager.this.mImageOriginListener = new ImageOriginListener() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.4.2
                @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                public void onImageLoaded(String str, int i, boolean z2) {
                    ECLynxImageManager.this.mImageOrigin = i;
                }
            };
            if (LynxLiteConfigs.LIZ()) {
                ECLynxImageManager eCLynxImageManager9 = ECLynxImageManager.this;
                AbstractDraweeControllerBuilder abstractDraweeControllerBuilder2 = eCLynxImageManager9.mDraweeControllerBuilder;
                if (abstractDraweeControllerBuilder2 instanceof PipelineDraweeControllerBuilder) {
                    ((PipelineDraweeControllerBuilder) abstractDraweeControllerBuilder2).setImageOriginListener(eCLynxImageManager9.mImageOriginListener);
                }
            }
            BorderRadius borderRadius = ECLynxImageManager.this.mBorderRadii;
            if (borderRadius != null) {
                borderRadius.updateSize(this.val$width, this.val$height);
                array = ECLynxImageManager.this.mBorderRadii.getArray();
            }
            ECLynxImageManager eCLynxImageManager10 = ECLynxImageManager.this;
            eCLynxImageManager10.hookSetControllerForEC(eCLynxImageManager10.mContext, this.val$width, this.val$height, this.val$paddingLeft, this.val$paddingTop, this.val$paddingRight, this.val$paddingBottom, array, this.val$scaleType, eCLynxImageManager10.mCallerContext, eCLynxImageManager10.mDraweeControllerBuilder);
            ECLynxImageManager eCLynxImageManager11 = ECLynxImageManager.this;
            eCLynxImageManager11.mDraweeHolder.setController(eCLynxImageManager11.mDraweeControllerBuilder.build());
            ECLynxImageManager.this.mDraweeControllerBuilder.reset();
            ECLynxImageManager eCLynxImageManager12 = ECLynxImageManager.this;
            if (!eCLynxImageManager12.mUseImagePostProcessor && eCLynxImageManager12.mDraweeHolder.hasHierarchy()) {
                ECLynxImageManager eCLynxImageManager13 = ECLynxImageManager.this;
                eCLynxImageManager13.mGenericDraweeHierarchy.setRoundingParams(eCLynxImageManager13.mRoundingParams);
                ((GenericDraweeHierarchy) ECLynxImageManager.this.mDraweeHolder.getHierarchy()).setActualImageScaleType(ImageResizeMode.getRealScaleType(ECLynxImageManager.this.mScaleType));
            }
            ECLynxImageManager eCLynxImageManager14 = ECLynxImageManager.this;
            if (eCLynxImageManager14.mIsUsedForBackgroundImage && eCLynxImageManager14.mDraweeHolder.hasHierarchy()) {
                ((GenericDraweeHierarchy) ECLynxImageManager.this.mDraweeHolder.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            }
            Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.4.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ECLynxImageManager eCLynxImageManager15;
                    DrawableReadyListener drawableReadyListener;
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    ImageRequest imageRequest2 = anonymousClass4.val$imageRequest;
                    ECLynxImageManager eCLynxImageManager16 = ECLynxImageManager.this;
                    if (imageRequest2 != eCLynxImageManager16.mCurImageRequest) {
                        return;
                    }
                    if (!eCLynxImageManager16.mDeferInvalidation && (drawableReadyListener = (eCLynxImageManager15 = ECLynxImageManager.this).mDrawableReadyListener) != null) {
                        drawableReadyListener.onDrawableReady(eCLynxImageManager15.mDraweeHolder.getTopLevelDrawable());
                    }
                    TraceEvent.beginSection("ECLynxImageManager.onAttach");
                    ECLynxImageManager.this.detachHolder();
                    ECLynxImageManager eCLynxImageManager17 = ECLynxImageManager.this;
                    if (eCLynxImageManager17.mIsAttached) {
                        eCLynxImageManager17.mDraweeHolder.onAttach();
                    }
                    TraceEvent.endSection("ECLynxImageManager.onAttach");
                }
            };
            if (ECLynxImageManager.this.mSyncAttach && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                runnable.run();
            } else {
                ECLynxImageManager.sUIHandler.post(runnable);
            }
            TraceEvent.endSection("ECLynxImageManager.ImageRequestJobScheduler");
        }

        public AnonymousClass4(ImageRequest imageRequest, ImageRequest imageRequest2, int i, int i2, int i3, int i4, int i5, int i6, ScalingUtils.ScaleType scaleType) {
            this.val$placeholderImageRequest = imageRequest;
            this.val$imageRequest = imageRequest2;
            this.val$width = i;
            this.val$height = i2;
            this.val$paddingLeft = i3;
            this.val$paddingTop = i4;
            this.val$paddingRight = i5;
            this.val$paddingBottom = i6;
            this.val$scaleType = scaleType;
        }
    }

    private boolean tryFetchImageFromCache() {
        CloseableReference<CloseableImage> closeableReference;
        int height;
        int width;
        if (this.mCacheKey != null && this.mMemoryCache != null && (closeableReference = Fresco.getImagePipeline().getBitmapMemoryCache().get(this.mCacheKey)) != null && closeableReference.get() != null) {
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

    public void setImageEvents(Map<String, EventsListener> map) {
        this.mImageDelegate.setImageEvents(map);
    }

    public void setImageRedirectListener(ImageAsyncRedirectListener imageAsyncRedirectListener) {
        this.mImageDelegate.setImageRedirectListener(imageAsyncRedirectListener);
    }

    public void setIsPixelated(boolean z) {
        this.isPixelated = z;
        this.mIsDirty = true;
    }

    public void setLoopCount(int i) {
        this.mImageDelegate.setLoopCount(i);
    }

    public void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
        this.mLynxBaseUI = lynxBaseUI;
        this.mImageDelegate.setLynxBaseUI(lynxBaseUI);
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
        this.mImageDelegate.reportImageEvent(getRawSrc(), 0, true, this.mImageOrigin, this.mStartTimeStamp, System.currentTimeMillis(), true);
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
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Android ECLynxImageManager loading image failed, The Fresco throw error msg is: ");
            sb2.append(message);
            LynxError lynxError = new LynxError(301, StringBuilderCache.release(sb2), "", "error");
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
        imageDelegate4.reportImageEvent(imageDelegate4.getRawSrc(), iCheckImageException, false, this.mImageOrigin, this.mStartTimeStamp, jCurrentTimeMillis, true);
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
        TraceEvent.beginSection("ECLynxImageManager.doAsyncFrescoImageRequest");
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
        LynxThreadPool.getImageRequestExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                LynxDraweeControllerBuilder lynxDraweeControllerBuilder = eCLynxImageManager.mLynxDraweeControllerBuilder;
                lynxDraweeControllerBuilder.setAutoPlayAnimations(eCLynxImageManager.mAutoPlay);
                lynxDraweeControllerBuilder.setCallerContext(ECLynxImageManager.this.mCallerContext);
                lynxDraweeControllerBuilder.setControllerListener(ECLynxImageManager.this.mControllerListener);
                boolean z2 = true;
                if (imageRequest2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                lynxDraweeControllerBuilder.setRetainImageOnFailure(z);
                lynxDraweeControllerBuilder.setImageRequest(imageRequest);
                lynxDraweeControllerBuilder.setOldController(ECLynxImageManager.this.mLynxDraweeHolder.getController());
                ECLynxImageManager eCLynxImageManager2 = ECLynxImageManager.this;
                if (!eCLynxImageManager2.mEnableAsyncCallback || eCLynxImageManager2.mDeferInvalidation) {
                    z2 = false;
                }
                lynxDraweeControllerBuilder.setEnableAsyncCallback(z2);
                lynxDraweeControllerBuilder.setLowResImageRequest(imageRequest2);
                if (LynxLiteConfigs.LIZ()) {
                    ECLynxImageManager eCLynxImageManager3 = ECLynxImageManager.this;
                    AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = eCLynxImageManager3.mDraweeControllerBuilder;
                    if (abstractDraweeControllerBuilder instanceof PipelineDraweeControllerBuilder) {
                        ((PipelineDraweeControllerBuilder) abstractDraweeControllerBuilder).setImageOriginListener(eCLynxImageManager3.mImageOriginListener);
                    }
                }
                ECLynxImageManager eCLynxImageManager4 = ECLynxImageManager.this;
                eCLynxImageManager4.hookSetControllerForEC(eCLynxImageManager4.mContext, eCLynxImageManager4.mCallerContext, eCLynxImageManager4.mLynxDraweeControllerBuilder);
                ECLynxImageManager eCLynxImageManager5 = ECLynxImageManager.this;
                eCLynxImageManager5.mLynxDraweeHolder.setController(eCLynxImageManager5.mLynxDraweeControllerBuilder.build());
                ECLynxImageManager.this.mLynxDraweeControllerBuilder.reset();
            }
        });
        TraceEvent.endSection("ECLynxImageManager.doAsyncFrescoImageRequest");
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

    public void updateRedirectCheckResult(String str, String str2, boolean z, boolean z2) {
        this.mImageDelegate.updateRedirectCheckResult(str, str2, z, z2);
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        this.mPaddingLeft = i;
        this.mPaddingRight = i3;
        this.mPaddingTop = i2;
        this.mPaddingBottom = i4;
    }

    public ECLynxImageManager(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, final Object obj, DrawableReadyListener drawableReadyListener) {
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
            if (!this.mLynxContext.isEnableAsyncRequestImage() && !this.mEnableAsyncCallback && !this.mLynxContext.isForceImageAsyncRequest()) {
                z = false;
            } else {
                z = true;
            }
            this.mEnableAsyncRequestImage = z;
        }
        this.mUseImagePostProcessor = !LynxEnv.inst().disableImagePostProcessor();
        ImageDelegate imageDelegate = new ImageDelegate(context, new ImageDelegate.ImageResourceOperation() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager.1
            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void clear() {
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public boolean isUseImagePostProcessor() {
                return ECLynxImageManager.this.mUseImagePostProcessor;
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void markDirty() {
                ECLynxImageManager.this.setDirty(true);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onSourceSet() {
                CloseableReference<?> closeableReference = ECLynxImageManager.this.mRef;
                if (closeableReference != null) {
                    closeableReference.close();
                    ECLynxImageManager.this.mRef = null;
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void maybeUpdateView() {
                ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                eCLynxImageManager.maybeUpdateView(eCLynxImageManager.mWidth, eCLynxImageManager.mHeight, eCLynxImageManager.mPaddingLeft, eCLynxImageManager.mPaddingTop, eCLynxImageManager.mPaddingRight, eCLynxImageManager.mPaddingBottom);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void fetchFrescoResource() {
                ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                if (eCLynxImageManager.mEnableAsyncRequestImage) {
                    eCLynxImageManager.tryFetchImageFromFrescoAsync(eCLynxImageManager.mWidth, eCLynxImageManager.mHeight, eCLynxImageManager.mPaddingLeft, eCLynxImageManager.mPaddingTop, eCLynxImageManager.mPaddingRight, eCLynxImageManager.mPaddingBottom);
                } else {
                    eCLynxImageManager.tryFetchImageFromFresco(eCLynxImageManager.mWidth, eCLynxImageManager.mHeight, eCLynxImageManager.mPaddingLeft, eCLynxImageManager.mPaddingTop, eCLynxImageManager.mPaddingRight, eCLynxImageManager.mPaddingBottom);
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
                return ECLynxImageManager.this.createImageRequestBuilder(uri);
            }

            @Override // com.lynx.tasm.ui.image.ImageDelegate.ImageResourceOperation
            public void onLocalCacheGet(CloseableReference<?> closeableReference) {
                CloseableReference<?> closeableReference2;
                Bitmap underlyingBitmap;
                CloseableReference<?> closeableReference3 = ECLynxImageManager.this.mRef;
                if (closeableReference3 != null) {
                    closeableReference3.close();
                    ECLynxImageManager.this.mRef = null;
                }
                ECLynxImageManager.this.mRef = closeableReference.m680clone();
                ECLynxImageManager eCLynxImageManager = ECLynxImageManager.this;
                if (eCLynxImageManager.mLoaderCallback != null && (closeableReference2 = eCLynxImageManager.mRef) != null) {
                    Object obj2 = closeableReference2.get();
                    if (obj2 instanceof CloseableBitmap) {
                        underlyingBitmap = ((CloseableBitmap) obj2).getUnderlyingBitmap();
                    } else {
                        if (obj2 instanceof Bitmap) {
                            underlyingBitmap = (Bitmap) obj2;
                        }
                        LLog.e("ECLynxImageManager", "onLocalCacheGet error bitmap is null or recycled");
                    }
                    if (underlyingBitmap != null && !underlyingBitmap.isRecycled()) {
                        ECLynxImageManager.this.mLoaderCallback.onImageLoadSuccess(underlyingBitmap.getWidth(), underlyingBitmap.getHeight());
                    } else {
                        LLog.e("ECLynxImageManager", "onLocalCacheGet error bitmap is null or recycled");
                    }
                }
                ECLynxImageManager eCLynxImageManager2 = ECLynxImageManager.this;
                eCLynxImageManager2.mDrawableReadyListener.onCloseableRefReady(eCLynxImageManager2.mRef);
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
                if (ImageExtensionsKt.LIZJ(ECLynxImageManager.this.getSrc(), str, str2)) {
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

    public ECLynxImageManager(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, DrawableReadyListener drawableReadyListener, boolean z) {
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
        TraceEvent.beginSection("ECLynxImageManager.maybeUpdateView");
        if (this.mImageDelegate.isUseLocalCache()) {
            if (this.mImageDelegate.enableGenericFetcher()) {
                if (this.mImageDelegate.tryFetchImageFromMediaFetcher(i, i2, true)) {
                    TraceEvent.endSection("ECLynxImageManager.maybeUpdateView");
                    return;
                }
            } else {
                this.mImageDelegate.tryFetchImageFromLocalCache(i, i2, true);
            }
        }
        this.mImageOrigin = -1;
        if (this.mImageDelegate.isUseLocalCache() && (((closeableReference = this.mRef) != null && closeableReference.isValid() && this.mRef.get() != null) || this.mImageDelegate.isAwaitLocalCache())) {
            TraceEvent.endSection("ECLynxImageManager.maybeUpdateView");
            return;
        }
        if (this.mEnableAsyncRequestImage) {
            tryFetchImageFromFrescoAsync(i, i2, i3, i4, i5, i6);
        } else {
            tryFetchImageFromFresco(i, i2, i3, i4, i5, i6);
        }
        TraceEvent.endSection("ECLynxImageManager.maybeUpdateView");
    }

    public void tryFetchImageFromFresco(int i, int i2, int i3, int i4, int i5, int i6) {
        float[] array;
        TraceEvent.beginSection("ECLynxImageManager.tryFetchImageFromFresco");
        new WeakReference(this);
        ScalingUtils.ScaleType scaleType = this.mScaleType;
        BorderRadius borderRadius = this.mBorderRadii;
        if (borderRadius != null) {
            borderRadius.updateSize(i, i2);
            array = this.mBorderRadii.getArray();
        } else {
            array = null;
        }
        updatePostProcessorValue(i3, i4, i5, i6, array, scaleType);
        ImageRequest imageRequestCreateImageRequest = createImageRequest(this.mImageDelegate.getImageSource(), i, i2, i3, i4, i5, i6, array, scaleType);
        this.mCurImageRequest = imageRequestCreateImageRequest;
        this.mStartTimeStamp = System.currentTimeMillis();
        if (this.mUseImagePostProcessor) {
            if (tryFetchImageFromPostProcessorCache(imageRequestCreateImageRequest)) {
                TraceEvent.endSection("ECLynxImageManager.tryFetchImageFromFresco");
                return;
            }
            this.mRoundingParams = null;
        } else if (array != null && array.length == 8) {
            this.mRoundingParams = RoundingParams.fromCornersRadii(array);
        }
        this.mImageDelegate.getRawSrc();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(createImageRequest(this.mImageDelegate.getImagePlaceholder(), i, i2, i3, i4, i5, i6, array, scaleType), imageRequestCreateImageRequest, i, i2, i3, i4, i5, i6, scaleType);
        if (this.mSyncAttach && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            anonymousClass4.run();
        } else {
            sUIHandler.post(anonymousClass4);
        }
        this.mIsDirty = false;
        this.mImageDelegate.setLastWidth(i);
        this.mImageDelegate.setLastHeight(i2);
        TraceEvent.endSection("ECLynxImageManager.tryFetchImageFromFresco");
    }

    public void tryFetchImageFromFrescoAsync(int i, int i2, int i3, int i4, int i5, int i6) {
        float[] array;
        TraceEvent.beginSection("ECLynxImageManager.tryFetchImageFromFrescoAsync");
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
            TraceEvent.endSection("ECLynxImageManager.tryFetchImageFromFrescoAsync");
            return;
        }
        doAsyncFrescoImageRequest(imageRequestCreateImageRequest, createImageRequest(this.mImageDelegate.getImagePlaceholder(), i, i2, i3, i4, i5, i6, array, scaleType));
        this.mIsDirty = false;
        this.mImageDelegate.setLastWidth(i);
        this.mImageDelegate.setLastHeight(i2);
        TraceEvent.endSection("ECLynxImageManager.tryFetchImageFromFrescoAsync");
    }

    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        return this.mImageDelegate.createImageRequest(C1886270z4o.LIZJ(this.mContext, imageSource, this.ecCallerContext), i, i2, i3, i4, i5, i6, fArr, scaleType);
    }

    public void hookSetControllerForEC(Context context, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType, Object obj, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder) {
        ImageRequest imageRequest;
        ECImageLoadConfig value;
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
            String strLIZLLL = C1886270z4o.LIZLLL(context, i, i2, string, c1886380z4z, value);
            if (strLIZLLL != null && !strLIZLLL.isEmpty()) {
                ImageRequest[] imageRequestArr = {createImageRequest(new ImageSource(context, strLIZLLL), i, i2, i3, i4, i5, i6, fArr, scaleType), imageRequest};
                abstractDraweeControllerBuilder.setImageRequest(null);
                abstractDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
            }
            C1886270z4o.LIZ(c1886380z4z);
        }
    }
}
