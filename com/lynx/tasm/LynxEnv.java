package com.lynx.tasm;

import X.C2292701Eht;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxEnvLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.lynx.config.LynxLiteConfigs;
import com.lynx.jsbridge.LynxModule;
import com.lynx.jsbridge.LynxModuleFactory;
import com.lynx.tasm.LynxEnvLazyInitializer;
import com.lynx.tasm.base.GlobalRefQueue;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.LynxNativeMemoryTracer;
import com.lynx.tasm.base.LynxTraceEnv;
import com.lynx.tasm.base.TraceController;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.behavior.BuiltInBehavior;
import com.lynx.tasm.behavior.herotransition.HeroTransitionManager;
import com.lynx.tasm.behavior.shadow.text.TextRendererCache;
import com.lynx.tasm.behavior.ui.background.BackgroundImageLoader;
import com.lynx.tasm.behavior.utils.LynxUIMethodsHolderAutoRegister;
import com.lynx.tasm.behavior.utils.PropsHolderAutoRegister;
import com.lynx.tasm.core.VSyncMonitor;
import com.lynx.tasm.fluency.FluencySample;
import com.lynx.tasm.icu.ICURegister;
import com.lynx.tasm.provider.AbsNetworkingModuleProvider;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.ResProvider;
import com.lynx.tasm.provider.ThemeResourceProvider;
import com.lynx.tasm.service.ILynxDevToolService;
import com.lynx.tasm.service.ILynxExtensionService;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.ILynxSystemInvokeService;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes46.dex */
public class LynxEnv {
    public static ILynxDevToolService devtoolService;
    public static final ConcurrentHashMap<String, String> sExperimentSettingsMap = new ConcurrentHashMap<>();
    public static final GlobalRefQueue sGlobalRefQueue;
    public static Initializer sInitializer;
    public static volatile LynxEnv sInstance;
    public Application mContext;
    public LynxModuleFactory mModuleFactory;
    public AbsNetworkingModuleProvider mNetworkingModuleProvider;
    public ResProvider mResProvider;
    public SharedPreferences mSharedPreferences;
    public AbsTemplateProvider mTemplateProvider;
    public ThemeResourceProvider mThemeResourceProvider;
    public BehaviorBundle mViewManagerBundle;
    public final AtomicBoolean hasInit = new AtomicBoolean(false);
    public boolean mLynxDebugEnabled = false;
    public boolean mDevToolComponentAttach = false;
    public boolean mDebugModeEnabled = false;
    public boolean mLayoutOnlyEnabled = true;
    public boolean mRecordEnable = false;
    public boolean mHighlightTouchEnabled = false;
    public boolean mCreateViewAsync = true;
    public boolean mVsyncAlignedFlushGlobalSwitch = true;
    public boolean mEnableJSDebug = true;
    public boolean mDebug = false;
    public volatile boolean mIsNativeLibraryLoaded = false;
    public boolean mIsDevLibraryLoaded = false;
    public boolean mIsNativeUIThreadInited = false;
    public final Map<String, Behavior> mBehaviorMap = new HashMap();
    public final LynxViewClientGroup mClient = new LynxViewClientGroup();
    public BackgroundImageLoader mBgImageLoader = null;
    public InputMethodManager mInputMethodManager = null;
    public boolean mIsCheckPropsSetter = true;
    public volatile boolean hasCalledInitializer = false;
    public INativeLibraryLoader mLibraryLoader = null;
    public Map<String, LynxResourceProvider> mGlobalResourceProvider = new HashMap();
    public String mLocale = null;
    public String mLastUrl = null;
    public boolean mDisableImagePostProcessor = false;
    public boolean mEnableLoadImageFromService = false;
    public boolean mEnableImageAsyncRedirect = false;
    public boolean mEnableImageAsyncRedirectOnCreate = false;
    public boolean mEnableImageAsyncRequest = false;
    public boolean mEnableImageEventReport = false;
    public boolean mEnableImageMemoryReport = false;
    public boolean mEnableComponentStatisticReport = false;
    public boolean mEnableTransformForPositionCalculation = false;
    public boolean mEnableSVGAsync = false;
    public boolean mEnableGenericResourceFetcher = false;
    public boolean mEnableTextBoringLayout = true;
    public boolean mEnableRefreshRateOpt = true;
    public boolean mEnableCheckAccessFromNonUIThread = false;
    public final Object mLazyInitLock = new Object();
    public Boolean mHasV8BridgeLoadSuccess = Boolean.FALSE;
    public boolean mForceDisableQuickJsCache = false;
    public boolean mEnableTextLayoutCache = true;

    public interface Initializer {
        void init();
    }

    public static native void nativeClearBytecode(String str, boolean z);

    public static native void nativeInitUIThread();

    public static native void nativePrepareLynxGlobalPool();

    public static native void nativeRunJavaTaskOnConcurrentLoop(long j, int i);

    public void enableRadonCompatible(boolean z) {
    }

    public String getLynxVersion() {
        return "3.3.4-pgo";
    }

    public synchronized void init(Application application, INativeLibraryLoader iNativeLibraryLoader, AbsTemplateProvider absTemplateProvider, BehaviorBundle behaviorBundle, IDynamicHandler iDynamicHandler) {
        com_lynx_tasm_LynxEnv_com_bytedance_ies_security_lancet_lynx_LynxEnvLancet_init(this, application, iNativeLibraryLoader, absTemplateProvider, behaviorBundle, iDynamicHandler);
    }

    public boolean isRadonCompatibleEnabled() {
        return true;
    }

    public native void nativeCleanExternalCache();

    public native String nativeGetDebugEnvDescription();

    public native String nativeGetSSRApiVersion();

    public native void nativeSetEnvMask(String str, boolean z);

    public native void nativeSetGroupedEnv(String str, boolean z, String str2);

    public native void nativeSetGroupedEnvWithGroupSet(String str, Set<String> set);

    public native void nativeSetLocalEnv(String str, String str2);

    public void warmClass() {
    }

    public boolean disableImagePostProcessor() {
        return this.mDisableImagePostProcessor;
    }

    public boolean enableCheckAccessFromNonUIThread() {
        return this.mEnableCheckAccessFromNonUIThread;
    }

    public boolean enableComponentStatisticReport() {
        return this.mEnableComponentStatisticReport;
    }

    public boolean enableFreshRateOpt() {
        return this.mEnableRefreshRateOpt;
    }

    public boolean enableGenericResourceFetcher() {
        return this.mEnableGenericResourceFetcher;
    }

    public boolean enableImageAsyncRedirect() {
        return this.mEnableImageAsyncRedirect;
    }

    public boolean enableImageAsyncRedirectOnCreate() {
        return this.mEnableImageAsyncRedirectOnCreate;
    }

    public boolean enableImageAsyncRequest() {
        return this.mEnableImageAsyncRequest;
    }

    public boolean enableImageEventReport() {
        return this.mEnableImageEventReport;
    }

    public boolean enableImageMemoryReport() {
        return this.mEnableImageMemoryReport;
    }

    public boolean enableLoadImageFromService() {
        return this.mEnableLoadImageFromService;
    }

    public boolean enableSvgAsync() {
        return this.mEnableSVGAsync;
    }

    public boolean enableTextBoringLayout() {
        return this.mEnableTextBoringLayout;
    }

    public boolean enableTextLayoutCache() {
        return this.mEnableTextLayoutCache;
    }

    public boolean enableTransformForPositionCalculation() {
        return this.mEnableTransformForPositionCalculation;
    }

    public Context getAppContext() {
        return this.mContext;
    }

    public BackgroundImageLoader getBackgroundImageLoader() {
        return this.mBgImageLoader;
    }

    public BehaviorBundle getBehaviorBundle() {
        return this.mViewManagerBundle;
    }

    public boolean getCreateViewAsync() {
        return this.mCreateViewAsync;
    }

    public INativeLibraryLoader getLibraryLoader() {
        return this.mLibraryLoader;
    }

    public LynxViewClientGroup getLynxViewClient() {
        return this.mClient;
    }

    public AbsNetworkingModuleProvider getNetworkingModuleProvider() {
        return this.mNetworkingModuleProvider;
    }

    public boolean getRecordEnable() {
        return this.mRecordEnable;
    }

    public ResProvider getResProvider() {
        return this.mResProvider;
    }

    public Map<String, LynxResourceProvider> getResourceProvider() {
        return this.mGlobalResourceProvider;
    }

    public AbsTemplateProvider getTemplateProvider() {
        return this.mTemplateProvider;
    }

    public ThemeResourceProvider getThemeResourceProviderProvider() {
        return this.mThemeResourceProvider;
    }

    public boolean getVsyncAlignedFlushGlobalSwitch() {
        return this.mVsyncAlignedFlushGlobalSwitch;
    }

    public boolean isCheckPropsSetter() {
        return this.mIsCheckPropsSetter;
    }

    public boolean isDebugModeEnabled() {
        return this.mDebugModeEnabled;
    }

    public boolean isDevLibraryLoaded() {
        return this.mIsDevLibraryLoaded;
    }

    public boolean isDevtoolComponentAttach() {
        return this.mDevToolComponentAttach;
    }

    public boolean isEnableJSDebug() {
        return this.mEnableJSDebug;
    }

    public boolean isLayoutOnlyEnabled() {
        return this.mLayoutOnlyEnabled;
    }

    private void initLynxServiceCenter() {
        LynxServiceCenter.inst().initialize();
    }

    public boolean enableVSyncAlignedMessageLoopGlobal() {
        return getBooleanFromExternalEnv(LynxEnvKey.ENABLE_VSYNC_ALIGNED_MESSAGE_LOOP_GLOBAL, false);
    }

    public HeroTransitionManager getHeroTransitionManager() {
        return HeroTransitionManager.inst();
    }

    public synchronized String getLastUrl() {
        return this.mLastUrl;
    }

    public boolean hasInited() {
        return this.hasInit.get();
    }

    public void initNativeGlobalPool() {
        if (this.mIsNativeLibraryLoaded) {
            nativePrepareLynxGlobalPool();
        }
    }

    public boolean isDevtoolEnabledForDebuggableView() {
        return getDevtoolEnv("enable_devtool_for_debuggable_view", false);
    }

    public boolean isEnableDevtoolDebug() {
        return isDevtoolEnabled();
    }

    public boolean isEnableLogBox() {
        return isLogBoxEnabled();
    }

    public boolean isLaunchRecordEnabled() {
        return getDevtoolEnv("enable_launch_record", false);
    }

    public boolean isNativeLibraryLoaded() {
        lazyInitIfNeeded();
        return this.mIsNativeLibraryLoaded;
    }

    public boolean isPixelCopyEnabled() {
        return getDevtoolEnv("enable_pixel_copy", true);
    }

    public boolean isRedBoxEnabled() {
        return isLogBoxEnabled();
    }

    public boolean isSettingsEnableNewImage() {
        return getBooleanFromExternalEnv(LynxEnvKey.USE_NEW_IMAGE, true);
    }

    public void onLowMemory() {
        TextRendererCache.cache().onLowMemory();
    }

    public boolean shouldForceLayoutOnBackgroundThread() {
        return getBooleanFromExternalEnv(LynxEnvKey.FORCE_LAYOUT_ON_BACKGROUND_THREAD, false);
    }

    public void forceDisableQuickJsCache() {
        this.mForceDisableQuickJsCache = true;
        setBooleanLocalEnv(LynxEnvKey.FORCE_DISABLE_QUICKJS_CACHE, true);
    }

    public Map<String, Behavior> getBehaviorMap() {
        HashMap map;
        synchronized (this.mBehaviorMap) {
            map = new HashMap(this.mBehaviorMap);
        }
        return map;
    }

    public LynxModuleFactory getModuleFactory() {
        if (this.mModuleFactory == null) {
            this.mModuleFactory = new LynxModuleFactory(this.mContext);
        }
        return this.mModuleFactory;
    }

    public void initDevtool() {
        initDevtoolComponentAttachSwitch();
        initDevtoolEnv();
        syncDevtoolComponentAttachSwitch();
    }

    public void initEnableCheckAccessFromNonUiThread() {
        this.mEnableCheckAccessFromNonUIThread = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_CHECK_ACCESS_FROM_NON_UI_THREAD, false);
    }

    public void initEnableComponentStatisticReport() {
        this.mEnableComponentStatisticReport = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_COMPONENT_STATISTIC_REPORT, false);
    }

    public void initEnableGenericResourceFetcher() {
        this.mEnableGenericResourceFetcher = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_GENERIC_RESOURCE_FETCHER, false);
    }

    public void initEnableRefreshRateOpt() {
        this.mEnableRefreshRateOpt = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_REFRESH_RATE_OPT, true);
    }

    public void initEnableSvgAsync() {
        this.mEnableSVGAsync = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_SVG_ASYNC, false);
    }

    public void initEnableTextBoringLayout() {
        this.mEnableTextBoringLayout = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_TEXT_BORING_LAYOUT, true);
    }

    public void initEnableTextLayoutCache() {
        this.mEnableTextLayoutCache = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_TEXT_LAYOUT_CACHE, true);
    }

    public void initEnableTransformForPositionCalculation() {
        this.mEnableTransformForPositionCalculation = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_TRANSFORM_FOR_POSITION_CALCULATION, false);
    }

    public void initMemoryReportExperimentSettings() {
        this.mEnableImageMemoryReport = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_IMAGE_MEMORY_REPORT, false);
    }

    public void initNativeUIThread() {
        if (this.mIsNativeUIThreadInited) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxEnv.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!LynxEnv.this.mIsNativeLibraryLoaded) {
                    return;
                }
                LynxEnv.nativeInitUIThread();
                LynxEnv.this.mIsNativeUIThreadInited = true;
            }
        });
    }

    public boolean isDevtoolEnabled() {
        if (!isLynxDebugEnabled()) {
            return false;
        }
        return getDevtoolEnv("enable_devtool", false);
    }

    public boolean isHighlightTouchEnabled() {
        if (this.mHighlightTouchEnabled && isLynxDebugEnabled()) {
            return true;
        }
        return false;
    }

    public boolean isLynxDebugEnabled() {
        if (this.mDevToolComponentAttach && this.mLynxDebugEnabled) {
            return true;
        }
        return false;
    }

    public void postUpdateSettings() {
        if (this.mIsNativeLibraryLoaded) {
            nativeCleanExternalCache();
            FluencySample.needCheckUpdate();
        }
    }

    static {
        LynxUIMethodsHolderAutoRegister.init();
        devtoolService = null;
        sGlobalRefQueue = new GlobalRefQueue();
    }

    private void initVsyncMonitor() {
        if (enableFreshRateOpt()) {
            VSyncMonitor.setCurrentDisplayManager((DisplayManager) this.mContext.getSystemService("display"));
        }
    }

    public static LynxEnv inst() {
        if (sInstance == null) {
            synchronized (LynxEnv.class) {
                if (sInstance == null) {
                    sInstance = new LynxEnv();
                }
            }
        }
        return sInstance;
    }

    public List<Behavior> getBehaviors() {
        ArrayList arrayList;
        synchronized (this.mBehaviorMap) {
            arrayList = new ArrayList(this.mBehaviorMap.values());
        }
        return arrayList;
    }

    public InputMethodManager getInputMethodManager() {
        if (this.mInputMethodManager == null) {
            this.mInputMethodManager = (InputMethodManager) this.mContext.getSystemService("input_method");
        }
        return this.mInputMethodManager;
    }

    public String getSSRApiVersion() {
        if (!this.mIsNativeLibraryLoaded) {
            LLog.e("LynxEnv", "The local library is not loaded, getting the ssr api version failed.");
            return "";
        }
        return nativeGetSSRApiVersion();
    }

    public boolean isLogBoxEnabled() {
        if (isDevtoolComponentAttach() && getDevtoolEnv("enable_logbox", true)) {
            return true;
        }
        return false;
    }

    public void syncDevtoolComponentAttachSwitch() {
        if (isNativeLibraryLoaded() && this.mDevToolComponentAttach) {
            setBooleanLocalEnv(LynxEnvKey.DEVTOOL_COMPONENT_ATTACH, true);
        }
    }

    public HashMap<String, String> GetNativeEnvDebugDescription() {
        try {
            return (HashMap) GsonProtectorUtils.fromJson(new Gson(), nativeGetDebugEnvDescription(), HashMap.class);
        } catch (JsonSyntaxException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Convert native env json string failed. e: ");
            sb.append(e.getMessage());
            LLog.e("LynxEnv", StringBuilderCache.release(sb));
            return null;
        }
    }

    public HashMap<String, String> GetPlatformEnvDebugDescription() {
        String stringFromExternalEnv;
        HashMap<String, String> map = new HashMap<>();
        for (LynxEnvKey lynxEnvKey : LynxEnvKey.values()) {
            String description = lynxEnvKey.getDescription();
            if (description != null && (stringFromExternalEnv = getStringFromExternalEnv(lynxEnvKey)) != null) {
                map.put(description, stringFromExternalEnv);
            }
        }
        return map;
    }

    public void initDevtoolComponentAttachSwitch() {
        ILynxDevToolService iLynxDevToolService = (ILynxDevToolService) LynxServiceCenter.inst().getService(ILynxDevToolService.class);
        devtoolService = iLynxDevToolService;
        if (iLynxDevToolService != null) {
            this.mDevToolComponentAttach = iLynxDevToolService.isDevtoolAttached();
        } else {
            this.mDevToolComponentAttach = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The current application has embedded the DevTool Component: ");
        sb.append(this.mDevToolComponentAttach);
        LLog.i("LynxEnv", StringBuilderCache.release(sb));
    }

    public void initImageExperimentSettings() {
        this.mDisableImagePostProcessor = getBooleanFromExternalEnv(LynxEnvKey.DISABLE_POST_PROCESSOR, false);
        this.mEnableLoadImageFromService = getBooleanFromExternalEnv(LynxEnvKey.USE_NEW_IMAGE, false);
        this.mEnableImageAsyncRedirect = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_IMAGE_ASYNC_REDIRECT, false);
        this.mEnableImageAsyncRedirectOnCreate = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_IMAGE_ASYNC_REDIRECT_ON_CREATE, false);
        this.mEnableImageAsyncRequest = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_IMAGE_ASYNC_REQUEST, false);
        this.mEnableImageEventReport = getBooleanFromExternalEnv(LynxEnvKey.ENABLE_IMAGE_EVENT_REPORT, false);
    }

    public void lazyInitIfNeeded() {
        boolean z;
        synchronized (this.mLazyInitLock) {
            if (!this.hasInit.get() && !this.hasCalledInitializer) {
                LynxEnvLazyInitializer.Initializer initializer = LynxEnvLazyInitializer.getsInitializer();
                if (initializer == null && sInitializer == null) {
                    z = false;
                } else {
                    z = true;
                }
                this.hasCalledInitializer = z;
                if (initializer != null) {
                    initializer.init();
                    return;
                }
                Initializer initializer2 = sInitializer;
                if (initializer2 != null) {
                    initializer2.init();
                }
            }
        }
    }

    public void setAppTracingAllowed() {
        if (TraceEvent.enableSystemTrace()) {
            try {
                LLog.d("LynxEnv", "turn on systrace for app");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Trace").getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE), null, new Object[]{Boolean.TRUE});
            } catch (ClassNotFoundException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (IllegalAccessException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (NoSuchMethodException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            } catch (InvocationTargetException e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
        }
    }

    public String getLocale() {
        if (this.mLocale == null) {
            ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
            if (iLynxSystemInvokeService != null) {
                this.mLocale = iLynxSystemInvokeService.getLocale();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Locale.getDefault().getLanguage());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(Locale.getDefault().getCountry());
                this.mLocale = StringBuilderCache.release(sb);
            }
        }
        return this.mLocale;
    }

    public void initBehaviors() {
        synchronized (this.mBehaviorMap) {
            Iterator<Behavior> it = new BuiltInBehavior().create().iterator();
            while (it.hasNext()) {
                addBehaviorInner(it.next());
            }
            if (getBehaviorBundle() != null) {
                List<Behavior> listCreate = getBehaviorBundle().create();
                if (listCreate == null) {
                    return;
                }
                Iterator<Behavior> it2 = listCreate.iterator();
                while (it2.hasNext()) {
                    addBehaviorInner(it2.next());
                }
            }
        }
    }

    public void initDevtoolEnv() {
        if (isLynxDebugEnabled() && this.mContext != null) {
            try {
                ILynxDevToolService iLynxDevToolService = (ILynxDevToolService) LynxServiceCenter.inst().getService(ILynxDevToolService.class);
                devtoolService = iLynxDevToolService;
                if (iLynxDevToolService != null) {
                    iLynxDevToolService.devtoolEnvInit(this.mContext);
                } else {
                    LLog.e("LynxEnv", "failed to get DevtoolService");
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initDevtoolEnv failed: ");
                sb.append(e.toString());
                LLog.e("LynxEnv", StringBuilderCache.release(sb));
            }
        }
    }

    public static void setLazyInitializer(Initializer initializer) {
        sInitializer = initializer;
    }

    public void enableRedBox(boolean z) {
        enableLogBox(z);
    }

    public void loadNativeLynxLibrary(INativeLibraryLoader iNativeLibraryLoader) {
        initNativeLibraries(iNativeLibraryLoader);
    }

    public void setBackgroundImageLoader(BackgroundImageLoader backgroundImageLoader) {
        this.mBgImageLoader = backgroundImageLoader;
    }

    public void setCheckPropsSetter(boolean z) {
        this.mIsCheckPropsSetter = z;
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public void setDevLibraryLoaded(boolean z) {
        this.mIsDevLibraryLoaded = z;
    }

    public void setEnableDevtoolDebug(boolean z) {
        enableDevtool(z);
    }

    public void setEnableJSDebug(boolean z) {
        this.mEnableJSDebug = z;
    }

    public void setEnableLogBox(boolean z) {
        enableLogBox(z);
    }

    public void setLastUrl(String str) {
        this.mLastUrl = str;
    }

    public void setLocale(String str) {
        this.mLocale = str;
    }

    public void setNativeLibraryLoaded(boolean z) {
        this.mIsNativeLibraryLoaded = z;
    }

    public void setNetworkingModuleProvider(AbsNetworkingModuleProvider absNetworkingModuleProvider) {
        this.mNetworkingModuleProvider = absNetworkingModuleProvider;
    }

    public void setRecordEnable(boolean z) {
        this.mRecordEnable = z;
    }

    public void setResProvider(ResProvider resProvider) {
        this.mResProvider = resProvider;
    }

    public void setThemeResourceProvider(ThemeResourceProvider themeResourceProvider) {
        this.mThemeResourceProvider = themeResourceProvider;
    }

    public void onPiperInvoked(Map<String, Object> map) {
        this.mClient.onPiperInvoked(map);
    }

    public void setPiperMonitorState(boolean z) {
        setBooleanLocalEnv(LynxEnvKey.ENABLE_PIPER_MONITOR, z);
    }

    public void setUpNativeMemoryTracer(Context context) {
        LynxNativeMemoryTracer.setup(context);
    }

    public static String getStringFromExternalEnv(LynxEnvKey lynxEnvKey) {
        return getStringFromExternalEnv(lynxEnvKey.getDescription());
    }

    public void addBehavior(Behavior behavior) {
        synchronized (this.mBehaviorMap) {
            addBehaviorInner(behavior);
        }
    }

    public void addLynxViewClient(LynxViewClient lynxViewClient) {
        if (lynxViewClient == null) {
            return;
        }
        this.mClient.addClient(lynxViewClient);
    }

    public void enableLayoutOnly(boolean z) {
        String str;
        if (z) {
            str = "Turn on LayoutOnly";
        } else {
            str = "Turn off LayoutOnly";
        }
        LLog.i("LynxEnv", str);
        this.mLayoutOnlyEnabled = z;
    }

    public void enablePixelCopy(boolean z) {
        setDevtoolEnv("enable_pixel_copy", Boolean.valueOf(z));
    }

    public void removeLynxViewClient(LynxViewClient lynxViewClient) {
        if (lynxViewClient == null) {
            return;
        }
        this.mClient.removeClient(lynxViewClient);
    }

    public void reportModuleCustomError(String str) {
        this.mClient.onReceivedError(new LynxError(str, 99800));
    }

    public void setCreateViewAsync(boolean z) {
        String str;
        this.mCreateViewAsync = z;
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        LLog.i("LynxEnv_mCreateViewAsync:", str);
    }

    public void setSettings(HashMap<String, Object> map) {
        sExperimentSettingsMap.clear();
        postUpdateSettings();
    }

    public void addBehaviors(List<Behavior> list) {
        synchronized (this.mBehaviorMap) {
            Iterator<Behavior> it = list.iterator();
            while (it.hasNext()) {
                addBehaviorInner(it.next());
            }
        }
    }

    public void enableDevtoolForDebuggableView(boolean z) {
        String str;
        if (z) {
            str = "Turn on devtool for debuggable view";
        } else {
            str = "Turn off devtool for debuggable view";
        }
        LLog.i("LynxEnv", str);
        setDevtoolEnv("enable_devtool_for_debuggable_view", Boolean.valueOf(z));
    }

    public void enableHighlightTouch(boolean z) {
        String str;
        if (z) {
            str = "Turn on highlighttouch";
        } else {
            str = "Turn off highlighttouch";
        }
        LLog.i("LynxEnv", str);
        setDevtoolEnv("enable_highlight_touch", Boolean.valueOf(z));
        this.mHighlightTouchEnabled = z;
    }

    public void enableLaunchRecord(boolean z) {
        String str;
        if (z) {
            str = "Turn on launch record";
        } else {
            str = "Turn off launch record";
        }
        LLog.i("LynxEnv", str);
        setDevtoolEnv("enable_launch_record", Boolean.valueOf(z));
    }

    public void enableLogBox(boolean z) {
        String str;
        if (z) {
            str = "Turn on logbox";
        } else {
            str = "Turn off logbox";
        }
        LLog.i("LynxEnv", str);
        setDevtoolEnv("enable_logbox", Boolean.valueOf(z));
    }

    public void enableLynxDebug(boolean z) {
        String str;
        if (z) {
            str = "enable lynx debug";
        } else {
            str = "disable lynx debug";
        }
        LLog.i("LynxEnv", str);
        this.mLynxDebugEnabled = z;
        initDevtoolEnv();
    }

    public void initLibraryLoader(INativeLibraryLoader iNativeLibraryLoader) {
        if (iNativeLibraryLoader != null) {
            this.mLibraryLoader = iNativeLibraryLoader;
        } else {
            if (this.mLibraryLoader != null) {
                return;
            }
            this.mLibraryLoader = new INativeLibraryLoader() { // from class: X.1Ehu
                @Override // com.lynx.tasm.INativeLibraryLoader
                public final void loadLibrary(String str) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                }
            };
        }
    }

    public void initLynxTrailService(Context context) {
        ILynxTrailService iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class);
        if (iLynxTrailService != null) {
            iLynxTrailService.initialize(context);
        }
    }

    public void setDebugMode(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "lynx_env_config", 0);
        this.mSharedPreferences = sharedPreferences;
        if (sharedPreferences == null) {
            this.mDebugModeEnabled = false;
        } else {
            this.mDebugModeEnabled = sharedPreferences.getBoolean("enable_debug_mode", false);
        }
        TraceEvent.markTraceDebugMode(this.mDebugModeEnabled);
    }

    public void setVsyncAlignedFlushGlobalSwitch(boolean z) {
        this.mVsyncAlignedFlushGlobalSwitch = z;
        setBooleanLocalEnv(LynxEnvKey.ENABLE_VSYNC_ALIGNED_FLUSH, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mVsyncAlignedFlushGlobalSwitch: ");
        sb.append(this.mVsyncAlignedFlushGlobalSwitch);
        LLog.i("LynxEnv", StringBuilderCache.release(sb));
    }

    private void addBehaviorInner(Behavior behavior) {
        String name;
        if (behavior == null || (name = behavior.getName()) == null) {
            return;
        }
        if (this.mBehaviorMap.containsKey(name)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Duplicated Behavior For Name ");
            sb.append(name);
            sb.append(" was added, oldBehavior will be override");
            LLog.e("LynxEnv", StringBuilderCache.release(sb));
        }
        this.mBehaviorMap.put(name, behavior);
    }

    public static String getStringFromExternalEnv(String str) {
        ConcurrentHashMap<String, String> concurrentHashMap = sExperimentSettingsMap;
        String strStringValueForTrailKey = concurrentHashMap.get(str);
        if (strStringValueForTrailKey == null) {
            ILynxTrailService iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class);
            if (iLynxTrailService == null || (strStringValueForTrailKey = iLynxTrailService.stringValueForTrailKey(str)) == null) {
                strStringValueForTrailKey = "";
            }
            concurrentHashMap.put(str, strStringValueForTrailKey);
        }
        return strStringValueForTrailKey;
    }

    public void enableDebugMode(boolean z) {
        String str;
        if (z) {
            str = "Turn on DebugMode";
        } else {
            str = "Turn off DebugMode";
        }
        LLog.i("LynxEnv", str);
        this.mDebugModeEnabled = z;
        TraceEvent.markTraceDebugMode(z);
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            LLog.e("LynxEnv", "enableDebugMode() must be called after init()");
        } else {
            sharedPreferences.edit().putBoolean("enable_debug_mode", z).apply();
        }
    }

    public void enableDevtool(boolean z) {
        String str;
        if (z) {
            str = "Turn on devtool";
        } else {
            str = "Turn off devtool";
        }
        LLog.i("LynxEnv", str);
        if (z) {
            LLog.setMinimumLoggingLevel(0);
        } else {
            LLog.setMinimumLoggingLevel(2);
        }
        setDevtoolEnv("enable_devtool", Boolean.valueOf(z));
    }

    public void initTrace(Context context) {
        if (this.mIsNativeLibraryLoaded && TraceEvent.enableTrace()) {
            try {
                TraceController.getInstance().init(context);
                TraceController.getInstance().startStartupTracingIfNeeded();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LLog.e("LynxEnv", "trace controller init failed");
            }
        }
    }

    public Set<String> getDevtoolEnv(String str) {
        if (!isNativeLibraryLoaded()) {
            return new HashSet();
        }
        if (!isLynxDebugEnabled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolEnv must be called when isLynxDebugEnabled = true groupKey: ");
            sb.append(str);
            LLog.e("LynxEnv", StringBuilderCache.release(sb));
            return new HashSet();
        }
        ILynxDevToolService iLynxDevToolService = C2292701Eht.LIZ;
        if (iLynxDevToolService != null) {
            Set<String> devtoolGroupEnv = iLynxDevToolService.getDevtoolGroupEnv(str);
            if (devtoolGroupEnv != null) {
                return devtoolGroupEnv;
            }
        } else {
            LLog.e("LynxDevToolUtils", "failed to get DevToolService");
        }
        return new HashSet();
    }

    public synchronized boolean initNativeLibraries(INativeLibraryLoader iNativeLibraryLoader) {
        if (this.mIsNativeLibraryLoaded) {
            return true;
        }
        initLibraryLoader(iNativeLibraryLoader);
        try {
            if (LynxLiteConfigs.requireQuickSharedLibrary()) {
                this.mLibraryLoader.loadLibrary("quick");
            }
            this.mLibraryLoader.loadLibrary("lynx");
            if (!LynxTraceEnv.inst().isNativeLibraryLoaded()) {
                this.mLibraryLoader.loadLibrary("lynxtrace");
                LynxTraceEnv.inst().markNativeLibraryLoaded(true);
            }
            this.mIsNativeLibraryLoaded = true;
            LLog.i("LynxEnv", "Loading native libraries succeeded");
            return true;
        } catch (UnsatisfiedLinkError e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append(". Loader used was: ");
            sb.append(this.mLibraryLoader);
            LLog.e("LynxEnv", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean tryToLoadV8Bridge(boolean z) {
        synchronized (this) {
            if (this.mHasV8BridgeLoadSuccess.booleanValue()) {
                return true;
            }
            try {
                INativeLibraryLoader iNativeLibraryLoader = this.mLibraryLoader;
                if (iNativeLibraryLoader != null) {
                    iNativeLibraryLoader.loadLibrary("lynx_v8_bridge");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lynx_v8_bridge");
                }
                this.mHasV8BridgeLoadSuccess = Boolean.TRUE;
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try to load library lynx_v8_bridge error");
                sb.append(th.toString());
                LLog.w("LynxEnv", StringBuilderCache.release(sb));
                this.mHasV8BridgeLoadSuccess = Boolean.FALSE;
            }
            return this.mHasV8BridgeLoadSuccess.booleanValue();
        }
    }

    public void setUpNativeMemoryTracer(Context context, int i) {
        LynxNativeMemoryTracer.setup(context, i);
    }

    public void registerModule(String str, Class<? extends LynxModule> cls) {
        registerModule(str, cls, null);
    }

    public void setStringLocalEnv(LynxEnvKey lynxEnvKey, String str) {
        nativeSetLocalEnv(lynxEnvKey.getDescription(), str);
    }

    public static void clearBytecode(String str, boolean z) {
        if (inst().isNativeLibraryLoaded()) {
            nativeClearBytecode(str, z);
        }
    }

    public void addResourceProvider(String str, LynxResourceProvider lynxResourceProvider) {
        if (!TextUtils.isEmpty(str)) {
            this.mGlobalResourceProvider.put(str, lynxResourceProvider);
        }
    }

    public int getDevtoolEnv(String str, int i) {
        return ((Integer) getDevtoolEnvInternal(str, Integer.valueOf(i))).intValue();
    }

    public void setBooleanLocalEnv(LynxEnvKey lynxEnvKey, boolean z) {
        String str;
        String description = lynxEnvKey.getDescription();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        nativeSetLocalEnv(description, str);
    }

    public static boolean runJavaTaskOnConcurrentLoop(Runnable runnable, int i) {
        long jPush = sGlobalRefQueue.push(runnable);
        if (jPush < 0) {
            LLog.e("LynxEnv", "Failed to get free slot for java task");
            return false;
        }
        nativeRunJavaTaskOnConcurrentLoop(jPush, i);
        return true;
    }

    public boolean getDevtoolEnv(String str, boolean z) {
        return ((Boolean) getDevtoolEnvInternal(str, Boolean.valueOf(z))).booleanValue();
    }

    public void setDevtoolEnv(String str, Object obj) {
        if (isNativeLibraryLoaded() && isLynxDebugEnabled()) {
            ILynxDevToolService iLynxDevToolService = C2292701Eht.LIZ;
            if (iLynxDevToolService != null) {
                iLynxDevToolService.setDevtoolEnv(str, obj);
            } else {
                LLog.e("LynxDevToolUtils", "failed to get DevToolService");
            }
        }
    }

    public static boolean getBooleanFromExternalEnv(LynxEnvKey lynxEnvKey, boolean z) {
        String stringFromExternalEnv = getStringFromExternalEnv(lynxEnvKey.getDescription());
        if (stringFromExternalEnv != null && !stringFromExternalEnv.isEmpty()) {
            if (!ProfileManager.VERSION.equals(stringFromExternalEnv) && !"true".equalsIgnoreCase(stringFromExternalEnv)) {
                return false;
            }
            return true;
        }
        return z;
    }

    public static void onJavaTaskOnConcurrentLoop(long j, int i) {
        Runnable runnable = (Runnable) sGlobalRefQueue.pop(j);
        if (runnable == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to get java task for id ");
            sb.append(j);
            sb.append(" type ");
            sb.append(i);
            LLog.e("LynxEnv", StringBuilderCache.release(sb));
            return;
        }
        runnable.run();
    }

    public void setDevtoolEnv(String str, Set<String> set) {
        if (isNativeLibraryLoaded() && isLynxDebugEnabled()) {
            ILynxDevToolService iLynxDevToolService = C2292701Eht.LIZ;
            if (iLynxDevToolService != null) {
                iLynxDevToolService.setDevtoolGroupEnv(str, set);
            } else {
                LLog.e("LynxDevToolUtils", "failed to get DevToolService");
            }
        }
    }

    public Object getDevtoolEnvInternal(String str, Object obj) {
        if (!isNativeLibraryLoaded()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDevtoolEnv must be called after init! key: ");
            sb.append(str);
            LLog.e("LynxEnv", StringBuilderCache.release(sb));
            return obj;
        }
        if (!isLynxDebugEnabled()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDevtoolEnv must be called when isLynxDebugEnabled = true key: ");
            sb2.append(str);
            LLog.e("LynxEnv", StringBuilderCache.release(sb2));
            return obj;
        }
        ILynxDevToolService iLynxDevToolService = C2292701Eht.LIZ;
        if (obj instanceof Boolean) {
            ILynxDevToolService iLynxDevToolService2 = C2292701Eht.LIZ;
            if (iLynxDevToolService2 != null) {
                return Boolean.valueOf(iLynxDevToolService2.getDevtoolBooleanEnv(str, (Boolean) obj));
            }
            LLog.e("LynxDevToolUtils", "failed to get DevToolService");
            return obj;
        }
        if (obj instanceof Integer) {
            ILynxDevToolService iLynxDevToolService3 = C2292701Eht.LIZ;
            if (iLynxDevToolService3 != null) {
                return iLynxDevToolService3.getDevtoolIntEnv(str, (Integer) obj);
            }
            LLog.e("LynxDevToolUtils", "failed to get DevToolService");
            return obj;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("value type error! key: ");
        sb3.append(str);
        sb3.append(", value: ");
        sb3.append(obj.toString());
        LLog.e("LynxDevToolUtils", StringBuilderCache.release(sb3));
        return obj;
    }

    public void registerModule(String str, Class<? extends LynxModule> cls, Object obj) {
        getModuleFactory().LIZLLL(str, cls, obj);
    }

    public synchronized void init(Application application, INativeLibraryLoader iNativeLibraryLoader, AbsTemplateProvider absTemplateProvider, BehaviorBundle behaviorBundle) {
        init(application, iNativeLibraryLoader, absTemplateProvider, behaviorBundle, null);
    }

    public static void reportPiperInvoked(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("module-name", str);
        map.put("method-name", str2);
        map.put("url", str4);
        if (!str3.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str3);
            map.put("params", arrayList);
        }
        inst().onPiperInvoked(map);
    }

    public synchronized void com_lynx_tasm_LynxEnv__init$___twin___(Application application, INativeLibraryLoader iNativeLibraryLoader, AbsTemplateProvider absTemplateProvider, BehaviorBundle behaviorBundle, IDynamicHandler iDynamicHandler) {
        initLynxServiceCenter();
        initDevtoolComponentAttachSwitch();
        this.mLynxDebugEnabled = this.mDevToolComponentAttach;
        if (this.hasInit.get()) {
            LLog.w("LynxEnv", "LynxEnv is already initialized");
            return;
        }
        this.hasInit.set(true);
        LLog.i("LynxEnv", "LynxEnv start init");
        setAppTracingAllowed();
        PropsHolderAutoRegister.init();
        this.mContext = application;
        this.mViewManagerBundle = behaviorBundle;
        this.mTemplateProvider = absTemplateProvider;
        this.mLibraryLoader = iNativeLibraryLoader;
        setDebugMode(application);
        initBehaviors();
        getModuleFactory().LJFF(application);
        initLynxTrailService(application);
        initDevtoolEnv();
        if (!initNativeLibraries(iNativeLibraryLoader)) {
            return;
        }
        syncDevtoolComponentAttachSwitch();
        initTrace(this.mContext);
        LLog.initLynxLog();
        postUpdateSettings();
        initNativeUIThread();
        initNativeGlobalPool();
        initImageExperimentSettings();
        initMemoryReportExperimentSettings();
        initEnableComponentStatisticReport();
        initEnableTransformForPositionCalculation();
        initEnableSvgAsync();
        initEnableGenericResourceFetcher();
        initEnableTextBoringLayout();
        initEnableRefreshRateOpt();
        initEnableCheckAccessFromNonUiThread();
        initEnableTextLayoutCache();
        ICURegister.loadLibrary(this.mLibraryLoader);
        ILynxExtensionService iLynxExtensionService = (ILynxExtensionService) LynxServiceCenter.inst().getService(ILynxExtensionService.class);
        if (iLynxExtensionService != null) {
            iLynxExtensionService.onLynxEnvSetup();
        } else {
            LLog.w("LynxEnv", "LynxEnv failed to get LynxExtensionService");
        }
        ILynxImageService iLynxImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class);
        if (iLynxImageService != null) {
            iLynxImageService.onLynxEnvSetup();
        } else {
            LLog.w("LynxEnv", "LynxEnv failed to get LynxImageService");
        }
        initVsyncMonitor();
    }

    public static void com_lynx_tasm_LynxEnv_com_bytedance_ies_security_lancet_lynx_LynxEnvLancet_init(LynxEnv lynxEnv, Application application, INativeLibraryLoader iNativeLibraryLoader, AbsTemplateProvider absTemplateProvider, BehaviorBundle behaviorBundle, IDynamicHandler iDynamicHandler) {
        if (!LynxEnvLancet.sInitialized.getAndSet(true)) {
            lynxEnv.com_lynx_tasm_LynxEnv__init$___twin___(application, iNativeLibraryLoader, absTemplateProvider, behaviorBundle, iDynamicHandler);
            inst().addLynxViewClient(new LynxEnvLancet.Client());
            inst().setPiperMonitorState(true);
        }
    }
}
