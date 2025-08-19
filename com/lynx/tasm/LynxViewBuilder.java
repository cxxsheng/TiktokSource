package com.lynx.tasm;

import android.content.Context;
import com.lynx.jsbridge.LynxModule;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.BuiltInUIRegistry;
import com.lynx.tasm.behavior.LynxUIRenderCreator;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.image.model.LynxImageFetcher;
import com.lynx.tasm.loader.LynxFontFaceLoader;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.provider.LynxResourceFetcher;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.utils.LynxViewConfigProcessor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public class LynxViewBuilder {
    public static Float defaultDensity;
    public BehaviorRegistry behaviorRegistry;
    public boolean debuggable;
    public Float densityOverride;
    public EmbeddedMode embeddedMode;
    public boolean enableAirStrictMode;
    public boolean enableAsyncHydration;
    public boolean enableAutoConcurrency;
    public boolean enableAutoExpose;
    public LynxBooleanOption enableGenericResourceFetcher;
    public boolean enableJSRuntime;
    public boolean enableLayoutOnly;
    public boolean enableLayoutSafepoint;
    public boolean enableLynxResourceServiceLoaderInjection;
    public boolean enableMultiAsyncThread;
    public boolean enablePendingJsTask;
    public boolean enablePreUpdateData;
    public boolean enableSyncFlush;
    public boolean enableVSyncAlignedMessageLoop;
    public DynamicComponentFetcher fetcher;
    public LynxFontFaceLoader.Loader fontLoader;
    public float fontScale;
    public boolean forceDarkAllowed;
    public LynxImageFetcher imageFetcher;
    public LynxBackgroundRuntime lynxBackgroundRuntime;
    public Object lynxModuleExtraData;
    public LynxBackgroundRuntimeOptions lynxRuntimeOptions;
    public Map<String, String> lynxViewConfig;
    public HashMap<String, Object> mContextData;
    public Map<String, String> mImageCustomParam;
    public int presetHeightMeasureSpec;
    public int presetWidthMeasureSpec;
    public LynxResourceFetcher resourceFetcher;
    public int screenHeight;
    public int screenWidth;
    public AbsTemplateProvider templateProvider;
    public ThreadStrategyForRendering threadStrategy;
    public IUIRenderCreator uiRenderCreator;

    public LynxViewBuilder setEnableCreateViewAsync(boolean z) {
        return this;
    }

    public LynxViewBuilder setEnableLayoutOnly(boolean z) {
        return this;
    }

    public LynxViewBuilder setEnableRadonCompatible(boolean z) {
        return this;
    }

    public HashMap getContextData() {
        return this.mContextData;
    }

    public Map<String, String> getImageCustomParam() {
        return this.mImageCustomParam;
    }

    public ThreadStrategyForRendering getThreadStrategy() {
        return this.threadStrategy;
    }

    public IUIRenderCreator getUIRenderCreator() {
        return this.uiRenderCreator;
    }

    public Boolean enableJSRuntime() {
        if (this.enableAirStrictMode) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(this.enableJSRuntime);
    }

    public LynxViewBuilder() {
        this.enableAutoExpose = true;
        this.enableLayoutOnly = LynxEnv.inst().isLayoutOnlyEnabled();
        this.enableMultiAsyncThread = true;
        this.enableSyncFlush = false;
        this.enablePendingJsTask = false;
        this.enableAutoConcurrency = false;
        this.enableVSyncAlignedMessageLoop = false;
        this.forceDarkAllowed = false;
        this.enableAsyncHydration = false;
        this.enableJSRuntime = true;
        this.enableAirStrictMode = false;
        this.debuggable = false;
        this.threadStrategy = ThreadStrategyForRendering.ALL_ON_UI;
        this.screenWidth = -1;
        this.screenHeight = -1;
        this.fontScale = 1.0f;
        this.enablePreUpdateData = false;
        this.enableGenericResourceFetcher = LynxBooleanOption.UNSET;
        this.enableLynxResourceServiceLoaderInjection = false;
        this.embeddedMode = EmbeddedMode.UNSET;
        LynxEnv.inst().lazyInitIfNeeded();
        this.lynxRuntimeOptions = new LynxBackgroundRuntimeOptions();
        this.behaviorRegistry = new BehaviorRegistry(LynxEnv.inst().getBehaviorMap());
        this.templateProvider = LynxEnv.inst().getTemplateProvider();
        this.densityOverride = null;
        Float f = defaultDensity;
        if (f != null) {
            this.densityOverride = f;
        }
        this.uiRenderCreator = new LynxUIRenderCreator();
    }

    public LynxViewBuilder(Context context) {
        this();
    }

    public static void setDefaultDensity(Float f) {
        defaultDensity = f;
    }

    public LynxViewBuilder enableAutoExpose(boolean z) {
        this.enableAutoExpose = z;
        return this;
    }

    public LynxViewBuilder setCodeCacheSourceUrl(String str) {
        setBytecodeSourceUrl(str);
        return this;
    }

    public void setCustomBehaviorRegistry(BehaviorRegistry behaviorRegistry) {
        this.behaviorRegistry = behaviorRegistry;
    }

    public LynxViewBuilder setDebuggable(boolean z) {
        this.debuggable = z;
        return this;
    }

    public LynxViewBuilder setDynamicComponentFetcher(DynamicComponentFetcher dynamicComponentFetcher) {
        this.fetcher = dynamicComponentFetcher;
        return this;
    }

    public LynxViewBuilder setEnableAirStrictMode(boolean z) {
        this.enableAirStrictMode = z;
        return this;
    }

    public LynxViewBuilder setEnableAsyncHydration(boolean z) {
        this.enableAsyncHydration = z;
        return this;
    }

    public LynxViewBuilder setEnableAutoConcurrency(boolean z) {
        this.enableAutoConcurrency = z;
        return this;
    }

    public void setEnableGenericResourceFetcher(LynxBooleanOption lynxBooleanOption) {
        this.enableGenericResourceFetcher = lynxBooleanOption;
    }

    public LynxViewBuilder setEnableJSRuntime(boolean z) {
        this.enableJSRuntime = z;
        return this;
    }

    public LynxViewBuilder setEnableLayoutSafepoint(boolean z) {
        this.enableLayoutSafepoint = z;
        return this;
    }

    public LynxViewBuilder setEnableMultiAsyncThread(boolean z) {
        this.enableMultiAsyncThread = z;
        return this;
    }

    public LynxViewBuilder setEnablePendingJsTask(boolean z) {
        this.enablePendingJsTask = z;
        return this;
    }

    public LynxViewBuilder setEnablePreUpdateData(boolean z) {
        this.enablePreUpdateData = z;
        return this;
    }

    public LynxViewBuilder setEnableSyncFlush(boolean z) {
        this.enableSyncFlush = z;
        return this;
    }

    public LynxViewBuilder setEnableUserCodeCache(boolean z) {
        setEnableUserBytecode(z);
        return this;
    }

    public LynxViewBuilder setEnableVSyncAlignedMessageLoop(boolean z) {
        this.enableVSyncAlignedMessageLoop = z;
        return this;
    }

    public LynxViewBuilder setFontLoader(LynxFontFaceLoader.Loader loader) {
        this.fontLoader = loader;
        return this;
    }

    public LynxViewBuilder setFontScale(float f) {
        this.fontScale = f;
        return this;
    }

    public LynxViewBuilder setForceDarkAllowed(boolean z) {
        this.forceDarkAllowed = z;
        return this;
    }

    public LynxViewBuilder setImageCustomParam(Map<String, String> map) {
        this.mImageCustomParam = map;
        return this;
    }

    public LynxViewBuilder setImageFetcher(LynxImageFetcher lynxImageFetcher) {
        this.imageFetcher = lynxImageFetcher;
        return this;
    }

    public LynxViewBuilder setLynxBackgroundRuntime(LynxBackgroundRuntime lynxBackgroundRuntime) {
        this.lynxBackgroundRuntime = lynxBackgroundRuntime;
        return this;
    }

    public LynxViewBuilder setLynxModuleExtraData(Object obj) {
        this.lynxModuleExtraData = obj;
        return this;
    }

    public LynxViewBuilder setLynxViewConfig(Map<String, String> map) {
        this.lynxViewConfig = map;
        return this;
    }

    public LynxViewBuilder setResourceFetcher(LynxResourceFetcher lynxResourceFetcher) {
        this.resourceFetcher = lynxResourceFetcher;
        return this;
    }

    public LynxViewBuilder setTemplateProvider(AbsTemplateProvider absTemplateProvider) {
        this.templateProvider = absTemplateProvider;
        return this;
    }

    public LynxViewBuilder setUIRenderCreator(IUIRenderCreator iUIRenderCreator) {
        this.uiRenderCreator = iUIRenderCreator;
        return this;
    }

    public LynxViewBuilder addBehavior(Behavior behavior) {
        this.behaviorRegistry.addBehavior(behavior);
        return this;
    }

    public LynxViewBuilder addBehaviors(List<Behavior> list) {
        this.behaviorRegistry.addBehaviors(list);
        return this;
    }

    public LynxViewBuilder setBehaviors(List<Behavior> list) {
        if (list != null) {
            this.behaviorRegistry.addBehaviors(list);
        }
        return this;
    }

    public LynxViewBuilder setBytecodeSourceUrl(String str) {
        this.lynxRuntimeOptions.setBytecodeSourceUrl(str);
        return this;
    }

    public LynxViewBuilder setDensity(float f) {
        this.densityOverride = Float.valueOf(f);
        return this;
    }

    public LynxViewBuilder setEnableUserBytecode(boolean z) {
        this.lynxRuntimeOptions.setEnableUserBytecode(z);
        return this;
    }

    public void setGenericResourceFetcher(LynxGenericResourceFetcher lynxGenericResourceFetcher) {
        this.lynxRuntimeOptions.genericResourceFetcher(lynxGenericResourceFetcher);
    }

    public LynxViewBuilder setLynxGroup(LynxGroup lynxGroup) {
        this.lynxRuntimeOptions.setLynxGroup(lynxGroup);
        return this;
    }

    public void setMediaResourceFetcher(LynxMediaResourceFetcher lynxMediaResourceFetcher) {
        this.lynxRuntimeOptions.mediaResourceFetcher(lynxMediaResourceFetcher);
    }

    public void setTemplateResourceFetcher(LynxTemplateResourceFetcher lynxTemplateResourceFetcher) {
        this.lynxRuntimeOptions.templateResourceFetcher(lynxTemplateResourceFetcher);
    }

    public LynxViewBuilder setThreadStrategyForRendering(ThreadStrategyForRendering threadStrategyForRendering) {
        if (threadStrategyForRendering != null) {
            this.threadStrategy = threadStrategyForRendering;
        }
        return this;
    }

    public LynxViewBuilder setUIRunningMode(boolean z) {
        if (z) {
            this.threadStrategy = ThreadStrategyForRendering.ALL_ON_UI;
            return this;
        }
        this.threadStrategy = ThreadStrategyForRendering.PART_ON_LAYOUT;
        return this;
    }

    public LynxViewBuilder setEmbeddedMode(EmbeddedMode embeddedMode) {
        this.embeddedMode = embeddedMode;
        if (embeddedMode != EmbeddedMode.UNSET) {
            this.behaviorRegistry.setBuiltInBehaviors(BuiltInUIRegistry.getInstance().getBuiltInUIBehaviors());
        }
        return this;
    }

    public LynxView build(Context context) {
        TraceEvent.beginSection("CreateLynxView");
        LynxViewConfigProcessor.parseForLynxViewBuilder(this.lynxViewConfig, this);
        LynxView lynxView = new LynxView(context, this);
        if (TraceEvent.enableTrace()) {
            HashMap map = new HashMap();
            if (lynxView.getLynxContext() != null) {
                map.put("instance_id", String.valueOf(lynxView.getLynxContext().getInstanceId()));
            }
            TraceEvent.endSection(0L, "CreateLynxView", map);
        }
        return lynxView;
    }

    public void registerModule(String str, Class<? extends LynxModule> cls) {
        registerModule(str, cls, null);
    }

    public LynxViewBuilder setPresetMeasuredSpec(int i, int i2) {
        this.presetHeightMeasureSpec = i2;
        this.presetWidthMeasureSpec = i;
        return this;
    }

    public LynxViewBuilder setResourceProvider(String str, LynxResourceProvider lynxResourceProvider) {
        this.lynxRuntimeOptions.setResourceProviders(str, lynxResourceProvider);
        return this;
    }

    public LynxViewBuilder setScreenSize(int i, int i2) {
        this.screenWidth = i;
        this.screenHeight = i2;
        return this;
    }

    public LynxViewBuilder registerContextData(String str, Object obj) {
        if (this.mContextData == null) {
            this.mContextData = new HashMap<>();
        }
        this.mContextData.put(str, obj);
        return this;
    }

    public void registerModule(String str, Class<? extends LynxModule> cls, Object obj) {
        this.lynxRuntimeOptions.registerModule(str, cls, obj);
    }
}
