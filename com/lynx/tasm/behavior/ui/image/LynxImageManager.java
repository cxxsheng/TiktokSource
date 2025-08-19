package com.lynx.tasm.behavior.ui.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.image.ImageContent;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.image.ImageUtils;
import com.lynx.tasm.image.LynxImageMediaFetcherProxy;
import com.lynx.tasm.image.LynxScaleTypeDrawable;
import com.lynx.tasm.image.ScalingUtils;
import com.lynx.tasm.image.model.AnimationListener;
import com.lynx.tasm.image.model.ImageBlurPostProcessor;
import com.lynx.tasm.image.model.ImageInfo;
import com.lynx.tasm.image.model.ImageLoadListener;
import com.lynx.tasm.image.model.ImageRequestInfo;
import com.lynx.tasm.image.model.ImageRequestInfoBuilder;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher;
import com.lynx.tasm.resourceprovider.media.OptionalBool;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class LynxImageManager implements Drawable.Callback {
    public final String EVENT_ALL_LOOP_COMPLETE;
    public final String EVENT_CURRENT_LOOP_COMPLETE;
    public final String EVENT_START_PLAY;
    public long dirtyFlags;
    public final AnimationListener mAnimationListener;
    public final boolean mAsyncRedirect;
    public boolean mAutoSize;
    public boolean mAwaitLocalCache;
    public Bitmap.Config mBitmapConfig;
    public String mBlurRadius;
    public float mBorderBottomWidth;
    public float mBorderLeftWidth;
    public float[] mBorderRadius;
    public float mBorderRightWidth;
    public float mBorderTopWidth;
    public String mCapInsets;
    public String mCapInsetsScale;
    public ColorFilter mColorFilter;
    public final LynxContext mContext;
    public ImageRequestInfo mCurImageRequest;
    public ImageRequestInfo mCurPlaceholderRequest;
    public boolean mDeferInvalidation;
    public boolean mDisableDefaultPlaceholder;
    public boolean mDisableDefaultResize;
    public Rect mDrawableBounds;
    public boolean mEnableAllLoopEvent;
    public boolean mEnableCheckLocalImage;
    public boolean mEnableCurrentLoopEvent;
    public boolean mEnableCustomGifDecoder;
    public boolean mEnableExtraLoadInfo;
    public boolean mEnableOnError;
    public boolean mEnableOnLoad;
    public boolean mEnableResourceHint;
    public boolean mEnableStartPlayEvent;
    public LynxScaleTypeDrawable mImageDrawable;
    public int mImageHeight;
    public final LynxImageLoader mImageLoader;
    public int mImageWidth;
    public BackgroundDrawable.RoundRectPath mInnerClipPathForBorderRadius;
    public boolean mIsPixelated;
    public int mLoopCount;
    public final LynxMediaResourceFetcher mMediaResourceFetcher;
    public boolean mNeedRetryAutoSize;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public final ImageLoadListener mPlaceHolderListener;
    public OptionalBool mPlaceHolderRedirectCheckResult;
    public String mPlaceholder;
    public LynxScaleTypeDrawable mPlaceholderDrawable;
    public int mPreFetchHeight;
    public int mPreFetchWidth;
    public ImageRequestInfo mPreImageRequestInfo;
    public boolean mSkipRedirection;
    public String mSrc;
    public final ImageLoadListener mSrcLoadListener;
    public OptionalBool mSrcRedirectCheckResult;
    public String mTintColor;
    public LynxBaseUI mUI;
    public boolean mUseLocalCache;
    public int mViewHeight;
    public int mViewWidth;
    public ScalingUtils.ScaleType mMode = ScalingUtils.ScaleType.FIT_XY;
    public boolean mAutoPlay = true;
    public boolean mEnableAsyncRequest = true;
    public RectF mBorderWidthRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public ShadowNode mAutoSizeShadowNode = null;

    public void onPropsUpdated() {
    }

    public void destroy() {
        releaseAllImage();
    }

    public Drawable getSrcImageDrawable() {
        return this.mImageDrawable;
    }

    public void invalidate() {
        LynxBaseUI lynxBaseUI = this.mUI;
        if (lynxBaseUI != null) {
            lynxBaseUI.invalidate();
        }
    }

    public void onNodeReady() {
        updateNodeProps();
        invalidate();
    }

    private void releaseAllImage() {
        releaseImage(this.mCurImageRequest);
        releaseImage(this.mCurPlaceholderRequest);
        releaseDrawable(this.mImageDrawable);
        releaseDrawable(this.mPlaceholderDrawable);
        this.mCurImageRequest = null;
        this.mCurPlaceholderRequest = null;
        this.mImageDrawable = null;
        this.mPlaceholderDrawable = null;
    }

    private void updateImageSource() {
        int i;
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.beginSection("LynxImageManager.updateImageSource");
        }
        int i2 = this.mViewWidth;
        if ((i2 > 0 && (i = this.mViewHeight) > 0) || ((i2 = this.mPreFetchWidth) > 0 && (i = this.mPreFetchHeight) > 0)) {
            tryFetchImageFromService(i2, i);
        } else {
            i = 0;
            if (this.mAutoSize) {
                i2 = 0;
                tryFetchImageFromService(i2, i);
            }
        }
        TraceEvent.endSection("LynxImageManager.updateImageSource");
    }

    private void updatePlaceholderSource() {
        int i;
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.beginSection("LynxImageManager.updatePlaceholderSource");
        }
        int i2 = this.mViewWidth;
        if ((i2 > 0 && (i = this.mViewHeight) > 0) || ((i2 = this.mPreFetchWidth) > 0 && (i = this.mPreFetchHeight) > 0)) {
            tryFetchPlaceholderFromService(i2, i);
        }
        TraceEvent.endSection("LynxImageManager.updatePlaceholderSource");
    }

    public void justSizeIfNeeded() {
        LynxBaseUI lynxBaseUI;
        if (this.mImageWidth != 0 && this.mImageHeight != 0 && this.mAutoSize && (lynxBaseUI = this.mUI) != null) {
            if (this.mAutoSizeShadowNode == null) {
                this.mAutoSizeShadowNode = lynxBaseUI.getLynxContext().findShadowNodeBySign(this.mUI.getSign());
            }
            ShadowNode shadowNode = this.mAutoSizeShadowNode;
            if (!(shadowNode instanceof AutoSizeImage)) {
                this.mNeedRetryAutoSize = true;
            } else {
                ((AutoSizeImage) shadowNode).justSizeIfNeeded(this.mAutoSize, this.mImageWidth, this.mImageHeight, this.mUI.getWidth(), this.mUI.getHeight());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateRedirectCheckResult() {
        /*
            r6 = this;
            boolean r0 = r6.mSkipRedirection
            if (r0 == 0) goto L5
            return
        L5:
            boolean r0 = r6.mEnableCheckLocalImage
            if (r0 != 0) goto La
            return
        La:
            r0 = 2
            boolean r3 = r6.isDirty(r0)
            r0 = 4
            boolean r2 = r6.isDirty(r0)
            r4 = 0
            if (r3 == 0) goto Lb5
            com.lynx.tasm.behavior.ui.image.LynxImageLoader r1 = r6.mImageLoader
            java.lang.String r0 = r6.mSrc
            boolean r0 = r1.canParseUrl(r0)
            if (r0 == 0) goto La9
            com.lynx.tasm.resourceprovider.media.OptionalBool r0 = com.lynx.tasm.resourceprovider.media.OptionalBool.FALSE
            r6.mSrcRedirectCheckResult = r0
        L27:
            com.lynx.tasm.resourceprovider.media.OptionalBool r1 = r6.mSrcRedirectCheckResult
            com.lynx.tasm.resourceprovider.media.OptionalBool r0 = com.lynx.tasm.resourceprovider.media.OptionalBool.FALSE
            if (r1 == r0) goto Lb5
            com.lynx.tasm.resourceprovider.LynxResourceRequest r5 = new com.lynx.tasm.resourceprovider.LynxResourceRequest
            java.lang.String r1 = r6.mSrc
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r0 = com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType.LynxResourceTypeImage
            r5.<init>(r1, r0)
        L36:
            if (r2 == 0) goto L55
            com.lynx.tasm.behavior.ui.image.LynxImageLoader r1 = r6.mImageLoader
            java.lang.String r0 = r6.mPlaceholder
            boolean r0 = r1.canParseUrl(r0)
            if (r0 == 0) goto L9e
            com.lynx.tasm.resourceprovider.media.OptionalBool r0 = com.lynx.tasm.resourceprovider.media.OptionalBool.FALSE
            r6.mPlaceHolderRedirectCheckResult = r0
        L46:
            com.lynx.tasm.resourceprovider.media.OptionalBool r1 = r6.mPlaceHolderRedirectCheckResult
            com.lynx.tasm.resourceprovider.media.OptionalBool r0 = com.lynx.tasm.resourceprovider.media.OptionalBool.FALSE
            if (r1 == r0) goto L55
            com.lynx.tasm.resourceprovider.LynxResourceRequest r4 = new com.lynx.tasm.resourceprovider.LynxResourceRequest
            java.lang.String r1 = r6.mPlaceholder
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r0 = com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType.LynxResourceTypeImage
            r4.<init>(r1, r0)
        L55:
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
            if (r1 != r0) goto L89
            boolean r0 = r6.mAsyncRedirect
            if (r0 == 0) goto L89
            if (r5 != 0) goto L7f
            if (r4 == 0) goto L7e
        L6b:
            long r2 = r6.dirtyFlags
            r0 = -5
            long r2 = r2 & r0
            r6.dirtyFlags = r2
        L72:
            java.util.concurrent.Executor r1 = com.lynx.tasm.core.LynxThreadPool.getBriefIOExecutor()
            X.0zGX r0 = new X.0zGX
            r0.<init>()
            r1.execute(r0)
        L7e:
            return
        L7f:
            long r2 = r6.dirtyFlags
            r0 = -3
            long r2 = r2 & r0
            r6.dirtyFlags = r2
            if (r4 == 0) goto L72
            goto L6b
        L89:
            if (r5 == 0) goto L93
            com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher r0 = r6.mMediaResourceFetcher
            java.lang.String r0 = r0.shouldRedirectUrl(r5)
            r6.mSrc = r0
        L93:
            if (r4 == 0) goto L7e
            com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher r0 = r6.mMediaResourceFetcher
            java.lang.String r0 = r0.shouldRedirectUrl(r4)
            r6.mPlaceholder = r0
            return
        L9e:
            com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher r1 = r6.mMediaResourceFetcher
            java.lang.String r0 = r6.mPlaceholder
            com.lynx.tasm.resourceprovider.media.OptionalBool r0 = r1.isLocalResource(r0)
            r6.mPlaceHolderRedirectCheckResult = r0
            goto L46
        La9:
            com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher r1 = r6.mMediaResourceFetcher
            java.lang.String r0 = r6.mSrc
            com.lynx.tasm.resourceprovider.media.OptionalBool r0 = r1.isLocalResource(r0)
            r6.mSrcRedirectCheckResult = r0
            goto L27
        Lb5:
            r5 = r4
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.image.LynxImageManager.updateRedirectCheckResult():void");
    }

    public void updateNodeProps() {
        LynxScaleTypeDrawable lynxScaleTypeDrawable;
        LynxScaleTypeDrawable lynxScaleTypeDrawable2;
        if (isDirty(2048L) && (this.mDisableDefaultResize || this.mAutoSize || this.mEnableResourceHint)) {
            this.dirtyFlags &= -2049;
        }
        if (isDirty(16L) && this.mImageDrawable != null) {
            this.mImageDrawable = new LynxScaleTypeDrawable(this.mImageDrawable.getContent(), this.mMode);
        }
        if (isDirty(8L) && (lynxScaleTypeDrawable2 = this.mImageDrawable) != null) {
            lynxScaleTypeDrawable2.setCapInsets(this.mCapInsets, this.mCapInsetsScale);
        }
        if (isDirty(128L) && (lynxScaleTypeDrawable = this.mImageDrawable) != null) {
            lynxScaleTypeDrawable.setColorFilter(this.mColorFilter);
        }
        if (isDirty(4L)) {
            releaseImage(this.mCurPlaceholderRequest);
            releaseDrawable(this.mPlaceholderDrawable);
            this.mCurPlaceholderRequest = null;
            this.mPlaceholderDrawable = null;
            updatePlaceholderSource();
        }
        if (isDirty(2L) || isDirty(32L) || isDirty(2048L)) {
            if (!this.mDeferInvalidation) {
                releaseImage(this.mCurImageRequest);
                releaseDrawable(this.mImageDrawable);
                this.mImageDrawable = null;
                this.mCurImageRequest = null;
                this.mImageWidth = 0;
                this.mImageHeight = 0;
            } else {
                this.mPreImageRequestInfo = this.mCurImageRequest;
            }
            updateImageSource();
        }
        if (isDirty(512L) || isDirty(1024L) || isDirty(4096L)) {
            configureBounds(this.mImageDrawable);
            configureBounds(this.mPlaceholderDrawable);
            float[] fArr = this.mBorderRadius;
            if (fArr != null && fArr.length > 0) {
                if (this.mInnerClipPathForBorderRadius == null) {
                    this.mInnerClipPathForBorderRadius = new BackgroundDrawable.RoundRectPath();
                }
                this.mInnerClipPathForBorderRadius.updateValue(new Rect(this.mPaddingLeft, this.mPaddingTop, this.mViewWidth - this.mPaddingRight, this.mViewHeight - this.mPaddingBottom), this.mBorderRadius, this.mBorderWidthRect, 1.0f, false);
            }
        }
        if (this.mNeedRetryAutoSize) {
            this.mNeedRetryAutoSize = false;
            if (this.mAutoSize) {
                justSizeIfNeeded();
            }
        }
        this.dirtyFlags = 0L;
    }

    public void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
    }

    public void setDeferInvalidation(boolean z) {
        this.mDeferInvalidation = z;
    }

    public void setDisableDefaultPlaceholder(boolean z) {
        this.mDisableDefaultPlaceholder = z;
    }

    public void setDisableDefaultResize(boolean z) {
        this.mDisableDefaultResize = z;
    }

    public void setEnableCustomGifDecoder(boolean z) {
        this.mEnableCustomGifDecoder = z;
    }

    public void setEnableResourceHint(boolean z) {
        this.mEnableResourceHint = z;
    }

    public void setExtraLoadInfo(boolean z) {
        this.mEnableExtraLoadInfo = z;
    }

    public void setImageConfig(Bitmap.Config config) {
        this.mBitmapConfig = config;
    }

    public void setIsPixelated(boolean z) {
        this.mIsPixelated = z;
    }

    public void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
        this.mUI = lynxBaseUI;
    }

    public void setSkipRedirection(boolean z) {
        this.mSkipRedirection = z;
    }

    public void releaseImage(ImageRequestInfo imageRequestInfo) {
        if (imageRequestInfo != null) {
            this.mImageLoader.releaseImage(imageRequestInfo);
        }
    }

    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.mLoopCount = i;
    }

    private boolean isDirty(long j) {
        if ((j & this.dirtyFlags) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.ui.image.LynxImageManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxImageManager.this.invalidate();
            }
        });
    }

    public void releaseDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mImageLoader.releaseAnimDrawable(drawable.getCurrent());
        }
    }

    public void setAsyncRequest(boolean z) {
        if (this.mEnableAsyncRequest != z) {
            this.mEnableAsyncRequest = z;
            this.dirtyFlags |= 256;
        }
    }

    public void setAutoSize(boolean z) {
        if (z != this.mAutoSize) {
            this.mAutoSize = z;
            this.dirtyFlags |= 64;
        }
    }

    public void setBorderRadius(float[] fArr) {
        this.mBorderRadius = fArr;
        this.dirtyFlags |= 4096;
    }

    public void setLocalCache(Dynamic dynamic) {
        ImageUtils.LocalCacheState localCache = ImageUtils.parseLocalCache(dynamic);
        this.mUseLocalCache = localCache.mUseLocalCache;
        this.mAwaitLocalCache = localCache.mAwaitLocalCache;
    }

    public void onDraw(Canvas canvas) {
        Path path;
        canvas.save();
        BackgroundDrawable.RoundRectPath roundRectPath = this.mInnerClipPathForBorderRadius;
        if (roundRectPath != null && (path = roundRectPath.path) != null) {
            canvas.clipPath(path);
        }
        LynxScaleTypeDrawable lynxScaleTypeDrawable = this.mPlaceholderDrawable;
        if (lynxScaleTypeDrawable != null) {
            lynxScaleTypeDrawable.draw(canvas);
        }
        LynxScaleTypeDrawable lynxScaleTypeDrawable2 = this.mImageDrawable;
        if (lynxScaleTypeDrawable2 != null) {
            lynxScaleTypeDrawable2.draw(canvas);
        }
        canvas.restore();
    }

    public void sendCustomEvent(String str) {
        LynxBaseUI lynxBaseUI;
        if (this.mContext != null && (lynxBaseUI = this.mUI) != null) {
            this.mContext.getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxBaseUI.getSign(), str));
        }
    }

    public void setBlurRadius(String str) {
        if (!TextUtils.equals(str, this.mBlurRadius)) {
            this.mBlurRadius = str;
            this.dirtyFlags |= 32;
        }
    }

    public void setCapInsets(String str) {
        if (!TextUtils.equals(str, this.mCapInsets)) {
            this.mCapInsets = str;
            this.dirtyFlags |= 8;
        }
    }

    public void setCapInsetsBackUp(String str) {
        if (!TextUtils.equals(str, this.mCapInsets)) {
            this.mCapInsets = str;
            this.dirtyFlags |= 8;
        }
    }

    public void setCapInsetsScale(String str) {
        if (!TextUtils.equals(str, this.mCapInsetsScale)) {
            this.mCapInsetsScale = str;
            this.dirtyFlags |= 8;
        }
    }

    public void setMode(String str) {
        ScalingUtils.ScaleType mode = getMode(str);
        if (!Objects.equals(mode, this.mMode)) {
            this.mMode = mode;
            this.dirtyFlags |= 16;
        }
    }

    public void setPlaceholder(String str) {
        if (!TextUtils.equals(str, this.mPlaceholder)) {
            this.mPlaceholder = str;
            this.dirtyFlags |= 4;
        }
    }

    public void setPreFetchHeight(String str) {
        this.mPreFetchHeight = (int) UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics());
    }

    public void setPreFetchWidth(String str) {
        this.mPreFetchWidth = (int) UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics());
    }

    public void setSrc(String str) {
        if (!TextUtils.equals(str, this.mSrc)) {
            this.mSrc = str;
            this.dirtyFlags |= 2;
        }
    }

    public ScalingUtils.ScaleType getMode(String str) {
        if ("aspectFit".equals(str)) {
            return ScalingUtils.ScaleType.FIT_CENTER;
        }
        if ("aspectFill".equals(str)) {
            return ScalingUtils.ScaleType.CENTER_CROP;
        }
        if ("center".equals(str)) {
            return ScalingUtils.ScaleType.CENTER;
        }
        return ScalingUtils.ScaleType.FIT_XY;
    }

    public void sendExtraLoadEvent(JSONObject jSONObject) throws JSONException {
        LynxBaseUI lynxBaseUI;
        Object obj;
        if (this.mContext != null && (lynxBaseUI = this.mUI) != null && this.mEnableExtraLoadInfo && jSONObject != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseUI.getSign(), TrackLoadSettingsAtom.TYPE);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    obj = jSONObject.get(next);
                } catch (JSONException e) {
                    LLog.e("LynxImageManager", e.getMessage());
                    obj = null;
                }
                lynxDetailEvent.addDetail(next, obj);
            }
        }
    }

    public void setImageConfig(String str) {
        if (str != null && !str.equalsIgnoreCase("")) {
            if (str.equalsIgnoreCase("RGB_565")) {
                this.mBitmapConfig = Bitmap.Config.RGB_565;
                return;
            } else {
                if (!str.equalsIgnoreCase("ARGB_8888")) {
                    return;
                }
                this.mBitmapConfig = Bitmap.Config.ARGB_8888;
                return;
            }
        }
        this.mBitmapConfig = null;
    }

    public void setTintColor(String str) {
        if (!TextUtils.equals(str, this.mTintColor)) {
            this.mTintColor = str;
            if (ColorUtils.isValid(str)) {
                this.mColorFilter = new PorterDuffColorFilter(ColorUtils.parse(this.mTintColor), PorterDuff.Mode.SRC_IN);
            }
            this.dirtyFlags |= 128;
        }
    }

    public LynxImageManager(LynxContext lynxContext) {
        boolean z = true;
        this.mEnableCheckLocalImage = false;
        OptionalBool optionalBool = OptionalBool.UNDEFINED;
        this.mSrcRedirectCheckResult = optionalBool;
        this.mPlaceHolderRedirectCheckResult = optionalBool;
        this.EVENT_START_PLAY = "startplay";
        this.EVENT_CURRENT_LOOP_COMPLETE = "currentloopcomplete";
        this.EVENT_ALL_LOOP_COMPLETE = "finalloopcomplete";
        this.mColorFilter = null;
        this.mPreImageRequestInfo = null;
        this.mIsPixelated = false;
        this.mSrcLoadListener = new ImageLoadListener() { // from class: com.lynx.tasm.behavior.ui.image.LynxImageManager.1
            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onRequestSubmit(ImageRequestInfo imageRequestInfo) {
            }

            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onImageMonitorInfo(JSONObject jSONObject) throws JSONException {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mEnableExtraLoadInfo) {
                    lynxImageManager.sendExtraLoadEvent(jSONObject);
                }
            }

            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onFailure(int i, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailed src:");
                sb.append(LynxImageManager.this.mSrc);
                sb.append(",with reason:");
                sb.append(th.getMessage());
                LLog.e("LynxImageManager", StringBuilderCache.release(sb));
                int iCheckImageExceptionCategory = ImageErrorCodeUtils.checkImageExceptionCategory(i);
                String message = th.getMessage();
                if (TextUtils.isEmpty(message) && (message = Log.getStackTraceString(th)) != null && message.length() > 200) {
                    message = message.substring(0, CameraPositionSearchWaitTime.DEFAULT);
                }
                LynxError lynxError = new LynxError(iCheckImageExceptionCategory, "Android LynxImageManager loading image failed", "", "error");
                lynxError.setRootCause(message);
                LynxImageManager.this.onImageLoadError(lynxError, iCheckImageExceptionCategory, i);
            }

            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onSuccess(ImageContent imageContent, ImageRequestInfo imageRequestInfo, ImageInfo imageInfo) {
                if (!TextUtils.equals(imageRequestInfo.getUrl(), LynxImageManager.this.mCurImageRequest.getUrl())) {
                    return;
                }
                if (imageContent != null) {
                    if (LynxImageManager.this.mIsPixelated) {
                        imageContent.setFilterBitmap(false);
                    }
                    if (imageInfo.isAnim()) {
                        imageContent.setCallback(LynxImageManager.this);
                    }
                }
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mDeferInvalidation) {
                    lynxImageManager.releaseImage(lynxImageManager.mPreImageRequestInfo);
                    LynxImageManager lynxImageManager2 = LynxImageManager.this;
                    lynxImageManager2.releaseDrawable(lynxImageManager2.mImageDrawable);
                    LynxImageManager lynxImageManager3 = LynxImageManager.this;
                    lynxImageManager3.mPreImageRequestInfo = null;
                    lynxImageManager3.mImageDrawable = null;
                }
                LynxImageManager.this.mImageDrawable = new LynxScaleTypeDrawable(imageContent, LynxImageManager.this.mMode);
                if (!TextUtils.isEmpty(LynxImageManager.this.mCapInsets)) {
                    LynxImageManager lynxImageManager4 = LynxImageManager.this;
                    lynxImageManager4.mImageDrawable.setCapInsets(lynxImageManager4.mCapInsets, lynxImageManager4.mCapInsetsScale);
                }
                LynxImageManager.this.mImageWidth = imageInfo.getWidth();
                LynxImageManager.this.mImageHeight = imageInfo.getHeight();
                LynxImageManager.this.justSizeIfNeeded();
                LynxImageManager lynxImageManager5 = LynxImageManager.this;
                ColorFilter colorFilter = lynxImageManager5.mColorFilter;
                if (colorFilter != null) {
                    lynxImageManager5.mImageDrawable.setColorFilter(colorFilter);
                }
                LynxImageManager lynxImageManager6 = LynxImageManager.this;
                lynxImageManager6.configureBounds(lynxImageManager6.mImageDrawable);
                LynxImageManager lynxImageManager7 = LynxImageManager.this;
                lynxImageManager7.onImageLoadSuccess(lynxImageManager7.mImageWidth, lynxImageManager7.mImageHeight);
                LynxImageManager.this.invalidate();
            }
        };
        this.mPlaceHolderListener = new ImageLoadListener() { // from class: com.lynx.tasm.behavior.ui.image.LynxImageManager.2
            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onFailure(int i, Throwable th) {
            }

            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onImageMonitorInfo(JSONObject jSONObject) {
            }

            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onRequestSubmit(ImageRequestInfo imageRequestInfo) {
            }

            @Override // com.lynx.tasm.image.model.ImageLoadListener
            public void onSuccess(ImageContent imageContent, ImageRequestInfo imageRequestInfo, ImageInfo imageInfo) {
                if (!TextUtils.equals(imageRequestInfo.getUrl(), LynxImageManager.this.mCurPlaceholderRequest.getUrl())) {
                    return;
                }
                LynxImageManager.this.mPlaceholderDrawable = new LynxScaleTypeDrawable(imageContent, LynxImageManager.this.mMode);
                LynxImageManager lynxImageManager = LynxImageManager.this;
                lynxImageManager.configureBounds(lynxImageManager.mPlaceholderDrawable);
                LynxImageManager.this.invalidate();
            }
        };
        this.mAnimationListener = new AnimationListener() { // from class: com.lynx.tasm.behavior.ui.image.LynxImageManager.3
            @Override // com.lynx.tasm.image.model.AnimationListener
            public void onAnimationCurrentLoop(Drawable drawable) {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mEnableCurrentLoopEvent) {
                    lynxImageManager.sendCustomEvent("currentloopcomplete");
                }
            }

            @Override // com.lynx.tasm.image.model.AnimationListener
            public void onAnimationFinalLoop(Drawable drawable) {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mEnableAllLoopEvent) {
                    lynxImageManager.sendCustomEvent("finalloopcomplete");
                }
            }

            @Override // com.lynx.tasm.image.model.AnimationListener
            public void onAnimationStart(Drawable drawable) {
                LynxImageManager lynxImageManager = LynxImageManager.this;
                if (lynxImageManager.mEnableStartPlayEvent) {
                    lynxImageManager.sendCustomEvent("startplay");
                }
            }
        };
        this.mContext = lynxContext;
        this.mImageLoader = new LynxImageLoader(lynxContext.getImageFetcher());
        this.mMediaResourceFetcher = new LynxImageMediaFetcherProxy(lynxContext);
        if (lynxContext.getMediaResourceFetcher() == null && lynxContext.getAsyncImageInterceptor() == null) {
            z = false;
        }
        this.mAsyncRedirect = z;
        this.mEnableCheckLocalImage = lynxContext.isEnableCheckLocalImage();
    }

    public void configureBounds(Drawable drawable) {
        Rect rect = new Rect(0, 0, this.mViewWidth, this.mViewHeight);
        this.mDrawableBounds = rect;
        rect.left = (int) (rect.left + this.mBorderLeftWidth + this.mPaddingLeft);
        rect.top = (int) (rect.top + this.mBorderTopWidth + this.mPaddingTop);
        rect.right = (int) ((rect.right - this.mBorderRightWidth) - this.mPaddingRight);
        rect.bottom = (int) ((rect.bottom - this.mBorderBottomWidth) - this.mPaddingBottom);
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public void setBorderWidth(RectF rectF) {
        this.mBorderWidthRect = rectF;
        float f = rectF.top;
        float f2 = rectF.bottom;
        float f3 = rectF.left;
        float f4 = rectF.right;
        if (this.mBorderTopWidth != f) {
            this.mBorderTopWidth = f;
            this.dirtyFlags |= 1024;
        }
        if (this.mBorderLeftWidth != f3) {
            this.mBorderLeftWidth = f3;
            this.dirtyFlags |= 1024;
        }
        if (this.mBorderRightWidth != f4) {
            this.mBorderRightWidth = f4;
            this.dirtyFlags |= 1024;
        }
        if (this.mBorderBottomWidth != f2) {
            this.mBorderBottomWidth = f2;
            this.dirtyFlags |= 1024;
        }
    }

    public void setEvents(Map<String, EventsListener> map) {
        if (map == null) {
            return;
        }
        this.mEnableStartPlayEvent = false;
        this.mEnableCurrentLoopEvent = false;
        this.mEnableAllLoopEvent = false;
        this.mEnableOnLoad = false;
        this.mEnableOnError = false;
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
        if (map.containsKey("error")) {
            this.mEnableOnError = true;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.beginSection("LynxImageManager.updatePropertiesInterval");
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = stylesDiffMap.mBackingMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            strNextKey.getClass();
            switch (strNextKey.hashCode()) {
                case -1937917490:
                    if (!strNextKey.equals("cap-insets-scale")) {
                        break;
                    } else {
                        setCapInsetsScale(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case -1492006372:
                    if (!strNextKey.equals("enable-resource-hint")) {
                        break;
                    } else {
                        setEnableResourceHint(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case -1338903714:
                    if (!strNextKey.equals("skip-redirection")) {
                        break;
                    } else {
                        setSkipRedirection(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case -1138223116:
                    if (!strNextKey.equals("image-config")) {
                        break;
                    } else {
                        setImageConfig(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case -629825370:
                    if (!strNextKey.equals("loop-count")) {
                        break;
                    } else {
                        setLoopCount(stylesDiffMap.getInt(strNextKey, 0));
                        break;
                    }
                case -320982203:
                    if (!strNextKey.equals("disable-default-resize")) {
                        break;
                    } else {
                        setDisableDefaultResize(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case -256430480:
                    if (!strNextKey.equals("prefetch-width")) {
                        break;
                    } else {
                        setPreFetchWidth(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 114148:
                    if (!strNextKey.equals("src")) {
                        break;
                    } else {
                        setSrc(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 3357091:
                    if (!strNextKey.equals("mode")) {
                        break;
                    } else {
                        setMode(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 108305470:
                    if (!strNextKey.equals("async-request")) {
                        break;
                    } else {
                        setAsyncRequest(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case 207594941:
                    if (!strNextKey.equals("prefetch-height")) {
                        break;
                    } else {
                        setPreFetchHeight(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 313009824:
                    if (!strNextKey.equals("local-cache")) {
                        break;
                    } else {
                        setLocalCache(stylesDiffMap.getDynamic(strNextKey));
                        break;
                    }
                case 516005201:
                    if (!strNextKey.equals("cap-insets")) {
                        break;
                    } else {
                        setCapInsetsBackUp(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 598246771:
                    if (!strNextKey.equals("placeholder")) {
                        break;
                    } else {
                        setPlaceholder(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 681292984:
                    if (!strNextKey.equals("blur-radius")) {
                        break;
                    } else {
                        setBlurRadius(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 1198809474:
                    if (!strNextKey.equals("disable-default-placeholder")) {
                        break;
                    } else {
                        setDisableDefaultPlaceholder(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case 1439562083:
                    if (!strNextKey.equals("autoplay")) {
                        break;
                    } else {
                        setAutoPlay(stylesDiffMap.getBoolean(strNextKey, true));
                        break;
                    }
                case 1515751784:
                    if (!strNextKey.equals("capInsets")) {
                        break;
                    } else {
                        setCapInsets(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 1615092063:
                    if (!strNextKey.equals("auto-size")) {
                        break;
                    } else {
                        setAutoSize(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case 1739487650:
                    if (!strNextKey.equals("defer-src-invalidation")) {
                        break;
                    } else {
                        setDeferInvalidation(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case 1860054545:
                    if (!strNextKey.equals("tint-color")) {
                        break;
                    } else {
                        setTintColor(stylesDiffMap.getString(strNextKey));
                        break;
                    }
                case 1998893929:
                    if (!strNextKey.equals("enable-custom-gif-decoder")) {
                        break;
                    } else {
                        setEnableCustomGifDecoder(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
                case 2141225912:
                    if (!strNextKey.equals("extra-load-info")) {
                        break;
                    } else {
                        setExtraLoadInfo(stylesDiffMap.getBoolean(strNextKey, false));
                        break;
                    }
            }
        }
        updateRedirectCheckResult();
        TraceEvent.endSection("LynxImageManager.updatePropertiesInterval");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        UIThreadUtils.removeCallbacks(runnable, drawable);
    }

    public void onImageLoadSuccess(int i, int i2) {
        if (this.mEnableOnLoad) {
            sendLoadEvent(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$0(boolean z, boolean z2) {
        if (z) {
            this.dirtyFlags |= 2;
        }
        if (z2) {
            this.dirtyFlags |= 4;
        }
        onNodeReady();
    }

    public void tryFetchPlaceholderFromService(int i, int i2) {
        ImageRequestInfo imageRequestInfoCreateImageRequest;
        if (this.mImageDrawable == null && (imageRequestInfoCreateImageRequest = createImageRequest(i, i2, this.mPlaceholder)) != null) {
            this.mCurPlaceholderRequest = imageRequestInfoCreateImageRequest;
            this.mImageLoader.fetchImage(imageRequestInfoCreateImageRequest, this.mPlaceHolderListener, null, this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRedirectCheckResult$1(LynxResourceRequest lynxResourceRequest, LynxResourceRequest lynxResourceRequest2) {
        final boolean z;
        final boolean z2 = true;
        if (lynxResourceRequest != null) {
            this.mPlaceholder = this.mMediaResourceFetcher.shouldRedirectUrl(lynxResourceRequest);
            z = true;
        } else {
            z = false;
        }
        if (lynxResourceRequest2 != null) {
            this.mSrc = this.mMediaResourceFetcher.shouldRedirectUrl(lynxResourceRequest2);
        } else {
            z2 = false;
        }
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zGY
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$null$0(z2, z);
            }
        });
    }

    private void sendLoadEvent(int i, int i2) {
        LynxBaseUI lynxBaseUI;
        if (this.mContext != null && (lynxBaseUI = this.mUI) != null && !this.mEnableExtraLoadInfo) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseUI.getSign(), TrackLoadSettingsAtom.TYPE);
            lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
            lynxDetailEvent.addDetail("width", Integer.valueOf(i));
            this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    public void pauseAnimation(ReadableMap readableMap, Callback callback) {
        LynxScaleTypeDrawable lynxScaleTypeDrawable = this.mImageDrawable;
        if (lynxScaleTypeDrawable != null && this.mImageLoader.pauseAnimation(lynxScaleTypeDrawable.getAnimDrawable())) {
            callback.invoke(0, "Animation paused.");
        } else {
            callback.invoke(4, "Not support pause yet");
        }
    }

    public void resumeAnimation(ReadableMap readableMap, Callback callback) {
        LynxScaleTypeDrawable lynxScaleTypeDrawable = this.mImageDrawable;
        if (lynxScaleTypeDrawable != null && this.mImageLoader.resumeAnimation(lynxScaleTypeDrawable.getAnimDrawable())) {
            callback.invoke(0, "Animation resumed.");
        } else {
            callback.invoke(4, "Not support resume yet");
        }
    }

    public void startAnimate(ReadableMap readableMap, Callback callback) {
        LynxScaleTypeDrawable lynxScaleTypeDrawable = this.mImageDrawable;
        if (lynxScaleTypeDrawable != null && this.mImageLoader.startAnimation(lynxScaleTypeDrawable.getAnimDrawable())) {
            callback.invoke(0, "Animation started.");
        } else {
            callback.invoke(4, "Not support start yet");
        }
    }

    public void stopAnimation(ReadableMap readableMap, Callback callback) {
        LynxScaleTypeDrawable lynxScaleTypeDrawable = this.mImageDrawable;
        if (lynxScaleTypeDrawable != null && this.mImageLoader.stopAnimation(lynxScaleTypeDrawable.getAnimDrawable())) {
            callback.invoke(0, "Animation stopped.");
        } else {
            callback.invoke(4, "Not support stop yet");
        }
    }

    public void tryFetchImageFromService(int i, int i2) {
        AnimationListener animationListener;
        if (!this.mEnableAllLoopEvent && !this.mEnableStartPlayEvent && !this.mEnableCurrentLoopEvent) {
            animationListener = null;
        } else {
            animationListener = this.mAnimationListener;
        }
        ImageRequestInfo imageRequestInfoCreateImageRequest = createImageRequest(i, i2, this.mSrc);
        if (imageRequestInfoCreateImageRequest != null) {
            this.mCurImageRequest = imageRequestInfoCreateImageRequest;
            this.mImageLoader.fetchImage(imageRequestInfoCreateImageRequest, this.mSrcLoadListener, animationListener, this.mContext);
        }
    }

    public void onImageLoadError(LynxError lynxError, int i, int i2) {
        handlerFailure(lynxError, i, i2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        UIThreadUtils.runOnUiThreadAtTime(runnable, drawable, j);
    }

    private void handlerFailure(LynxError lynxError, int i, int i2) {
        LynxBaseUI lynxBaseUI;
        if (this.mContext != null && (lynxBaseUI = this.mUI) != null) {
            lynxError.addCustomInfo("node_index", Integer.toString(lynxBaseUI.getNodeIndex()));
            if (this.mEnableOnError) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.mUI.getSign(), "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(lynxError.getSummaryMessage());
                sb.append(": ");
                sb.append(lynxError.getRootCause());
                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                lynxDetailEvent.addDetail("lynx_categorized_code", Integer.valueOf(i));
                lynxDetailEvent.addDetail("error_code", Integer.valueOf(i2));
                this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
            lynxError.addCustomInfo("image_categorized_code", String.valueOf(i));
            this.mContext.reportResourceError(this.mSrc, "image", lynxError);
        }
    }

    private ImageRequestInfo createImageRequest(int i, int i2, String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ImageRequestInfoBuilder imageRequestInfoBuilder = new ImageRequestInfoBuilder();
        imageRequestInfoBuilder.setUrl(str);
        imageRequestInfoBuilder.setResizeWidth(i);
        imageRequestInfoBuilder.setResizeHeight(i2);
        imageRequestInfoBuilder.setLoopCount(this.mLoopCount);
        imageRequestInfoBuilder.setCallerContext(this.mContext.getFrescoCallerContext());
        imageRequestInfoBuilder.setEnableAnimationAutoPlay(this.mAutoPlay);
        if (!this.mDisableDefaultResize && !this.mAutoSize) {
            z = true;
        } else {
            z = false;
        }
        imageRequestInfoBuilder.setEnableDownSampling(z);
        imageRequestInfoBuilder.setEnableAsyncRequest(this.mEnableAsyncRequest);
        imageRequestInfoBuilder.setEnableGifLiteDecoder(this.mEnableCustomGifDecoder);
        imageRequestInfoBuilder.setEnableResourceHint(this.mEnableResourceHint);
        Bitmap.Config config = this.mBitmapConfig;
        if (config != null) {
            imageRequestInfoBuilder.setBitmapConfig(config);
        }
        if (this.mContext.getEnableImageSmallDiskCache()) {
            imageRequestInfoBuilder.setDiskCacheChoice(1);
        }
        if (this.mContext.getImageCustomParam() != null) {
            imageRequestInfoBuilder.setCustomParam(this.mContext.getImageCustomParam());
        }
        if (!TextUtils.isEmpty(this.mBlurRadius)) {
            float pxWithDisplayMetrics = UnitUtils.toPxWithDisplayMetrics(this.mBlurRadius, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics());
            if (pxWithDisplayMetrics > 0.0f) {
                ImageBlurPostProcessor imageBlurPostProcessor = new ImageBlurPostProcessor((int) pxWithDisplayMetrics);
                ArrayList arrayList = new ArrayList();
                arrayList.add(imageBlurPostProcessor);
                imageRequestInfoBuilder.setBitmapPostProcessor(arrayList);
            }
        }
        return imageRequestInfoBuilder.build();
    }

    public void onLayoutUpdated(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i <= 0 && i2 <= 0) {
            return;
        }
        int i7 = this.mViewWidth;
        if (i != i7 || i2 != this.mViewHeight) {
            if (i > i7 || i2 > this.mViewHeight) {
                this.dirtyFlags |= 2048;
            }
            this.mViewWidth = i;
            this.mViewHeight = i2;
            this.dirtyFlags |= 512;
        }
        if (this.mPaddingTop != i5 || this.mPaddingRight != i4 || this.mPaddingBottom != i6 || this.mPaddingLeft != i3) {
            this.mPaddingTop = i5;
            this.mPaddingRight = i4;
            this.mPaddingLeft = i3;
            this.mPaddingBottom = i6;
            this.dirtyFlags |= 512;
        }
    }
}
