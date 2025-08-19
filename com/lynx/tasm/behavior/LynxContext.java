package com.lynx.tasm.behavior;

import O.O;
import X.AbstractC1804630wx8;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.devtoolwrapper.LynxBaseInspectorOwner;
import com.lynx.jsbridge.JSModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.EmbeddedMode;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.ListNodeInfoFetcher;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIExposure;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.core.JSProxy;
import com.lynx.tasm.fluency.FluencyTraceHelper;
import com.lynx.tasm.fontface.FontFace;
import com.lynx.tasm.image.model.LynxImageFetcher;
import com.lynx.tasm.loader.LynxFontFaceLoader;
import com.lynx.tasm.provider.LynxProviderRegistry;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.utils.FontFaceParser;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public abstract class LynxContext extends LynxBaseContext implements ExceptionHandler {
    public static boolean sSupportUsageHint = true;
    public EmbeddedMode embeddedMode;
    public LynxFontFaceLoader.Loader fontLoader;
    public LynxGenericResourceFetcher genericResourceFetcher;
    public ImageInterceptor mAsyncImageInterceptor;
    public final Map<String, ReadableMap> mCSSFontFaces;
    public JavaOnlyMap mCSSKeyframes;
    public HashMap<String, Object> mContextData;
    public boolean mEnableAsyncImageCallback;
    public Boolean mEnableAsyncLoadImage;
    public boolean mEnableAutoConcurrency;
    public boolean mEnableAutoExpose;
    public boolean mEnableImageResourceHint;
    public boolean mEnableImageSmallDiskCache;
    public boolean mEnableVSyncAligned;
    public EventEmitter mEventEmitter;
    public UIExposure mExposure;
    public Map<String, AbstractC1804630wx8> mExtensionModules;
    public FluencyTraceHelper mFluencyTraceHelper;
    public Float mFontScale;
    public boolean mForceDarkAllowed;
    public boolean mForceImageAsyncRequest;
    public Object mFrescoCallerContext;
    public Map<String, String> mImageCustomParams;
    public LynxImageFetcher mImageFetcher;
    public ImageInterceptor mImageInterceptor;
    public boolean mInPreLoad;
    public int mInstanceId;
    public WeakReference<LynxIntersectionObserverManager> mIntersectionObserverManager;
    public String mJSGroupThreadName;
    public WeakReference<JSProxy> mJSProxy;
    public ListNodeInfoFetcher mListNodeInfoFetcher;
    public LynxBooleanOption mLongTaskMonitorEnabled;
    public Object mLynxExtraData;
    public String mLynxSessionId;
    public WeakReference<LynxUIOwner> mLynxUIOwner;
    public WeakReference<LynxView> mLynxView;
    public LynxViewClient mLynxViewClient;
    public PageConfig mPageConfig;
    public Map<String, FontFace> mParsedFontFace;
    public List<PatchFinishListener> mPatchFinishListeners;
    public boolean mPrefetchImageOnCreate;
    public WeakReference<ShadowNodeOwner> mShadowNodeOwnerRef;
    public Map<String, Object> mSharedData;
    public String mTemplateUrl;
    public TouchEventDispatcher mTouchEventDispatcher;
    public UIBody mUIBody;
    public DisplayMetrics mVirtualScreenMetrics;
    public LynxMediaResourceFetcher mediaResourceFetcher;
    public LynxProviderRegistry providerRegistry;
    public LynxTemplateResourceFetcher templateResourceFetcher;

    public abstract void handleException(Exception exc);

    public void handleException(Exception exc, int i) {
    }

    public void handleException(Exception exc, int i, JSONObject jSONObject) {
    }

    public void handleException(Exception exc, JSONObject jSONObject) {
    }

    public void handleLynxError(LynxError lynxError) {
    }

    public ImageInterceptor getAsyncImageInterceptor() {
        return this.mAsyncImageInterceptor;
    }

    public HashMap getContextData() {
        return this.mContextData;
    }

    public boolean getEnableAutoConcurrency() {
        return this.mEnableAutoConcurrency;
    }

    public boolean getEnableImageResourceHint() {
        return this.mEnableImageResourceHint;
    }

    public boolean getEnableImageSmallDiskCache() {
        return this.mEnableImageSmallDiskCache;
    }

    public boolean getEnableVSyncAligned() {
        return this.mEnableVSyncAligned;
    }

    public EventEmitter getEventEmitter() {
        return this.mEventEmitter;
    }

    public UIExposure getExposure() {
        return this.mExposure;
    }

    public Map<String, AbstractC1804630wx8> getExtensionModules() {
        return this.mExtensionModules;
    }

    public LynxFontFaceLoader.Loader getFontLoader() {
        return this.fontLoader;
    }

    public boolean getForceDarkAllowed() {
        return this.mForceDarkAllowed;
    }

    public Object getFrescoCallerContext() {
        return this.mFrescoCallerContext;
    }

    public LynxGenericResourceFetcher getGenericResourceFetcher() {
        return this.genericResourceFetcher;
    }

    public Map<String, String> getImageCustomParam() {
        return this.mImageCustomParams;
    }

    public LynxImageFetcher getImageFetcher() {
        return this.mImageFetcher;
    }

    public int getInstanceId() {
        return this.mInstanceId;
    }

    public String getJSGroupThreadName() {
        return this.mJSGroupThreadName;
    }

    public ListNodeInfoFetcher getListNodeInfoFetcher() {
        return this.mListNodeInfoFetcher;
    }

    public LynxBooleanOption getLongTaskMonitorEnabled() {
        return this.mLongTaskMonitorEnabled;
    }

    public Object getLynxExtraData() {
        return this.mLynxExtraData;
    }

    public LynxViewClient getLynxViewClient() {
        return this.mLynxViewClient;
    }

    public LynxMediaResourceFetcher getMediaResourceFetcher() {
        return this.mediaResourceFetcher;
    }

    public List<PatchFinishListener> getPatchFinishListeners() {
        return this.mPatchFinishListeners;
    }

    public LynxProviderRegistry getProviderRegistry() {
        return this.providerRegistry;
    }

    public DisplayMetrics getScreenMetrics() {
        return this.mVirtualScreenMetrics;
    }

    public LynxTemplateResourceFetcher getTemplateResourceFetcher() {
        return this.templateResourceFetcher;
    }

    public String getTemplateUrl() {
        return this.mTemplateUrl;
    }

    public TouchEventDispatcher getTouchEventDispatcher() {
        return this.mTouchEventDispatcher;
    }

    public UIBody getUIBody() {
        return this.mUIBody;
    }

    public ImageInterceptor imageInterceptor() {
        return this.mImageInterceptor;
    }

    public boolean isEnableAsyncImageCallback() {
        return this.mEnableAsyncImageCallback;
    }

    public boolean isForceImageAsyncRequest() {
        return this.mForceImageAsyncRequest;
    }

    public boolean isInPreLoad() {
        return this.mInPreLoad;
    }

    public boolean isPrefetchImageOnCreate() {
        return this.mPrefetchImageOnCreate;
    }

    public void clearExposure() {
        UIExposure uIExposure = this.mExposure;
        if (uIExposure != null) {
            uIExposure.clear();
        }
    }

    public boolean enableEventReporter() {
        return !isEmbeddedModeOn();
    }

    public boolean enableTiming() {
        return !isEmbeddedModeOn();
    }

    @Override // com.lynx.tasm.behavior.LynxBaseContext
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // com.lynx.tasm.behavior.LynxBaseContext
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public String getLynxSessionID() {
        String str = this.mLynxSessionId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public void onAttachedToWindow() {
        UIExposure uIExposure = this.mExposure;
        if (uIExposure != null) {
            uIExposure.onAttachedToWindow();
        }
    }

    public boolean enableEventThrough() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.enableEventThrough();
        }
        return false;
    }

    public boolean getCssAlignWithLegacyW3c() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isCssAlignWithLegacyW3c();
        }
        return false;
    }

    public boolean getDefaultOverflowVisible() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getDefaultOverflowVisible();
        }
        return false;
    }

    public boolean getDefaultTextIncludePadding() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getDefaultTextIncludePadding();
        }
        return false;
    }

    public boolean getEnableCreateViewAsync() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableCreateViewAsync();
        }
        return false;
    }

    public boolean getEnableDisexposureWhenLynxHidden() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableDisexposureWhenLynxHidden();
        }
        return true;
    }

    public boolean getEnableEventRefactor() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableEventRefactor();
        }
        return true;
    }

    public boolean getEnableExposureUIMargin() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableExposureUIMargin();
        }
        return false;
    }

    public boolean getEnableExposureWhenLayout() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableExposureWhenLayout();
        }
        return false;
    }

    public boolean getEnableFiberArch() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableFiberArc();
        }
        return false;
    }

    public boolean getEnableFlattenTranslateZ() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableFlattenTranslateZ();
        }
        return false;
    }

    public boolean getEnableLoadImageFromService() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isEnableLoadImageFromService();
        }
        return true;
    }

    public double getEnableLynxScrollFluency() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableLynxScrollFluency();
        }
        return -1.0d;
    }

    public boolean getEnableNewIntersectionObserver() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableNewIntersectionObserver();
        }
        return false;
    }

    public boolean getEnableVsyncAlignedFlush() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getEnableVsyncAlignedFlush();
        }
        return false;
    }

    public FluencyTraceHelper getFluencyTraceHelper() {
        if (this.mFluencyTraceHelper == null) {
            this.mFluencyTraceHelper = new FluencyTraceHelper(this);
        }
        return this.mFluencyTraceHelper;
    }

    public LynxIntersectionObserverManager getIntersectionObserverManager() {
        WeakReference<LynxIntersectionObserverManager> weakReference = this.mIntersectionObserverManager;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getLongPressDuration() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getLongPressDuration();
        }
        return -1;
    }

    public LynxAccessibilityWrapper getLynxAccessibilityWrapper() {
        UIBody uIBody = this.mUIBody;
        if (uIBody != null) {
            return uIBody.getLynxAccessibilityWrapper();
        }
        return null;
    }

    public LynxUIOwner getLynxUIOwner() {
        return this.mLynxUIOwner.get();
    }

    public LynxView getLynxView() {
        WeakReference<LynxView> weakReference = this.mLynxView;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getMapContainerType() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getMapContainerType();
        }
        return 0;
    }

    public int getObserverFrameRate() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.getObserverFrameRate();
        }
        return 20;
    }

    public boolean isAsyncInitTTVideoEngine() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isAsyncInitTTVideoEngine();
        }
        return false;
    }

    public boolean isAsyncRedirect() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isAsyncRedirect();
        }
        return false;
    }

    public boolean isEmbeddedModeOn() {
        if (this.embeddedMode != EmbeddedMode.UNSET) {
            return true;
        }
        return false;
    }

    public boolean isEnableAsyncLoadImage() {
        Boolean bool = this.mEnableAsyncLoadImage;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isEnableAsyncRequestImage() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isEnableAsyncRequestImage();
        }
        return false;
    }

    public boolean isEnableCheckLocalImage() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isEnableCheckLocalImage();
        }
        return true;
    }

    public boolean isEnableNewGesture() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isEnableNewGesture();
        }
        return false;
    }

    public boolean isNewClipModeEnabled() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isNewClipModeEnabled();
        }
        return false;
    }

    public boolean isSyncImageAttach() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isSyncImageAttach();
        }
        return true;
    }

    public boolean isTextBoringLayoutEnabled() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isTextBoringLayoutEnabled();
        }
        return false;
    }

    public boolean isTextLayoutCacheEnabled() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isTextLayoutCacheEnabled();
        }
        return true;
    }

    public boolean isTextOverflowEnabled() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isTextOverflowEnabled();
        }
        return false;
    }

    public boolean isTextRefactorEnabled() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isTextRefactorEnabled();
        }
        return false;
    }

    public boolean isTouchMoving() {
        TouchEventDispatcher touchEventDispatcher = this.mTouchEventDispatcher;
        if (touchEventDispatcher != null) {
            return touchEventDispatcher.isTouchMoving();
        }
        return false;
    }

    public boolean isUseImagePostProcessor() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isUseImagePostProcessor();
        }
        return false;
    }

    public boolean isUseNewSwiper() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.isUseNewSwiper();
        }
        return false;
    }

    public boolean useRelativeKeyboardHeightApi() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig != null) {
            return pageConfig.useRelativeKeyboardHeightApi();
        }
        return false;
    }

    public void EnsureEventDispatcher() {
        LynxView lynxView;
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer;
        if (this.mTouchEventDispatcher == null && (lynxView = this.mLynxView.get()) != null && (iLynxUIRendererLynxUIRenderer = lynxView.lynxUIRenderer()) != null && (iLynxUIRendererLynxUIRenderer instanceof LynxUIRenderer)) {
            ((LynxUIRenderer) iLynxUIRendererLynxUIRenderer).EnsureEventDispatcher();
        }
    }

    public void destory() {
        WeakReference<LynxIntersectionObserverManager> weakReference;
        LynxIntersectionObserverManager lynxIntersectionObserverManager;
        UIExposure uIExposure = this.mExposure;
        if (uIExposure != null) {
            uIExposure.clear();
        }
        if (getEnableNewIntersectionObserver() && (weakReference = this.mIntersectionObserverManager) != null && (lynxIntersectionObserverManager = weakReference.get()) != null) {
            lynxIntersectionObserverManager.clear();
        }
    }

    public boolean getAutoExpose() {
        if (this.mEnableAutoExpose) {
            PageConfig pageConfig = this.mPageConfig;
            if (pageConfig == null) {
                LLog.e("LynxContext", "PageConfig is null.GetAutoExpose get default true!");
                return true;
            }
            return pageConfig.isAutoExpose();
        }
        return false;
    }

    public LynxBaseInspectorOwner getBaseInspectorOwner() {
        if (this.mLynxView.get() != null) {
            return this.mLynxView.get().getBaseInspectorOwner();
        }
        return null;
    }

    public float getFontScale() {
        if (this.mFontScale == null) {
            this.mFontScale = Float.valueOf(getResources().getConfiguration().fontScale);
        }
        return this.mFontScale.floatValue();
    }

    public String getPageVersion() {
        PageConfig pageConfig = this.mPageConfig;
        if (pageConfig == null) {
            LLog.e("LynxContext", "PageConfig is null.GetPageVersion get default error;");
            return "error";
        }
        return pageConfig.getPageVersion();
    }

    public Long getRuntimeId() {
        JSProxy jSProxy = this.mJSProxy.get();
        if (jSProxy != null) {
            return Long.valueOf(jSProxy.getRuntimeId());
        }
        return null;
    }

    public void onGestureRecognized() {
        TouchEventDispatcher touchEventDispatcher = this.mTouchEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.onGestureRecognized();
        }
    }

    public void initUIExposure() {
        this.mExposure = new UIExposure();
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner.get();
        if (lynxUIOwner != null) {
            this.mExposure.setRootUI(lynxUIOwner.getRootUI());
        }
        this.mExposure.setCallback(new UIExposure.ExposureCallback(new WeakReference(this)));
        this.mExposure.updateWindowSize(this);
    }

    public void reset() {
        WeakReference<LynxIntersectionObserverManager> weakReference;
        LynxIntersectionObserverManager lynxIntersectionObserverManager;
        synchronized (this.mCSSFontFaces) {
            this.mCSSFontFaces.clear();
        }
        TouchEventDispatcher touchEventDispatcher = this.mTouchEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.reset();
        }
        UIExposure uIExposure = this.mExposure;
        if (uIExposure != null) {
            uIExposure.clear();
        }
        if (getEnableNewIntersectionObserver() && (weakReference = this.mIntersectionObserverManager) != null && (lynxIntersectionObserverManager = weakReference.get()) != null) {
            lynxIntersectionObserverManager.clear();
        }
    }

    public void onPageConfigDecoded(PageConfig pageConfig) {
        this.mPageConfig = pageConfig;
    }

    public void setAsyncImageInterceptor(ImageInterceptor imageInterceptor) {
        this.mAsyncImageInterceptor = imageInterceptor;
    }

    @Override // com.lynx.tasm.behavior.LynxBaseContext, android.content.MutableContextWrapper
    public /* bridge */ /* synthetic */ void setBaseContext(Context context) {
        super.setBaseContext(context);
    }

    public void setContextData(HashMap<String, Object> map) {
        this.mContextData = map;
    }

    public void setEmbeddedMode(EmbeddedMode embeddedMode) {
        this.embeddedMode = embeddedMode;
    }

    public void setEnableAsyncImageCallback(boolean z) {
        this.mEnableAsyncImageCallback = z;
    }

    public void setEnableAutoConcurrency(boolean z) {
        this.mEnableAutoConcurrency = z;
    }

    public void setEnableAutoExpose(boolean z) {
        this.mEnableAutoExpose = z;
    }

    public void setEnableImageResourceHint(boolean z) {
        this.mEnableImageResourceHint = z;
    }

    public void setEnableImageSmallDiskCache(boolean z) {
        this.mEnableImageSmallDiskCache = z;
    }

    public void setEnableVSyncAligned(boolean z) {
        this.mEnableVSyncAligned = z;
    }

    public void setEventEmitter(EventEmitter eventEmitter) {
        this.mEventEmitter = eventEmitter;
    }

    public void setFontLoader(LynxFontFaceLoader.Loader loader) {
        this.fontLoader = loader;
    }

    public void setForceImageAsyncRequest(boolean z) {
        this.mForceImageAsyncRequest = z;
    }

    public void setFrescoCallerContext(Object obj) {
        this.mFrescoCallerContext = obj;
    }

    public void setGenericResourceFetcher(LynxGenericResourceFetcher lynxGenericResourceFetcher) {
        this.genericResourceFetcher = lynxGenericResourceFetcher;
    }

    public void setImageCustomParam(Map<String, String> map) {
        this.mImageCustomParams = map;
    }

    public void setImageFetcher(LynxImageFetcher lynxImageFetcher) {
        this.mImageFetcher = lynxImageFetcher;
    }

    public void setImageInterceptor(ImageInterceptor imageInterceptor) {
        this.mImageInterceptor = imageInterceptor;
    }

    public void setInstanceId(int i) {
        this.mInstanceId = i;
    }

    public void setJSGroupThreadName(String str) {
        this.mJSGroupThreadName = str;
    }

    public void setListNodeInfoFetcher(ListNodeInfoFetcher listNodeInfoFetcher) {
        this.mListNodeInfoFetcher = listNodeInfoFetcher;
    }

    public void setLongTaskMonitorEnabled(LynxBooleanOption lynxBooleanOption) {
        this.mLongTaskMonitorEnabled = lynxBooleanOption;
    }

    public void setLynxExtraData(Object obj) {
        this.mLynxExtraData = obj;
    }

    public void setLynxViewClient(LynxViewClient lynxViewClient) {
        this.mLynxViewClient = lynxViewClient;
    }

    public void setMediaResourceFetcher(LynxMediaResourceFetcher lynxMediaResourceFetcher) {
        this.mediaResourceFetcher = lynxMediaResourceFetcher;
    }

    public void setPrefetchImageOnCreate(boolean z) {
        this.mPrefetchImageOnCreate = z;
    }

    public void setProviderRegistry(LynxProviderRegistry lynxProviderRegistry) {
        this.providerRegistry = lynxProviderRegistry;
    }

    public void setTemplateResourceFetcher(LynxTemplateResourceFetcher lynxTemplateResourceFetcher) {
        this.templateResourceFetcher = lynxTemplateResourceFetcher;
    }

    public void setTemplateUrl(String str) {
        this.mTemplateUrl = str;
    }

    public void setTouchEventDispatcher(TouchEventDispatcher touchEventDispatcher) {
        this.mTouchEventDispatcher = touchEventDispatcher;
    }

    public void setUIBody(UIBody uIBody) {
        this.mUIBody = uIBody;
    }

    public void addUIToExposedMap(LynxBaseUI lynxBaseUI) {
        addUIToExposedMap(lynxBaseUI, null, null, null);
    }

    public void onGestureRecognized(int i) {
        TouchEventDispatcher touchEventDispatcher = this.mTouchEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.onGestureRecognized(i);
        }
    }

    public void onPropsChanged(LynxBaseUI lynxBaseUI) {
        TouchEventDispatcher touchEventDispatcher = this.mTouchEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.onPropsChanged(lynxBaseUI);
        }
    }

    public void removeAnimationKeyframe(String str) {
        JavaOnlyMap javaOnlyMap = this.mCSSKeyframes;
        if (javaOnlyMap != null) {
            javaOnlyMap.remove(str);
        }
    }

    public void removeUIFromExposedMap(LynxBaseUI lynxBaseUI) {
        removeUIFromExposedMap(lynxBaseUI, null);
    }

    public void setEnableAsyncLoadImage(boolean z) {
        this.mEnableAsyncLoadImage = Boolean.valueOf(z);
    }

    public void setIntersectionObserverManager(LynxIntersectionObserverManager lynxIntersectionObserverManager) {
        this.mIntersectionObserverManager = new WeakReference<>(lynxIntersectionObserverManager);
    }

    public void setJSProxy(JSProxy jSProxy) {
        this.mJSProxy = new WeakReference<>(jSProxy);
    }

    public void setLynxUIOwner(LynxUIOwner lynxUIOwner) {
        this.mLynxUIOwner = new WeakReference<>(lynxUIOwner);
    }

    public void setShadowNodeOwner(ShadowNodeOwner shadowNodeOwner) {
        this.mShadowNodeOwnerRef = new WeakReference<>(shadowNodeOwner);
    }

    public void unregisterPatchFinishListener(PatchFinishListener patchFinishListener) {
        List<PatchFinishListener> list = this.mPatchFinishListeners;
        if (list != null) {
            list.remove(patchFinishListener);
        }
    }

    public AbstractC1804630wx8 getExtensionModuleByKey(String str) {
        return this.mExtensionModules.get(str);
    }

    public Object getSharedData(String str) {
        Map<String, Object> map = this.mSharedData;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public void onGestureRecognized(LynxBaseUI lynxBaseUI) {
        TouchEventDispatcher touchEventDispatcher = this.mTouchEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.onGestureRecognized(lynxBaseUI);
        }
    }

    public void reportModuleCustomError(String str) {
        this.mLynxViewClient.onReceivedError(new LynxError(str, 99800));
    }

    public void reportResourceError(String str) {
        LynxViewClient lynxViewClient = this.mLynxViewClient;
        if (lynxViewClient != null) {
            lynxViewClient.onReceivedError(new LynxError(str, 39800));
        }
    }

    public void runOnTasmThread(Runnable runnable) {
        LynxView lynxView = this.mLynxView.get();
        if (lynxView != null) {
            lynxView.runOnTasmThread(runnable);
        }
    }

    public LynxBaseUI findLynxUIByComponentId(String str) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner.get();
        if (lynxUIOwner != null) {
            return lynxUIOwner.findLynxUIByComponentId(str);
        }
        return null;
    }

    public LynxBaseUI findLynxUIByName(String str) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner.get();
        if (lynxUIOwner != null) {
            return lynxUIOwner.findLynxUIByName(str);
        }
        return null;
    }

    public LynxBaseUI findLynxUIBySign(int i) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner.get();
        if (lynxUIOwner != null) {
            return lynxUIOwner.getNode(i);
        }
        return null;
    }

    public ShadowNode findShadowNodeBySign(int i) {
        ShadowNodeOwner shadowNodeOwner = this.mShadowNodeOwnerRef.get();
        if (shadowNodeOwner != null) {
            return shadowNodeOwner.getShadowNode(i);
        }
        return null;
    }

    public JSModule getJSModule(String str) {
        JSProxy jSProxy;
        WeakReference<JSProxy> weakReference = this.mJSProxy;
        if (weakReference == null || (jSProxy = weakReference.get()) == null) {
            return null;
        }
        return jSProxy.getJSModule(str);
    }

    public ReadableMap getKeyframes(String str) {
        JavaOnlyMap javaOnlyMap = this.mCSSKeyframes;
        if (javaOnlyMap == null || !javaOnlyMap.hasKey(str)) {
            return null;
        }
        return this.mCSSKeyframes.getMap(str);
    }

    public void onRootViewDraw(Canvas canvas) {
        WeakReference<LynxIntersectionObserverManager> weakReference;
        LynxIntersectionObserverManager lynxIntersectionObserverManager;
        UIExposure uIExposure = this.mExposure;
        if (uIExposure != null) {
            uIExposure.onRootViewDraw(canvas);
        }
        if (getEnableNewIntersectionObserver() && (weakReference = this.mIntersectionObserverManager) != null && (lynxIntersectionObserverManager = weakReference.get()) != null) {
            lynxIntersectionObserverManager.onRootViewDraw(canvas);
        }
    }

    public void registerPatchFinishListener(PatchFinishListener patchFinishListener) {
        if (this.mPatchFinishListeners == null) {
            this.mPatchFinishListeners = new ArrayList();
        }
        this.mPatchFinishListeners.add(patchFinishListener);
    }

    public void runOnJSThread(Runnable runnable) {
        JSProxy jSProxy;
        if (runnable == null || (jSProxy = this.mJSProxy.get()) == null) {
            return;
        }
        jSProxy.runOnJSThread(runnable);
    }

    public void setInPreLoad(boolean z) {
        this.mInPreLoad = z;
        UIBody uIBody = this.mUIBody;
        if (uIBody != null && uIBody.getBodyView() != null) {
            this.mUIBody.getBodyView().SetShouldInterceptRequestLayout(z);
        }
        EventEmitter eventEmitter = this.mEventEmitter;
        if (eventEmitter != null) {
            eventEmitter.setInPreLoad(z);
        }
    }

    public void setKeyframes(ReadableMap readableMap) {
        if (this.mCSSKeyframes == null) {
            this.mCSSKeyframes = new JavaOnlyMap();
        }
        if (readableMap != null) {
            this.mCSSKeyframes.merge(readableMap);
        }
    }

    public void setLynxView(LynxView lynxView) {
        boolean z;
        if (lynxView != null) {
            z = true;
        } else {
            z = false;
        }
        setHasLynxViewAttached(z);
        this.mLynxView = new WeakReference<>(lynxView);
        if (TextUtils.isEmpty(this.mLynxSessionId)) {
            updateLynxSessionID(lynxView);
        }
    }

    private void updateLynxSessionID(LynxView lynxView) {
        TraceEvent.beginSection("LynxContext.updateLynxSessionID");
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strValueOf2 = String.valueOf(System.identityHashCode(lynxView));
        new StringBuilder();
        this.mLynxSessionId = O.C(strValueOf, Constants.ACCEPT_TIME_SEPARATOR_SERVER, strValueOf2);
        TraceEvent.endSection("LynxContext.updateLynxSessionID");
    }

    public Map getFontFaces(String str) {
        ReadableMap readableMap;
        synchronized (this.mCSSFontFaces) {
            if (this.mCSSFontFaces.containsKey(str)) {
                readableMap = this.mCSSFontFaces.get(str);
            } else {
                readableMap = null;
            }
            if (readableMap == null) {
                return null;
            }
            return readableMap.asHashMap();
        }
    }

    public void setFontFaces(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        synchronized (this.mCSSFontFaces) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                ReadableMap map = readableMap.getMap(strNextKey);
                if (map != null) {
                    this.mCSSFontFaces.put(strNextKey, map);
                }
            }
        }
    }

    public void setForceDarkAllowed(boolean z) {
        this.mForceDarkAllowed = z;
        if (z && Build.VERSION.SDK_INT >= 29 && sSupportUsageHint && LynxFlattenUI.sSetUsageHint == null) {
            try {
                LynxFlattenUI.sSetUsageHint = RenderNode.class.getMethod("setUsageHint", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                sSupportUsageHint = false;
                LLog.e("LynxContext", "NoSuchMethodException: setUsageHint");
            }
        }
    }

    public FontFace getFontFace(String str) {
        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String strTrim = FontFaceParser.trim(str2);
            if (!TextUtils.isEmpty(strTrim)) {
                synchronized (FontFaceParser.class) {
                    if (this.mParsedFontFace == null) {
                        this.mParsedFontFace = new HashMap();
                    }
                    FontFace fontFace = this.mParsedFontFace.get(strTrim);
                    if (fontFace == null) {
                        FontFace fontFace2 = FontFaceParser.parse(this, strTrim);
                        if (fontFace2 != null) {
                            this.mParsedFontFace.put(strTrim, fontFace2);
                            return fontFace2;
                        }
                    } else {
                        return fontFace;
                    }
                }
            }
        }
        return null;
    }

    public void setExtensionModuleForKey(AbstractC1804630wx8 abstractC1804630wx8, String str) {
        if (abstractC1804630wx8 == null) {
            return;
        }
        this.mExtensionModules.put(str, abstractC1804630wx8);
    }

    public void updateScreenSize(int i, int i2) {
        DisplayMetrics displayMetrics = this.mVirtualScreenMetrics;
        displayMetrics.widthPixels = i;
        displayMetrics.heightPixels = i2;
        UIExposure uIExposure = this.mExposure;
        if (uIExposure != null) {
            uIExposure.updateWindowSize(this);
        }
    }

    public LynxBaseUI findLynxUIByIdSelector(String str, LynxBaseUI lynxBaseUI) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner.get();
        if (lynxUIOwner != null) {
            return lynxUIOwner.findLynxUIByIdSelector(str, lynxBaseUI);
        }
        return null;
    }

    public <T> T getSharedData(String str, Class<T> cls) {
        Map<String, Object> map = this.mSharedData;
        if (map == null) {
            return null;
        }
        Object obj = map.get(str);
        if (!cls.isInstance(obj)) {
            return null;
        }
        return cls.cast(obj);
    }

    public void putSharedData(String str, Object obj) {
        if (this.mSharedData == null) {
            this.mSharedData = new HashMap();
        }
        this.mSharedData.put(str, obj);
    }

    public void sendKeyEvent(int i, String str) {
        JSModule jSModule = getJSModule("GlobalEventEmitter");
        if (jSModule == null) {
            LLog.e("Lynx", "sendGlobalEvent error, can't get GlobalEventEmitter");
            return;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushString(str);
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.pushString(str);
        javaOnlyArray2.pushInt(i);
        javaOnlyArray.pushArray(javaOnlyArray2);
        jSModule.fire("emit", javaOnlyArray);
    }

    public LynxContext(Context context, DisplayMetrics displayMetrics) {
        super(context);
        this.mCSSFontFaces = new HashMap();
        this.mTouchEventDispatcher = null;
        this.mTemplateUrl = null;
        this.mJSGroupThreadName = null;
        this.mLynxViewClient = null;
        this.mLynxView = null;
        this.mExposure = null;
        this.mFrescoCallerContext = null;
        this.mEnableImageSmallDiskCache = false;
        this.mPrefetchImageOnCreate = false;
        this.mEnableAsyncImageCallback = false;
        this.mEnableImageResourceHint = false;
        this.mLongTaskMonitorEnabled = LynxBooleanOption.UNSET;
        this.mInstanceId = -1;
        this.mForceImageAsyncRequest = false;
        this.mExtensionModules = new HashMap();
        this.embeddedMode = EmbeddedMode.UNSET;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        this.mVirtualScreenMetrics = displayMetrics2;
        displayMetrics2.setTo(displayMetrics);
    }

    public void removeUIFromExposedMap(LynxBaseUI lynxBaseUI, String str) {
        if (str == null) {
            if (lynxBaseUI.getEvents() != null && (lynxBaseUI.getEvents().containsKey("uiappear") || lynxBaseUI.getEvents().containsKey("uidisappear"))) {
                if (this.mExposure == null) {
                    initUIExposure();
                }
                this.mExposure.removeUIFromExposedMap(lynxBaseUI, String.valueOf(lynxBaseUI.getSign()));
            }
            if (lynxBaseUI.getExposureID() == null) {
                return;
            }
        }
        if (this.mExposure == null) {
            initUIExposure();
        }
        this.mExposure.removeUIFromExposedMap(lynxBaseUI, str);
    }

    public void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxContext sendGlobalEvent ");
        sb.append(str);
        sb.append(" with this: ");
        sb.append(toString());
        LLog.i("LynxContext", StringBuilderCache.release(sb));
        JSModule jSModule = getJSModule("GlobalEventEmitter");
        if (jSModule == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LynxContext sendGlobalEvent failed since eventEmitter is null with this: ");
            sb2.append(toString());
            LLog.e("LynxContext", StringBuilderCache.release(sb2));
            return;
        }
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.pushString(str);
        javaOnlyArray2.pushArray(javaOnlyArray);
        jSModule.fire("emit", javaOnlyArray2);
    }

    public void reportResourceError(String str, String str2, String str3) {
        reportResourceError(39800, str, str2, str3);
    }

    public void reportResourceError(String str, String str2, LynxError lynxError) {
        if (this.mLynxViewClient != null && lynxError != null) {
            lynxError.setTemplateUrl(this.mTemplateUrl);
            lynxError.addCustomInfo("src", str);
            lynxError.addCustomInfo("type", str2);
            this.mLynxViewClient.onReceivedError(lynxError);
        }
    }

    public void reportResourceError(int i, String str, String str2, String str3) {
        reportResourceError(str, str2, new LynxError(i, str3));
    }

    public void addUIToExposedMap(LynxBaseUI lynxBaseUI, String str, JavaOnlyMap javaOnlyMap, JavaOnlyMap javaOnlyMap2) {
        if (str == null) {
            if (lynxBaseUI.getEvents() != null && (lynxBaseUI.getEvents().containsKey("uiappear") || lynxBaseUI.getEvents().containsKey("uidisappear"))) {
                if (this.mExposure == null) {
                    initUIExposure();
                }
                JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
                javaOnlyMap3.put("sendCustom", Boolean.TRUE);
                this.mExposure.addUIToExposedMap(lynxBaseUI, String.valueOf(lynxBaseUI.getSign()), null, javaOnlyMap3);
            }
            if (lynxBaseUI.getExposureID() == null) {
                return;
            }
        }
        if (this.mExposure == null) {
            initUIExposure();
        }
        this.mExposure.addUIToExposedMap(lynxBaseUI, str, javaOnlyMap, javaOnlyMap2);
    }

    public void invokeUIMethod(String str, ReadableArray readableArray, String str2, ReadableMap readableMap, Callback callback) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner.get();
        if (lynxUIOwner != null) {
            lynxUIOwner.invokeUIMethod(str, readableArray, str2, readableMap, callback);
        }
    }
}
