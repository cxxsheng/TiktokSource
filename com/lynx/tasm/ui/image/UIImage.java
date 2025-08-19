package com.lynx.tasm.ui.image;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.ScrollStateChangeListener;
import com.lynx.tasm.behavior.ui.accessibility.CustomAccessibilityDelegateCompat;
import com.lynx.tasm.behavior.ui.image.AbsUIImage;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.image.ImageUtils;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.utils.UnitUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;

/* loaded from: classes32.dex */
public class UIImage<T extends FrescoImageView> extends AbsUIImage<T> {
    public AbstractDraweeControllerBuilder mDraweeControllerBuilder;
    public boolean mEnableImageAsyncRedirectOnCreate;
    public boolean mHasPendingPlaceholder;
    public boolean mHasPendingSource;
    public int mImageDstHeight;
    public int mImageDstWidth;
    public boolean mIsNoSubSampleMode;
    public String mOriginPlaceholder;
    public boolean mPendingLoad;
    public int mScrollState;
    public ScrollStateChangeListener mScrollStateChangeListener;
    public boolean mSkipRedirection;
    public String mSources;
    public boolean mSuspendable;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void renderIfNeeded() {
        reloadImage();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((FrescoImageView) this.mView).destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void initAccessibilityDelegate() {
        super.initAccessibilityDelegate();
        T t2 = this.mView;
        if (t2 != 0) {
            ViewCompat.setAccessibilityDelegate(t2, new CustomAccessibilityDelegateCompat(this));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        ((FrescoImageView) this.mView).destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).onNodeReady();
        }
    }

    /* renamed from: com.lynx.tasm.ui.image.UIImage$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadImage() {
        if (this.mSuspendable && this.mScrollState != 0) {
            this.mPendingLoad = true;
        } else {
            ((FrescoImageView) this.mView).maybeUpdateView();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (!this.mEnableImageAsyncRedirectOnCreate) {
            updateImageSource();
        }
        ((FrescoImageView) this.mView).setConsumeHoverEvent(this.mConsumeHoverEvent);
        reloadImage();
    }

    @LynxUIMethod
    public void startAnimate() {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).stopAnimate();
            ((FrescoImageView) this.mView).startAnimate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        if ((getWidth() - this.mImageDstWidth > 1 || getHeight() - this.mImageDstHeight > 1) && !hasAnimationRunning()) {
            ((FrescoImageView) this.mView).markDirty();
        }
        this.mView.setPadding(i, i3, i2, i4);
    }

    private void updateImageSource() {
        if (!this.mSkipRedirection && this.mHasPendingPlaceholder && this.mHasPendingSource) {
            ((FrescoImageView) this.mView).setRedirectImageSource(this.mSources, this.mOriginPlaceholder);
            this.mView.invalidate();
            this.mHasPendingSource = false;
            this.mHasPendingPlaceholder = false;
        }
        if (this.mHasPendingSource) {
            if (this.mSkipRedirection) {
                ((FrescoImageView) this.mView).setSrcSkippingRedirection(this.mSources);
            } else {
                ((FrescoImageView) this.mView).setSrc(this.mSources);
                this.mView.invalidate();
            }
            this.mHasPendingSource = false;
        }
        if (this.mHasPendingPlaceholder) {
            this.mHasPendingPlaceholder = false;
            ((FrescoImageView) this.mView).setPlaceholder(this.mOriginPlaceholder, !this.mSkipRedirection);
        }
    }

    public UIImage(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    @LynxProp(name = "cap-insets")
    public void setCapInsetsBackUp(String str) {
        setCapInsets(str);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.mSkipRedirection = z;
    }

    public UIImage(Context context) {
        this((LynxContext) context);
    }

    @LynxProp(name = "async-redirect")
    public void setAsyncRedirect(boolean z) {
        ((FrescoImageView) this.mView).setAsyncRedirect(z);
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public void setAutoPlay(boolean z) {
        ((FrescoImageView) this.mView).setAutoPlay(z);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setCoverStart(boolean z) {
        ((FrescoImageView) this.mView).setCoverStart(z);
    }

    @LynxProp(defaultBoolean = false, name = "defer-src-invalidation")
    public void setDeferInvalidation(boolean z) {
        ((FrescoImageView) this.mView).setDeferInvalidation(z);
    }

    @LynxProp(defaultBoolean = false, name = "extra-load-info")
    public void setExtraLoadInfo(boolean z) {
        ((FrescoImageView) this.mView).setExtraLoadInfo(z);
    }

    @LynxProp(name = "image-transition-style")
    public void setImageTransitionStyle(String str) {
        ((FrescoImageView) this.mView).setImageTransitionStyle(str);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setPlaceholder(String str) {
        this.mHasPendingPlaceholder = true;
        this.mOriginPlaceholder = str;
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setRepeat(boolean z) {
        ((FrescoImageView) this.mView).setRepeat(z);
    }

    @LynxProp(defaultBoolean = true, name = "android-simple-cache-key")
    public void setSimpleCacheKey(boolean z) {
        ((FrescoImageView) this.mView).setSimpleCacheKey(z);
    }

    @LynxProp(name = "fix-fresco-bug")
    public void fixFrescoWebPBug(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).fixFrescoWebPBug(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        ((FrescoImageView) this.mView).setBorderRadius(getLynxBackground().getBorderRadius());
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setAutoSize(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setAutoSize(z);
        }
    }

    @LynxProp(name = "additional-custom-info")
    public void setCustomParams(ReadableMap readableMap) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setImageCustomParams(readableMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setDisableDefaultPlaceholder(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setDisableDefaultPlaceHolder(z);
        }
    }

    @LynxProp(name = "enable-custom-gif-decoder")
    public void setEnableCustomGifDecoder(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setEnableCustomGifDecoder(z);
        }
    }

    @LynxProp(defaultBoolean = false, name = "enable-resource-hint")
    public void setEnableResourceHint(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setEnableResourceHint(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        T t2;
        super.setEvents(map);
        if (map != null && (t2 = this.mView) != 0) {
            ((FrescoImageView) t2).setImageEvents(map);
        }
    }

    @LynxProp(defaultBoolean = false, name = "fresco-nine-patch")
    public void setFrescoNinePatch(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setFrescoNinePatch(z);
        }
    }

    @LynxProp(name = "cache-choice")
    public void setImageCacheChoice(String str) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setImageCacheChoice(str);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        super.setImageConfig(str);
        ((FrescoImageView) this.mView).setBitmapConfig(this.mBitmapConfig);
        invalidate();
    }

    @LynxProp(name = "placeholder-hash-config")
    public void setImagePlaceHolderHashConfig(ReadableMap readableMap) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setImagePlaceHolderHashConfig(readableMap);
        }
    }

    @LynxProp(name = "fetch-priority")
    public void setImageRequestPriority(String str) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setImageRequestPriority(str);
        }
    }

    @LynxProp(name = "enable-super-resolution")
    public void setImageSR(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setEnableImageSR(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        ((FrescoImageView) this.mView).setLoopCount(i);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setObjectFit(String str) {
        ((FrescoImageView) this.mView).setScaleType(ImageResizeMode.toScaleType(str));
    }

    @LynxProp(name = "tint-color")
    public void setTintColor(String str) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setTintColor(str);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setCapInsets(String str) {
        if (str != null && !str.equalsIgnoreCase("")) {
            ((FrescoImageView) this.mView).setCapInsets(str);
        } else {
            ((FrescoImageView) this.mView).setCapInsets(null);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    @LynxProp(name = "cap-insets-scale")
    public void setCapInsetsScale(String str) {
        if (str != null && !str.equalsIgnoreCase("")) {
            ((FrescoImageView) this.mView).setCapInsetsScale(str);
        } else {
            ((FrescoImageView) this.mView).setCapInsetsScale(null);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setDisableDefaultResize(boolean z) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        if (z) {
            ((FrescoImageView) t2).setResizeMethod(ImageResizeMethod.SCALE);
        } else {
            ((FrescoImageView) t2).setResizeMethod(ImageResizeMethod.RESIZE);
        }
    }

    @LynxProp(name = "fresco-attach")
    public void setFrescoAttach(String str) {
        if (str != null) {
            if (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("yes")) {
                T t2 = this.mView;
                ((FrescoImageView) t2).mIsFrescoAttach = true;
                ((FrescoImageView) t2).setFrescoAttach();
            }
        }
    }

    @LynxProp(name = "fresco-visible")
    public void setFrescoVisible(String str) {
        if (str != null) {
            if (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("yes")) {
                T t2 = this.mView;
                ((FrescoImageView) t2).mIsFrescoVisible = true;
                ((FrescoImageView) t2).setFrescoVisible();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setImageRendering(int i) {
        boolean z;
        super.setImageRendering(i);
        T t2 = this.mView;
        if (t2 != 0) {
            FrescoImageView frescoImageView = (FrescoImageView) t2;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            frescoImageView.setIsPixelated(z);
        }
    }

    public void setLocalCache(Boolean bool) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        if (bool == null) {
            ((FrescoImageView) t2).setLocalCache(false);
        }
        ((FrescoImageView) this.mView).setLocalCache(bool.booleanValue());
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setPreFetchHeight(String str) {
        ((FrescoImageView) this.mView).setPreFetchHeight(UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics()));
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setPreFetchWidth(String str) {
        ((FrescoImageView) this.mView).setPreFetchWidth(UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics()));
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setSource(String str) {
        String str2 = this.mSources;
        if (str2 != null && !str2.equals(str)) {
            this.mImageDstWidth = 0;
            this.mImageDstHeight = 0;
        }
        this.mSources = str;
        this.mHasPendingSource = true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    @LynxProp(defaultInt = 1, name = "visibility")
    public void setVisibility(int i) {
        super.setVisibility(i);
        T t2 = this.mView;
        if (((FrescoImageView) t2).mIsFrescoVisible) {
            ((FrescoImageView) t2).setFrescoVisible();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public T createView(Context context) {
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        T t2 = (T) new FrescoImageView(context, this.mDraweeControllerBuilder, null, getLynxContext().getFrescoCallerContext(), this);
        t2.setNoSubSampleMode(this.mIsNoSubSampleMode);
        t2.setImageLoaderCallback(new ImageLoaderCallback() { // from class: com.lynx.tasm.ui.image.UIImage.1
            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public boolean isPendingLoad() {
                return UIImage.this.mPendingLoad;
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageDstSize(int i, int i2) {
                UIImage uIImage = UIImage.this;
                uIImage.mImageDstWidth = i;
                uIImage.mImageDstHeight = i2;
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadSuccess(int i, int i2) {
                Map<String, EventsListener> map = UIImage.this.mEvents;
                if (map != null && map.containsKey(TrackLoadSettingsAtom.TYPE)) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(UIImage.this.getSign(), TrackLoadSettingsAtom.TYPE);
                    lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                    lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                    UIImage.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadFailed(LynxError lynxError, int i, int i2) {
                if (lynxError == null) {
                    return;
                }
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(UIImage.this.getSign(), "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(lynxError.getSummaryMessage());
                sb.append(": ");
                sb.append(lynxError.getRootCause());
                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                lynxDetailEvent.addDetail("lynx_categorized_code", Integer.valueOf(i));
                lynxDetailEvent.addDetail("error_code", Integer.valueOf(i2));
                UIImage.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                UIImage.this.getLynxContext().reportResourceError(UIImage.this.mSources, "image", lynxError);
            }
        });
        t2.setImageRedirectListener(new ImageAsyncRedirectListener() { // from class: com.lynx.tasm.ui.image.UIImage.2
            @Override // com.lynx.tasm.ui.image.ImageAsyncRedirectListener
            public void onAsyncRedirectFinish() {
                UIImage.this.reloadImage();
            }
        });
        this.mEnableImageAsyncRedirectOnCreate = LynxEnv.inst().enableImageAsyncRedirectOnCreate();
        return t2;
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setBlurRadius(String str) {
        ((FrescoImageView) this.mView).setBlurRadius(Math.round(UnitUtils.toPxWithDisplayMetrics(str, this.mContext.getUIBody().getFontSize(), this.mFontSize, r2.getWidth(), r2.getHeight(), this.mContext.getScreenMetrics())));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLocalCache(Dynamic dynamic) {
        super.setLocalCache(dynamic);
        if (this.mView == 0) {
            return;
        }
        ImageUtils.LocalCacheState localCache = com.lynx.tasm.image.ImageUtils.parseLocalCache(dynamic);
        boolean z = localCache.mUseLocalCache;
        boolean z2 = localCache.mAwaitLocalCache;
        ((FrescoImageView) this.mView).setLocalCache(z);
        ((FrescoImageView) this.mView).setAwaitLocalCache(z2);
    }

    @LynxProp(name = "subsample")
    public void setSubSample(String str) {
        if (str != null && (str.equalsIgnoreCase("false") || str.equalsIgnoreCase("no"))) {
            this.mIsNoSubSampleMode = true;
        } else {
            this.mIsNoSubSampleMode = false;
        }
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setNoSubSampleMode(this.mIsNoSubSampleMode);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        T t2;
        LynxContext lynxContext;
        super.updatePropertiesInterval(stylesDiffMap);
        if ((!this.mSkipRedirection || ((lynxContext = this.mContext) != null && lynxContext.isPrefetchImageOnCreate())) && (t2 = this.mView) != 0) {
            ((FrescoImageView) t2).updateRedirectCheckResult(this.mSources, this.mOriginPlaceholder, this.mHasPendingSource, this.mHasPendingPlaceholder);
        }
        if (this.mEnableImageAsyncRedirectOnCreate) {
            updateImageSource();
        }
    }

    @LynxProp(name = "suspendable")
    public void setSuspendable(Dynamic dynamic) {
        this.mSuspendable = false;
        if (dynamic != null) {
            int i = AnonymousClass4.$SwitchMap$com$lynx$react$bridge$ReadableType[dynamic.getType().ordinal()];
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
            this.mScrollStateChangeListener = new ScrollStateChangeListener() { // from class: com.lynx.tasm.ui.image.UIImage.3
                @Override // com.lynx.tasm.behavior.ui.ScrollStateChangeListener
                public void onScrollStateChanged(int i2) {
                    UIImage uIImage = UIImage.this;
                    uIImage.mScrollState = i2;
                    if (uIImage.mPendingLoad && i2 == 0) {
                        uIImage.mPendingLoad = false;
                        uIImage.reloadImage();
                    }
                }
            };
        }
        registerScrollStateListener(this.mScrollStateChangeListener);
    }

    @LynxUIMethod
    public void resumeAnimation(ReadableMap readableMap, Callback callback) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).startAnimate();
            callback.invoke(0, "Animation resumed.");
        }
    }

    @LynxUIMethod
    public void stopAnimation(ReadableMap readableMap, Callback callback) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).stopAnimate();
            callback.invoke(0, "Animation stopped.");
        }
    }

    @LynxUIMethod
    public void pauseAnimation(ReadableMap readableMap, Callback callback) {
        T t2 = this.mView;
        if (t2 != 0) {
            if (((FrescoImageView) t2).pauseAnimate()) {
                callback.invoke(0, "Animation paused.");
            } else {
                callback.invoke(4, "Not support pause yet");
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBeforeAnimation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 > this.mImageDstWidth || i4 > this.mImageDstHeight) {
            ((FrescoImageView) this.mView).tryFetchImage(i3, i4, i5, i6, i7, i8);
        }
    }
}
