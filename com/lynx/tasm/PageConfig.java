package com.lynx.tasm;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ILynxUIRenderer;
import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes46.dex */
public class PageConfig {
    public boolean asyncRedirect;
    public boolean autoExpose;
    public String cliVersion;
    public String customData;
    public boolean defaultOverflowVisible;
    public boolean enableAsyncRequestImage;
    public boolean enableCheckLocalImage;
    public boolean enableEventThrough;
    public boolean enableLepusNG;
    public boolean enableLoadImageFromService;
    public String lepusVersion;
    public boolean mCssAlignWithLegacyW3c;
    public boolean mDefaultTextIncludePadding;
    public boolean mEnableA11y;
    public boolean mEnableA11yIDMutationObserver;
    public boolean mEnableAccessibilityElement;
    public boolean mEnableAsyncInitTTVideoEngine;
    public boolean mEnableCSSParser;
    public boolean mEnableCreateViewAsync;
    public boolean mEnableDisexposureWhenLynxHidden;
    public boolean mEnableEventRefactor;
    public boolean mEnableExposureUIMargin;
    public boolean mEnableExposureWhenLayout;
    public boolean mEnableFiber;
    public boolean mEnableFlattenTranslateZ;
    public double mEnableLynxScrollFluency;
    public boolean mEnableMultiTouch;
    public boolean mEnableNewAccessibility;
    public boolean mEnableNewClipMode;
    public boolean mEnableNewGesture;
    public boolean mEnableNewIntersectionObserver;
    public boolean mEnableOverlapForAccessibilityElement;
    public boolean mEnableTextBoringLayout;
    public boolean mEnableTextLayoutCache;
    public boolean mEnableTextOverflow;
    public boolean mEnableTextRefactor;
    public boolean mEnableVsyncAlignedFlush;
    public String mFilePath;
    public String mGit;
    public boolean mKeyboardCallbackUseRelativeHeight;
    public int mLongPressDuration;
    public int mMapContainerType;
    public int mObserverFrameRate;
    public boolean mPageFlatten;
    public String mReactVersion;
    public String mTapSlop;
    public String mUser;
    public String pageType;
    public String pageVersion;
    public boolean syncImageAttach;
    public String targetSdkVersion;
    public boolean useImagePostProcessor;
    public boolean useNewSwiper;

    public boolean enableEventThrough() {
        return this.enableEventThrough;
    }

    public String getCliVersion() {
        return this.cliVersion;
    }

    public String getCustomData() {
        return this.customData;
    }

    public boolean getDefaultOverflowVisible() {
        return this.defaultOverflowVisible;
    }

    public boolean getDefaultTextIncludePadding() {
        return this.mDefaultTextIncludePadding;
    }

    public boolean getEnableA11y() {
        return this.mEnableA11y;
    }

    public boolean getEnableA11yIDMutationObserver() {
        return this.mEnableA11yIDMutationObserver;
    }

    public boolean getEnableAccessibilityElement() {
        return this.mEnableAccessibilityElement;
    }

    public boolean getEnableCreateViewAsync() {
        return this.mEnableCreateViewAsync;
    }

    public boolean getEnableDisexposureWhenLynxHidden() {
        return this.mEnableDisexposureWhenLynxHidden;
    }

    public boolean getEnableEventRefactor() {
        return this.mEnableEventRefactor;
    }

    public boolean getEnableExposureUIMargin() {
        return this.mEnableExposureUIMargin;
    }

    public boolean getEnableExposureWhenLayout() {
        return this.mEnableExposureWhenLayout;
    }

    public boolean getEnableFiberArc() {
        return this.mEnableFiber;
    }

    public boolean getEnableFlattenTranslateZ() {
        return this.mEnableFlattenTranslateZ;
    }

    public double getEnableLynxScrollFluency() {
        return this.mEnableLynxScrollFluency;
    }

    public boolean getEnableMultiTouch() {
        return this.mEnableMultiTouch;
    }

    public boolean getEnableNewAccessibility() {
        return this.mEnableNewAccessibility;
    }

    public boolean getEnableNewIntersectionObserver() {
        return this.mEnableNewIntersectionObserver;
    }

    public boolean getEnableOverlapForAccessibilityElement() {
        return this.mEnableOverlapForAccessibilityElement;
    }

    public boolean getEnableVsyncAlignedFlush() {
        return this.mEnableVsyncAlignedFlush;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public String getGit() {
        return this.mGit;
    }

    public String getLepusVersion() {
        return this.lepusVersion;
    }

    public int getLongPressDuration() {
        return this.mLongPressDuration;
    }

    public int getMapContainerType() {
        return this.mMapContainerType;
    }

    public int getObserverFrameRate() {
        return this.mObserverFrameRate;
    }

    public String getPageType() {
        return this.pageType;
    }

    public String getPageVersion() {
        return this.pageVersion;
    }

    public String getReactVersion() {
        return this.mReactVersion;
    }

    public String getTapSlop() {
        return this.mTapSlop;
    }

    public String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    public String getUser() {
        return this.mUser;
    }

    public boolean isAsyncInitTTVideoEngine() {
        return this.mEnableAsyncInitTTVideoEngine;
    }

    public boolean isAsyncRedirect() {
        return this.asyncRedirect;
    }

    public boolean isAutoExpose() {
        return this.autoExpose;
    }

    public boolean isCSSParserEnabled() {
        return this.mEnableCSSParser;
    }

    public boolean isCssAlignWithLegacyW3c() {
        return this.mCssAlignWithLegacyW3c;
    }

    public boolean isEnableAsyncRequestImage() {
        return this.enableAsyncRequestImage;
    }

    public boolean isEnableCheckLocalImage() {
        return this.enableCheckLocalImage;
    }

    public boolean isEnableLepusNG() {
        return this.enableLepusNG;
    }

    public boolean isEnableLoadImageFromService() {
        return this.enableLoadImageFromService;
    }

    public boolean isEnableNewGesture() {
        return this.mEnableNewGesture;
    }

    public boolean isNewClipModeEnabled() {
        return this.mEnableNewClipMode;
    }

    public boolean isPageFlatten() {
        return this.mPageFlatten;
    }

    public boolean isSyncImageAttach() {
        return this.syncImageAttach;
    }

    public boolean isTextBoringLayoutEnabled() {
        return this.mEnableTextBoringLayout;
    }

    public boolean isTextLayoutCacheEnabled() {
        return this.mEnableTextLayoutCache;
    }

    public boolean isTextOverflowEnabled() {
        return this.mEnableTextOverflow;
    }

    public boolean isTextRefactorEnabled() {
        return this.mEnableTextRefactor;
    }

    public boolean isUseImagePostProcessor() {
        return this.useImagePostProcessor;
    }

    public boolean isUseNewSwiper() {
        return this.useNewSwiper;
    }

    public boolean useRelativeKeyboardHeightApi() {
        return this.mKeyboardCallbackUseRelativeHeight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageConfig{autoExpose=");
        sb.append(this.autoExpose);
        sb.append(", pageVersion='");
        sb.append(this.pageVersion);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCssAlignWithLegacyW3c(boolean z) {
        this.mCssAlignWithLegacyW3c = z;
    }

    public PageConfig(ReadableMap readableMap) {
        this.syncImageAttach = true;
        this.enableCheckLocalImage = true;
        this.useNewSwiper = true;
        this.enableLepusNG = true;
        this.mTapSlop = "50px";
        this.mEnableCreateViewAsync = true;
        this.mEnableAccessibilityElement = true;
        this.mEnableOverlapForAccessibilityElement = true;
        this.mEnableNewClipMode = true;
        this.mEnableEventRefactor = true;
        this.mEnableDisexposureWhenLynxHidden = true;
        this.mObserverFrameRate = 20;
        this.mLongPressDuration = -1;
        this.mPageFlatten = true;
        this.mEnableLynxScrollFluency = -1.0d;
        this.mEnableTextLayoutCache = true;
        this.autoExpose = true;
        this.pageVersion = "error";
        if (readableMap != null) {
            if (readableMap.hasKey("autoExpose")) {
                this.autoExpose = readableMap.getBoolean("autoExpose");
            }
            if (readableMap.hasKey("pageVersion")) {
                this.pageVersion = readableMap.getString("pageVersion");
            }
            if (readableMap.hasKey("enableEventThrough")) {
                this.enableEventThrough = readableMap.getBoolean("enableEventThrough");
            }
            if (readableMap.hasKey("defaultOverflowVisible")) {
                this.defaultOverflowVisible = readableMap.getBoolean("defaultOverflowVisible");
            }
            if (readableMap.hasKey("syncImageAttach")) {
                this.syncImageAttach = readableMap.getBoolean("syncImageAttach");
            }
            if (readableMap.hasKey("enableCheckLocalImage")) {
                this.enableCheckLocalImage = readableMap.getBoolean("enableCheckLocalImage");
            }
            if (readableMap.hasKey("enableAsyncRequestImage")) {
                this.enableAsyncRequestImage = readableMap.getBoolean("enableAsyncRequestImage");
            }
            if (readableMap.hasKey("useImagePostProcessor")) {
                this.useImagePostProcessor = readableMap.getBoolean("useImagePostProcessor");
            }
            if (readableMap.hasKey("enableNewImage")) {
                this.enableLoadImageFromService = readableMap.getBoolean("enableNewImage");
            }
            if (readableMap.hasKey("asyncRedirect")) {
                this.asyncRedirect = readableMap.getBoolean("asyncRedirect");
            }
            if (readableMap.hasKey("pageType")) {
                this.pageType = readableMap.getString("pageType");
            }
            if (readableMap.hasKey("cliVersion")) {
                this.cliVersion = readableMap.getString("cliVersion");
            }
            if (readableMap.hasKey("customData")) {
                this.customData = readableMap.getString("customData");
            }
            if (readableMap.hasKey("useNewSwiper")) {
                this.useNewSwiper = readableMap.getBoolean("useNewSwiper");
            }
            if (readableMap.hasKey("enableAsyncInitVideoEngine")) {
                this.mEnableAsyncInitTTVideoEngine = readableMap.getBoolean("enableAsyncInitVideoEngine");
            }
            if (readableMap.hasKey("targetSdkVersion")) {
                this.targetSdkVersion = readableMap.getString("targetSdkVersion");
            }
            if (readableMap.hasKey("enableFlattenTranslateZ")) {
                this.mEnableFlattenTranslateZ = readableMap.getBoolean("enableFlattenTranslateZ");
            }
            if (readableMap.hasKey("enableNewGesture")) {
                this.mEnableNewGesture = readableMap.getBoolean("enableNewGesture");
            }
            if (readableMap.hasKey("includeFontPadding")) {
                this.mDefaultTextIncludePadding = readableMap.getBoolean("includeFontPadding");
            }
            if (readableMap.hasKey("lepusVersion")) {
                this.lepusVersion = readableMap.getString("lepusVersion");
            }
            if (readableMap.hasKey("enableLepusNG")) {
                this.enableLepusNG = readableMap.getBoolean("enableLepusNG");
            }
            if (readableMap.hasKey("tapSlop")) {
                this.mTapSlop = readableMap.getString("tapSlop");
            }
            if (readableMap.hasKey("enableCreateViewAsync")) {
                this.mEnableCreateViewAsync = readableMap.getBoolean("enableCreateViewAsync");
            }
            if (readableMap.hasKey("enableVsyncAlignedFlush")) {
                this.mEnableVsyncAlignedFlush = readableMap.getBoolean("enableVsyncAlignedFlush");
            }
            if (readableMap.hasKey("cssAlignWithLegacyW3c")) {
                this.mCssAlignWithLegacyW3c = readableMap.getBoolean("cssAlignWithLegacyW3c");
            }
            if (readableMap.hasKey("enableAccessibilityElement")) {
                this.mEnableAccessibilityElement = readableMap.getBoolean("enableAccessibilityElement");
            }
            if (readableMap.hasKey("enableOverlapForAccessibilityElement")) {
                this.mEnableOverlapForAccessibilityElement = readableMap.getBoolean("enableOverlapForAccessibilityElement", true);
            }
            if (readableMap.hasKey("enableNewAccessibility")) {
                this.mEnableNewAccessibility = readableMap.getBoolean("enableNewAccessibility", false);
            }
            if (readableMap.hasKey("enableA11yIDMutationObserver")) {
                this.mEnableA11yIDMutationObserver = readableMap.getBoolean("enableA11yIDMutationObserver", false);
            }
            if (readableMap.hasKey("enableA11y")) {
                this.mEnableA11y = readableMap.getBoolean("enableA11y", false);
            }
            if (readableMap.hasKey("reactVersion")) {
                this.mReactVersion = readableMap.getString("reactVersion");
            }
            if (readableMap.hasKey("enableTextRefactor")) {
                this.mEnableTextRefactor = readableMap.getBoolean("enableTextRefactor");
            }
            if (readableMap.hasKey("enableTextOverflow")) {
                this.mEnableTextOverflow = readableMap.getBoolean("enableTextOverflow");
            }
            if (readableMap.hasKey("enableTextBoringLayout")) {
                this.mEnableTextBoringLayout = readableMap.getBoolean("enableTextBoringLayout");
            } else {
                this.mEnableTextBoringLayout = LynxEnv.inst().enableTextBoringLayout();
            }
            if (readableMap.hasKey("enableNewClipMode")) {
                this.mEnableNewClipMode = readableMap.getBoolean("enableNewClipMode");
            }
            if (readableMap.hasKey("keyboardCallbackPassRelativeHeight")) {
                this.mKeyboardCallbackUseRelativeHeight = readableMap.getBoolean("keyboardCallbackPassRelativeHeight");
            }
            if (readableMap.hasKey("enableCSSParser")) {
                this.mEnableCSSParser = readableMap.getBoolean("enableCSSParser");
            }
            if (readableMap.hasKey("enableEventRefactor")) {
                this.mEnableEventRefactor = readableMap.getBoolean("enableEventRefactor");
            }
            if (readableMap.hasKey("enableDisexposureWhenLynxHidden")) {
                this.mEnableDisexposureWhenLynxHidden = readableMap.getBoolean("enableDisexposureWhenLynxHidden");
            }
            if (readableMap.hasKey("enableExposureWhenLayout")) {
                this.mEnableExposureWhenLayout = readableMap.getBoolean("enableExposureWhenLayout", false);
            }
            if (readableMap.hasKey("enableNewIntersectionObserver")) {
                this.mEnableNewIntersectionObserver = readableMap.getBoolean("enableNewIntersectionObserver");
            }
            if (readableMap.hasKey("observerFrameRate")) {
                this.mObserverFrameRate = readableMap.getInt("observerFrameRate");
            }
            if (readableMap.hasKey("enableExposureUIMargin")) {
                this.mEnableExposureUIMargin = readableMap.getBoolean("enableExposureUIMargin");
            }
            if (readableMap.hasKey("longPressDuration")) {
                this.mLongPressDuration = readableMap.getInt("longPressDuration");
            }
            if (readableMap.hasKey("mapContainerType")) {
                this.mMapContainerType = readableMap.getInt("mapContainerType");
            }
            if (readableMap.hasKey("pageFlatten")) {
                this.mPageFlatten = readableMap.getBoolean("pageFlatten");
            }
            if (readableMap.hasKey("enableNewGesture")) {
                this.mEnableNewGesture = readableMap.getBoolean("enableNewGesture");
            }
            if (readableMap.hasKey("user")) {
                this.mUser = readableMap.getString("user");
            }
            if (readableMap.hasKey("git")) {
                this.mGit = readableMap.getString("git");
            }
            if (readableMap.hasKey("filePath")) {
                this.mFilePath = readableMap.getString("filePath");
            }
            if (readableMap.hasKey("enableFiber")) {
                this.mEnableFiber = readableMap.getBoolean("enableFiber");
            }
            if (readableMap.hasKey("enableMultiTouch")) {
                this.mEnableMultiTouch = readableMap.getBoolean("enableMultiTouch");
            }
            if (readableMap.hasKey("enableLynxScrollFluency")) {
                this.mEnableLynxScrollFluency = readableMap.getDouble("enableLynxScrollFluency");
            }
            if (readableMap.hasKey("enableTextLayoutCache")) {
                this.mEnableTextLayoutCache = readableMap.getBoolean("enableTextLayoutCache");
            } else {
                this.mEnableTextLayoutCache = LynxEnv.inst().enableTextLayoutCache();
            }
        }
    }

    public static void attachPageConfig(PageConfig pageConfig, LynxContext lynxContext, ILynxUIRenderer iLynxUIRenderer) {
        if (pageConfig == null) {
            LLog.e("PageConfig", "PageConfig is null when exec onPageConfigDecoded from TemplateBundle.");
            return;
        }
        if (lynxContext != null) {
            lynxContext.onPageConfigDecoded(pageConfig);
        } else {
            LLog.e("PageConfig", "lynx context free in used: LynxUI configs may be not valid from TemplateBundle.");
        }
        if (iLynxUIRenderer != null) {
            iLynxUIRenderer.onPageConfigDecoded(pageConfig);
        }
    }
}
