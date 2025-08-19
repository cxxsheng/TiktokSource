package com.lynx.tasm.ui.image;

import X.C1886380z4z;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.ScrollStateChangeListener;
import com.lynx.tasm.behavior.ui.UIParent;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.image.ImageUtils;
import com.lynx.tasm.ui.image.LynxImageManager;
import com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor;
import com.lynx.tasm.ui.image.helper.BigImageDrawingHelper;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;

/* loaded from: classes32.dex */
public class ECFlattenUIImage2 extends LynxFlattenUI implements Drawable.Callback, LynxImageManager.DrawableReadyListener {
    public BigImageDrawingHelper mBigImageHelper;
    public String mCapInsets;
    public String mCapInsetsScale;
    public boolean mDeferInvalidation;
    public boolean mEnableImageAsyncRedirectOnCreate;
    public boolean mFrescoNinePatch;
    public final Handler mHandler;
    public boolean mHasPendingPlaceholder;
    public boolean mHasPendingSource;
    public Drawable mImageDrawable;
    public final ECLynxImageManager2 mLynxImageManager;
    public String mOriginPlaceholder;
    public boolean mPendingLoad;
    public float mPreFetchHeight;
    public float mPreFetchWidth;
    public CloseableReference<?> mRef;
    public boolean mRepeat;
    public ScalingUtils.ScaleType mScaleType;
    public int mScrollState;
    public ScrollStateChangeListener mScrollStateChangeListener;
    public int mShowCnt;
    public boolean mSkipRedirection;
    public String mSources;
    public boolean mSuspendable;
    public boolean mUseLocalCache;

    public Drawable getImageDrawable() {
        return this.mImageDrawable;
    }

    public String getSource() {
        return this.mSources;
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager.DrawableReadyListener
    public void onImageLoaded() {
        configureBounds();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void renderIfNeeded() {
        maybeUpdateView();
    }

    private void onSourceSetted() {
        int i = this.mShowCnt + 1;
        this.mShowCnt = i;
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.setCnt(i);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        this.mLynxImageManager.onDetach();
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.destroy();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        this.mLynxImageManager.onNodeReady();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (!this.mEnableImageAsyncRedirectOnCreate) {
            updateImageSource();
        }
        maybeUpdateView();
    }

    public void postInvalidate() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.ECFlattenUIImage2.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ECFlattenUIImage2.this.invalidate();
                }
            });
        }
    }

    @LynxUIMethod
    public void startAnimate() {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        eCLynxImageManager2.startAnimate();
    }

    /* renamed from: com.lynx.tasm.ui.image.ECFlattenUIImage2$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$react$bridge$ReadableType;

        static {
            int[] iArr = new int[ReadableType.values().length];
            $SwitchMap$com$lynx$react$bridge$ReadableType = iArr;
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$react$bridge$ReadableType[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void attachWhenSetPrefetchSize() {
        ECLynxImageManager2 eCLynxImageManager2;
        if (this.mPreFetchWidth > 0.0f && this.mPreFetchHeight > 0.0f && (eCLynxImageManager2 = this.mLynxImageManager) != null && eCLynxImageManager2.isEnableAsyncRequest()) {
            this.mLynxImageManager.onAttach();
        }
    }

    private void configureBounds() {
        Drawable drawable = this.mImageDrawable;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        this.mLynxImageManager.onDetach();
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.destroy();
        }
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null) {
            closeableReference.close();
            this.mRef = null;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxFlattenUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        this.mLynxImageManager.onAttach();
        this.mLynxImageManager.setDirty(true);
        maybeUpdateView();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 != null) {
            eCLynxImageManager2.onLayoutUpdated(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        }
        configureBounds();
        maybeUpdateView();
    }

    private void updateImageSource() {
        if (!this.mSkipRedirection && this.mHasPendingPlaceholder && this.mHasPendingSource) {
            this.mLynxImageManager.setRedirectImageSource(this.mSources, this.mOriginPlaceholder);
            this.mHasPendingSource = false;
            this.mHasPendingPlaceholder = false;
        }
        if (this.mHasPendingSource) {
            if (this.mSkipRedirection) {
                this.mLynxImageManager.setSrcSkippingRedirection(this.mSources);
            } else {
                this.mLynxImageManager.setSrc(this.mSources);
            }
            this.mHasPendingSource = false;
        }
        if (this.mHasPendingPlaceholder) {
            this.mHasPendingPlaceholder = false;
            this.mLynxImageManager.setPlaceholder(this.mOriginPlaceholder, !this.mSkipRedirection);
        }
    }

    public void maybeUpdateView() {
        if (this.mSuspendable && this.mScrollState != 0) {
            this.mPendingLoad = true;
            return;
        }
        if (getWidth() <= 0 && getHeight() <= 0) {
            float f = this.mPreFetchWidth;
            if (f > 0.0f) {
                float f2 = this.mPreFetchHeight;
                if (f2 > 0.0f) {
                    this.mLynxImageManager.maybeUpdateView((int) f, (int) f2, this.mPaddingLeft + this.mBorderLeftWidth, this.mPaddingTop + this.mBorderTopWidth, this.mPaddingRight + this.mBorderRightWidth, this.mPaddingBottom + this.mBorderBottomWidth);
                    return;
                }
            }
        }
        this.mLynxImageManager.maybeUpdateView(getWidth(), getHeight(), this.mPaddingLeft + this.mBorderLeftWidth, this.mPaddingTop + this.mBorderTopWidth, this.mPaddingRight + this.mBorderRightWidth, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @LynxProp(name = "cap-insets")
    public void setCapInsetsBackUp(String str) {
        setCapInsets(str);
    }

    @LynxProp(defaultBoolean = false, name = "fresco-nine-patch")
    public void setFrescoNinePatch(boolean z) {
        this.mFrescoNinePatch = z;
    }

    @LynxProp(defaultBoolean = false, name = "repeat")
    public void setRepeat(boolean z) {
        this.mRepeat = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.mSkipRedirection = z;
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
                ECFlattenUIImage2.this.invalidate();
            } else {
                ECFlattenUIImage2.this.postInvalidate();
            }
        }
    }

    public ECFlattenUIImage2(Context context) {
        this((LynxContext) context);
    }

    @LynxProp(name = "async-redirect")
    public void setAsyncRedirect(boolean z) {
        this.mLynxImageManager.setAsyncRedirect(z);
    }

    @LynxProp(defaultBoolean = false, name = "async-request")
    public void setAsyncRequest(boolean z) {
        this.mLynxImageManager.setAsyncRequest(z);
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public void setAutoPlay(boolean z) {
        this.mLynxImageManager.setAutoPlay(z);
    }

    @LynxProp(name = "auto-size")
    public void setAutoSize(boolean z) {
        this.mLynxImageManager.setAutoSize(z);
    }

    @LynxProp(name = "additional-custom-info")
    public void setCustomParams(ReadableMap readableMap) {
        this.mLynxImageManager.setImageCustomParams(readableMap);
    }

    @LynxProp(defaultBoolean = false, name = "defer-src-invalidation")
    public void setDeferInvalidation(boolean z) {
        this.mDeferInvalidation = z;
        this.mLynxImageManager.setDeferInvalidation(z);
    }

    @LynxProp(name = "enable-custom-gif-decoder")
    public void setEnableCustomGifDecoder(boolean z) {
        this.mLynxImageManager.setEnableCustomGifDecoder(z);
    }

    @LynxProp(defaultBoolean = false, name = "enable-resource-hint")
    public void setEnableResourceHint(boolean z) {
        this.mLynxImageManager.setEnableResourceHint(z);
    }

    @LynxProp(defaultBoolean = false, name = "extra-load-info")
    public void setExtraLoadInfo(boolean z) {
        this.mLynxImageManager.setExtraLoadInfo(z);
    }

    @LynxProp(name = "fade-duration")
    public void setFadeDuration(int i) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 != null) {
            eCLynxImageManager2.setFadeDuration(i);
        }
    }

    @LynxProp(name = "cache-choice")
    public void setImageCacheChoice(String str) {
        this.mLynxImageManager.setImageCacheChoice(str);
    }

    @LynxProp(name = "placeholder-hash-config")
    public void setImagePlaceHolderHashConfig(ReadableMap readableMap) {
        this.mLynxImageManager.setImagePlaceHolderHashConfig(readableMap);
    }

    @LynxProp(name = "fetch-priority")
    public void setImageRequestPriority(String str) {
        this.mLynxImageManager.setImageRequestPriority(str);
    }

    @LynxProp(name = "enable-super-resolution")
    public void setImageSR(boolean z) {
        this.mLynxImageManager.setEnableImageSR(z);
    }

    @LynxProp(name = "pierced-src")
    public void setPiercedSrc(String str) {
        this.mLynxImageManager.setPiercedSrc(str);
    }

    @LynxProp(name = "placeholder")
    public void setPlaceholder(String str) {
        this.mHasPendingPlaceholder = true;
        this.mOriginPlaceholder = str;
    }

    @LynxProp(name = "tint-color")
    public void setTintColor(String str) {
        this.mLynxImageManager.setTintColor(str);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.ui.image.ECFlattenUIImage2.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ECFlattenUIImage2.this.invalidate();
            }
        });
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager.DrawableReadyListener
    public void onCloseableRefReady(CloseableReference<?> closeableReference) {
        if (closeableReference != null && this.mUseLocalCache) {
            this.mRef = closeableReference.m680clone();
            invalidate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map == null) {
            return;
        }
        this.mLynxImageManager.setImageEvents(map);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        super.setImageConfig(str);
        this.mLynxImageManager.setBitmapConfig(this.mBitmapConfig);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setImageRendering(int i) {
        boolean z;
        super.setImageRendering(i);
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        eCLynxImageManager2.setIsPixelated(z);
    }

    @LynxProp(name = "image-transition-style")
    public void setImageTransitionStyle(String str) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        eCLynxImageManager2.setImageTransitionStyle(str);
    }

    @LynxProp(name = "loop-count")
    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.mLynxImageManager.setLoopCount(i);
    }

    @LynxProp(name = "mode")
    public void setObjectFit(String str) {
        ScalingUtils.ScaleType scaleType = ImageResizeMode.toScaleType(str);
        this.mScaleType = scaleType;
        this.mLynxImageManager.setScaleType(scaleType);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setParent(UIParent uIParent) {
        super.setParent(uIParent);
        this.mLynxImageManager.onAttach();
    }

    @LynxProp(name = "android-simple-cache-key")
    public void setSimpleCacheKey(boolean z) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        eCLynxImageManager2.setSimpleCacheKey(z);
    }

    public ECLynxImageManager2 createImageManager(Context context) {
        return new ECLynxImageManager2(context, Fresco.newDraweeControllerBuilder(), null, ImageExtensionsKt.LIZIZ(null), this, false);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        this.mLynxImageManager.setBorderRadius(getLynxBackground().getBorderRadius());
        this.mLynxImageManager.recordUseRadiusBitmap(getHasRadius());
    }

    @LynxProp(name = "capInsets")
    public void setCapInsets(String str) {
        if (str != null && !str.equalsIgnoreCase("")) {
            this.mCapInsets = str;
        } else {
            this.mCapInsets = null;
        }
        this.mLynxImageManager.setCapInsets(this.mCapInsets);
    }

    @LynxProp(name = "cap-insets-scale")
    public void setCapInsetsScale(String str) {
        if (str != null && !str.equalsIgnoreCase("")) {
            this.mCapInsetsScale = str;
        } else {
            this.mCapInsetsScale = null;
        }
        this.mLynxImageManager.setCapInsetsScale(this.mCapInsetsScale);
    }

    @LynxProp(name = "disable-default-resize")
    public void setDisableDefaultResize(boolean z) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        if (z) {
            eCLynxImageManager2.setResizeMethod(ImageResizeMethod.SCALE);
        } else {
            eCLynxImageManager2.setResizeMethod(ImageResizeMethod.RESIZE);
        }
    }

    public void setLocalCache(Boolean bool) {
        if (this.mLynxImageManager == null) {
            return;
        }
        if (bool == null) {
            this.mUseLocalCache = false;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.mUseLocalCache = zBooleanValue;
        this.mLynxImageManager.setUseLocalCache(zBooleanValue);
    }

    @LynxProp(name = "monitor-info")
    public void setMonitorInfo(ReadableMap readableMap) {
        setMonitorTag(new String[]{readableMap.getString("bizTag"), readableMap.getString("sceneTag")});
    }

    public void setMonitorTag(String[] strArr) {
        C1886380z4z c1886380z4z;
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 != null) {
            Object obj = eCLynxImageManager2.ecCallerContext;
            if ((obj instanceof C1886380z4z) && (c1886380z4z = (C1886380z4z) obj) != null && strArr != null && strArr.length == 2) {
                c1886380z4z.LJII(strArr[0], strArr[1]);
            }
        }
    }

    @LynxProp(name = "prefetch-height")
    public void setPreFetchHeight(String str) {
        this.mPreFetchHeight = UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics());
        attachWhenSetPrefetchSize();
    }

    @LynxProp(name = "prefetch-width")
    public void setPreFetchWidth(String str) {
        this.mPreFetchWidth = UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics());
        attachWhenSetPrefetchSize();
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager.DrawableReadyListener
    public void onDrawableReady(Drawable drawable) {
        this.mImageDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            int i = this.mImageRendering;
            if (i == 2) {
                this.mImageDrawable.setFilterBitmap(false);
            } else if (i == 1 || i == 0) {
                this.mImageDrawable.setFilterBitmap(true);
            }
        }
        configureBounds();
        invalidate();
    }

    @LynxProp(name = "blur-radius")
    public void setBlurRadius(String str) {
        this.mLynxImageManager.setBlurRadius(Math.round(UnitUtils.toPxWithDisplayMetrics(str, this.mContext.getUIBody().getFontSize(), this.mFontSize, r2.getWidth(), r2.getHeight(), this.mContext.getScreenMetrics())));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLocalCache(Dynamic dynamic) {
        super.setLocalCache(dynamic);
        if (this.mLynxImageManager == null) {
            return;
        }
        ImageUtils.LocalCacheState localCache = com.lynx.tasm.image.ImageUtils.parseLocalCache(dynamic);
        boolean z = localCache.mUseLocalCache;
        this.mUseLocalCache = z;
        boolean z2 = localCache.mAwaitLocalCache;
        this.mLynxImageManager.setUseLocalCache(z);
        this.mLynxImageManager.setAwaitLocalCache(z2);
    }

    public void setMonitorParams(Map<String, Object> map) {
        C1886380z4z c1886380z4z;
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 != null) {
            Object obj = eCLynxImageManager2.ecCallerContext;
            if ((obj instanceof C1886380z4z) && (c1886380z4z = (C1886380z4z) obj) != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (entry != null) {
                        c1886380z4z.recordBizCategory(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
    }

    @LynxProp(name = "src")
    public void setSource(String str) {
        if (!TextUtils.equals(str, this.mLynxImageManager.getRawSrc())) {
            if (!this.mDeferInvalidation) {
                this.mImageDrawable = null;
            }
            CloseableReference<?> closeableReference = this.mRef;
            if (closeableReference != null) {
                closeableReference.close();
                this.mRef = null;
            }
        }
        this.mSources = str;
        this.mHasPendingSource = true;
        onSourceSetted();
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        ECLynxImageManager2 eCLynxImageManager2;
        LynxContext lynxContext;
        super.updatePropertiesInterval(stylesDiffMap);
        if ((!this.mSkipRedirection || ((lynxContext = this.mContext) != null && lynxContext.isPrefetchImageOnCreate())) && (eCLynxImageManager2 = this.mLynxImageManager) != null) {
            eCLynxImageManager2.updateRedirectCheckResult(this.mSources, this.mOriginPlaceholder, this.mHasPendingSource, this.mHasPendingPlaceholder);
        }
        if (this.mEnableImageAsyncRedirectOnCreate) {
            updateImageSource();
        }
    }

    public ECFlattenUIImage2(LynxContext lynxContext) {
        super(lynxContext);
        this.mPreFetchWidth = -1.0f;
        this.mPreFetchHeight = -1.0f;
        this.mScaleType = ScalingUtils.ScaleType.FIT_XY;
        ECLynxImageManager2 eCLynxImageManager2CreateImageManager = createImageManager(lynxContext);
        this.mLynxImageManager = eCLynxImageManager2CreateImageManager;
        this.mLynxImageManager.setLynxBaseUI(this);
        eCLynxImageManager2CreateImageManager.mLoaderCallback = new ImageLoaderCallback() { // from class: com.lynx.tasm.ui.image.ECFlattenUIImage2.1
            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadSuccess(int i, int i2) {
                Map<String, EventsListener> map = ECFlattenUIImage2.this.mEvents;
                if (map != null && map.containsKey(TrackLoadSettingsAtom.TYPE)) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(ECFlattenUIImage2.this.getSign(), TrackLoadSettingsAtom.TYPE);
                    lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                    lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                    ECFlattenUIImage2.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadFailed(LynxError lynxError, int i, int i2) {
                if (lynxError == null) {
                    return;
                }
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(ECFlattenUIImage2.this.getSign(), "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(lynxError.getSummaryMessage());
                sb.append(": ");
                sb.append(lynxError.getRootCause());
                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                lynxDetailEvent.addDetail("lynx_categorized_code", Integer.valueOf(i));
                lynxDetailEvent.addDetail("error_code", Integer.valueOf(i2));
                ECFlattenUIImage2.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                ECFlattenUIImage2.this.getLynxContext().reportResourceError(ECFlattenUIImage2.this.mSources, "image", lynxError);
            }
        };
        eCLynxImageManager2CreateImageManager.setImageRedirectListener(new ImageAsyncRedirectListener() { // from class: com.lynx.tasm.ui.image.ECFlattenUIImage2.2
            @Override // com.lynx.tasm.ui.image.ImageAsyncRedirectListener
            public void onAsyncRedirectFinish() {
                ECFlattenUIImage2.this.maybeUpdateView();
            }
        });
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECFlattenUIImage2_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mShowCnt = 0;
        this.mRepeat = false;
        this.mEnableImageAsyncRedirectOnCreate = LynxEnv.inst().enableImageAsyncRedirectOnCreate();
    }

    @LynxProp(name = "suspendable")
    public void setSuspendable(Dynamic dynamic) {
        this.mSuspendable = false;
        if (dynamic != null) {
            int i = AnonymousClass6.$SwitchMap$com$lynx$react$bridge$ReadableType[dynamic.getType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mSuspendable = TextUtils.equals("true", dynamic.asString());
                }
            } else {
                this.mSuspendable = dynamic.asBoolean();
            }
        }
        if (!this.mSuspendable) {
            unRegisterScrollStateListener(this.mScrollStateChangeListener);
            return;
        }
        if (this.mScrollStateChangeListener == null) {
            this.mScrollStateChangeListener = new ScrollStateChangeListener() { // from class: com.lynx.tasm.ui.image.ECFlattenUIImage2.5
                @Override // com.lynx.tasm.behavior.ui.ScrollStateChangeListener
                public void onScrollStateChanged(int i2) {
                    ECFlattenUIImage2 eCFlattenUIImage2 = ECFlattenUIImage2.this;
                    eCFlattenUIImage2.mScrollState = i2;
                    if (eCFlattenUIImage2.mPendingLoad && i2 == 0) {
                        eCFlattenUIImage2.mPendingLoad = false;
                        eCFlattenUIImage2.maybeUpdateView();
                    }
                }
            };
        }
        registerScrollStateListener(this.mScrollStateChangeListener);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxFlattenUI
    public void onDraw(Canvas canvas) {
        Bitmap underlyingBitmap;
        super.onDraw(canvas);
        if (this.mPendingLoad) {
            return;
        }
        if (this.mImageDrawable == null && this.mRef == null) {
            return;
        }
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null && closeableReference.isValid() && this.mUseLocalCache) {
            Object obj = this.mRef.get();
            if (obj instanceof CloseableBitmap) {
                underlyingBitmap = ((CloseableBitmap) obj).getUnderlyingBitmap();
            } else if (obj instanceof Bitmap) {
                underlyingBitmap = (Bitmap) obj;
            }
            if (underlyingBitmap != null) {
                LLog.i("Lynx Android Flatten Image", "draw image from local cache");
                if (BaseRoundedCornerPostprocessor.customDraw(getWidth(), getHeight(), underlyingBitmap.getWidth(), underlyingBitmap.getHeight(), this.mScaleType, this.mCapInsets, this.mCapInsetsScale, canvas, underlyingBitmap)) {
                    return;
                }
            }
        }
        if (!this.mFrescoNinePatch && this.mCapInsets != null) {
            LLog.i("Lynx Android Flatten Image", "load origin bitmap to draw image with cap-insets");
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new BigImageDrawingHelper(new ImageHelperCallback(), this.mShowCnt);
            }
            if (this.mBigImageHelper.drawImageWithCapInsets(getLynxContext(), canvas, this.mLynxImageManager.getCurImageRequest(), new BigImageDrawingHelper.ImageBaseData(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, this.mLynxImageManager.getSrc(), BigImageDrawingHelper.getMaxBitmapDimensions(canvas), this.mCapInsets, this.mCapInsetsScale))) {
                return;
            }
        }
        if (this.mLynxImageManager.isEnableAsyncRequest() && this.mLynxImageManager.isAsyncBitmapInValid()) {
            return;
        }
        try {
            this.mImageDrawable.draw(canvas);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(th.getMessage());
            sb.append(", view sie:");
            sb.append(getWidth());
            sb.append("x");
            sb.append(getHeight());
            sb.append(", url:");
            sb.append(this.mSources);
            LLog.e("Lynx-Image", StringBuilderCache.release(sb));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        UIThreadUtils.removeCallbacks(runnable, drawable);
    }

    @LynxUIMethod
    public void pauseAnimation(ReadableMap readableMap, Callback callback) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        eCLynxImageManager2.pauseAnimation(callback);
    }

    @LynxUIMethod
    public void resumeAnimation(ReadableMap readableMap, Callback callback) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        eCLynxImageManager2.resumeAnimation(callback);
    }

    @LynxUIMethod
    public void stopAnimation(ReadableMap readableMap, Callback callback) {
        ECLynxImageManager2 eCLynxImageManager2 = this.mLynxImageManager;
        if (eCLynxImageManager2 == null) {
            return;
        }
        eCLynxImageManager2.stopAnimation(callback);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        UIThreadUtils.runOnUiThreadAtTime(runnable, drawable, j);
    }
}
