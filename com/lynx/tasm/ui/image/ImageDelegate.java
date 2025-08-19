package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher;
import com.lynx.tasm.resourceprovider.media.OptionalBool;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor;
import com.lynx.tasm.ui.image.fresco.LoopCountModifyingBackend;
import com.lynx.tasm.ui.image.fresco.LynxIterativeBoxBlurPostProcessor;
import com.lynx.tasm.ui.image.fresco.LynxNetworkImageRequest;
import com.lynx.tasm.ui.image.helper.BitmapUtil;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.ui.image.helper.FrescoEventHelper;
import com.lynx.tasm.ui.image.helper.ImageResizeUtils;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ImageDelegate {
    public static final Bitmap.Config DEFAULT_BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    public static ConcurrentHashMap<String, FrescoImageView.ImageSize> sUrlImageSizeMap = new ConcurrentHashMap<>();
    public boolean enableResourceHint;
    public boolean mAutoSize;
    public ShadowNode mAutoSizeShadowNode;
    public boolean mAwaitLocalCache;
    public String mCacheChoice;
    public String mCapInsets;
    public String mCapInsetsScale;
    public final Context mContext;
    public boolean mEnableAllLoopEvent;
    public boolean mEnableAsyncRedirect;
    public boolean mEnableAsyncRedirectOnCreate;
    public boolean mEnableCheckLocalImage;
    public boolean mEnableCurrentLoopEvent;
    public boolean mEnableCustomGifDecoder;
    public boolean mEnableGenericFetcher;
    public boolean mEnableImageEventReport;
    public boolean mEnableOnLoad;
    public boolean mEnableSmallDiskCache;
    public boolean mEnableStartPlayEvent;
    public boolean mFirstRequest;
    public ReadableMap mHeaders;
    public GenericDraweeHierarchy mHierarchy;
    public int mImageHeight;
    public ImageSource mImagePlaceholder;
    public ImageAsyncRedirectListener mImageRedirectListener;
    public final ImageResourceOperation mImageResourceOperation;
    public ImageSource mImageSource;
    public int mImageWidth;
    public boolean mIsUsedForBackgroundImage;
    public IterativeBoxBlurPostProcessor mIterativeBoxBlurPostProcessor;
    public int mLastHeight;
    public int mLastWidth;
    public LynxBaseUI mLynxBaseUI;
    public final LynxContext mLynxContext;
    public ILynxImageService mLynxImageService;
    public boolean mNeedExtraLoadInfo;
    public boolean mNeedRetryAutoSize;
    public OptionalBool mPlaceHolderRedirectCheckResult;
    public boolean mProgressiveRenderingEnabled;
    public String mRawSrc;
    public String mRequestPriority;
    public LynxMediaResourceFetcher mResourceFetcher;
    public int mRetryCount;
    public boolean mSimpleCacheKey;
    public OptionalBool mSrcRedirectCheckResult;
    public boolean mUseLocalCache;
    public Bitmap.Config mBitmapConfig = DEFAULT_BITMAP_CONFIG;
    public ImageResizeMethod mResizeMethod = ImageResizeMethod.RESIZE;
    public Map<String, String> mCustomParams = new HashMap();
    public boolean mEnableAsyncRequestImage = false;
    public int mLoopCount = 0;
    public final String EVENT_START_PLAY = "startplay";
    public final String EVENT_CURRENT_LOOP_COMPLETE = "currentloopcomplete";
    public final String EVENT_ALL_LOOP_COMPLETE = "finalloopcomplete";
    public boolean mEnableImageSR = false;
    public boolean mEnablePreViewHash = false;
    public boolean mEnableBlurHash = false;
    public int mHashWidth = 0;
    public int mHashHeight = 0;
    public int mHashRadius = 0;
    public String mHashString = null;
    public String mMetaData = null;
    public int mIterations = 1;
    public final AnimationListener mAnimationListener = new BaseAnimationListener() { // from class: com.lynx.tasm.ui.image.ImageDelegate.1
        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
        public void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
            ImageDelegate imageDelegate = ImageDelegate.this;
            if (imageDelegate.mEnableStartPlayEvent) {
                imageDelegate.sendCustomEvent("startplay");
            }
        }

        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
        public void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
            if (ImageDelegate.this.mEnableCurrentLoopEvent && animatedDrawable2.isRunning()) {
                ImageDelegate.this.sendCustomEvent("currentloopcomplete");
            }
        }

        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
        public void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
            if (ImageDelegate.this.mEnableAllLoopEvent && animatedDrawable2.isRunning()) {
                ImageDelegate.this.sendCustomEvent("currentloopcomplete");
                ImageDelegate.this.sendCustomEvent("finalloopcomplete");
            }
        }
    };

    public interface ImageResourceOperation {
        void clear();

        ImageRequestBuilder createImageRequestBuilder(Uri uri);

        void fetchFrescoResource();

        boolean isUseImagePostProcessor();

        void markDirty();

        void maybeUpdateView();

        void onLocalCacheGet(CloseableReference<?> closeableReference);

        void onPostprocessorPreparing(List<Postprocessor> list);

        void onSourceSet();
    }

    public boolean enableGenericFetcher() {
        return this.mEnableGenericFetcher;
    }

    public Bitmap.Config getBitmapConfig() {
        return this.mBitmapConfig;
    }

    public String getCapInsets() {
        return this.mCapInsets;
    }

    public String getCapInsetsScale() {
        return this.mCapInsetsScale;
    }

    public boolean getEnableImageSR() {
        return this.mEnableImageSR;
    }

    public ImageSource getImagePlaceholder() {
        return this.mImagePlaceholder;
    }

    public ImageSource getImageSource() {
        return this.mImageSource;
    }

    public IterativeBoxBlurPostProcessor getIterativeBoxBlurPostProcessor() {
        return this.mIterativeBoxBlurPostProcessor;
    }

    public int getLoopCount() {
        return this.mLoopCount;
    }

    public String getRawSrc() {
        return this.mRawSrc;
    }

    public ImageResizeMethod getResizeMethod() {
        return this.mResizeMethod;
    }

    public boolean isAutoSize() {
        return this.mAutoSize;
    }

    public boolean isAwaitLocalCache() {
        return this.mAwaitLocalCache;
    }

    public boolean isUseLocalCache() {
        return this.mUseLocalCache;
    }

    public boolean setEnableResourceHint() {
        return this.enableResourceHint;
    }

    public void onDetach() {
        this.mImageWidth = 0;
        this.mImageHeight = 0;
    }

    public boolean isNeedAutoSize() {
        if (this.mAutoSize && this.mImageWidth == 0 && this.mImageHeight == 0) {
            return true;
        }
        return false;
    }

    private boolean needRedirectAsync() {
        if (this.mFirstRequest) {
            this.mFirstRequest = false;
            if (this.mEnableAsyncRedirectOnCreate && !UIThreadUtils.isOnUiThread()) {
                return false;
            }
        }
        return this.mEnableAsyncRedirect;
    }

    public void onNodeReady() {
        if (this.mNeedRetryAutoSize) {
            this.mNeedRetryAutoSize = false;
            if (isAutoSize()) {
                justSizeIfNeeded();
            }
        }
    }

    private boolean isSupportPostProcess() {
        ImageSource imageSource = this.mImageSource;
        if (imageSource == null) {
            return false;
        }
        String lowerCase = imageSource.getUri().toString().toLowerCase();
        if (lowerCase.endsWith(".gif") || lowerCase.endsWith(".apng")) {
            return false;
        }
        return true;
    }

    public void retryWhenNoLocalCache() {
        Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.ImageDelegate.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ImageDelegate imageDelegate = ImageDelegate.this;
                if (imageDelegate.mAwaitLocalCache) {
                    imageDelegate.mAwaitLocalCache = false;
                    imageDelegate.mImageResourceOperation.fetchFrescoResource();
                }
            }
        };
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImageDelegate_retryWhenNoLocalCache_handler");
        transmitHandler.post(runnable);
    }

    public void justSizeIfNeeded() {
        LynxBaseUI lynxBaseUI = this.mLynxBaseUI;
        if (lynxBaseUI != null && this.mImageWidth != 0 && this.mImageHeight != 0) {
            if (this.mAutoSizeShadowNode == null) {
                this.mAutoSizeShadowNode = lynxBaseUI.getLynxContext().findShadowNodeBySign(this.mLynxBaseUI.getSign());
            }
            ShadowNode shadowNode = this.mAutoSizeShadowNode;
            if (!(shadowNode instanceof AutoSizeImage)) {
                this.mNeedRetryAutoSize = true;
            } else {
                ((AutoSizeImage) shadowNode).justSizeIfNeeded(this.mAutoSize, this.mImageWidth, this.mImageHeight, this.mLynxBaseUI.getWidth(), this.mLynxBaseUI.getHeight());
            }
        }
    }

    public void setAwaitLocalCache(boolean z) {
        this.mAwaitLocalCache = z;
    }

    public void setEnableAsyncRedirect(boolean z) {
        this.mEnableAsyncRedirect = z;
    }

    public void setEnableAsyncRequestImage(boolean z) {
        this.mEnableAsyncRequestImage = z;
    }

    public void setEnableCustomGifDecoder(boolean z) {
        this.mEnableCustomGifDecoder = z;
    }

    public void setExtraLoadInfo(boolean z) {
        this.mNeedExtraLoadInfo = z;
    }

    public void setHeaders(ReadableMap readableMap) {
        this.mHeaders = readableMap;
    }

    public void setHierarchy(GenericDraweeHierarchy genericDraweeHierarchy) {
        this.mHierarchy = genericDraweeHierarchy;
    }

    public void setImageCacheChoice(String str) {
        this.mCacheChoice = str;
    }

    public void setImageHeight(int i) {
        this.mImageHeight = i;
    }

    public void setImageRedirectListener(ImageAsyncRedirectListener imageAsyncRedirectListener) {
        this.mImageRedirectListener = imageAsyncRedirectListener;
    }

    public void setImageRequestPriority(String str) {
        this.mRequestPriority = str;
    }

    public void setImageWidth(int i) {
        this.mImageWidth = i;
    }

    public void setIsUsedForBackgroundImage(boolean z) {
        this.mIsUsedForBackgroundImage = z;
    }

    public void setLastHeight(int i) {
        this.mLastHeight = i;
    }

    public void setLastWidth(int i) {
        this.mLastWidth = i;
    }

    public void setLoopCount(int i) {
        this.mLoopCount = i;
    }

    public void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
        this.mLynxBaseUI = lynxBaseUI;
    }

    public void setProgressiveRenderingEnabled(boolean z) {
        this.mProgressiveRenderingEnabled = z;
    }

    public void setSimpleCacheKey(boolean z) {
        this.mSimpleCacheKey = z;
    }

    public void setUseLocalCache(boolean z) {
        this.mUseLocalCache = z;
    }

    public void setBitmapConfig(Bitmap.Config config) {
        this.mBitmapConfig = config;
        this.mImageResourceOperation.markDirty();
    }

    public void setCapInsets(String str) {
        this.mCapInsets = str;
        this.mImageResourceOperation.markDirty();
    }

    public void setCapInsetsScale(String str) {
        this.mCapInsetsScale = str;
        this.mImageResourceOperation.markDirty();
    }

    public void setEnableImageSR(boolean z) {
        this.mEnableImageSR = z;
        this.mBitmapConfig = Bitmap.Config.ARGB_8888;
    }

    public void setEnableResourceHint(boolean z) {
        this.enableResourceHint = z;
    }

    public void setPlaceholder(String str) {
        setPlaceholder(str, true);
    }

    public void setResizeMethod(ImageResizeMethod imageResizeMethod) {
        this.mResizeMethod = imageResizeMethod;
        this.mImageResourceOperation.markDirty();
    }

    public void setSrc(String str) {
        setSrc(str, true);
    }

    public void setSrcSkippingRedirection(String str) {
        setSrc(str, false);
    }

    private void warnImageSource(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Warning: Image source \"");
        sb.append(str);
        sb.append("\" doesn't exist");
        LLog.w("Lynx", StringBuilderCache.release(sb));
    }

    public OptionalBool convertToOptionalBool(int i) {
        if (i == -1) {
            return OptionalBool.UNDEFINED;
        }
        if (i == 1) {
            return OptionalBool.TRUE;
        }
        if (i == 0) {
            return OptionalBool.FALSE;
        }
        return OptionalBool.UNDEFINED;
    }

    public void sendCustomEvent(String str) {
        LynxBaseUI lynxBaseUI;
        if (this.mLynxContext != null && (lynxBaseUI = this.mLynxBaseUI) != null) {
            this.mLynxContext.getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxBaseUI.getSign(), str));
        }
    }

    public void setAutoSize(boolean z) {
        this.mAutoSize = z;
        if (!z || (this.mImageHeight != 0 && this.mImageWidth != 0)) {
            justSizeIfNeeded();
        }
        this.mImageResourceOperation.markDirty();
    }

    public void setBlurRadius(int i) {
        if (i == 0) {
            this.mIterativeBoxBlurPostProcessor = null;
        } else {
            this.mIterativeBoxBlurPostProcessor = new LynxIterativeBoxBlurPostProcessor(i, this.mLynxContext);
        }
        this.mImageResourceOperation.markDirty();
    }

    public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
        ImageRequestBuilder imageRequestBuilder = ImageUtils.getImageRequestBuilder(uri, this.mBitmapConfig, this.mEnableCustomGifDecoder);
        if (!this.mCustomParams.isEmpty()) {
            ByteDanceFrescoUtils.setCustomParam(imageRequestBuilder, this.mCustomParams);
        } else {
            LynxContext lynxContext = this.mLynxContext;
            if (lynxContext != null && lynxContext.getImageCustomParam() != null) {
                ByteDanceFrescoUtils.setCustomParam(imageRequestBuilder, this.mLynxContext.getImageCustomParam());
                return imageRequestBuilder;
            }
        }
        return imageRequestBuilder;
    }

    public void handlerAnim(Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            if (!this.mEnableAllLoopEvent && !this.mEnableStartPlayEvent && !this.mEnableCurrentLoopEvent) {
                animatedDrawable2.setAnimationListener(null);
            } else {
                animatedDrawable2.setAnimationListener(this.mAnimationListener);
            }
            animatedDrawable2.setAnimationBackend(new LoopCountModifyingBackend(animatedDrawable2.getAnimationBackend(), getLoopCount()));
            ByteDanceFrescoUtils.fixSlowBug(animatedDrawable2);
        }
    }

    public boolean retryWithRawSrc(String str) {
        if (str != null && str.equals(this.mRawSrc) && str.startsWith("http")) {
            int i = this.mRetryCount;
            this.mRetryCount = i - 1;
            if (i > 0) {
                setSrcInternal(str);
                this.mImageResourceOperation.markDirty();
                this.mImageResourceOperation.maybeUpdateView();
                return true;
            }
            return false;
        }
        return false;
    }

    public void setImageCustomParams(ReadableMap readableMap) {
        if (!this.mCustomParams.isEmpty()) {
            this.mCustomParams.clear();
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                this.mCustomParams.put(strNextKey, readableMap.getString(strNextKey, ""));
            }
        }
    }

    public void setImageEvents(Map<String, EventsListener> map) {
        this.mEnableStartPlayEvent = false;
        this.mEnableCurrentLoopEvent = false;
        this.mEnableAllLoopEvent = false;
        if (map.containsKey("startplay")) {
            this.mEnableStartPlayEvent = true;
        }
        if (map.containsKey("currentloopcomplete")) {
            this.mEnableCurrentLoopEvent = true;
        }
        if (map.containsKey("finalloopcomplete")) {
            this.mEnableAllLoopEvent = true;
        }
        if (map.containsKey(TrackLoadSettingsAtom.TYPE)) {
            this.mEnableOnLoad = true;
        }
    }

    public void setPlaceholderInternal(String str) {
        ImageSource imageSource = this.mImagePlaceholder;
        if (imageSource != null && imageSource.getSource().equals(str)) {
            return;
        }
        this.mImagePlaceholder = null;
        if (str != null && !str.isEmpty()) {
            ImageSource imageSource2 = new ImageSource(this.mContext, str);
            this.mImagePlaceholder = imageSource2;
            if (Uri.EMPTY.equals(imageSource2.getUri())) {
                warnImageSource(str);
            }
        }
        this.mImageResourceOperation.markDirty();
    }

    public void setSrcInternal(String str) {
        ImageSource imageSource = this.mImageSource;
        if (imageSource != null && imageSource.getSource().equals(str)) {
            return;
        }
        this.mImageSource = null;
        if (str != null && !str.isEmpty()) {
            ImageSource imageSource2 = new ImageSource(this.mContext, str);
            this.mImageSource = imageSource2;
            if (Uri.EMPTY.equals(imageSource2.getUri())) {
                warnImageSource(str);
            }
        } else {
            this.mImageResourceOperation.clear();
        }
        this.mImageWidth = 0;
        this.mImageHeight = 0;
        this.mImageResourceOperation.onSourceSet();
        this.mImageResourceOperation.markDirty();
    }

    public void setImagePlaceHolderHashConfig(ReadableMap readableMap) {
        if (readableMap != null) {
            String string = readableMap.getString("type");
            if ("preview".equalsIgnoreCase(string)) {
                this.mEnablePreViewHash = true;
            } else if ("blur".equalsIgnoreCase(string)) {
                this.mEnableBlurHash = true;
            } else {
                this.mEnablePreViewHash = false;
                this.mEnableBlurHash = false;
            }
            if (this.mEnablePreViewHash || this.mEnableBlurHash) {
                this.mHashWidth = Math.round(UnitUtils.toPxWithDisplayMetrics(readableMap.getString("width"), this.mLynxContext.getUIBody().getFontSize(), this.mLynxBaseUI.getFontSize(), this.mLynxContext.getUIBody().getWidth(), this.mLynxContext.getUIBody().getHeight(), this.mLynxContext.getScreenMetrics()));
                this.mHashHeight = Math.round(UnitUtils.toPxWithDisplayMetrics(readableMap.getString("height"), this.mLynxContext.getUIBody().getFontSize(), this.mLynxBaseUI.getFontSize(), this.mLynxContext.getUIBody().getWidth(), this.mLynxContext.getUIBody().getHeight(), this.mLynxContext.getScreenMetrics()));
                this.mHashRadius = Math.round(UnitUtils.toPxWithDisplayMetrics(readableMap.getString("radius"), this.mLynxContext.getUIBody().getFontSize(), this.mLynxBaseUI.getFontSize(), this.mLynxContext.getUIBody().getWidth(), this.mLynxContext.getUIBody().getHeight(), this.mLynxContext.getScreenMetrics()));
                this.mHashString = readableMap.getString("hash");
                this.mMetaData = readableMap.getString("metaData");
                this.mIterations = readableMap.getInt("iterations", 1);
            }
        }
    }

    private void setSrc(String str, boolean z) {
        if (z) {
            setRedirectImageSource(str, null);
        } else {
            this.mRawSrc = str;
            setSrcInternal(str);
        }
    }

    public int bitmapMemorySize(int i, int i2) {
        Bitmap.Config config = this.mBitmapConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return BitmapUtil.getSizeInByteForBitmap(i, i2, config);
    }

    public void setPlaceholder(String str, boolean z) {
        if (z) {
            setRedirectImageSource(null, str);
        } else {
            setPlaceholderInternal(str);
        }
    }

    /* loaded from: classes30.dex */
    public static class RoundedCornerPostprocessor extends BaseRoundedCornerPostprocessor {
        public final String mUrl;

        @Override // com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor, com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
        public CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
            if (!ImageDelegate.sUrlImageSizeMap.containsKey(this.mUrl)) {
                ImageDelegate.sUrlImageSizeMap.put(this.mUrl, new FrescoImageView.ImageSize(bitmap.getWidth(), bitmap.getHeight()));
            }
            return super.process(bitmap, platformBitmapFactory);
        }

        public RoundedCornerPostprocessor(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType, String str2, String str3, Bitmap.Config config, boolean z) {
            super(str, i, i2, i3, i4, i5, i6, fArr, scaleType, str2, str3, config, z);
            this.mUrl = str;
        }
    }

    public String fetchImageRedirectPath(String str, LynxContext lynxContext) {
        if (!this.mEnableGenericFetcher) {
            if (this.mEnableAsyncRedirect) {
                return ImageUrlRedirectUtils.asyncRedirectUrl(lynxContext, str);
            }
            return ImageUrlRedirectUtils.redirectUrl(lynxContext, str);
        }
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            map.put("url", str);
            TraceEvent.beginSection("MediaFetcher.shouldRedirectImageUrl", map);
        }
        String strShouldRedirectUrl = this.mResourceFetcher.shouldRedirectUrl(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeImage));
        if (!TraceEvent.isTracingStarted()) {
            return strShouldRedirectUrl;
        }
        TraceEvent.endSection("MediaFetcher.shouldRedirectImageUrl");
        return strShouldRedirectUrl;
    }

    public void setRedirectImageSource(final String str, final String str2) {
        final boolean z;
        final boolean z2;
        if (str != null) {
            this.mRawSrc = str;
            if (this.mEnableCheckLocalImage) {
                OptionalBool optionalBool = this.mSrcRedirectCheckResult;
                if (optionalBool == OptionalBool.FALSE) {
                    setSrcInternal(str);
                    z = false;
                } else if (optionalBool == OptionalBool.TRUE || optionalBool == OptionalBool.UNDEFINED) {
                    this.mRetryCount = 1;
                }
            }
            z = true;
        } else {
            z = false;
        }
        if (str2 != null) {
            if (this.mEnableCheckLocalImage && this.mPlaceHolderRedirectCheckResult == OptionalBool.FALSE) {
                setPlaceholderInternal(str2);
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return;
        }
        final LynxContext lynxContext = ContextUtils.toLynxContext(this.mContext);
        if (needRedirectAsync()) {
            LynxContext lynxContext2 = this.mLynxContext;
            if (lynxContext2 != null) {
                LynxFeatureCounter.count(71, lynxContext2.getInstanceId());
            }
            LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.ImageDelegate.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    final String strFetchImageRedirectPath = str;
                    final String strFetchImageRedirectPath2 = str2;
                    try {
                        if (z) {
                            strFetchImageRedirectPath = ImageDelegate.this.fetchImageRedirectPath(strFetchImageRedirectPath, lynxContext);
                        }
                        if (z2) {
                            strFetchImageRedirectPath2 = ImageDelegate.this.fetchImageRedirectPath(str2, lynxContext);
                        }
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("async redirect url failed, placeholder: ");
                        sb.append(str2);
                        sb.append(", url:");
                        sb.append(str);
                        sb.append(", msg:");
                        sb.append(th.getMessage());
                        LLog.e("Lynx-Image", StringBuilderCache.release(sb));
                        strFetchImageRedirectPath = str;
                        strFetchImageRedirectPath2 = str2;
                    }
                    UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.ui.image.ImageDelegate.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            if (z) {
                                if (TextUtils.equals(str, ImageDelegate.this.mRawSrc)) {
                                    ImageDelegate.this.setSrcInternal(strFetchImageRedirectPath);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("image redirect check failed curUrl = ");
                                    sb2.append(ImageDelegate.this.mRawSrc);
                                    sb2.append(" preUrl = ");
                                    sb2.append(str);
                                    LLog.w("Lynx-Image", StringBuilderCache.release(sb2));
                                }
                            }
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            if (z2) {
                                ImageDelegate.this.setPlaceholderInternal(strFetchImageRedirectPath2);
                            }
                            ImageAsyncRedirectListener imageAsyncRedirectListener = ImageDelegate.this.mImageRedirectListener;
                            if (imageAsyncRedirectListener != null) {
                                imageAsyncRedirectListener.onAsyncRedirectFinish();
                            }
                        }
                    });
                }
            });
            return;
        }
        if (z) {
            setSrcInternal(fetchImageRedirectPath(str, lynxContext));
        }
        if (!z2) {
            return;
        }
        setPlaceholderInternal(fetchImageRedirectPath(str2, lynxContext));
    }

    public ImageDelegate(Context context, ImageResourceOperation imageResourceOperation) {
        boolean z;
        this.mEnableSmallDiskCache = false;
        this.mEnableImageEventReport = false;
        this.mEnableCheckLocalImage = false;
        this.mEnableGenericFetcher = false;
        this.mResourceFetcher = null;
        this.mEnableAsyncRedirect = false;
        this.mFirstRequest = false;
        this.mEnableAsyncRedirectOnCreate = false;
        OptionalBool optionalBool = OptionalBool.UNDEFINED;
        this.mSrcRedirectCheckResult = optionalBool;
        this.mPlaceHolderRedirectCheckResult = optionalBool;
        this.mContext = context;
        this.mImageResourceOperation = imageResourceOperation;
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        this.mLynxContext = lynxContext;
        this.mFirstRequest = true;
        this.mLynxImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class);
        if (lynxContext != null) {
            this.enableResourceHint = lynxContext.getEnableImageResourceHint();
            this.mUseLocalCache = lynxContext.getEnableImageResourceHint();
            this.mEnableCheckLocalImage = lynxContext.isEnableCheckLocalImage();
            this.mEnableSmallDiskCache = lynxContext.getEnableImageSmallDiskCache();
            this.mEnableImageEventReport = LynxEnv.inst().enableImageEventReport();
            LynxMediaResourceFetcher mediaResourceFetcher = lynxContext.getMediaResourceFetcher();
            this.mResourceFetcher = mediaResourceFetcher;
            if (mediaResourceFetcher != null) {
                z = true;
            } else {
                z = false;
            }
            this.mEnableGenericFetcher = z;
            this.mEnableAsyncRedirect = (LynxEnv.inst().enableImageAsyncRedirect() && (this.mEnableGenericFetcher || lynxContext.getAsyncImageInterceptor() != null)) || lynxContext.isAsyncRedirect();
        }
        this.mEnableAsyncRedirectOnCreate = LynxEnv.inst().enableImageAsyncRedirectOnCreate();
    }

    public void tryFetchImageFromLocalCache(final int i, final int i2, boolean z) {
        ImageSource imageSource = this.mImageSource;
        if (imageSource != null && imageSource.getSource() != null && this.mUseLocalCache && this.mContext != null) {
            TraceEvent.beginSection("ImageDelegate.tryFetchImageFromLocalCache");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String source = this.mImageSource.getSource();
            ImageUrlRedirectUtils.loadImage(this.mContext, null, source, i, i2, null, new ImageInterceptor.CompletionHandler() { // from class: com.lynx.tasm.ui.image.ImageDelegate.3
                @Override // com.lynx.tasm.behavior.ImageInterceptor.CompletionHandler
                public void imageLoadCompletion(final Object obj, Throwable th) {
                    try {
                        if (!(obj instanceof CloseableReference)) {
                            ImageDelegate.this.retryWhenNoLocalCache();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("localCache image is not CloseableReference and the url is: ");
                            sb.append(source);
                            LLog.w("ImageDelegate", StringBuilderCache.release(sb));
                            return;
                        }
                        Object obj2 = ((CloseableReference) obj).get();
                        if (!(obj2 instanceof Bitmap) && !(obj2 instanceof CloseableBitmap)) {
                            ImageDelegate.this.retryWhenNoLocalCache();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("localCache cannot get bitmap and the url is: ");
                            sb2.append(source);
                            LLog.w("ImageDelegate", StringBuilderCache.release(sb2));
                            return;
                        }
                        Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.ImageDelegate.3.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                ImageSource imageSource2 = ImageDelegate.this.mImageSource;
                                if (imageSource2 != null && source.equals(imageSource2.getSource())) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                    int iBitmapMemorySize = ImageDelegate.this.bitmapMemorySize(i, i2);
                                    AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                    ImageDelegate imageDelegate = ImageDelegate.this;
                                    imageDelegate.reportImageInfo(imageDelegate.mRawSrc, true, true, jCurrentTimeMillis, jCurrentTimeMillis2, 0, iBitmapMemorySize);
                                    ImageDelegate.this.mImageResourceOperation.onLocalCacheGet((CloseableReference) obj);
                                    return;
                                }
                                ImageDelegate.this.retryWhenNoLocalCache();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("localCache url check error: ");
                                sb3.append(source);
                                LLog.w("ImageDelegate", StringBuilderCache.release(sb3));
                            }
                        };
                        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                            runnable.run();
                            return;
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ImageDelegate$3_imageLoadCompletion_handler");
                        transmitHandler.post(runnable);
                    } catch (Throwable th2) {
                        ImageDelegate.this.retryWhenNoLocalCache();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
            });
            TraceEvent.endSection("ImageDelegate.tryFetchImageFromLocalCache");
        }
    }

    public boolean tryFetchImageFromMediaFetcher(final int i, final int i2, boolean z) {
        ImageSource imageSource = this.mImageSource;
        if (imageSource != null && imageSource.getSource() != null && this.mUseLocalCache && this.mLynxContext != null) {
            TraceEvent.beginSection("ImageDelegate.tryFetchImageFromMediaFetcher");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.mResourceFetcher.fetchImage(new LynxResourceRequest(this.mImageSource.getSource(), LynxResourceRequest.LynxResourceType.LynxResourceTypeImage), new LynxResourceCallback<Closeable>() { // from class: com.lynx.tasm.ui.image.ImageDelegate.4
                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public void onResponse(LynxResourceResponse<Closeable> lynxResourceResponse) {
                    if (lynxResourceResponse.getState() == LynxResourceResponse.ResponseState.SUCCESS && (lynxResourceResponse.getData() instanceof CloseableReference)) {
                        ImageDelegate.this.mImageResourceOperation.onLocalCacheGet((CloseableReference) lynxResourceResponse.getData());
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        int iBitmapMemorySize = ImageDelegate.this.bitmapMemorySize(i, i2);
                        ImageDelegate imageDelegate = ImageDelegate.this;
                        imageDelegate.reportImageInfo(imageDelegate.mRawSrc, true, true, jCurrentTimeMillis, jCurrentTimeMillis2, 0, iBitmapMemorySize);
                        return;
                    }
                    ImageDelegate.this.mImageResourceOperation.fetchFrescoResource();
                }
            });
            TraceEvent.endSection("ImageDelegate.tryFetchImageFromMediaFetcher");
            return true;
        }
        return false;
    }

    private JSONObject getSizeInfo(int i, int i2, int i3, int i4) throws JSONException {
        Bitmap.Config bitmapConfig;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewWidth", i);
            jSONObject.put("viewHeight", i2);
            jSONObject.put("width", i3);
            jSONObject.put("height", i4);
            if (getBitmapConfig() == null) {
                bitmapConfig = DEFAULT_BITMAP_CONFIG;
            } else {
                bitmapConfig = getBitmapConfig();
            }
            jSONObject.put("config", bitmapConfig);
            return jSONObject;
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void updateRedirectCheckResult(String str, String str2, boolean z, boolean z2) {
        LynxContext lynxContext;
        if (!this.mEnableCheckLocalImage) {
            return;
        }
        if (z || z2) {
            if (!this.mEnableGenericFetcher) {
                ILynxResourceService iLynxResourceService = (ILynxResourceService) LynxServiceCenter.inst().getService(ILynxResourceService.class);
                if (iLynxResourceService == null) {
                    LLog.e("ImageDelegate", "Unable to update redirect because ILynxResourceService cannot be obtained.");
                    return;
                }
                if (z) {
                    this.mSrcRedirectCheckResult = convertToOptionalBool(iLynxResourceService.isLocalResource(str));
                }
                if (z2) {
                    this.mPlaceHolderRedirectCheckResult = convertToOptionalBool(iLynxResourceService.isLocalResource(str2));
                }
            } else {
                TraceEvent.beginSection("ImageDelegate.isLocalResource");
                if (z) {
                    ILynxImageService iLynxImageService = this.mLynxImageService;
                    if (iLynxImageService != null && iLynxImageService.canParseUrl(str)) {
                        this.mSrcRedirectCheckResult = OptionalBool.FALSE;
                    } else {
                        this.mSrcRedirectCheckResult = this.mResourceFetcher.isLocalResource(str);
                    }
                }
                if (z2) {
                    ILynxImageService iLynxImageService2 = this.mLynxImageService;
                    if (iLynxImageService2 != null && iLynxImageService2.canParseUrl(str2)) {
                        this.mPlaceHolderRedirectCheckResult = OptionalBool.FALSE;
                    } else {
                        this.mPlaceHolderRedirectCheckResult = this.mResourceFetcher.isLocalResource(str2);
                    }
                }
                TraceEvent.endSection("ImageDelegate.isLocalResource");
            }
            if (z && (lynxContext = this.mLynxContext) != null && lynxContext.isPrefetchImageOnCreate() && this.mSrcRedirectCheckResult != OptionalBool.TRUE && str != null && str.startsWith("http") && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
                TraceEvent.beginSection("ImageDelegate.prefetchToDiskCache");
                Fresco.getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(str), null);
                TraceEvent.endSection("ImageDelegate.prefetchToDiskCache");
            }
        }
    }

    public void reportImageEvent(String str, int i, boolean z, int i2, long j, long j2, boolean z2) {
        reportImageEvent(str, i, z, i2, j, j2, z2, 0, 0);
    }

    public void reportImageInfo(String str, boolean z, boolean z2, long j, long j2, int i, int i2) {
        LynxContext lynxContext = ContextUtils.toLynxContext(this.mContext);
        if (this.mEnableImageEventReport) {
            FrescoEventHelper.reportImageInfo(lynxContext, str, z, z2, j, j2, i2, i);
        }
    }

    public void monitorReporter(String str, boolean z, boolean z2, long j, long j2, int i, JSONObject jSONObject) {
        int sign;
        boolean zEnableImageMemoryReport = LynxEnv.inst().enableImageMemoryReport();
        LynxContext lynxContext = ContextUtils.toLynxContext(this.mContext);
        if (zEnableImageMemoryReport) {
            LynxBaseUI lynxBaseUI = this.mLynxBaseUI;
            if (lynxBaseUI != null) {
                sign = lynxBaseUI.getSign();
            } else {
                sign = -1;
            }
            FrescoEventHelper.monitorReporterV2(lynxContext, sign, str, z, z2, j, j2, i, jSONObject);
            return;
        }
        if (!this.mEnableImageEventReport) {
            return;
        }
        FrescoEventHelper.monitorReporter(lynxContext, str, z, z2, j, j2, i, jSONObject);
    }

    public void sendLoadEventWithExtraInfo(int i, int i2, int i3, int i4, long j, long j2, boolean z) {
        String str;
        Object obj;
        String str2;
        if (this.mEnableOnLoad && this.mLynxContext != null && this.mLynxBaseUI != null) {
            int iBitmapMemorySize = bitmapMemorySize(i3, i4);
            long j3 = j2 - j;
            if (this.mImageSource != null && (str2 = this.mRawSrc) != null) {
                if (str2.startsWith("data")) {
                    str = "base64";
                } else if (this.mRawSrc.startsWith("http") && this.mImageSource.getSource().equals(this.mRawSrc)) {
                    str = "cdn";
                } else {
                    str = "local resource";
                }
            } else {
                str = "";
            }
            JSONObject reportData = FrescoEventHelper.getReportData(this.mLynxContext, getRawSrc(), true, z, j, j3, j3, j2, iBitmapMemorySize, getSizeInfo(i, i2, i3, i4));
            if (reportData != null) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.mLynxBaseUI.getSign(), TrackLoadSettingsAtom.TYPE);
                Iterator<String> itKeys = reportData.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        obj = reportData.get(next);
                    } catch (JSONException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        obj = null;
                    }
                    lynxDetailEvent.addDetail(next, obj);
                }
                lynxDetailEvent.addDetail("resourceFrom", str);
                lynxDetailEvent.addDetail("width", Integer.valueOf(i3));
                lynxDetailEvent.addDetail("height", Integer.valueOf(i4));
                this.mLynxContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
        }
    }

    public void handleImageSuccessCallback(int i, int i2, ImageInfo imageInfo, Animatable animatable, long j, boolean z, int i3, ImageLoaderCallback imageLoaderCallback) {
        int height;
        int width;
        long j2;
        int i4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i5 = 0;
        if (getImageSource() != null && sUrlImageSizeMap.containsKey(getImageSource().getUri().toString())) {
            FrescoImageView.ImageSize imageSize = sUrlImageSizeMap.get(getImageSource().getUri().toString());
            width = imageSize.getWidth();
            height = imageSize.getHeight();
        } else if (imageInfo != null) {
            width = imageInfo.getWidth();
            height = imageInfo.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        JSONObject sizeInfo = getSizeInfo(i, i2, width, height);
        if (sizeInfo != null) {
            if (animatable != null && z) {
                i5 = 1;
            }
            try {
                sizeInfo.put("isFlattenAnim", i5);
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (imageLoaderCallback != null) {
            if (isNeedAutoSize()) {
                setImageWidth(width);
                setImageHeight(height);
                justSizeIfNeeded();
            }
            if (this.mNeedExtraLoadInfo) {
                j2 = jCurrentTimeMillis;
                i4 = height;
                sendLoadEventWithExtraInfo(i, i2, width, height, j, jCurrentTimeMillis, false);
            } else {
                j2 = jCurrentTimeMillis;
                i4 = height;
                imageLoaderCallback.onImageLoadSuccess(width, height);
            }
        } else {
            j2 = jCurrentTimeMillis;
            i4 = height;
        }
        handlerAnim(animatable);
        int iBitmapMemorySize = bitmapMemorySize(width, i4);
        monitorReporter(getRawSrc(), true, false, j, j2, iBitmapMemorySize, sizeInfo);
        reportImageInfo(getRawSrc(), true, false, j, j2, 0, iBitmapMemorySize);
        reportImageEvent(getRawSrc(), 0, false, i3, j, j2, z, width, i4);
    }

    public void reportImageEvent(String str, int i, boolean z, int i2, long j, long j2, boolean z2, int i3, int i4) {
        if (this.mEnableImageEventReport && str.startsWith("http")) {
            FrescoEventHelper.reportImageEvent(ContextUtils.toLynxContext(this.mContext), str, i, z, i2, j, j2, z2, i3, i4, this.mCustomParams);
        }
    }

    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        boolean z;
        ILynxImageService iLynxImageService;
        ILynxImageService iLynxImageService2;
        ILynxImageService iLynxImageService3;
        ResizeOptions resizeOptions = null;
        if (imageSource == null) {
            return null;
        }
        TraceEvent.beginSection("ImageDelegate.createImageRequest");
        ImageRequestBuilder imageRequestBuilderCreateImageRequestBuilder = this.mImageResourceOperation.createImageRequestBuilder(imageSource.getUri());
        imageRequestBuilderCreateImageRequestBuilder.setAutoRotateEnabled(true);
        imageRequestBuilderCreateImageRequestBuilder.setProgressiveRenderingEnabled(this.mProgressiveRenderingEnabled);
        if (!this.enableResourceHint && !this.mEnableImageSR) {
            if (ImageResizeUtils.shouldResize(imageSource, this.mResizeMethod) && !this.mAutoSize) {
                resizeOptions = ImageResizeUtils.getResizeOptions(i, i2, this.mLastWidth, this.mLastHeight);
            }
            imageRequestBuilderCreateImageRequestBuilder.setResizeOptions(resizeOptions);
        }
        if (this.mEnableSmallDiskCache && imageRequestBuilderCreateImageRequestBuilder.getCacheChoice() == ImageRequest.CacheChoice.DEFAULT) {
            imageRequestBuilderCreateImageRequestBuilder.setCacheChoice(ImageRequest.CacheChoice.SMALL);
        }
        if (this.mEnableAsyncRequestImage) {
            imageRequestBuilderCreateImageRequestBuilder.setRequestPriority(Priority.HIGH);
        }
        boolean zIsUseImagePostProcessor = this.mImageResourceOperation.isUseImagePostProcessor();
        LinkedList linkedList = new LinkedList();
        if (this.mEnableImageSR && (iLynxImageService3 = this.mLynxImageService) != null) {
            linkedList.add(iLynxImageService3.getImageSRPostProcessor());
        }
        if (zIsUseImagePostProcessor && i > 0 && i2 > 0 && !this.mIsUsedForBackgroundImage) {
            linkedList.add(new RoundedCornerPostprocessor(imageSource.getUri().toString(), i, i2, i3, i4, i5, i6, fArr, scaleType, this.mCapInsets, this.mCapInsetsScale, this.mBitmapConfig, this.mSimpleCacheKey));
        }
        IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessor = this.mIterativeBoxBlurPostProcessor;
        if (iterativeBoxBlurPostProcessor != null) {
            linkedList.add(iterativeBoxBlurPostProcessor);
        }
        this.mImageResourceOperation.onPostprocessorPreparing(linkedList);
        Postprocessor postprocessorFrom = MultiPostprocessor.from(linkedList);
        if (postprocessorFrom != null && isSupportPostProcess()) {
            imageRequestBuilderCreateImageRequestBuilder.setPostprocessor(postprocessorFrom);
        }
        if (!TextUtils.isEmpty(this.mRequestPriority)) {
            if ("high".equalsIgnoreCase(this.mRequestPriority)) {
                imageRequestBuilderCreateImageRequestBuilder.setRequestPriority(Priority.HIGH);
            } else if ("low".equalsIgnoreCase(this.mRequestPriority)) {
                imageRequestBuilderCreateImageRequestBuilder.setRequestPriority(Priority.LOW);
            } else {
                imageRequestBuilderCreateImageRequestBuilder.setRequestPriority(Priority.MEDIUM);
            }
        }
        if (!TextUtils.isEmpty(this.mCacheChoice) && (iLynxImageService2 = this.mLynxImageService) != null) {
            iLynxImageService2.setImageCacheChoice(this.mCacheChoice, imageRequestBuilderCreateImageRequestBuilder);
        }
        LynxNetworkImageRequest lynxNetworkImageRequestFromBuilderWithHeaders = LynxNetworkImageRequest.fromBuilderWithHeaders(imageRequestBuilderCreateImageRequestBuilder, this.mHeaders);
        if (!TextUtils.isEmpty(this.mHashString) && (((z = this.mEnablePreViewHash) || this.mEnableBlurHash) && (iLynxImageService = this.mLynxImageService) != null)) {
            iLynxImageService.setImagePlaceHolderHash(this.mHierarchy, lynxNetworkImageRequestFromBuilderWithHeaders, scaleType, this.mHashString, this.mMetaData, this.mHashWidth, this.mHashHeight, this.mHashRadius, this.mIterations, z);
        }
        TraceEvent.endSection("ImageDelegate.createImageRequest");
        return lynxNetworkImageRequestFromBuilderWithHeaders;
    }
}
