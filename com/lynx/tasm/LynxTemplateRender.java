package com.lynx.tasm;

import X.AbstractC1804630wx8;
import X.C1ECV;
import X.InterfaceC2292721Ehv;
import X.InterfaceC2293061EiT;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.jsbridge.JSModule;
import com.lynx.jsbridge.LynxAccessibilityModule;
import com.lynx.jsbridge.LynxExposureModule;
import com.lynx.jsbridge.LynxFetchModule;
import com.lynx.jsbridge.LynxIntersectionObserverModule;
import com.lynx.jsbridge.LynxModuleFactory;
import com.lynx.jsbridge.LynxResourceModule;
import com.lynx.jsbridge.LynxSetModule;
import com.lynx.jsbridge.LynxTextInfoModule;
import com.lynx.jsbridge.LynxUIMethodModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxViewClientV2;
import com.lynx.tasm.NativeFacade;
import com.lynx.tasm.TimingHandler;
import com.lynx.tasm.base.CleanupReference;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.LynxPageLoadListener;
import com.lynx.tasm.base.PageReloadHelper;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ILynxUIRenderer;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxIntersectionObserverManager;
import com.lynx.tasm.behavior.herotransition.HeroTransitionManager;
import com.lynx.tasm.behavior.shadow.ChoreographerLayoutTick;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.ViewLayoutTick;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.core.JSProxy;
import com.lynx.tasm.core.LynxEngineProxy;
import com.lynx.tasm.core.resource.LynxResourceLoader;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.performance.TimingCollector;
import com.lynx.tasm.performance.TimingOption;
import com.lynx.tasm.performance.longtasktiming.LynxLongTaskMonitor;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.provider.LynxProviderRegistry;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.ThemeResourceProvider;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import com.lynx.tasm.service.ILynxExtensionService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.service.security.ILynxSecurityService;
import com.lynx.tasm.service.security.SecurityResult;
import com.lynx.tasm.theme.LynxTheme;
import com.lynx.tasm.utils.CallStackUtil;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.lynx.tasm.utils.LynxViewBuilderProperty;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LynxTemplateRender implements ILynxEngine, ILynxErrorReceiver {
    public static final boolean VSYNC_ALIGNED_FLUSH_EXP_SWITCH = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.VSYNC_ALIGNED_FLUSH_EXP_KEY, false);
    public List<Map<String, Object>> componentsData;
    public TemplateData globalProps;
    public boolean mAsyncRender;
    public boolean mAutoConcurrency;
    public String mBytecodeSourceUrl;
    public Context mContext;
    public LynxDevtool mDevTool;
    public boolean mEnableAirStrictMode;
    public boolean mEnableJSRuntime;
    public boolean mEnableSyncFlush;
    public LynxEngineProxy mEngineProxy;
    public LynxGenericInfo mGenericInfo;
    public LynxGroup mGroup;
    public boolean mHasEnvPrepared;
    public boolean mHasPageStart;
    public long mInitEnd;
    public long mInitStart;
    public LynxIntersectionObserverManager mIntersectionObserverManager;
    public JSProxy mJSProxy;
    public LynxResourceLoader mLoader;
    public LynxContext mLynxContext;
    public LynxBackgroundRuntimeOptions mLynxRuntimeOptions;
    public ILynxUIRenderer mLynxUIRender;
    public LynxView mLynxView;
    public LynxViewBuilder mLynxViewBuilder;
    public LynxModuleFactory mModuleFactory;
    public NativeFacade mNativeFacade;
    public NativeFacadeReporter mNativeFacadeReporter;
    public long mNativeLifecycle;
    public Map<String, String> mOriginLynxViewConfig;
    public InnerPageLoadListener mPageLoadListener;
    public int mPreHeightMeasureSpec;
    public int mPreWidthMeasureSpec;
    public LynxResourceLoader mResourceLoader;
    public LynxBackgroundRuntime mRuntime;
    public LynxSSRHelper mSSRHelper;
    public AbsTemplateProvider mTemplateProvider;
    public LynxTheme mTheme;
    public ThreadStrategyForRendering mThreadStrategyForRendering;
    public TimingCollector mTimingCollector;
    public String mUrl;
    public ViewLayoutTick mViewLayoutTick;
    public boolean mWillContentSizeChange;
    public final TemplateAssembler mTemplateAssembler = new TemplateAssembler();
    public volatile boolean reload = false;
    public boolean mHasDestroy = false;
    public final LynxViewClientGroup mClient = new LynxViewClientGroup();
    public final LynxViewClientGroupV2 mClientV2 = new LynxViewClientGroupV2();
    public long mFirstMeasureTime = -1;
    public List<TemplateData> updatedDataList = new CopyOnWriteArrayList();
    public boolean mEnableBytecode = false;
    public boolean mEnablePendingJsTask = false;
    public boolean mEnableGenericResourceFetcher = false;
    public boolean mShouldUpdateViewport = true;
    public float mFontScale = 1.0f;
    public LynxBooleanOption mLongTaskMonitorEnabled = LynxBooleanOption.UNSET;
    public boolean mEnableUIFlush = true;
    public boolean mVsyncAlignedFlushEnabled = true;
    public LynxInfoReportHelper mReportHelper = new LynxInfoReportHelper();
    public volatile String mRenderPhase = "setup";
    public boolean mForceLayoutOnBackgroundThread = LynxEnv.inst().shouldForceLayoutOnBackgroundThread();
    public Map<Double, PlatformCallBack> platformCallBackMap = new HashMap();
    public AtomicBoolean mIsDestroyed = new AtomicBoolean(true);
    public CleanupReference mCleanupReference = null;
    public long mNativePtr = 0;
    public AtomicInteger mLynxGetDataCounter = new AtomicInteger(0);
    public SparseArray<LynxGetDataCallback> mCallbackSparseArray = new SparseArray<>();

    private native void nativeAttachEngineToUIThread(long j, long j2);

    public static native void nativeAttachRuntime(long j, long j2, long j3);

    public static native long nativeCreate(long j, long j2, Object obj, Object obj2, Object obj3, int i, boolean z, boolean z2, int i2, int i3, float f, String str, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, String str2, Object obj4, long j3, long j4, boolean z10, boolean z11, boolean z12, int i4);

    public static native void nativeDestroy(long j);

    private native void nativeDetachEngineFromUIThread(long j, long j2);

    public static native void nativeDispatchMessageEvent(long j, long j2, ReadableMap readableMap);

    public static native void nativeEnforceRelayoutOnCurrentThreadWithUpdatedViewport(long j, long j2, int i, int i2, int i3, int i4);

    public static native void nativeFlush(long j, long j2);

    public static native JavaOnlyMap nativeGetAllJsSource(long j, long j2);

    private native JavaOnlyMap nativeGetAllTimingInfo(long j, long j2);

    private native void nativeGetDataAsync(long j, long j2, int i);

    public static native int nativeGetInstanceId(long j, long j2);

    public static native JavaOnlyMap nativeGetListPlatformInfo(long j, long j2, int i);

    public static native Object nativeGetPageDataByKey(long j, long j2, String[] strArr);

    private native void nativeGetSessionStorageItem(long j, long j2, String str, PlatformCallBack platformCallBack);

    public static native void nativeInitRuntime(long j, LynxResourceLoader lynxResourceLoader, LynxModuleFactory lynxModuleFactory, String str, String[] strArr, String str2, int i, long j2);

    public static native long nativeLifecycleCreate();

    public static native void nativeLifecycleDestroy(long j);

    public static native boolean nativeLifecycleTryTerminate(long j);

    public static native void nativeLoadSSRDataByPreParsedData(long j, long j2, byte[] bArr, long j3, boolean z, String str, TemplateData templateData);

    public static native void nativeLoadTemplateBundleByPreParsedData(long j, long j2, String str, long j3, int i, long j4, boolean z, String str2, TemplateData templateData, boolean z2, ReadableMap readableMap);

    public static native void nativeLoadTemplateByPreParsedData(long j, long j2, String str, byte[] bArr, int i, boolean z, long j3, boolean z2, String str2, TemplateData templateData, ReadableMap readableMap);

    public static native void nativeMarkDirty(long j, long j2);

    public static native int nativeObtainChild(long j, long j2, int i, int i2, long j3, boolean z);

    public static native void nativeObtainChildAsync(long j, long j2, int i, int i2, long j3);

    public static native void nativeOnEnterBackground(long j, long j2);

    public static native void nativeOnEnterForeground(long j, long j2);

    public static native void nativePreloadLazyBundles(long j, long j2, String[] strArr);

    public static native void nativeProcessRender(long j, long j2);

    public static native void nativeRecycleChild(long j, long j2, int i, int i2);

    public static native void nativeRecycleChildAsync(long j, long j2, int i, int i2);

    public static native boolean nativeRegisterLazyBundle(long j, long j2, String str, long j3);

    public static native void nativeReloadTemplate(long j, long j2, long j3, long j4, String str, boolean z, Object obj, TemplateData templateData, ReadableMap readableMap);

    public static native void nativeRemoveChild(long j, long j2, int i, int i2);

    public static native void nativeRenderChild(long j, long j2, int i, int i2, long j3);

    public static native void nativeResetDataByPreParsedData(long j, long j2, long j3, String str, boolean z, TemplateData templateData);

    private native void nativeScrollByListContainer(long j, long j2, int i, float f, float f2, float f3, float f4);

    private native void nativeScrollStopped(long j, long j2, int i);

    private native void nativeScrollToPosition(long j, long j2, int i, int i2, float f, int i3, boolean z);

    public static native void nativeSendGlobalEventToLepus(long j, long j2, String str, ByteBuffer byteBuffer, int i);

    public static native void nativeSendSsrGlobalEvent(long j, long j2, String str, ByteBuffer byteBuffer, int i);

    private native void nativeSetContextHasAttached(long j, long j2);

    public static native void nativeSetEnableBytecode(long j, long j2, boolean z, String str);

    public static native void nativeSetEnableUIFlush(long j, long j2, boolean z);

    private native void nativeSetExtensionDelegate(long j, long j2, long j3);

    public static native void nativeSetFontScale(long j, long j2, float f);

    private native void nativeSetLongTaskMonitorDisabled(long j, long j2, boolean z);

    public static native void nativeSetPlatformConfig(long j, long j2, String str);

    private native void nativeSetSSRTimingData(long j, long j2, String str, long j3);

    private native void nativeSetSessionStorageItem(long j, long j2, String str, long j3, boolean z);

    public static native void nativeStartRuntime(long j, long j2);

    private native double nativeSubscribeSessionStorage(long j, long j2, String str, PlatformCallBack platformCallBack);

    public static native void nativeSyncFetchLayoutResult(long j, long j2);

    public static native void nativeSyncPackageExternalPath(long j, String str);

    public static native void nativeTriggerEventBus(long j, long j2, String str, ByteBuffer byteBuffer, int i);

    private native void nativeUnsubscribeSessionStorage(long j, long j2, String str, double d);

    public static native void nativeUpdateChild(long j, long j2, int i, int i2, int i3, long j3);

    public static native void nativeUpdateConfig(long j, long j2, ByteBuffer byteBuffer, int i);

    public static native void nativeUpdateDataByPreParsedData(long j, long j2, long j3, String str, boolean z, TemplateData templateData);

    public static native void nativeUpdateFontScale(long j, long j2, float f);

    public static native void nativeUpdateGlobalProps(long j, long j2, long j3);

    public static native void nativeUpdateI18nResource(long j, long j2, String str, String str2, int i);

    public static native void nativeUpdateMetaData(long j, long j2, long j3, String str, boolean z, TemplateData templateData, long j4);

    public static native void nativeUpdateScreenMetrics(long j, long j2, int i, int i2, float f, long j3);

    public static native void nativeUpdateViewport(long j, long j2, int i, int i2, int i3, int i4, float f, long j3);

    public native void nativeClearAllTimingInfo(long j, long j2);

    public void onInterceptTouchEvent(MotionEvent motionEvent) {
    }

    public void onTouchEvent(MotionEvent motionEvent) {
    }

    public void renderTemplate(byte[] bArr, TemplateData templateData) {
        com_lynx_tasm_LynxTemplateRender_com_ss_android_ugc_aweme_lancet_JsLancet_renderTemplateProxy(this, bArr, templateData);
    }

    private boolean checkIfEnvPrepared() {
        return this.mHasEnvPrepared;
    }

    public boolean enableAirStrictMode() {
        return this.mEnableAirStrictMode;
    }

    public boolean enableJSRuntime() {
        return this.mEnableJSRuntime;
    }

    public LynxDevtool getDevTool() {
        return this.mDevTool;
    }

    public LynxEngineProxy getEngineProxy() {
        return this.mEngineProxy;
    }

    public long getFirstMeasureTime() {
        return this.mFirstMeasureTime;
    }

    public LynxContext getLynxContext() {
        return this.mLynxContext;
    }

    public String getRenderPhase() {
        return this.mRenderPhase;
    }

    public LynxTheme getTheme() {
        return this.mTheme;
    }

    public final ThreadStrategyForRendering getThreadStrategyForRendering() {
        return this.mThreadStrategyForRendering;
    }

    public void finalize() throws Throwable {
        super.finalize();
        destroyNative();
    }

    public String getTemplateUrl() {
        String str = this.mUrl;
        if (str == null) {
            return "";
        }
        return str;
    }

    public void onEnterBackground() {
        onEnterBackground(true);
    }

    public void onEnterForeground() {
        onEnterForeground(true);
    }

    public static class CleanupOnUiThread implements Runnable {
        public CallbackRunnable _d_p;
        public long mNativePtr;

        @Override // java.lang.Runnable
        public void run() {
            long j = this.mNativePtr;
            if (j == 0) {
                return;
            }
            LynxTemplateRender.nativeLifecycleDestroy(j);
            this.mNativePtr = 0L;
        }

        public CleanupOnUiThread(long j) {
            this.mNativePtr = j;
        }
    }

    public class InnerPageLoadListener implements LynxPageLoadListener {
        @Override // com.lynx.tasm.base.LynxPageLoadListener
        public void onUpdateDataWithoutChange() {
            try {
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.InnerPageLoadListener.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
                        if (lynxTemplateRender.mClient != null) {
                            lynxTemplateRender.onTraceEventBegin("Client.onUpdateDataWithoutChange");
                            LynxTemplateRender.this.mClient.onUpdateDataWithoutChange();
                            LynxTemplateRender.this.onTraceEventEnd("Client.onUpdateDataWithoutChange");
                        }
                    }
                });
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        @Override // com.lynx.tasm.base.LynxPageLoadListener
        public void onFirstScreen() {
            LLog.i("LynxTemplateRender", "onFirstScreen");
            ILynxUIRenderer iLynxUIRendererLynxUIRenderer = LynxTemplateRender.this.lynxUIRenderer();
            if (iLynxUIRendererLynxUIRenderer != null) {
                iLynxUIRendererLynxUIRenderer.setFirstLayout();
            }
            try {
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.InnerPageLoadListener.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LynxViewClientGroup lynxViewClientGroup = LynxTemplateRender.this.mClient;
                        if (lynxViewClientGroup != null) {
                            lynxViewClientGroup.onFirstScreen();
                        }
                    }
                });
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        @Override // com.lynx.tasm.base.LynxPageLoadListener
        public void onPageUpdate() {
            try {
                LLog.i("LynxTemplateRender", "onPageUpdate");
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.InnerPageLoadListener.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
                        if (lynxTemplateRender.mClient != null) {
                            lynxTemplateRender.onTraceEventBegin("Client.onPageUpdate");
                            LynxTemplateRender.this.mClient.onPageUpdate();
                            LynxTemplateRender.this.onTraceEventEnd("Client.onPageUpdate");
                        }
                    }
                });
                LynxDevtool lynxDevtool = LynxTemplateRender.this.mDevTool;
                if (lynxDevtool != null) {
                    lynxDevtool.LJIIL();
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public InnerPageLoadListener() {
        }
    }

    public class TASMCallback implements NativeFacade.Callback {
        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onClearAllNativeTimingInfo() {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            lynxTemplateRender.nativeClearAllTimingInfo(lynxTemplateRender.mNativePtr, lynxTemplateRender.mNativeLifecycle);
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onSSRHydrateFinished() {
            LynxSSRHelper lynxSSRHelper = LynxTemplateRender.this.mSSRHelper;
            if (lynxSSRHelper != null) {
                lynxSSRHelper.onHydrateFinished();
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onDataUpdated() {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onDataUpdated");
                LynxTemplateRender.this.mClient.onDataUpdated();
                LynxTemplateRender.this.onTraceEventEnd("Client.onDataUpdated");
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onRuntimeReady() {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onRuntimeReady");
                LynxTemplateRender.this.mClient.onRuntimeReady();
                LynxTemplateRender.this.onTraceEventEnd("Client.onRuntimeReady");
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onTASMFinishedByNative() {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onTASMFinishedByNative");
                LynxTemplateRender.this.mClient.onTASMFinishedByNative();
                LynxTemplateRender.this.onTraceEventEnd("Client.onTASMFinishedByNative");
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onUpdateDataWithoutChange() {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onUpdateDataWithoutChange");
                LynxTemplateRender.this.mClient.onUpdateDataWithoutChange();
                LynxTemplateRender.this.onTraceEventEnd("Client.onUpdateDataWithoutChange");
            }
        }

        public TASMCallback() {
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onErrorOccurred(LynxError lynxError) {
            LynxTemplateRender.this.onErrorOccurred(lynxError);
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onJSBInvoked(Map<String, Object> map) {
            LynxViewClientGroup lynxViewClientGroup = LynxTemplateRender.this.mClient;
            if (lynxViewClientGroup != null) {
                lynxViewClientGroup.onJSBInvoked(map);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onPageConfigDecoded(PageConfig pageConfig) {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            PageConfig.attachPageConfig(pageConfig, lynxTemplateRender.mLynxContext, lynxTemplateRender.lynxUIRenderer());
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onReceiveMessageEvent(ReadableMap readableMap) {
            LynxDevtool lynxDevtool = LynxTemplateRender.this.mDevTool;
            if (lynxDevtool != null) {
                lynxDevtool.onReceiveMessageEvent(readableMap);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onThemeUpdatedByJs(LynxTheme lynxTheme) {
            if (lynxTheme == null) {
                return;
            }
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            LynxTheme lynxTheme2 = lynxTemplateRender.mTheme;
            if (lynxTheme2 == null) {
                lynxTemplateRender.mTheme = lynxTheme;
            } else {
                lynxTheme2.replaceWithTheme(lynxTheme);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onDynamicComponentPerfReady(HashMap<String, Object> map) {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onDynamicComponentPerf");
                LynxTemplateRender.this.mClient.onDynamicComponentPerfReady(map);
                LynxTemplateRender.this.onTraceEventEnd("Client.onDynamicComponentPerf");
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onPageChanged(boolean z) {
            if (z) {
                LynxTemplateRender.this.mPageLoadListener.onFirstScreen();
            } else {
                LynxTemplateRender.this.mPageLoadListener.onPageUpdate();
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onTemplateBundleReady(TemplateBundle templateBundle) {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onTemplateBundleReady");
                LynxTemplateRender.this.mClient.onTemplateBundleReady(templateBundle);
                LynxTemplateRender.this.onTraceEventEnd("Client.onTemplateBundleReady");
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onCallJSBFinished(Map<String, Object> map) {
            int instanceId;
            LynxViewClientGroup lynxViewClientGroup = LynxTemplateRender.this.mClient;
            if (lynxViewClientGroup != null) {
                lynxViewClientGroup.onCallJSBFinished(map);
            }
            if (LynxDevtoolGlobalHelper.getInstance().isRemoteDebugAvailable()) {
                LynxContext lynxContext = LynxTemplateRender.this.mLynxContext;
                if (lynxContext != null) {
                    instanceId = lynxContext.getInstanceId();
                } else {
                    instanceId = -1;
                }
                LynxDevtoolGlobalHelper.getInstance().onPerfMetricsEvent("lynxsdk_jsb_timing", new JSONObject(map), instanceId);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onLoaded(int i) {
            HeroTransitionManager.inst().executeEnterAnim(LynxTemplateRender.this.mLynxView, null);
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.dispatchLoadSuccess(i);
            }
            LynxTemplateRender.this.mRenderPhase = "update";
            LynxDevtool lynxDevtool = LynxTemplateRender.this.mDevTool;
            if (lynxDevtool != null) {
                lynxDevtool.getClass();
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onUIMethodInvoked(int i, JavaOnlyMap javaOnlyMap) {
            if (LynxTemplateRender.this.enableAirStrictMode()) {
                if (LynxTemplateRender.this.mEngineProxy != null) {
                    LynxTemplateRender.this.mEngineProxy.invokeLepusApiCallback(i, "__Card__", LepusBuffer.INSTANCE.encodeMessage(javaOnlyMap));
                    return;
                }
                return;
            }
            JSProxy jSProxy = LynxTemplateRender.this.mJSProxy;
            if (jSProxy == null) {
                return;
            }
            jSProxy.callJSApiCallbackWithValue(i, javaOnlyMap);
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public String translateResourceForTheme(String str, String str2) {
            ThemeResourceProvider themeResourceProviderProvider = LynxEnv.inst().getThemeResourceProviderProvider();
            if (themeResourceProviderProvider != null) {
                if (str2 != null) {
                    try {
                        if (str2.isEmpty()) {
                            str2 = null;
                        }
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("translateResourceForTheme exception ");
                        sb.append(th.toString());
                        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
                    }
                }
                LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
                return themeResourceProviderProvider.translateResourceForTheme(str, lynxTemplateRender.mTheme, str2, lynxTemplateRender.mLynxView);
            }
            return null;
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onUpdateI18nResource(String str, String str2, int i) {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            LynxTemplateRender.nativeUpdateI18nResource(lynxTemplateRender.mNativePtr, lynxTemplateRender.mNativeLifecycle, str, str2, i);
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onEventBubble(long j, boolean z, long j2) {
            LynxBaseUI lynxBaseUIFindLynxUIBySign;
            LynxContext lynxContext = LynxTemplateRender.this.mLynxContext;
            if (lynxContext != null && lynxContext.getLynxUIOwner() != null && (lynxBaseUIFindLynxUIBySign = LynxTemplateRender.this.mLynxContext.getLynxUIOwner().findLynxUIBySign((int) j)) != null) {
                lynxBaseUIFindLynxUIBySign.onEventBubble(z, j2);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onEventCapture(long j, boolean z, long j2) {
            LynxBaseUI lynxBaseUIFindLynxUIBySign;
            LynxContext lynxContext = LynxTemplateRender.this.mLynxContext;
            if (lynxContext != null && lynxContext.getLynxUIOwner() != null && (lynxBaseUIFindLynxUIBySign = LynxTemplateRender.this.mLynxContext.getLynxUIOwner().findLynxUIBySign((int) j)) != null) {
                lynxBaseUIFindLynxUIBySign.onEventCapture(z, j2);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onEventFire(long j, boolean z, long j2) {
            LynxBaseUI lynxBaseUIFindLynxUIBySign;
            LynxContext lynxContext = LynxTemplateRender.this.mLynxContext;
            if (lynxContext != null && lynxContext.getLynxUIOwner() != null && (lynxBaseUIFindLynxUIBySign = LynxTemplateRender.this.mLynxContext.getLynxUIOwner().findLynxUIBySign((int) j)) != null) {
                lynxBaseUIFindLynxUIBySign.onEventFire(z, j2);
            }
        }

        @Override // com.lynx.tasm.NativeFacade.Callback
        public void onModuleFunctionInvoked(String str, String str2, int i) {
            LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
            if (lynxTemplateRender.mClient != null) {
                lynxTemplateRender.onTraceEventBegin("Client.onModuleMethodInvoked");
                LynxTemplateRender.this.mClient.onModuleMethodInvoked(str, str2, i);
                LynxTemplateRender.this.onTraceEventEnd("Client.onModuleMethodInvoked");
            }
        }
    }

    private boolean getAutoExpose() {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.getAutoExpose()) {
            return true;
        }
        return false;
    }

    private boolean getEnableVsyncAlignedFlush() {
        if (this.mVsyncAlignedFlushEnabled && isVsyncAlignedFlushPageConfigEnabled()) {
            return true;
        }
        return false;
    }

    private String getGroupID() {
        LynxGroup lynxGroup = this.mGroup;
        if (lynxGroup != null) {
            return lynxGroup.getID();
        }
        return LynxGroup.SINGNLE_GROUP;
    }

    private String[] getPreloadJSPath() {
        LynxGroup lynxGroup = this.mGroup;
        if (lynxGroup != null) {
            return lynxGroup.getPreloadJSPaths();
        }
        return null;
    }

    private boolean isThreadStrategySupportVsyncAlignedFlush() {
        ThreadStrategyForRendering threadStrategyForRendering = this.mThreadStrategyForRendering;
        if (threadStrategyForRendering != ThreadStrategyForRendering.ALL_ON_UI && threadStrategyForRendering != ThreadStrategyForRendering.PART_ON_LAYOUT) {
            return false;
        }
        return true;
    }

    private boolean isVsyncAlignedFlushPageConfigEnabled() {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.getEnableVsyncAlignedFlush()) {
            return true;
        }
        return false;
    }

    private synchronized void recycleGlobalPropsSafely() {
        TemplateData templateData = this.globalProps;
        if (templateData != null) {
            templateData.recycle();
            this.globalProps = null;
        }
    }

    public UIGroup<UIBody.UIBodyView> getLynxRootUI() {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.getLynxRootUI();
        }
        return null;
    }

    public String getPageVersion() {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext == null) {
            return "";
        }
        return lynxContext.getPageVersion();
    }

    public void pauseRootLayoutAnimation() {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.pauseRootLayoutAnimation();
        }
    }

    public void resumeRootLayoutAnimation() {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.resumeRootLayoutAnimation();
        }
    }

    public static class LogLynxViewClient extends LynxViewClient {
        public long mStartLoadTime;

        @Override // com.lynx.tasm.LynxViewClient
        public void onDataUpdated() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDataUpdated time:");
            sb.append(System.currentTimeMillis() - this.mStartLoadTime);
            LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onFirstScreen() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstScreen time: ");
            sb.append(System.currentTimeMillis() - this.mStartLoadTime);
            LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onLoadSuccess() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadSuccess time: ");
            sb.append(System.currentTimeMillis() - this.mStartLoadTime);
            LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onPageUpdate() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageUpdate time:");
            sb.append(System.currentTimeMillis() - this.mStartLoadTime);
            LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onPageStart(String str) {
            this.mStartLoadTime = System.currentTimeMillis();
        }
    }

    private void TryHydrateSSRPage() {
        LynxSSRHelper lynxSSRHelper = this.mSSRHelper;
        if (lynxSSRHelper != null && lynxSSRHelper.isHydratePending()) {
            this.reload = false;
            this.mSSRHelper.onHydrateBegan();
        }
    }

    private String getJSGroupThreadNameIfNeed() {
        LynxGroup lynxGroup = this.mGroup;
        if (lynxGroup != null && lynxGroup.enableJSGroupThread()) {
            return getGroupID();
        }
        return "";
    }

    private void recycleUpdatedDataList() {
        Iterator<TemplateData> it = this.updatedDataList.iterator();
        while (it.hasNext()) {
            it.next().recycle();
        }
        this.updatedDataList.clear();
    }

    public Map<String, Object> getAllJsSource() {
        long j = this.mNativePtr;
        if (j != 0) {
            return nativeGetAllJsSource(j, this.mNativeLifecycle);
        }
        return null;
    }

    public HashMap<String, Object> getAllTimingInfo() {
        long j = this.mNativePtr;
        if (j != 0) {
            return nativeGetAllTimingInfo(j, this.mNativeLifecycle);
        }
        return null;
    }

    public ILynxUIRenderer lynxUIRenderer() {
        if (this.mLynxUIRender == null) {
            LynxView lynxView = this.mLynxView;
            if (lynxView != null) {
                this.mLynxUIRender = lynxView.mLynxUIRender;
            } else {
                this.mLynxUIRender = this.mLynxViewBuilder.uiRenderCreator.createLynxUIRender();
            }
        }
        return this.mLynxUIRender;
    }

    public void processRender() {
        onTraceEventBegin("TemplateRender.processRender");
        if (this.mNativePtr != 0 && !this.mEnableUIFlush) {
            setEnableUIFlush(true);
            nativeProcessRender(this.mNativePtr, this.mNativeLifecycle);
        }
        onTraceEventEnd("TemplateRender.processRender");
    }

    public void startLynxRuntime() {
        long j = this.mNativePtr;
        if (j != 0) {
            this.mEnablePendingJsTask = false;
            nativeStartRuntime(j, this.mNativeLifecycle);
        }
    }

    public static class DestroyTask implements Runnable {
        public CallbackRunnable _d_p;
        public NativeFacade mNativeFacade;
        public long mNativeLifecycle;
        public long mNativePtr;
        public LynxTemplateRender mRenderer;

        @Override // java.lang.Runnable
        public void run() {
            long j = this.mNativeLifecycle;
            if (j != 0 && this.mNativePtr != 0) {
                if (LynxTemplateRender.nativeLifecycleTryTerminate(j)) {
                    LynxTemplateRender.nativeDestroy(this.mNativePtr);
                    this.mNativePtr = 0L;
                    this.mNativeLifecycle = 0L;
                    this.mRenderer = null;
                } else {
                    UIThreadUtils.runOnUiThread(this, 1L);
                }
            }
            NativeFacade nativeFacade = this.mNativeFacade;
            if (nativeFacade != null) {
                nativeFacade.destroyUiThreadPart();
                this.mNativeFacade = null;
            }
        }

        public DestroyTask(long j, long j2, LynxTemplateRender lynxTemplateRender, NativeFacade nativeFacade) {
            this.mNativePtr = j;
            this.mNativeLifecycle = j2;
            this.mRenderer = (j2 == 0 || j == 0) ? null : lynxTemplateRender;
            this.mNativeFacade = nativeFacade;
        }
    }

    private void onThreadStrategyUpdated() {
        boolean z;
        ThreadStrategyForRendering threadStrategyForRendering = this.mThreadStrategyForRendering;
        if (threadStrategyForRendering != ThreadStrategyForRendering.MULTI_THREADS && threadStrategyForRendering != ThreadStrategyForRendering.MOST_ON_TASM) {
            z = false;
        } else {
            z = true;
        }
        this.mAsyncRender = z;
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.enableEventReporter()) {
            LynxEventReporter.updateGenericInfo("thread_mode", Integer.valueOf(this.mThreadStrategyForRendering.id()), this.mLynxContext.getInstanceId());
        }
    }

    private void prepareLynxEngineIfNeeded() {
        if (!checkIfEnvPrepared()) {
            onErrorOccurred(10202, "LynxEnv has not been prepared successfully!");
            return;
        }
        this.mWillContentSizeChange = true;
        long j = this.mNativePtr;
        if (j != 0) {
            nativeMarkDirty(j, this.mNativeLifecycle);
        }
        reloadAndInit();
        updateGenericInfoURL(this.mUrl);
        NativeFacadeReporter nativeFacadeReporter = this.mNativeFacadeReporter;
        if (nativeFacadeReporter != null) {
            nativeFacadeReporter.setTemplateLoadClientV2(this.mClientV2);
        }
        NativeFacade nativeFacade = this.mNativeFacade;
        if (nativeFacade != null) {
            nativeFacade.setTemplateLoadClient(this.mClient);
            dispatchOnPageStart(this.mUrl);
        }
    }

    public void onAttachedToWindow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxview onAttachedToWindow ");
        sb.append(toString());
        String strRelease = StringBuilderCache.release(sb);
        LLog.i("LynxTemplateRender", strRelease);
        onTraceEventBegin(strRelease);
        onEnterForeground(false);
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onAttach();
        }
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.onAttachedToWindow();
        }
        onTraceEventEnd(strRelease);
    }

    public void onDetachedFromWindow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxview onDetachedFromWindow ");
        sb.append(toString());
        String strRelease = StringBuilderCache.release(sb);
        LLog.i("LynxTemplateRender", strRelease);
        onTraceEventBegin(strRelease);
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            TraceEvent.beginSection("Client.onReportComponentInfo");
            this.mClient.onReportComponentInfo(new HashSet());
            TraceEvent.endSection("Client.onReportComponentInfo");
            iLynxUIRendererLynxUIRenderer.onDetach();
        }
        onEnterBackground(false);
        onTraceEventEnd(strRelease);
    }

    public void syncFlush() {
        onTraceEventBegin("LynxTemplateRender.syncFlush");
        UIThreadUtils.assertOnUiThread();
        if (this.mAsyncRender && !this.mIsDestroyed.get()) {
            LLog.i("LynxTemplateRender", "syncFlush wait layout finish");
            long j = this.mNativePtr;
            if (j != 0) {
                nativeFlush(j, this.mNativeLifecycle);
            }
        }
        onTraceEventEnd("LynxTemplateRender.syncFlush");
    }

    /* renamed from: com.lynx.tasm.LynxTemplateRender$12, reason: invalid class name */
    /* loaded from: classes26.dex */
    public static /* synthetic */ class AnonymousClass12 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$ThreadStrategyForRendering;
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$resourceprovider$LynxResourceResponse$ResponseState;

        static {
            int[] iArr = new int[ThreadStrategyForRendering.values().length];
            $SwitchMap$com$lynx$tasm$ThreadStrategyForRendering = iArr;
            try {
                iArr[ThreadStrategyForRendering.MOST_ON_TASM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ThreadStrategyForRendering[ThreadStrategyForRendering.MULTI_THREADS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ThreadStrategyForRendering[ThreadStrategyForRendering.ALL_ON_UI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ThreadStrategyForRendering[ThreadStrategyForRendering.PART_ON_LAYOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[LynxResourceResponse.ResponseState.values().length];
            $SwitchMap$com$lynx$tasm$resourceprovider$LynxResourceResponse$ResponseState = iArr2;
            try {
                iArr2[LynxResourceResponse.ResponseState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lynx$tasm$resourceprovider$LynxResourceResponse$ResponseState[LynxResourceResponse.ResponseState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private void destroyLynxEngine() {
        if (!this.mIsDestroyed.compareAndSet(false, true)) {
            return;
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onDestroyTemplateRenderer();
        }
        NativeFacade nativeFacade = this.mNativeFacade;
        if (nativeFacade != null) {
            nativeFacade.destroyAnyThreadPart();
        }
        UIThreadUtils.runOnUiThreadImmediately(new DestroyTask(this.mNativePtr, this.mNativeLifecycle, this, this.mNativeFacade));
        Map<Double, PlatformCallBack> map = this.platformCallBackMap;
        if (map != null) {
            map.clear();
        }
        JSProxy jSProxy = this.mJSProxy;
        if (jSProxy != null) {
            jSProxy.destroy();
            this.mJSProxy = null;
        }
        LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
        if (lynxEngineProxy != null) {
            lynxEngineProxy.destroy();
        }
        this.mNativeFacade = null;
        this.mNativeLifecycle = 0L;
        this.mNativePtr = 0L;
    }

    private void destroyNative() {
        LynxModuleFactory lynxModuleFactory = this.mModuleFactory;
        if (lynxModuleFactory != null) {
            lynxModuleFactory.LJFF = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyNative url ");
        sb.append(getTemplateUrl());
        sb.append(" in ");
        sb.append(toString());
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJ();
            this.mDevTool = null;
        }
        if (this.mNativePtr != 0) {
            LynxContext lynxContext = this.mLynxContext;
            if (lynxContext != null && lynxContext.enableEventReporter()) {
                LynxEventReporter.clearCache(this.mLynxContext.getInstanceId());
            }
            destroyLynxEngine();
        }
        this.mHasDestroy = true;
    }

    private void setUpExtensionModules() {
        if (this.mLynxView != null && this.mLynxViewBuilder.enableJSRuntime().booleanValue()) {
            Map<String, AbstractC1804630wx8> extensionModules = this.mLynxContext.getExtensionModules();
            Iterator<String> it = extensionModules.keySet().iterator();
            while (it.hasNext()) {
                AbstractC1804630wx8 abstractC1804630wx8 = extensionModules.get(it.next());
                long extensionDelegatePtr = abstractC1804630wx8.getExtensionDelegatePtr();
                if (extensionDelegatePtr == 0) {
                    LLog.e("LynxTemplateRender", "Fail to get extension delegate");
                } else {
                    nativeSetExtensionDelegate(this.mNativePtr, this.mNativeLifecycle, extensionDelegatePtr);
                    abstractC1804630wx8.setUp();
                }
            }
        }
    }

    public void attachEngineToUIThread() {
        if (this.mNativePtr != 0) {
            if (!UIThreadUtils.isOnUiThread()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("attachEngineToUIThread should be called on ui thread, url: ");
                sb.append(this.mUrl);
                LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
                return;
            }
            int i = AnonymousClass12.$SwitchMap$com$lynx$tasm$ThreadStrategyForRendering[this.mThreadStrategyForRendering.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                } else {
                    this.mThreadStrategyForRendering = ThreadStrategyForRendering.PART_ON_LAYOUT;
                }
            } else {
                this.mThreadStrategyForRendering = ThreadStrategyForRendering.ALL_ON_UI;
            }
            nativeAttachEngineToUIThread(this.mNativePtr, this.mNativeLifecycle);
            onThreadStrategyUpdated();
        }
    }

    @Override // com.lynx.tasm.ILynxEngine
    public void destroy() {
        onTraceEventBegin("LynxTemplateRender.destroy");
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.clearExposure();
        }
        recycleUpdatedDataList();
        destroyNative();
        onTraceEventBegin("Client.onReportComponentInfo");
        this.mClient.onReportComponentInfo(new HashSet());
        onTraceEventEnd("Client.onReportComponentInfo");
        recycleGlobalPropsSafely();
        ILynxExtensionService iLynxExtensionService = (ILynxExtensionService) LynxServiceCenter.inst().getService(ILynxExtensionService.class);
        if (iLynxExtensionService != null) {
            iLynxExtensionService.onLynxViewDestroy(this.mLynxContext);
        }
        LynxContext lynxContext2 = this.mLynxContext;
        if (lynxContext2 != null && lynxContext2.getProviderRegistry() != null) {
            this.mLynxContext.getProviderRegistry().clear();
        }
        this.mLynxContext = null;
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onDestroy();
        }
        LLog.i("LynxTemplateRender", formatLynxMessage("destroy"));
        onTraceEventEnd("LynxTemplateRender.destroy");
    }

    public void detachEngineFromUIThread() {
        if (this.mNativePtr != 0) {
            if (!UIThreadUtils.isOnUiThread()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("detachEngineFromUIThread should be called on ui thread, url: ");
                sb.append(this.mUrl);
                LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
                return;
            }
            int i = AnonymousClass12.$SwitchMap$com$lynx$tasm$ThreadStrategyForRendering[this.mThreadStrategyForRendering.ordinal()];
            if (i != 3) {
                if (i != 4) {
                    return;
                } else {
                    this.mThreadStrategyForRendering = ThreadStrategyForRendering.MULTI_THREADS;
                }
            } else {
                this.mThreadStrategyForRendering = ThreadStrategyForRendering.MOST_ON_TASM;
            }
            nativeDetachEngineFromUIThread(this.mNativePtr, this.mNativeLifecycle);
            onThreadStrategyUpdated();
        }
    }

    private synchronized void reloadAndInit() {
        if (this.mHasDestroy) {
            return;
        }
        if (this.reload) {
            this.mHasPageStart = false;
            this.mSSRHelper = null;
            this.mRenderPhase = "setup";
            LynxContext lynxContext = this.mLynxContext;
            if (lynxContext != null) {
                lynxContext.clearExposure();
            }
            if (UIThreadUtils.isOnUiThread()) {
                LynxView lynxView = this.mLynxView;
                if (lynxView != null) {
                    lynxView.reloadAndInit();
                }
            } else {
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LynxView lynxView2 = LynxTemplateRender.this.mLynxView;
                        if (lynxView2 != null) {
                            lynxView2.reloadAndInit();
                        }
                    }
                });
            }
            TemplateData templateData = this.globalProps;
            if (templateData != null) {
                this.globalProps = templateData.deepClone();
            }
            int instanceId = -1;
            if (this.mNativePtr != 0) {
                LynxContext lynxContext2 = this.mLynxContext;
                if (lynxContext2 != null && lynxContext2.enableEventReporter()) {
                    instanceId = this.mLynxContext.getInstanceId();
                    LynxEventReporter.removeGenericInfo(instanceId);
                }
                destroyLynxEngine();
            }
            int i = this.mPreWidthMeasureSpec;
            int i2 = this.mPreHeightMeasureSpec;
            this.mPreWidthMeasureSpec = 0;
            this.mPreHeightMeasureSpec = 0;
            ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
            if (iLynxUIRendererLynxUIRenderer != null) {
                iLynxUIRendererLynxUIRenderer.onReloadAndInitAnyThreadPart();
            }
            LynxContext lynxContext3 = this.mLynxContext;
            if (lynxContext3 != null) {
                lynxContext3.reset();
            }
            createLynxEngine(instanceId);
            updateViewport(i, i2);
            setMsTiming("createLynxStart", this.mInitStart, null);
            setMsTiming("createLynxEnd", this.mInitEnd, null);
        } else {
            this.reload = true;
        }
    }

    private void postRenderOrUpdateData(TemplateData templateData) {
        if (templateData != null) {
            this.updatedDataList.add(templateData);
        }
    }

    public void addLynxViewClientV2(LynxViewClientV2 lynxViewClientV2) {
        this.mClientV2.addClient(lynxViewClientV2);
    }

    public void onDispatchInputEvent(InputEvent inputEvent) {
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.onRootViewInputEvent(inputEvent);
        }
    }

    public void onRootViewDraw(Canvas canvas) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.onRootViewDraw(canvas);
        }
    }

    public void preloadLazyBundles(String[] strArr) {
        nativePreloadLazyBundles(this.mNativePtr, this.mNativeLifecycle, strArr);
    }

    public void removeLynxViewClientV2(LynxViewClientV2 lynxViewClientV2) {
        this.mClientV2.removeClient(lynxViewClientV2);
    }

    public void setAsyncImageInterceptor(ImageInterceptor imageInterceptor) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.setAsyncImageInterceptor(imageInterceptor);
        }
    }

    public void setImageInterceptor(ImageInterceptor imageInterceptor) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.setImageInterceptor(imageInterceptor);
        }
    }

    public void showErrorMessage(LynxError lynxError) {
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIILL(lynxError);
        }
    }

    public class InnerLoadedCallback implements AbsTemplateProvider.Callback {
        public Map<String, Object> mData;
        public String mJsonData;
        public TemplateData mTemplateData;
        public final String mUrl;
        public LynxLoadMeta metaData;

        @Override // com.lynx.tasm.provider.AbsTemplateProvider.Callback
        public void onSuccess(final byte[] bArr) {
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.InnerLoadedCallback.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    byte[] bArr2 = bArr;
                    if (bArr2 != null && bArr2.length != 0) {
                        InnerLoadedCallback innerLoadedCallback = InnerLoadedCallback.this;
                        LynxDevtool lynxDevtool = LynxTemplateRender.this.mDevTool;
                        if (lynxDevtool != null) {
                            lynxDevtool.LIZLLL(innerLoadedCallback.mUrl);
                        }
                        LynxDevtool lynxDevtool2 = LynxTemplateRender.this.mDevTool;
                        if (lynxDevtool2 != null) {
                            byte[] bArr3 = bArr;
                            PageReloadHelper pageReloadHelper = lynxDevtool2.LIZIZ;
                            if (pageReloadHelper != null) {
                                pageReloadHelper.onTemplateLoadSuccess(bArr3);
                            }
                        }
                        LynxTemplateRender.this.setMsTiming("prepareTemplateEnd", System.currentTimeMillis(), null);
                        InnerLoadedCallback innerLoadedCallback2 = InnerLoadedCallback.this;
                        if (innerLoadedCallback2.metaData == null) {
                            TemplateData templateDataFromString = innerLoadedCallback2.mTemplateData;
                            if (templateDataFromString == null) {
                                Map<String, Object> map = innerLoadedCallback2.mData;
                                if (map != null) {
                                    templateDataFromString = TemplateData.fromMap(map);
                                } else {
                                    String str = innerLoadedCallback2.mJsonData;
                                    if (str == null) {
                                        str = "";
                                    }
                                    templateDataFromString = TemplateData.fromString(str);
                                }
                            }
                            LynxTemplateRender.this.renderTemplate(bArr, templateDataFromString);
                            return;
                        }
                        TimingOption timingOption = new TimingOption("loadBundle");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
                        timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
                        InnerLoadedCallback innerLoadedCallback3 = InnerLoadedCallback.this;
                        LynxLoadMeta lynxLoadMeta = innerLoadedCallback3.metaData;
                        lynxLoadMeta.binaryData = bArr;
                        LynxTemplateRender.this.renderWithLoadMeta(lynxLoadMeta, timingOption);
                        return;
                    }
                    InnerLoadedCallback.this.onFailed("Source is null!");
                }
            });
        }

        @Override // com.lynx.tasm.provider.AbsTemplateProvider.Callback
        public void onFailed(final String str) {
            final String stackTraceStringTrimmed = CallStackUtil.getStackTraceStringTrimmed(new Throwable("Fetch template resource failed"));
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.InnerLoadedCallback.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxError lynxError = new LynxError(10203, "Error occurred while fetching app bundle resource");
                    lynxError.setRootCause(str);
                    lynxError.setCallStack(stackTraceStringTrimmed);
                    LynxTemplateRender.this.onErrorOccurred(lynxError);
                }
            });
        }

        public void onSuccess(TemplateBundle templateBundle) {
            if (!templateBundle.isValid()) {
                onFailed("template bundle is invalid.");
                return;
            }
            LynxDevtool lynxDevtool = LynxTemplateRender.this.mDevTool;
            if (lynxDevtool != null) {
                lynxDevtool.LIZLLL(this.mUrl);
            }
            LynxDevtool lynxDevtool2 = LynxTemplateRender.this.mDevTool;
            if (lynxDevtool2 != null) {
                TemplateData templateData = this.mTemplateData;
                String str = this.mUrl;
                PageReloadHelper pageReloadHelper = lynxDevtool2.LIZIZ;
                if (pageReloadHelper != null) {
                    pageReloadHelper.loadFromBundle(templateBundle, templateData, str);
                }
                InterfaceC2293061EiT interfaceC2293061EiT = lynxDevtool2.LIZ;
                if (interfaceC2293061EiT != null) {
                    interfaceC2293061EiT.LIZIZ();
                }
            }
            LynxTemplateRender.this.setMsTiming("prepareTemplateEnd", System.currentTimeMillis(), null);
            if (this.metaData == null) {
                TemplateData templateDataFromString = this.mTemplateData;
                if (templateDataFromString == null) {
                    Map<String, Object> map = this.mData;
                    if (map != null) {
                        templateDataFromString = TemplateData.fromMap(map);
                    } else {
                        String str2 = this.mJsonData;
                        if (str2 == null) {
                            str2 = "";
                        }
                        templateDataFromString = TemplateData.fromString(str2);
                    }
                }
                LynxTemplateRender.this.renderTemplateBundle(templateBundle, templateDataFromString, this.mUrl);
                return;
            }
            TimingOption timingOption = new TimingOption("loadBundle");
            long jCurrentTimeMillis = System.currentTimeMillis();
            timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
            timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
            LynxLoadMeta lynxLoadMeta = this.metaData;
            lynxLoadMeta.bundle = templateBundle;
            LynxTemplateRender.this.renderWithLoadMeta(lynxLoadMeta, timingOption);
        }

        public InnerLoadedCallback(String str, Map<String, Object> map) {
            this.mData = map;
            this.mUrl = str;
        }

        public InnerLoadedCallback(String str, TemplateData templateData) {
            this.mTemplateData = templateData;
            this.mUrl = str;
        }

        public InnerLoadedCallback(String str, String str2) {
            this.mJsonData = str2;
            this.mUrl = str;
        }

        public InnerLoadedCallback(String str, LynxLoadMeta lynxLoadMeta) {
            this.mUrl = str;
            this.metaData = lynxLoadMeta;
        }
    }

    public static Object decodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            return LepusBuffer.INSTANCE.decodeMessage(byteBuffer);
        }
        return null;
    }

    public void addLynxViewClient(LynxViewClient lynxViewClient) {
        if (lynxViewClient == null) {
            return;
        }
        this.mClient.addClient(lynxViewClient);
    }

    public boolean blockNativeEvent(MotionEvent motionEvent) {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.blockNativeEvent(motionEvent);
        }
        return false;
    }

    public boolean consumeSlideEvent(MotionEvent motionEvent) {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.consumeSlideEvent(motionEvent);
        }
        return false;
    }

    public void dispatchMessageEvent(ReadableMap readableMap) {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeDispatchMessageEvent(j, this.mNativeLifecycle, readableMap);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.onTouchEvent(motionEvent, null);
        }
        return false;
    }

    public LynxBaseUI findUIByIdSelector(String str) {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.findLynxUIByIdSelector(str);
        }
        return null;
    }

    public LynxBaseUI findUIByIndex(int i) {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.findLynxUIByIndex(i);
        }
        return null;
    }

    public LynxBaseUI findUIByName(String str) {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            return iLynxUIRendererLynxUIRenderer.findLynxUIByName(str);
        }
        return null;
    }

    public JSModule getJSModule(String str) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            return lynxContext.getJSModule(str);
        }
        return null;
    }

    public JavaOnlyMap getListPlatformInfo(int i) {
        return nativeGetListPlatformInfo(this.mNativePtr, this.mNativeLifecycle, i);
    }

    public void onTraceEventEnd(String str) {
        if (!TraceEvent.isTracingStarted()) {
            return;
        }
        TraceEvent.endSection(1L, str);
    }

    public void removeLynxViewClient(LynxViewClient lynxViewClient) {
        LynxViewClientGroup lynxViewClientGroup;
        if (lynxViewClient != null && (lynxViewClientGroup = this.mClient) != null) {
            lynxViewClientGroup.removeClient(lynxViewClient);
        }
    }

    public void runOnTasmThread(Runnable runnable) {
        LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
        if (lynxEngineProxy == null) {
            LLog.i("LynxTemplateRender", "runOnTasmThread failed, engine proxy is null.");
        } else {
            lynxEngineProxy.dispatchTaskToLynxEngine(runnable);
        }
    }

    public void scrollStopped(int i) {
        nativeScrollStopped(this.mNativePtr, this.mNativeLifecycle, i);
    }

    public void setExtraTiming(TimingHandler.ExtraTimingInfo extraTimingInfo) {
        onTraceEventBegin("LynxTemplateRender.setExtraTiming");
        TimingCollector timingCollector = this.mTimingCollector;
        if (timingCollector != null) {
            timingCollector.setExtraTiming(extraTimingInfo);
        }
        onTraceEventEnd("LynxTemplateRender.setExtraTiming");
    }

    public void setFluencyTracerEnabled(LynxBooleanOption lynxBooleanOption) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.getFluencyTraceHelper().setEnabledBySampling(lynxBooleanOption);
        }
    }

    public class InnerSSRLoadedCallback implements AbsTemplateProvider.Callback {
        public TemplateData mTemplateData;
        public String mUrl;

        @Override // com.lynx.tasm.provider.AbsTemplateProvider.Callback
        public void onFailed(final String str) {
            final String stackTraceStringTrimmed = CallStackUtil.getStackTraceStringTrimmed(new Throwable("Fetch template resource failed"));
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.InnerSSRLoadedCallback.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxError lynxError = new LynxError(10203, "Error occurred while fetching app bundle resource");
                    lynxError.setRootCause(str);
                    lynxError.setCallStack(stackTraceStringTrimmed);
                    LynxTemplateRender.this.onErrorOccurred(lynxError);
                }
            });
        }

        @Override // com.lynx.tasm.provider.AbsTemplateProvider.Callback
        public void onSuccess(byte[] bArr) {
            PageReloadHelper pageReloadHelper;
            LynxDevtool lynxDevtool = LynxTemplateRender.this.mDevTool;
            if (lynxDevtool != null) {
                lynxDevtool.LIZLLL(this.mUrl);
            }
            LynxDevtool lynxDevtool2 = LynxTemplateRender.this.mDevTool;
            if (lynxDevtool2 != null && (pageReloadHelper = lynxDevtool2.LIZIZ) != null) {
                pageReloadHelper.onTemplateLoadSuccess(bArr);
            }
            LynxTemplateRender.this.setMsTiming("prepareTemplateEnd", System.currentTimeMillis(), null);
            LynxTemplateRender.this.renderSSR(bArr, this.mUrl, this.mTemplateData);
        }

        public InnerSSRLoadedCallback(String str, TemplateData templateData) {
            this.mTemplateData = templateData;
            this.mUrl = str;
        }
    }

    private boolean checkEnableGenericResourceFetcher(LynxBooleanOption lynxBooleanOption) {
        if (lynxBooleanOption == LynxBooleanOption.UNSET) {
            return LynxEnv.inst().enableGenericResourceFetcher();
        }
        if (lynxBooleanOption == LynxBooleanOption.TRUE) {
            return true;
        }
        return false;
    }

    private void setUrl(String str) {
        this.mUrl = str;
        LynxEnv.inst().setLastUrl(this.mUrl);
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            lynxContext.setTemplateUrl(this.mUrl);
        }
    }

    public void addRuntimeLifecycleListener(InterfaceC2292721Ehv interfaceC2292721Ehv) {
        JSProxy jSProxy;
        if (interfaceC2292721Ehv != null && (jSProxy = this.mJSProxy) != null) {
            jSProxy.addLifecycleListener(interfaceC2292721Ehv);
        } else {
            LLog.w("LynxTemplateRender", "add a null lifecycle listener or js proxy is null.");
        }
    }

    public View findViewByIdSelector(String str) {
        LynxBaseUI lynxBaseUIFindUIByIdSelector = findUIByIdSelector(str);
        if (lynxBaseUIFindUIByIdSelector instanceof LynxUI) {
            return ((LynxUI) lynxBaseUIFindUIByIdSelector).getView();
        }
        return null;
    }

    public View findViewByName(String str) {
        LynxBaseUI lynxBaseUIFindUIByName = findUIByName(str);
        if (lynxBaseUIFindUIByName instanceof LynxUI) {
            return ((LynxUI) lynxBaseUIFindUIByName).getView();
        }
        return null;
    }

    public void putExtraParamsForReportingEvents(Map<String, Object> map) {
        onTraceEventBegin("LynxTemplateRender.putExtraParamsForReportEvents");
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.enableEventReporter()) {
            LynxEventReporter.putExtraParams(map, this.mLynxContext.getInstanceId());
        }
        onTraceEventEnd("LynxTemplateRender.putExtraParamsForReportEvents");
    }

    public void setAttachLynxPageUICallback(UIBody.UIBodyView.attachLynxPageUICallback attachlynxpageuicallback) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.getLynxUIOwner() != null) {
            this.mLynxContext.getLynxUIOwner().setAttachLynxPageUICallback(attachlynxpageuicallback);
        }
    }

    public void setEnableUIFlush(boolean z) {
        long j = this.mNativePtr;
        if (j != 0 && this.mEnableUIFlush != z) {
            this.mEnableUIFlush = z;
            nativeSetEnableUIFlush(j, this.mNativeLifecycle, z);
        }
    }

    public void setLongTaskMonitorEnabled(LynxBooleanOption lynxBooleanOption) {
        boolean z;
        UIThreadUtils.assertOnUiThread();
        this.mLongTaskMonitorEnabled = lynxBooleanOption;
        long j = this.mNativePtr;
        if (j != 0) {
            long j2 = this.mNativeLifecycle;
            if (lynxBooleanOption == LynxBooleanOption.FALSE) {
                z = true;
            } else {
                z = false;
            }
            nativeSetLongTaskMonitorDisabled(j, j2, z);
        }
    }

    public void setTheme(ByteBuffer byteBuffer) {
        if (checkIfEnvPrepared()) {
            long j = this.mNativePtr;
            if (j != 0) {
                nativeUpdateConfig(j, this.mNativeLifecycle, byteBuffer, byteBuffer.position());
            }
        }
    }

    public void updateFontScale(float f) {
        if (checkIfEnvPrepared()) {
            long j = this.mNativePtr;
            if (j != 0) {
                nativeUpdateFontScale(j, this.mNativeLifecycle, f);
            }
        }
    }

    private void initLynxEngineWithLoadMeta(LynxLoadMeta lynxLoadMeta) {
        String str;
        if (this.mNativePtr != 0) {
            if (lynxLoadMeta.enableProcessLayout()) {
                setEnableUIFlush(false);
            }
            Map<String, String> map = lynxLoadMeta.lynxViewConfig;
            if (((map != null && !map.isEmpty()) || (map = this.mOriginLynxViewConfig) != null) && (str = map.get(LynxViewBuilderProperty.PLATFORM_CONFIG.getKey())) != null) {
                nativeSetPlatformConfig(this.mNativePtr, this.mNativeLifecycle, str);
            }
            TemplateData templateData = lynxLoadMeta.globalProps;
            if (templateData != null) {
                updateGlobalProps(templateData);
            }
        }
    }

    private synchronized void internalMergeGlobalPropsSafely(TemplateData templateData) {
        if (this.globalProps == null) {
            this.globalProps = TemplateData.fromMap(new HashMap());
        }
        this.globalProps.updateWithTemplateData(templateData);
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIJ(this.globalProps);
        }
    }

    private void onEnterBackground(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterBackground. force: ");
        sb.append(z);
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIIIZZ();
        }
        if (this.mNativePtr != 0 && (z || getAutoExpose())) {
            nativeOnEnterBackground(this.mNativePtr, this.mNativeLifecycle);
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onEnterBackgroundInternal();
        }
    }

    private void onEnterForeground(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterForeground. force: ");
        sb.append(z);
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIIZ();
        }
        if (this.mNativePtr != 0 && (z || getAutoExpose())) {
            nativeOnEnterForeground(this.mNativePtr, this.mNativeLifecycle);
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onEnterForegroundInternal();
        }
    }

    private void setThemeInternal(LynxTheme lynxTheme) {
        if (lynxTheme == null) {
            return;
        }
        HashMap map = new HashMap();
        lynxTheme.addToHashMap(map, "theme");
        ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(map);
        if (byteBufferEncodeMessage != null) {
            nativeUpdateConfig(this.mNativePtr, this.mNativeLifecycle, byteBufferEncodeMessage, byteBufferEncodeMessage.position());
        }
    }

    public void dispatchLoadSuccess(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchLoadSuccess templateSize in ");
        sb.append(toString());
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
        if (this.mClient == null) {
            return;
        }
        onTraceEventBegin("Client.onLoadSuccess");
        this.mClient.onLoadSuccess();
        onTraceEventEnd("Client.onLoadSuccess");
    }

    public void getCurrentData(LynxGetDataCallback lynxGetDataCallback) {
        if (checkIfEnvPrepared() && this.mNativePtr != 0) {
            int iIncrementAndGet = this.mLynxGetDataCounter.incrementAndGet();
            this.mCallbackSparseArray.put(iIncrementAndGet, lynxGetDataCallback);
            nativeGetDataAsync(this.mNativePtr, this.mNativeLifecycle, iIncrementAndGet);
            return;
        }
        lynxGetDataCallback.onFail("LynxView Not Initialized Yet");
    }

    public Map<String, Object> getPageDataByKey(String[] strArr) {
        if (checkIfEnvPrepared()) {
            long j = this.mNativePtr;
            if (j != 0) {
                Object objNativeGetPageDataByKey = nativeGetPageDataByKey(j, this.mNativeLifecycle, strArr);
                HashMap map = new HashMap();
                if (objNativeGetPageDataByKey instanceof Map) {
                    map.putAll((Map) objNativeGetPageDataByKey);
                }
                return map;
            }
            return null;
        }
        return null;
    }

    public void onTraceEventBegin(String str) {
        if (!TraceEvent.isTracingStarted()) {
            return;
        }
        HashMap map = new HashMap();
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            map.put("instance_id", String.valueOf(lynxContext.getInstanceId()));
        }
        TraceEvent.beginSection(1L, str, map);
    }

    public void resetData(TemplateData templateData) {
        onTraceEventBegin("LynxTemplateRender.resetData");
        if (prepareUpdateData(templateData)) {
            nativeResetDataByPreParsedData(this.mNativePtr, this.mNativeLifecycle, templateData.getNativePtr(), templateData.processorName(), templateData.isReadOnly(), templateData);
        }
        postRenderOrUpdateData(templateData);
        LLog.i("LynxTemplateRender", formatLynxMessage("reset"));
        onTraceEventEnd("LynxTemplateRender.resetData");
    }

    public void setTheme(LynxTheme lynxTheme) {
        if (lynxTheme == null) {
            return;
        }
        LynxTheme lynxTheme2 = this.mTheme;
        if (lynxTheme2 == null) {
            this.mTheme = lynxTheme;
        } else {
            lynxTheme2.replaceWithTheme(lynxTheme);
        }
        if (checkIfEnvPrepared() && this.mNativePtr != 0) {
            setThemeInternal(lynxTheme);
        }
    }

    public void updateGlobalProps(TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGlobalProps with url: ");
        sb.append(getTemplateUrl());
        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        onTraceEventBegin("TemplateRender.setGlobalProps");
        if (checkIfEnvPrepared() && this.mNativePtr != 0 && templateData != null) {
            internalMergeGlobalPropsSafely(templateData);
            updateGlobalPropsInternal(this.globalProps);
        }
        onTraceEventEnd("TemplateRender.setGlobalProps");
    }

    public synchronized void updateGlobalPropsInternal(TemplateData templateData) {
        if (templateData == null) {
            return;
        }
        templateData.flush();
        long nativePtr = templateData.getNativePtr();
        if (nativePtr == 0) {
            LLog.e("LynxTemplateRender", "updateGlobalProps with zero templateData");
        } else {
            nativeUpdateGlobalProps(this.mNativePtr, this.mNativeLifecycle, nativePtr);
        }
    }

    private void dispatchOnPageStart(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchOnPageStart url ");
        sb.append(str);
        sb.append(" in ");
        sb.append(toString());
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
        if (!this.mHasPageStart && this.mClient != null) {
            this.mHasPageStart = true;
            LynxContext lynxContext = this.mLynxContext;
            if (lynxContext != null && lynxContext.enableEventReporter()) {
                LynxEventReporter.onEvent("lynxsdk_open_page", (Map<String, Object>) null, this.mLynxContext.getInstanceId());
            }
            TraceEvent.instant(1L, "StartLoad");
            onTraceEventBegin("Client.onPageStart");
            this.mClient.onPageStart(str);
            LynxViewClientV2.LynxPipelineInfo lynxPipelineInfo = new LynxViewClientV2.LynxPipelineInfo(str);
            lynxPipelineInfo.addPipelineOrigin(LynxViewClientV2.LynxPipelineInfo.LynxPipelineOrigin.LYNX_FIRST_SCREEN);
            this.mClientV2.onPageStarted(this.mLynxView, lynxPipelineInfo);
            onTraceEventEnd("Client.onPageStart");
        }
    }

    private String formatLynxMessage(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(jCurrentTimeMillis));
        sb.append(" ");
        sb.append(str);
        sb.append(" LynxView ");
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && !TextUtils.isEmpty(lynxContext.getLynxSessionID())) {
            sb.append(this.mLynxContext.getLynxSessionID());
            sb.append(" ");
        }
        LynxGenericInfo lynxGenericInfo = this.mGenericInfo;
        if (lynxGenericInfo != null && lynxGenericInfo.getPropValueRelativePath() != null) {
            sb.append(this.mGenericInfo.getPropValueRelativePath());
        }
        return sb.toString();
    }

    private void init(Context context) {
        TraceEvent.beginSection("TemplateRender.initWithContext");
        this.reload = false;
        this.mHasPageStart = false;
        this.mHasDestroy = false;
        this.mLynxContext.setImageInterceptor(this.mClient);
        this.mLynxContext.setLynxViewClient(this.mClient);
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        iLynxUIRendererLynxUIRenderer.onInitLynxTemplateRender(this.mLynxContext, this.mLynxViewBuilder.behaviorRegistry, this.mLynxView, this.mLongTaskMonitorEnabled);
        if (LynxEnv.inst().isLynxDebugEnabled()) {
            LynxBackgroundRuntime lynxBackgroundRuntime = this.mRuntime;
            if (lynxBackgroundRuntime != null) {
                this.mDevTool = lynxBackgroundRuntime.getDevtool();
                this.mDevTool.LIZIZ(this.mLynxView, this);
            } else {
                this.mDevTool = new LynxDevtool(this.mLynxView, this, this.mLynxViewBuilder.debuggable);
            }
            this.mDevTool.LIZJ(iLynxUIRendererLynxUIRenderer.lynxUIOwner());
            new WeakReference(this);
        }
        createLynxEngine(-1);
        if (context == null) {
            iLynxUIRendererLynxUIRenderer.setContextFree(true);
            setEnableUIFlush(false);
        }
        TraceEvent.endSection("TemplateRender.initWithContext");
    }

    private boolean prepareUpdateData(TemplateData templateData) {
        PageReloadHelper pageReloadHelper;
        if (!checkIfEnvPrepared() || this.mNativePtr == 0) {
            return false;
        }
        if (templateData == null) {
            LLog.e("LynxTemplateRender", "updateData with null TemplateData");
            return false;
        }
        templateData.flush();
        if (templateData.getNativePtr() == 0) {
            LLog.e("LynxTemplateRender", "updateData with TemplateData after flush is nullptr");
            return false;
        }
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null && (pageReloadHelper = lynxDevtool.LIZIZ) != null) {
            pageReloadHelper.update(templateData);
        }
        this.mWillContentSizeChange = true;
        long j = this.mNativePtr;
        if (j != 0) {
            nativeMarkDirty(j, this.mNativeLifecycle);
        }
        return true;
    }

    private String[] processUrl(String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("=|&");
        String str2 = "";
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 < strArrSplit.length) {
                if (!strArrSplit[i].equalsIgnoreCase("compile_path") && !strArrSplit[i].equalsIgnoreCase("compilePath")) {
                    if (strArrSplit[i].equalsIgnoreCase("post_url") || strArrSplit[i].equalsIgnoreCase("postUrl")) {
                        str2 = strArrSplit[i2];
                    }
                } else {
                    str = strArrSplit[i2];
                }
                i += 2;
            } else {
                arrayList.add(str);
                arrayList.add(str2);
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
        }
    }

    private void updateGenericInfoURL(String str) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.enableEventReporter() && str != null) {
            int instanceId = this.mLynxContext.getInstanceId();
            LynxGenericInfo lynxGenericInfo = this.mGenericInfo;
            if (lynxGenericInfo != null) {
                lynxGenericInfo.updateLynxUrl(this.mLynxContext, str);
                String propValueRelativePath = this.mGenericInfo.getPropValueRelativePath();
                if (propValueRelativePath != null) {
                    HashMap map = new HashMap();
                    map.put("url", str);
                    map.put("relative_path", propValueRelativePath);
                    LynxEventReporter.updateGenericInfo(map, instanceId);
                    LynxInfoReportHelper lynxInfoReportHelper = this.mReportHelper;
                    if (lynxInfoReportHelper != null) {
                        lynxInfoReportHelper.reportLynxCrashContext("last_lynx_url", propValueRelativePath);
                        return;
                    }
                    return;
                }
                LynxEventReporter.updateGenericInfo("url", str, instanceId);
            }
        }
    }

    @Override // com.lynx.tasm.ILynxEngine
    public void loadTemplate(final LynxLoadMeta lynxLoadMeta) {
        if (this.mHasDestroy) {
            return;
        }
        onTraceEventBegin("LynxTemplateRender.loadTemplateWithMeta");
        if ((!this.mAsyncRender || this.reload) && !UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.loadTemplate(lynxLoadMeta);
                }
            });
            onTraceEventEnd("LynxTemplateRender.loadTemplateWithMeta");
            return;
        }
        if (lynxLoadMeta.getLoadMode() == LynxLoadMode.PRE_PAINTING) {
            this.mLynxContext.setInPreLoad(true);
        }
        TimingOption timingOption = new TimingOption("loadBundle");
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
        timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
        setUrl(lynxLoadMeta.getUrl());
        renderWithLoadMeta(lynxLoadMeta, timingOption);
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
        TemplateData templateData = lynxLoadMeta.initialData;
        if (templateData != null) {
            postRenderOrUpdateData(templateData);
        }
        onTraceEventEnd("LynxTemplateRender.loadTemplateWithMeta");
    }

    public void sendCustomEvent(LynxCustomEvent lynxCustomEvent) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendCustomEvent event: ");
            sb.append(lynxCustomEvent.getName());
            sb.append(" failed since mLynxContext is null.");
            LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
            return;
        }
        if (lynxContext.getEventEmitter() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendCustomEvent event: ");
            sb2.append(lynxCustomEvent.getName());
            sb2.append(" failed since mLynxContext.getEventEmitter() is null.");
            LLog.e("LynxTemplateRender", StringBuilderCache.release(sb2));
            return;
        }
        lynxContext.getEventEmitter().sendCustomEvent(lynxCustomEvent);
    }

    public void updateData(TemplateData templateData) {
        onTraceEventBegin("LynxTemplateRender.updateData");
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext == null) {
            return;
        }
        if (lynxContext.isInPreLoad()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateData after pre load, url:");
            sb.append(this.mUrl);
            LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
            lynxContext.setInPreLoad(false);
        }
        if (prepareUpdateData(templateData)) {
            templateData.markConsumed();
            nativeUpdateDataByPreParsedData(this.mNativePtr, this.mNativeLifecycle, templateData.getNativePtr(), templateData.processorName(), templateData.isReadOnly(), templateData);
        }
        postRenderOrUpdateData(templateData);
        onTraceEventEnd("LynxTemplateRender.updateData");
    }

    @Override // com.lynx.tasm.ILynxEngine
    public void updateMetaData(LynxUpdateMeta lynxUpdateMeta) {
        TemplateData templateData;
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext == null) {
            return;
        }
        if (lynxContext.isInPreLoad()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateData after pre load, url:");
            sb.append(this.mUrl);
            LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
            lynxContext.setInPreLoad(false);
        }
        if (lynxUpdateMeta.getUpdatedGlobalProps() != null) {
            internalMergeGlobalPropsSafely(lynxUpdateMeta.getUpdatedGlobalProps());
            templateData = this.globalProps;
        } else {
            templateData = null;
        }
        if (this.mNativePtr != 0) {
            updateMetaDataInternal(lynxUpdateMeta.getUpdatedData(), templateData);
        }
    }

    public LynxTemplateRender(LynxViewBuilder lynxViewBuilder) {
        init(null, null, lynxViewBuilder);
    }

    public boolean attachLynxView(LynxView lynxView) {
        InterfaceC2293061EiT interfaceC2293061EiT;
        String string;
        if (this.mLynxView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already attached ");
            sb.append(lynxView);
            LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
            return false;
        }
        Context context = lynxView.getContext();
        this.mContext = context;
        Activity activity = ContextUtils.getActivity(context);
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            if (activity != null) {
                string = activity.toString();
            } else {
                string = "";
            }
            map.put("curActivity", string);
            TraceEvent.beginSection("TemplateRender.attachLynxView", map);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LynxTemplateRender(");
        sb2.append(this);
        sb2.append(") is attached on lynxView:");
        sb2.append(lynxView);
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb2));
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        this.mLynxView = lynxView;
        lynxView.mLynxUIRender = iLynxUIRendererLynxUIRenderer;
        lynxView.setTimingCollector(this.mTimingCollector, iLynxUIRendererLynxUIRenderer);
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null && (interfaceC2293061EiT = lynxDevtool.LIZ) != null) {
            interfaceC2293061EiT.LIZ();
        }
        ViewLayoutTick viewLayoutTick = this.mViewLayoutTick;
        if (viewLayoutTick != null) {
            viewLayoutTick.attach(this.mLynxView);
        }
        iLynxUIRendererLynxUIRenderer.attachLynxView(lynxView, this.mLynxContext, this.mContext);
        if (activity != null) {
            iLynxUIRendererLynxUIRenderer.setContextFree(false);
            nativeSetContextHasAttached(this.mNativePtr, this.mNativeLifecycle);
        }
        if (this.mDevTool != null) {
            this.mDevTool.LIZ(this.mLynxView);
        }
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection("TemplateRender.attachLynxView");
            return true;
        }
        return true;
    }

    @Override // com.lynx.tasm.ILynxErrorReceiver
    public void onErrorOccurred(final LynxError lynxError) {
        int instanceId;
        if (lynxError != null && lynxError.isValid()) {
            lynxError.setTemplateUrl(this.mUrl);
            LynxContext lynxContext = this.mLynxContext;
            if (lynxContext != null) {
                lynxError.setCardVersion(lynxContext.getPageVersion());
            }
            showErrorMessage(lynxError);
            LynxSSRHelper lynxSSRHelper = this.mSSRHelper;
            if (lynxSSRHelper != null) {
                lynxSSRHelper.onErrorOccurred(lynxError.getType(), lynxError);
            }
            if (!lynxError.isLogBoxOnly()) {
                LynxContext lynxContext2 = this.mLynxContext;
                if (lynxContext2 != null && lynxContext2.enableEventReporter()) {
                    LynxContext lynxContext3 = this.mLynxContext;
                    if (lynxContext3 == null) {
                        instanceId = -1;
                    } else {
                        instanceId = lynxContext3.getInstanceId();
                    }
                    LynxEventReporter.onEvent("lynxsdk_error_event", instanceId, new LynxEventReporter.PropsBuilder() { // from class: com.lynx.tasm.LynxTemplateRender.11
                        @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                        public Map<String, Object> build() {
                            String level;
                            HashMap map = new HashMap();
                            map.put("code", Integer.valueOf(lynxError.getErrorCode()));
                            if (lynxError.getLevel() == null) {
                                level = "";
                            } else {
                                level = lynxError.getLevel();
                            }
                            map.put("level", level);
                            map.put("summary_message", lynxError.getSummaryMessage());
                            return map;
                        }
                    });
                }
                dispatchError(lynxError.getType(), lynxError);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxTemplateRender ");
            sb.append(toString());
            sb.append(": onErrorOccurred type ");
            sb.append(lynxError.getType());
            sb.append(",errCode:");
            sb.append(lynxError.getErrorCode());
            sb.append(",detail:");
            sb.append(lynxError.getMsg());
            LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
            return;
        }
        LLog.e("LynxTemplateRender", "receive invalid error");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createLynxEngine(int i) {
        ChoreographerLayoutTick choreographerLayoutTick;
        long nativePtr;
        boolean z;
        boolean z2;
        boolean z3;
        if (!checkIfEnvPrepared() || !this.mIsDestroyed.compareAndSet(true, false)) {
            return;
        }
        if (this.mLynxContext.enableTiming()) {
            TimingCollector timingCollector = new TimingCollector();
            this.mTimingCollector = timingCollector;
            timingCollector.init();
            LynxView lynxView = this.mLynxView;
            if (lynxView != null) {
                lynxView.setTimingCollector(this.mTimingCollector, lynxUIRenderer());
            }
        }
        TraceEvent.beginSection("TemplateRender.createLynxEngine");
        if (this.mThreadStrategyForRendering == ThreadStrategyForRendering.ALL_ON_UI) {
            ViewLayoutTick viewLayoutTick = new ViewLayoutTick(this.mLynxView);
            this.mViewLayoutTick = viewLayoutTick;
            choreographerLayoutTick = viewLayoutTick;
        } else {
            choreographerLayoutTick = new ChoreographerLayoutTick();
        }
        if (this.mEnableGenericResourceFetcher) {
            this.mLynxContext.setGenericResourceFetcher(this.mLynxViewBuilder.lynxRuntimeOptions.genericResourceFetcher);
            this.mLynxContext.setMediaResourceFetcher(this.mLynxViewBuilder.lynxRuntimeOptions.mediaResourceFetcher);
            this.mLynxContext.setTemplateResourceFetcher(this.mLynxViewBuilder.lynxRuntimeOptions.templateResourceFetcher);
        }
        this.mPageLoadListener = new InnerPageLoadListener();
        this.mGroup = this.mLynxRuntimeOptions.getLynxGroup();
        this.mLoader = new LynxResourceLoader(null, this.mLynxViewBuilder.fetcher, this, this.mLynxContext.getTemplateResourceFetcher(), this.mLynxContext.getGenericResourceFetcher());
        this.mLynxContext.setEnableAutoExpose(this.mLynxViewBuilder.enableAutoExpose);
        this.mNativeFacade = new NativeFacade(this.mLynxViewBuilder.enableJSRuntime().booleanValue());
        this.mNativeFacadeReporter = new NativeFacadeReporter();
        DisplayMetrics screenMetrics = this.mLynxContext.getScreenMetrics();
        LynxBackgroundRuntime lynxBackgroundRuntime = this.mRuntime;
        long whiteBoardPtr = 0;
        if (lynxBackgroundRuntime == null) {
            nativePtr = 0;
        } else {
            nativePtr = lynxBackgroundRuntime.getNativePtr();
        }
        LynxGroup lynxGroup = this.mGroup;
        if (lynxGroup != null) {
            whiteBoardPtr = lynxGroup.getWhiteBoardPtr();
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        iLynxUIRendererLynxUIRenderer.onCreateTemplateRenderer(this.mLynxContext, this.mTimingCollector, this.mPageLoadListener, this.mThreadStrategyForRendering, this.mLynxViewBuilder.behaviorRegistry, choreographerLayoutTick);
        if (!this.mLynxViewBuilder.enableVSyncAlignedMessageLoop && !LynxEnv.inst().enableVSyncAlignedMessageLoopGlobal()) {
            z = false;
        } else {
            z = true;
        }
        long nativeTimingCollectorPtr = iLynxUIRendererLynxUIRenderer.getNativeTimingCollectorPtr();
        NativeFacade nativeFacade = this.mNativeFacade;
        NativeFacadeReporter nativeFacadeReporter = this.mNativeFacadeReporter;
        LynxResourceLoader lynxResourceLoader = this.mLoader;
        int iId = this.mThreadStrategyForRendering.id();
        LynxViewBuilder lynxViewBuilder = this.mLynxViewBuilder;
        boolean z4 = lynxViewBuilder.enableLayoutSafepoint;
        boolean z5 = lynxViewBuilder.enableLayoutOnly;
        int i2 = screenMetrics.widthPixels;
        int i3 = screenMetrics.heightPixels;
        float f = screenMetrics.density;
        String locale = LynxEnv.inst().getLocale();
        boolean zBooleanValue = this.mLynxViewBuilder.enableJSRuntime().booleanValue();
        LynxViewBuilder lynxViewBuilder2 = this.mLynxViewBuilder;
        boolean z6 = lynxViewBuilder2.enableMultiAsyncThread;
        boolean z7 = lynxViewBuilder2.enablePreUpdateData;
        boolean z8 = this.mAutoConcurrency;
        boolean z9 = lynxViewBuilder2.enableAsyncHydration;
        LynxGroup lynxGroup2 = this.mGroup;
        if (lynxGroup2 != null && lynxGroup2.enableJSGroupThread()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String jSGroupThreadNameIfNeed = getJSGroupThreadNameIfNeed();
        TasmPlatformInvoker tasmPlatformInvoker = new TasmPlatformInvoker(this.mNativeFacade);
        long uIDelegatePtr = iLynxUIRendererLynxUIRenderer.getUIDelegatePtr();
        boolean zUseInvokeUIMethod = iLynxUIRendererLynxUIRenderer.useInvokeUIMethod();
        if (this.mLongTaskMonitorEnabled == LynxBooleanOption.FALSE) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mNativePtr = nativeCreate(nativeTimingCollectorPtr, nativePtr, nativeFacade, nativeFacadeReporter, lynxResourceLoader, iId, z4, z5, i2, i3, f, locale, zBooleanValue, z6, z7, z8, z, z9, z2, jSGroupThreadNameIfNeed, tasmPlatformInvoker, whiteBoardPtr, uIDelegatePtr, zUseInvokeUIMethod, z3, this.mForceLayoutOnBackgroundThread, this.mLynxViewBuilder.embeddedMode.mode());
        iLynxUIRendererLynxUIRenderer.attachNativeFacade(this.mNativeFacade);
        this.mNativeLifecycle = nativeLifecycleCreate();
        this.mCleanupReference = new CleanupReference(this, new CleanupOnUiThread(this.mNativeLifecycle), true);
        this.mLynxContext.setListNodeInfoFetcher(new ListNodeInfoFetcher(this));
        this.mLynxContext.setEnableVSyncAligned(z);
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIILJJIL(this.mNativePtr);
        }
        LynxProviderRegistry lynxProviderRegistry = new LynxProviderRegistry();
        for (Map.Entry<String, LynxResourceProvider> entry : LynxEnv.inst().getResourceProvider().entrySet()) {
            lynxProviderRegistry.addLynxResourceProvider(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, LynxResourceProvider> entry2 : this.mLynxRuntimeOptions.getAllResourceProviders()) {
            lynxProviderRegistry.addLynxResourceProvider(entry2.getKey(), entry2.getValue());
        }
        this.mLynxContext.setProviderRegistry(lynxProviderRegistry);
        this.mLynxContext.setFontLoader(this.mLynxViewBuilder.fontLoader);
        this.mLynxContext.setImageFetcher(this.mLynxViewBuilder.imageFetcher);
        this.mLynxContext.setLynxExtraData(this.mLynxViewBuilder.lynxModuleExtraData);
        this.mNativeFacade.setLynxContext(this.mLynxContext);
        int iNativeGetInstanceId = nativeGetInstanceId(this.mNativePtr, this.mNativeLifecycle);
        if (iNativeGetInstanceId >= 0) {
            this.mLynxContext.setInstanceId(iNativeGetInstanceId);
        }
        LynxView lynxView2 = this.mLynxView;
        if (lynxView2 != null) {
            lynxView2.setInstanceId(this.mLynxContext.getInstanceId());
            this.mClient.setInstanceId(this.mLynxContext.getInstanceId());
            this.mClientV2.setInstanceId(this.mLynxContext.getInstanceId());
        }
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.enableEventReporter()) {
            LynxEventReporter.updateGenericInfo("thread_mode", Integer.valueOf(this.mThreadStrategyForRendering.id()), this.mLynxContext.getInstanceId());
            LynxEventReporter.moveExtraParams(i, this.mLynxContext.getInstanceId());
        }
        LynxContext lynxContext2 = this.mLynxContext;
        if (lynxContext2 != null && !lynxContext2.isEmbeddedModeOn()) {
            LynxBackgroundRuntime lynxBackgroundRuntime2 = this.mRuntime;
            if (lynxBackgroundRuntime2 != null) {
                LynxModuleFactory moduleFactory = lynxBackgroundRuntime2.getModuleFactory();
                this.mModuleFactory = moduleFactory;
                moduleFactory.LJFF(this.mLynxContext);
            } else {
                this.mModuleFactory = new LynxModuleFactory(this.mLynxContext);
            }
            LynxModuleFactory lynxModuleFactory = this.mModuleFactory;
            lynxModuleFactory.LJII = this.mLynxViewBuilder.lynxModuleExtraData;
            lynxModuleFactory.LIZ(this.mLynxRuntimeOptions.getWrappers());
            this.mModuleFactory.LIZLLL("IntersectionObserverModule", LynxIntersectionObserverModule.class, null);
            this.mModuleFactory.LIZLLL("LynxUIMethodModule", LynxUIMethodModule.class, null);
            this.mModuleFactory.LIZLLL("LynxTextInfoModule", LynxTextInfoModule.class, null);
            this.mModuleFactory.LIZLLL("LynxAccessibilityModule", LynxAccessibilityModule.class, null);
            this.mModuleFactory.LIZLLL("LynxSetModule", LynxSetModule.class, null);
            this.mModuleFactory.LIZLLL("LynxResourceModule", LynxResourceModule.class, null);
            this.mModuleFactory.LIZLLL("LynxExposureModule", LynxExposureModule.class, null);
            this.mModuleFactory.LIZLLL("LynxFetchModule", LynxFetchModule.class, null);
            this.mResourceLoader = new LynxResourceLoader(this.mLynxRuntimeOptions, this.mLynxViewBuilder.fetcher, this, this.mLynxContext.getTemplateResourceFetcher(), this.mLynxContext.getGenericResourceFetcher());
            if (this.mRuntime != null) {
                attachPiper(this.mRuntime, this.mModuleFactory);
                this.mRuntime = null;
            } else {
                initPiper(this.mModuleFactory, this.mResourceLoader, this.mLynxRuntimeOptions.useQuickJSEngine(), false, this.mEnableBytecode, this.mBytecodeSourceUrl, this.mEnablePendingJsTask, iLynxUIRendererLynxUIRenderer);
            }
            setUpExtensionModules();
            LynxDevtool lynxDevtool2 = this.mDevTool;
            if (lynxDevtool2 != null) {
                lynxDevtool2.LJIILIIL(this.mModuleFactory);
            }
            this.mLynxContext.setEventEmitter(new LynxEventEmitter(this.mEngineProxy));
            this.mLynxContext.setJSProxy(this.mJSProxy);
        }
        this.mIntersectionObserverManager = new LynxIntersectionObserverManager(this.mLynxContext, this.mJSProxy);
        this.mLynxContext.setIntersectionObserverManager(this.mIntersectionObserverManager);
        this.mLynxContext.getEventEmitter().addObserver(this.mIntersectionObserverManager);
        this.mLynxContext.getEventEmitter().registerEventReporter(this.mNativeFacade);
        setThemeInternal(this.mTheme);
        updateGlobalPropsInternal(this.globalProps);
        float f2 = this.mFontScale;
        if (f2 != 1.0f) {
            nativeSetFontScale(this.mNativePtr, this.mNativeLifecycle, f2);
        }
        TraceEvent.endSection("TemplateRender.createLynxEngine");
    }

    public void processLayout(String str, TemplateData templateData) {
        setEnableUIFlush(false);
        renderTemplateUrl(str, templateData);
    }

    public void processLayoutWithSSRUrl(String str, TemplateData templateData) {
        setEnableUIFlush(false);
        renderSSRUrl(str, templateData);
    }

    public void ssrHydrateUrl(String str, Map<String, Object> map) {
        TryHydrateSSRPage();
        renderTemplateUrl(str, map);
    }

    public void onErrorOccurred(int i, String str) {
        onErrorOccurred(new LynxError(i, str, null, "error"));
    }

    public void recycleChild(int i, int i2) {
        nativeRecycleChild(this.mNativePtr, this.mNativeLifecycle, i, i2);
    }

    public void recycleChildAsync(int i, int i2) {
        nativeRecycleChildAsync(this.mNativePtr, this.mNativeLifecycle, i, i2);
    }

    public void removeChild(int i, int i2) {
        nativeRemoveChild(this.mNativePtr, this.mNativeLifecycle, i, i2);
    }

    public void renderSSRUrl(String str, Map<String, Object> map) {
        renderSSRUrlInternal(str, new InnerSSRLoadedCallback(str, TemplateData.fromMap(map)));
    }

    public void renderTemplateUrl(String str, String str2) {
        renderTemplateUrlInternal(str, new InnerLoadedCallback(str, str2));
    }

    public void ssrHydrateUrl(String str, TemplateData templateData) {
        TryHydrateSSRPage();
        renderTemplateUrl(str, templateData);
    }

    public void updateData(String str, String str2) {
        TemplateData templateDataFromString = TemplateData.fromString(str);
        templateDataFromString.markState(str2);
        templateDataFromString.markReadOnly();
        updateData(templateDataFromString);
    }

    private void enforceRelayoutOnCurrentThreadWithUpdatedViewport(int i, int i2) {
        int iFromMeasureSpec = MeasureMode.fromMeasureSpec(i);
        int size = View.MeasureSpec.getSize(i);
        int iFromMeasureSpec2 = MeasureMode.fromMeasureSpec(i2);
        nativeEnforceRelayoutOnCurrentThreadWithUpdatedViewport(this.mNativePtr, this.mNativeLifecycle, size, iFromMeasureSpec, View.MeasureSpec.getSize(i2), iFromMeasureSpec2);
        this.mPreWidthMeasureSpec = i;
        this.mPreHeightMeasureSpec = i2;
    }

    private void loadTemplateWithGenericResourceFetcher(String str, final InnerLoadedCallback innerLoadedCallback) {
        LynxTemplateResourceFetcher templateResourceFetcher = this.mLynxContext.getTemplateResourceFetcher();
        if (templateResourceFetcher != null) {
            templateResourceFetcher.fetchTemplate(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeTemplate), new LynxResourceCallback<TemplateProviderResult>() { // from class: com.lynx.tasm.LynxTemplateRender.4
                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public void onResponse(LynxResourceResponse<TemplateProviderResult> lynxResourceResponse) {
                    int i = AnonymousClass12.$SwitchMap$com$lynx$tasm$resourceprovider$LynxResourceResponse$ResponseState[lynxResourceResponse.getState().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            innerLoadedCallback.onFailed(lynxResourceResponse.getError().getMessage());
                        }
                    } else {
                        TemplateBundle templateBundle = lynxResourceResponse.getData().getTemplateBundle();
                        if (templateBundle != null && templateBundle.isValid()) {
                            innerLoadedCallback.onSuccess(templateBundle);
                        } else {
                            innerLoadedCallback.onSuccess(lynxResourceResponse.getData().getTemplateBinary());
                        }
                    }
                }
            });
        }
    }

    public void renderSSRUrl(String str, TemplateData templateData) {
        renderSSRUrlInternal(str, new InnerSSRLoadedCallback(str, templateData));
    }

    public void renderTemplateUrl(String str, Map<String, Object> map) {
        renderTemplateUrlInternal(str, new InnerLoadedCallback(str, map));
    }

    public void updateData(Map<String, Object> map, String str) {
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        templateDataFromMap.markState(str);
        templateDataFromMap.markReadOnly();
        updateData(templateDataFromMap);
        LLog.i("LynxTemplateRender", formatLynxMessage("update"));
    }

    private void getDataBack(ByteBuffer byteBuffer, int i) {
        LynxGetDataCallback lynxGetDataCallback = this.mCallbackSparseArray.get(i);
        Object objDecodeMessage = LepusBuffer.INSTANCE.decodeMessage(byteBuffer);
        if (objDecodeMessage instanceof Map) {
            lynxGetDataCallback.onSuccess(JavaOnlyMap.from((Map) objDecodeMessage));
        } else {
            lynxGetDataCallback.onFail("LynxView GetData Failed");
        }
    }

    private void legacyLoadTemplateWithProvider(String str, AbsTemplateProvider.Callback callback) {
        if (!TextUtils.isEmpty(str)) {
            dispatchOnPageStart(this.mUrl);
            setMsTiming("prepareTemplateStart", System.currentTimeMillis(), null);
            this.mTemplateProvider.loadTemplate(this.mUrl, callback);
            return;
        }
        throw new IllegalArgumentException("LynxTemplateRender template url is null or TemplateProvider is not init");
    }

    private void maybeSyncLayoutResultDuringLayoutOnBackgroundThread(int i, int i2) {
        if (!this.mWillContentSizeChange) {
            updateViewport(i, i2);
            if (getEnableVsyncAlignedFlush()) {
                nativeFlush(this.mNativePtr, this.mNativeLifecycle);
                return;
            }
            return;
        }
        if (this.mPreWidthMeasureSpec == i && this.mPreHeightMeasureSpec == i2 && !this.mShouldUpdateViewport) {
            nativeSyncFetchLayoutResult(this.mNativePtr, this.mNativeLifecycle);
            this.mWillContentSizeChange = false;
        } else {
            this.mShouldUpdateViewport = false;
            enforceRelayoutOnCurrentThreadWithUpdatedViewport(i, i2);
            this.mWillContentSizeChange = false;
        }
    }

    private void updateMetaDataInternal(TemplateData templateData, TemplateData templateData2) {
        String strProcessorName;
        long nativePtr;
        boolean zIsReadOnly;
        if (templateData == null && templateData2 == null) {
            LLog.e("LynxTemplateRender", "updateMetaData with null data and null globalProps.");
            return;
        }
        long nativePtr2 = 0;
        if (templateData != null) {
            templateData.flush();
            nativePtr = templateData.getNativePtr();
            strProcessorName = templateData.processorName();
            zIsReadOnly = templateData.isReadOnly();
        } else {
            strProcessorName = null;
            nativePtr = 0;
            zIsReadOnly = false;
        }
        if (templateData2 != null) {
            templateData2.flush();
            nativePtr2 = templateData2.getNativePtr();
        }
        nativeUpdateMetaData(this.mNativePtr, this.mNativeLifecycle, nativePtr, strProcessorName, zIsReadOnly, templateData, nativePtr2);
    }

    public void getSessionStorageItem(String str, PlatformCallBack platformCallBack) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSessionStorageItem with key: ");
        sb.append(str);
        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            long j = this.mNativePtr;
            if (j != 0) {
                nativeGetSessionStorageItem(j, this.mNativeLifecycle, str, platformCallBack);
            }
        }
    }

    public void renderTemplateUrl(String str, TemplateData templateData) {
        renderTemplateUrlInternal(str, new InnerLoadedCallback(str, templateData));
    }

    public void sendGlobalEventToLepus(String str, List<Object> list) {
        int iPosition;
        if (checkIfEnvPrepared() && this.mNativePtr != 0) {
            ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(list);
            long j = this.mNativePtr;
            long j2 = this.mNativeLifecycle;
            if (byteBufferEncodeMessage == null) {
                iPosition = 0;
            } else {
                iPosition = byteBufferEncodeMessage.position();
            }
            nativeSendGlobalEventToLepus(j, j2, str, byteBufferEncodeMessage, iPosition);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGlobalEventToLepus error, Env not prepared in ");
        sb.append(toString());
        LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
    }

    public void setEnableBytecode(boolean z, String str) {
        if (this.mEnableBytecode == z && Objects.equals(this.mBytecodeSourceUrl, str)) {
            return;
        }
        this.mEnableBytecode = z;
        this.mBytecodeSourceUrl = str;
        long j = this.mNativePtr;
        if (j != 0) {
            nativeSetEnableBytecode(j, this.mNativeLifecycle, z, str);
        }
    }

    public double subscribeSessionStorage(String str, PlatformCallBack platformCallBack) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeSessionStorage with key: ");
        sb.append(str);
        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            long j = this.mNativePtr;
            if (j != 0) {
                double dNativeSubscribeSessionStorage = nativeSubscribeSessionStorage(j, this.mNativeLifecycle, str, platformCallBack);
                this.platformCallBackMap.put(Double.valueOf(dNativeSubscribeSessionStorage), platformCallBack);
                return dNativeSubscribeSessionStorage;
            }
            return -1.0d;
        }
        return -1.0d;
    }

    public void triggerEventBus(String str, List<Object> list) {
        int iPosition;
        if (checkIfEnvPrepared() && this.mNativePtr != 0) {
            ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(list);
            long j = this.mNativePtr;
            long j2 = this.mNativeLifecycle;
            if (byteBufferEncodeMessage == null) {
                iPosition = 0;
            } else {
                iPosition = byteBufferEncodeMessage.position();
            }
            nativeTriggerEventBus(j, j2, str, byteBufferEncodeMessage, iPosition);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerEventBus error, Env not prepared in ");
        sb.append(toString());
        LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
    }

    public void unsubscribeSessionStorage(String str, double d) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsubscribeSessionStorage with key: ");
        sb.append(str);
        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            long j = this.mNativePtr;
            if (j != 0 && -1.0d != d) {
                nativeUnsubscribeSessionStorage(j, this.mNativeLifecycle, str, d);
                this.platformCallBackMap.remove(Double.valueOf(d));
            }
        }
    }

    public LynxTemplateRender(Context context, LynxViewBuilder lynxViewBuilder) {
        init(context, null, lynxViewBuilder);
    }

    private void attachPiper(LynxBackgroundRuntime lynxBackgroundRuntime, LynxModuleFactory lynxModuleFactory) {
        this.mNativeFacade.setModuleFactory(lynxModuleFactory);
        nativeAttachRuntime(this.mNativePtr, this.mNativeLifecycle, lynxBackgroundRuntime.getNativePtr());
        String jSGroupThreadNameIfNeed = getJSGroupThreadNameIfNeed();
        WeakReference<LynxContext> lynxContext = this.mNativeFacade.getLynxContext();
        this.mJSProxy = new JSProxy(this.mNativePtr, lynxContext, jSGroupThreadNameIfNeed);
        this.mNativeFacade.setJSProxy(this.mJSProxy);
        LynxContext lynxContext2 = lynxContext.get();
        if (lynxContext2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set JSGroupThreadName to lynx context: ");
            sb.append(jSGroupThreadNameIfNeed);
            LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
            lynxContext2.setJSGroupThreadName(jSGroupThreadNameIfNeed);
        }
        this.mEngineProxy = new LynxEngineProxy(this.mNativePtr);
        this.mNativeFacade.setEngineProxy(this.mEngineProxy);
    }

    private void dispatchError(int i, LynxError lynxError) {
        onTraceEventBegin("TemplateRender.dispatchError");
        int errorCode = lynxError.getErrorCode();
        if (errorCode == 102) {
            this.mClient.onLoadFailed(lynxError.getMsg());
        } else {
            this.mClient.onReceivedError(lynxError.getMsg());
        }
        this.mClient.onReceivedError(lynxError);
        if (errorCode == 201) {
            this.mClient.onReceivedJSError(lynxError);
        } else if (i == -1) {
            this.mClient.onReceivedNativeError(lynxError);
        } else {
            this.mClient.onReceivedJavaError(lynxError);
        }
        onTraceEventEnd("TemplateRender.dispatchError");
    }

    private void renderSSRUrlInternal(String str, final InnerSSRLoadedCallback innerSSRLoadedCallback) {
        if (!checkIfEnvPrepared()) {
            onErrorOccurred(10202, "LynxEnv has not been prepared successfully!");
            return;
        }
        onTraceEventBegin("LynxTemplateRender.renderSSRUrlInternal");
        String[] strArrProcessUrl = processUrl(str);
        setUrl(strArrProcessUrl[0]);
        updateGenericInfoURL(strArrProcessUrl[0]);
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
        LynxTemplateResourceFetcher templateResourceFetcher = this.mLynxContext.getTemplateResourceFetcher();
        if (templateResourceFetcher != null) {
            templateResourceFetcher.fetchSSRData(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeTemplate), new LynxResourceCallback<byte[]>() { // from class: com.lynx.tasm.LynxTemplateRender.3
                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public void onResponse(LynxResourceResponse<byte[]> lynxResourceResponse) {
                    int i = AnonymousClass12.$SwitchMap$com$lynx$tasm$resourceprovider$LynxResourceResponse$ResponseState[lynxResourceResponse.getState().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            innerSSRLoadedCallback.onFailed(lynxResourceResponse.getError().getMessage());
                            return;
                        }
                        return;
                    }
                    innerSSRLoadedCallback.onSuccess(lynxResourceResponse.getData());
                }
            });
        } else {
            legacyLoadTemplateWithProvider(str, innerSSRLoadedCallback);
        }
        onTraceEventEnd("LynxTemplateRender.renderSSRUrlInternal");
    }

    private void renderTemplateUrlInternal(String str, InnerLoadedCallback innerLoadedCallback) {
        TemplateData templateData;
        if (!checkIfEnvPrepared()) {
            onErrorOccurred(10202, "LynxEnv has not been prepared successfully!");
            return;
        }
        onTraceEventBegin("LynxTemplateRender.renderTemplate");
        String[] strArrProcessUrl = processUrl(str);
        setUrl(strArrProcessUrl[0]);
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            LynxLoadMeta lynxLoadMeta = innerLoadedCallback.metaData;
            if (lynxLoadMeta != null) {
                templateData = lynxLoadMeta.initialData;
            } else {
                templateData = innerLoadedCallback.mTemplateData;
            }
            String str2 = strArrProcessUrl[0];
            Map<String, Object> map = innerLoadedCallback.mData;
            String str3 = innerLoadedCallback.mJsonData;
            PageReloadHelper pageReloadHelper = lynxDevtool.LIZIZ;
            if (pageReloadHelper != null) {
                pageReloadHelper.saveURL(str2, templateData, map, str3);
            }
            InterfaceC2293061EiT interfaceC2293061EiT = lynxDevtool.LIZ;
            if (interfaceC2293061EiT != null) {
                interfaceC2293061EiT.LIZIZ();
            }
        }
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderTemplate error, can't get LynxContext in ");
            sb.append(toString());
            LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
            return;
        }
        if (lynxContext.getTemplateResourceFetcher() != null) {
            loadTemplateWithGenericResourceFetcher(str, innerLoadedCallback);
        } else {
            legacyLoadTemplateWithProvider(str, innerLoadedCallback);
        }
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
        onTraceEventEnd("LynxTemplateRender.renderTemplate");
    }

    public void com_lynx_tasm_LynxTemplateRender__renderTemplate$___twin___(final byte[] bArr, final TemplateData templateData) {
        if (this.mHasDestroy) {
            return;
        }
        if ((!this.mAsyncRender || this.reload) && !UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.renderTemplate(bArr, templateData);
                }
            });
            return;
        }
        TimingOption timingOption = new TimingOption("loadBundle");
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
        timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
        prepareLynxEngineIfNeeded();
        if (this.mNativePtr != 0) {
            loadTemplate(bArr, templateData, getTemplateUrl(), new TASMCallback(), timingOption);
        }
        postRenderOrUpdateData(templateData);
    }

    public void prepareForRenderSSR(byte[] bArr, String str) {
        setUrl(str);
        updateGenericInfoURL(str);
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
        if (!checkIfEnvPrepared()) {
            onErrorOccurred(140201, "LynxEnv has not been prepared successfully!");
            return;
        }
        this.mWillContentSizeChange = true;
        long j = this.mNativePtr;
        if (j != 0) {
            nativeMarkDirty(j, this.mNativeLifecycle);
        }
        reloadAndInit();
        LynxSSRHelper lynxSSRHelper = new LynxSSRHelper();
        this.mSSRHelper = lynxSSRHelper;
        lynxSSRHelper.onLoadSSRDataBegan(str);
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.enableEventReporter()) {
            LynxEventReporter.updateGenericInfo("enable_ssr", Boolean.TRUE, this.mLynxContext.getInstanceId());
        }
        long j2 = this.mNativePtr;
        if (j2 != 0) {
            nativeSetSSRTimingData(j2, this.mNativeLifecycle, str, bArr.length);
        }
    }

    public boolean registerLazyBundle(String str, TemplateBundle templateBundle) {
        String str2;
        String errorMessage = null;
        if (TextUtils.isEmpty(str)) {
            str2 = "url is empty";
        } else if (templateBundle == null) {
            str2 = "bundle is null";
        } else if (!templateBundle.isValid()) {
            errorMessage = templateBundle.getErrorMessage();
            str2 = "bundle is invalid";
        } else if (!nativeRegisterLazyBundle(this.mNativePtr, this.mNativeLifecycle, str, templateBundle.getNativePtr())) {
            str2 = "input bundle is not from a dynamic component template";
        } else {
            return true;
        }
        LynxError lynxError = new LynxError(160104, str2);
        lynxError.setRootCause(errorMessage);
        lynxError.addCustomInfo("component_url", str);
        NativeFacade nativeFacade = this.mNativeFacade;
        if (nativeFacade != null) {
            nativeFacade.reportError(lynxError);
            return false;
        }
        return false;
    }

    public void renderTemplate(final byte[] bArr, final Map<String, Object> map) {
        if (this.mHasDestroy) {
            return;
        }
        if ((!this.mAsyncRender || this.reload) && !UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.renderTemplate(bArr, map);
                }
            });
            return;
        }
        TimingOption timingOption = new TimingOption("loadBundle");
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
        timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
        prepareLynxEngineIfNeeded();
        if (this.mNativePtr != 0) {
            loadTemplate(bArr, map, getTemplateUrl(), new TASMCallback(), timingOption);
        }
    }

    public void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
        LynxContext lynxContext;
        int iPosition;
        LynxSSRHelper lynxSSRHelper = this.mSSRHelper;
        if (lynxSSRHelper != null && lynxSSRHelper.shouldSendEventToSSR()) {
            if (checkIfEnvPrepared() && this.mNativePtr != 0) {
                ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(javaOnlyArray);
                long j = this.mNativePtr;
                long j2 = this.mNativeLifecycle;
                if (byteBufferEncodeMessage == null) {
                    iPosition = 0;
                } else {
                    iPosition = byteBufferEncodeMessage.position();
                }
                nativeSendSsrGlobalEvent(j, j2, str, byteBufferEncodeMessage, iPosition);
            }
            javaOnlyArray = this.mSSRHelper.processEventParams(javaOnlyArray);
        }
        if (checkIfEnvPrepared() && (lynxContext = this.mLynxContext) != null) {
            lynxContext.sendGlobalEvent(str, javaOnlyArray);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGlobalEvent error, can't get GlobalEventEmitter in ");
        sb.append(toString());
        LLog.e("LynxTemplateRender", StringBuilderCache.release(sb));
    }

    public void setSessionStorageItem(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSessionStorageItem with key: ");
        sb.append(str);
        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        if (this.mNativePtr != 0 && templateData != null && !TextUtils.isEmpty(str)) {
            templateData.flush();
            if (templateData.getNativePtr() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setSessionStorageItem with zero data! key: ");
                sb2.append(str);
                LLog.e("LynxTemplateRender", StringBuilderCache.release(sb2));
                return;
            }
            nativeSetSessionStorageItem(this.mNativePtr, this.mNativeLifecycle, str, templateData.getNativePtr(), templateData.isReadOnly());
        }
    }

    public void updateScreenMetrics(int i, int i2) {
        LynxContext lynxContext = this.mLynxContext;
        if (this.mNativePtr != 0 && lynxContext != null) {
            if (i != lynxContext.getScreenMetrics().widthPixels || i2 != lynxContext.getScreenMetrics().heightPixels) {
                this.mShouldUpdateViewport = true;
                lynxContext.updateScreenSize(i, i2);
                nativeUpdateScreenMetrics(this.mNativePtr, this.mNativeLifecycle, i, i2, lynxContext.getScreenMetrics().density, lynxUIRenderer().getUIDelegatePtr());
                LynxDevtool lynxDevtool = this.mDevTool;
                if (lynxDevtool != null) {
                    lynxDevtool.LJIILLIIL(i, i2, lynxContext.getScreenMetrics().density);
                }
            }
        }
    }

    @Override // com.lynx.tasm.ILynxEngine
    public void updateViewport(int i, int i2) {
        if (checkIfEnvPrepared() && this.mNativePtr != 0) {
            if (this.mPreWidthMeasureSpec == i && this.mPreHeightMeasureSpec == i2 && !this.mShouldUpdateViewport) {
                return;
            }
            if (this.mShouldUpdateViewport) {
                this.mShouldUpdateViewport = false;
            }
            int iFromMeasureSpec = MeasureMode.fromMeasureSpec(i);
            int size = View.MeasureSpec.getSize(i);
            int iFromMeasureSpec2 = MeasureMode.fromMeasureSpec(i2);
            nativeUpdateViewport(this.mNativePtr, this.mNativeLifecycle, size, iFromMeasureSpec, View.MeasureSpec.getSize(i2), iFromMeasureSpec2, this.mLynxContext.getScreenMetrics().density, lynxUIRenderer().getUIDelegatePtr());
            this.mPreWidthMeasureSpec = i;
            this.mPreHeightMeasureSpec = i2;
        }
    }

    public void onMeasure(int i, int i2) {
        boolean zWillProcessTask;
        long jCurrentTimeMillis;
        onTraceEventBegin("LynxTemplateRender.Measure");
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null) {
            zWillProcessTask = LynxLongTaskMonitor.willProcessTask("LynxTemplateRender.Measure", lynxContext.getInstanceId(), this.mLongTaskMonitorEnabled);
        } else {
            zWillProcessTask = false;
        }
        if (this.mFirstMeasureTime == -1) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (this.mForceLayoutOnBackgroundThread && !this.mAsyncRender) {
            maybeSyncLayoutResultDuringLayoutOnBackgroundThread(i, i2);
        } else {
            if (this.mEnableSyncFlush) {
                syncFlush();
            }
            updateViewport(i, i2);
            if (this.mThreadStrategyForRendering == ThreadStrategyForRendering.PART_ON_LAYOUT) {
                long j = this.mNativePtr;
                if (j != 0 && this.mWillContentSizeChange) {
                    nativeSyncFetchLayoutResult(j, this.mNativeLifecycle);
                    this.mWillContentSizeChange = false;
                }
            }
            ViewLayoutTick viewLayoutTick = this.mViewLayoutTick;
            if (viewLayoutTick != null) {
                viewLayoutTick.triggerLayout();
            }
            if (getEnableVsyncAlignedFlush() || (this.mAutoConcurrency && this.mWillContentSizeChange)) {
                nativeFlush(this.mNativePtr, this.mNativeLifecycle);
                this.mWillContentSizeChange = false;
            }
        }
        if (this.mFirstMeasureTime == -1) {
            this.mFirstMeasureTime = System.currentTimeMillis() - jCurrentTimeMillis;
        }
        if (zWillProcessTask) {
            LynxLongTaskMonitor.didProcessTask();
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.performInnerMeasure(i, i2);
        }
        onTraceEventEnd("LynxTemplateRender.Measure");
    }

    public void reloadTemplate(TemplateData templateData, TemplateData templateData2) {
        long nativePtr;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reloadTemplate with url: ");
        sb.append(getTemplateUrl());
        LLog.d("LynxTemplateRender", StringBuilderCache.release(sb));
        onTraceEventBegin("LynxTemplateRender.reloadTemplate");
        TimingOption timingOption = new TimingOption("reloadBundleFromNative");
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
        timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
        if (prepareUpdateData(templateData)) {
            if (templateData2 != null) {
                this.globalProps = templateData2;
            }
            LynxViewClientV2.LynxPipelineInfo lynxPipelineInfo = new LynxViewClientV2.LynxPipelineInfo(this.mUrl);
            lynxPipelineInfo.addPipelineOrigin(LynxViewClientV2.LynxPipelineInfo.LynxPipelineOrigin.LYNX_RELOAD);
            this.mClientV2.onPageStarted(this.mLynxView, lynxPipelineInfo);
            if (templateData2 != null) {
                templateData2.flush();
                nativePtr = templateData2.getNativePtr();
            } else {
                nativePtr = 0;
            }
            timingOption.setTiming("ffiStart", System.currentTimeMillis());
            nativeReloadTemplate(this.mNativePtr, this.mNativeLifecycle, templateData.getNativePtr(), nativePtr, templateData.processorName(), templateData.isReadOnly(), templateData2, templateData, timingOption.toJavaOnlyMap());
        }
        postRenderOrUpdateData(templateData);
        LLog.i("LynxTemplateRender", formatLynxMessage("reload"));
        onTraceEventEnd("LynxTemplateRender.reloadTemplate");
    }

    public void renderWithLoadMeta(LynxLoadMeta lynxLoadMeta, TimingOption timingOption) {
        boolean z;
        LynxLoadMode lynxLoadMode = lynxLoadMeta.loadMode;
        boolean z2 = false;
        if (LynxLoadMode.PRE_PAINTING != lynxLoadMode && LynxLoadMode.PRE_PAINTING_DRAW != lynxLoadMode) {
            z = false;
        } else {
            z = true;
        }
        if (lynxLoadMeta.isBundleValid()) {
            LynxDevtool lynxDevtool = this.mDevTool;
            if (lynxDevtool != null) {
                TemplateBundle templateBundle = lynxLoadMeta.bundle;
                TemplateData templateData = lynxLoadMeta.initialData;
                String str = lynxLoadMeta.url;
                PageReloadHelper pageReloadHelper = lynxDevtool.LIZIZ;
                if (pageReloadHelper != null) {
                    pageReloadHelper.loadFromBundle(templateBundle, templateData, str);
                }
                InterfaceC2293061EiT interfaceC2293061EiT = lynxDevtool.LIZ;
                if (interfaceC2293061EiT != null) {
                    interfaceC2293061EiT.LIZIZ();
                }
            }
            prepareLynxEngineIfNeeded();
            initLynxEngineWithLoadMeta(lynxLoadMeta);
            boolean zEnableDumpElementTree = lynxLoadMeta.enableDumpElementTree();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadMeta with bundle, pre-painting: ");
            sb.append(z);
            sb.append(" ,pre-painting with draw:");
            if (LynxLoadMode.PRE_PAINTING_DRAW == lynxLoadMode) {
                z2 = true;
            }
            sb.append(z2);
            sb.append(" enableDumpElementTree: ");
            sb.append(zEnableDumpElementTree);
            LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
            loadTemplateBundle(lynxLoadMeta.bundle, lynxLoadMeta.url, lynxLoadMeta.initialData, z, zEnableDumpElementTree, new TASMCallback(), timingOption);
            return;
        }
        if (lynxLoadMeta.isBinaryValid()) {
            LynxDevtool lynxDevtool2 = this.mDevTool;
            if (lynxDevtool2 != null) {
                lynxDevtool2.LJIIJJI(lynxLoadMeta.binaryData, lynxLoadMeta.initialData, lynxLoadMeta.url);
            }
            prepareLynxEngineIfNeeded();
            initLynxEngineWithLoadMeta(lynxLoadMeta);
            boolean zEnableRecycleTemplateBundle = lynxLoadMeta.enableRecycleTemplateBundle();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LoadMeta with binary, pre-painting: ");
            sb2.append(z);
            sb2.append(" ,pre-painting with draw:");
            if (LynxLoadMode.PRE_PAINTING_DRAW == lynxLoadMode) {
                z2 = true;
            }
            sb2.append(z2);
            sb2.append(" enableRecycleTemplateBundle: ");
            sb2.append(zEnableRecycleTemplateBundle);
            LLog.i("LynxTemplateRender", StringBuilderCache.release(sb2));
            loadTemplate(lynxLoadMeta.binaryData, lynxLoadMeta.initialData, lynxLoadMeta.url, z, zEnableRecycleTemplateBundle, new TASMCallback(), timingOption);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LoadMeta with url, pre-painting: ");
        sb3.append(z);
        sb3.append(" ,pre-painting with draw:");
        if (LynxLoadMode.PRE_PAINTING_DRAW == lynxLoadMode) {
            z2 = true;
        }
        sb3.append(z2);
        sb3.append(" url: ");
        sb3.append(lynxLoadMeta.url);
        LLog.i("LynxTemplateRender", StringBuilderCache.release(sb3));
        String str2 = lynxLoadMeta.url;
        renderTemplateUrlInternal(str2, new InnerLoadedCallback(str2, lynxLoadMeta));
    }

    public void processLayoutWithTemplateBundle(TemplateBundle templateBundle, TemplateData templateData, String str) {
        setEnableUIFlush(false);
        renderTemplateBundle(templateBundle, templateData, str);
    }

    public void ssrHydrateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        TryHydrateSSRPage();
        renderTemplateWithBaseUrl(bArr, templateData, str);
    }

    public void obtainChildAsync(int i, int i2, long j) {
        nativeObtainChildAsync(this.mNativePtr, this.mNativeLifecycle, i, i2, j);
    }

    public void renderChild(int i, int i2, long j) {
        nativeRenderChild(this.mNativePtr, this.mNativeLifecycle, i, i2, j);
    }

    public void renderSSR(byte[] bArr, String str, Map<String, Object> map) {
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        templateDataFromMap.markReadOnly();
        renderSSR(bArr, str, templateDataFromMap);
    }

    public void setMsTiming(String str, long j, String str2) {
        TimingCollector timingCollector = this.mTimingCollector;
        if (timingCollector == null) {
            return;
        }
        timingCollector.setMsTiming(str, j, str2);
    }

    public void ssrHydrateWithBaseUrl(byte[] bArr, Map<String, Object> map, String str) {
        TryHydrateSSRPage();
        renderTemplateWithBaseUrl(bArr, map, str);
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, String str, String str2) {
        TemplateData templateDataFromString = TemplateData.fromString(str);
        templateDataFromString.markReadOnly();
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIJJI(bArr, templateDataFromString, str2);
        }
        setUrl(str2);
        renderTemplate(bArr, templateDataFromString);
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
    }

    public static void com_lynx_tasm_LynxTemplateRender_com_ss_android_ugc_aweme_lancet_JsLancet_renderTemplateProxy(LynxTemplateRender lynxTemplateRender, byte[] bArr, TemplateData templateData) {
        C1ECV c1ecv;
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 1) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, 100);
        }
        lynxTemplateRender.com_lynx_tasm_LynxTemplateRender__renderTemplate$___twin___(bArr, templateData);
    }

    private void loadSSRData(byte[] bArr, TemplateData templateData, NativeFacade.Callback callback) {
        String strProcessorName;
        boolean zIsReadOnly;
        if (this.mNativeFacade != null) {
            long nativePtr = 0;
            if (this.mNativePtr != 0) {
                if (bArr == null) {
                    LLog.e("LynxTemplateRender", "Load ssr data  with null template");
                    return;
                }
                if (templateData != null) {
                    templateData.flush();
                    nativePtr = templateData.getNativePtr();
                    strProcessorName = templateData.processorName();
                    zIsReadOnly = templateData.isReadOnly();
                } else {
                    strProcessorName = null;
                    zIsReadOnly = false;
                }
                this.mNativeFacade.setCallback(callback);
                nativeLoadSSRDataByPreParsedData(this.mNativePtr, this.mNativeLifecycle, bArr, nativePtr, zIsReadOnly, strProcessorName, templateData);
                return;
            }
        }
        LLog.e("LynxTemplateRender", "Load ssr data before inited");
    }

    public void onExceptionOccurred(int i, Throwable th, JSONObject jSONObject) {
        if (th == null) {
            LLog.e("LynxTemplateRender", "receive null exception");
            return;
        }
        String stackTraceStringTrimmed = CallStackUtil.getStackTraceStringTrimmed(th);
        LynxError lynxError = new LynxError(i, th.getMessage(), null, "error", -3);
        lynxError.setCallStack(stackTraceStringTrimmed);
        lynxError.setUserDefineInfo(jSONObject);
        onErrorOccurred(lynxError);
    }

    public void renderSSR(final byte[] bArr, final String str, final TemplateData templateData) {
        if (this.mHasDestroy) {
            return;
        }
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIJJI(bArr, templateData, str);
        }
        if ((!this.mAsyncRender || this.reload) && !UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.renderSSR(bArr, str, templateData);
                }
            });
            return;
        }
        prepareForRenderSSR(bArr, str);
        if (this.mNativePtr != 0) {
            loadSSRData(bArr, templateData, new TASMCallback());
        }
        postRenderOrUpdateData(templateData);
    }

    public void renderTemplate(final byte[] bArr, final String str, final TimingOption timingOption) {
        if (this.mHasDestroy) {
            return;
        }
        if ((!this.mAsyncRender || this.reload) && !UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.renderTemplate(bArr, str, timingOption);
                }
            });
            return;
        }
        prepareLynxEngineIfNeeded();
        if (this.mNativePtr != 0) {
            loadTemplate(bArr, str, getTemplateUrl(), new TASMCallback(), timingOption);
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, Map<String, Object> map, String str) {
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        templateDataFromMap.markReadOnly();
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIJJI(bArr, templateDataFromMap, str);
        }
        setUrl(str);
        renderTemplate(bArr, templateDataFromMap);
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
    }

    public void renderTemplateBundle(final TemplateBundle templateBundle, final TemplateData templateData, final String str) {
        if (this.mHasDestroy) {
            return;
        }
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            PageReloadHelper pageReloadHelper = lynxDevtool.LIZIZ;
            if (pageReloadHelper != null) {
                pageReloadHelper.loadFromBundle(templateBundle, templateData, str);
            }
            InterfaceC2293061EiT interfaceC2293061EiT = lynxDevtool.LIZ;
            if (interfaceC2293061EiT != null) {
                interfaceC2293061EiT.LIZIZ();
            }
        }
        if ((!this.mAsyncRender || this.reload) && !UIThreadUtils.isOnUiThread()) {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.renderTemplateBundle(templateBundle, templateData, str);
                }
            });
            return;
        }
        TimingOption timingOption = new TimingOption("loadBundle");
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingOption.setTiming("pipelineStart", jCurrentTimeMillis);
        timingOption.setTiming("loadBundleStart", jCurrentTimeMillis);
        setUrl(str);
        prepareLynxEngineIfNeeded();
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
        if (this.mNativePtr != 0) {
            loadTemplateBundle(templateBundle, str, templateData, false, false, new TASMCallback(), timingOption);
        }
        postRenderOrUpdateData(templateData);
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        LynxDevtool lynxDevtool = this.mDevTool;
        if (lynxDevtool != null) {
            lynxDevtool.LJIIJJI(bArr, templateData, str);
        }
        setUrl(str);
        renderTemplate(bArr, templateData);
        LLog.i("LynxTemplateRender", formatLynxMessage("renderTemplate"));
    }

    public LynxTemplateRender(Context context, LynxView lynxView, LynxViewBuilder lynxViewBuilder) {
        init(context, lynxView, lynxViewBuilder);
    }

    private void init(Context context, LynxView lynxView, LynxViewBuilder lynxViewBuilder) {
        ThreadStrategyForRendering threadStrategyForRendering;
        boolean z;
        Context appContext;
        int i;
        TimingCollector timingCollector;
        TraceEvent.beginSection("TemplateRender.init");
        this.mInitStart = System.currentTimeMillis();
        this.mContext = context;
        this.mLynxView = lynxView;
        this.mLynxViewBuilder = lynxViewBuilder;
        this.mLynxUIRender = lynxUIRenderer();
        this.mRuntime = lynxViewBuilder.lynxBackgroundRuntime;
        this.mTemplateProvider = lynxViewBuilder.templateProvider;
        this.mEnableSyncFlush = lynxViewBuilder.enableSyncFlush;
        this.mEnableJSRuntime = lynxViewBuilder.enableJSRuntime;
        this.mEnableGenericResourceFetcher = checkEnableGenericResourceFetcher(lynxViewBuilder.enableGenericResourceFetcher);
        this.mEnableAirStrictMode = lynxViewBuilder.enableAirStrictMode;
        lynxViewBuilder.lynxBackgroundRuntime = null;
        LynxView lynxView2 = this.mLynxView;
        if (lynxView2 != null && (timingCollector = this.mTimingCollector) != null) {
            lynxView2.setTimingCollector(timingCollector, lynxUIRenderer());
        }
        this.mGenericInfo = new LynxGenericInfo();
        this.mLynxRuntimeOptions = lynxViewBuilder.lynxRuntimeOptions;
        boolean z2 = lynxViewBuilder.enableAutoConcurrency;
        this.mAutoConcurrency = z2;
        if (z2) {
            threadStrategyForRendering = ThreadStrategyForRendering.MULTI_THREADS;
        } else {
            threadStrategyForRendering = lynxViewBuilder.threadStrategy;
        }
        this.mThreadStrategyForRendering = threadStrategyForRendering;
        ThreadStrategyForRendering threadStrategyForRendering2 = ThreadStrategyForRendering.MULTI_THREADS;
        boolean z3 = true;
        if (threadStrategyForRendering != threadStrategyForRendering2 && threadStrategyForRendering != ThreadStrategyForRendering.MOST_ON_TASM) {
            z = false;
        } else {
            z = true;
        }
        this.mAsyncRender = z;
        if (z2) {
            this.mForceLayoutOnBackgroundThread = false;
        }
        if (this.mForceLayoutOnBackgroundThread) {
            if (!z) {
                threadStrategyForRendering2 = ThreadStrategyForRendering.PART_ON_LAYOUT;
            }
            this.mThreadStrategyForRendering = threadStrategyForRendering2;
        }
        this.mHasEnvPrepared = LynxEnv.inst().isNativeLibraryLoaded();
        if (!VSYNC_ALIGNED_FLUSH_EXP_SWITCH || !LynxEnv.inst().getVsyncAlignedFlushGlobalSwitch() || !isThreadStrategySupportVsyncAlignedFlush()) {
            z3 = false;
        }
        this.mVsyncAlignedFlushEnabled = z3;
        this.mFontScale = lynxViewBuilder.fontScale;
        this.mOriginLynxViewConfig = lynxViewBuilder.lynxViewConfig;
        this.mEnableBytecode = this.mLynxRuntimeOptions.isEnableUserBytecode();
        this.mBytecodeSourceUrl = this.mLynxRuntimeOptions.getBytecodeSourceUrl();
        this.mEnablePendingJsTask = lynxViewBuilder.enablePendingJsTask;
        DisplayMetricsHolder.updateOrInitDisplayMetrics(context, lynxViewBuilder.densityOverride);
        DisplayMetrics screenDisplayMetrics = DisplayMetricsHolder.getScreenDisplayMetrics();
        int i2 = lynxViewBuilder.screenWidth;
        if (i2 != -1 && (i = lynxViewBuilder.screenHeight) != -1) {
            screenDisplayMetrics.widthPixels = i2;
            screenDisplayMetrics.heightPixels = i;
        }
        if (context != null) {
            appContext = context;
        } else {
            appContext = LynxEnv.inst().getAppContext();
        }
        this.mLynxContext = new LynxContext(appContext, screenDisplayMetrics) { // from class: com.lynx.tasm.LynxTemplateRender.1
            @Override // com.lynx.tasm.behavior.LynxContext
            public void handleLynxError(LynxError lynxError) {
                LynxTemplateRender.this.onErrorOccurred(lynxError);
            }

            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public void handleException(Exception exc) {
                LynxTemplateRender.this.onExceptionOccurred(990100, exc, null);
            }

            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public void handleException(Exception exc, int i3) {
                LynxTemplateRender.this.onExceptionOccurred(i3, exc, null);
            }

            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public void handleException(Exception exc, JSONObject jSONObject) {
                LynxTemplateRender.this.onExceptionOccurred(990100, exc, jSONObject);
            }

            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public void handleException(Exception exc, int i3, JSONObject jSONObject) {
                LynxTemplateRender.this.onExceptionOccurred(i3, exc, jSONObject);
            }
        };
        this.mTemplateAssembler.setLynxContext(this.mLynxContext);
        this.mLynxContext.setEmbeddedMode(lynxViewBuilder.embeddedMode);
        this.mLynxContext.setLynxView(this.mLynxView);
        this.mLynxContext.setForceDarkAllowed(lynxViewBuilder.forceDarkAllowed);
        this.mLynxContext.setContextData(this.mLynxViewBuilder.getContextData());
        if (this.mLynxViewBuilder.getImageCustomParam() != null) {
            this.mLynxContext.setImageCustomParam(this.mLynxViewBuilder.getImageCustomParam());
        }
        this.mLynxContext.setEnableAutoConcurrency(this.mAutoConcurrency);
        ILynxExtensionService iLynxExtensionService = (ILynxExtensionService) LynxServiceCenter.inst().getService(ILynxExtensionService.class);
        if (iLynxExtensionService != null) {
            iLynxExtensionService.onLynxViewSetup(this.mLynxContext, this.mLynxRuntimeOptions.getLynxGroup(), this.mLynxViewBuilder.behaviorRegistry);
        }
        LynxEnv.inst().initNativeUIThread();
        init(context);
        int iMakeMeasureSpec = lynxViewBuilder.presetWidthMeasureSpec;
        int i3 = lynxViewBuilder.presetHeightMeasureSpec;
        if ((this.mAutoConcurrency || this.mForceLayoutOnBackgroundThread) && iMakeMeasureSpec == 0 && i3 == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mLynxContext.getResources().getDisplayMetrics().widthPixels, 1073741824);
        }
        updateViewport(iMakeMeasureSpec, i3);
        this.mClient.addClient(LynxEnv.inst().getLynxViewClient());
        this.mClient.addClient(new LogLynxViewClient());
        this.mInitEnd = System.currentTimeMillis();
        setMsTiming("createLynxStart", this.mInitStart, null);
        setMsTiming("createLynxEnd", this.mInitEnd, null);
        LLog.i("LynxTemplateRender", formatLynxMessage("create"));
        TraceEvent.endSection("TemplateRender.init");
    }

    public int obtainChild(int i, int i2, long j, boolean z) {
        return nativeObtainChild(this.mNativePtr, this.mNativeLifecycle, i, i2, j, z);
    }

    public void updateChild(int i, int i2, int i3, long j) {
        nativeUpdateChild(this.mNativePtr, this.mNativeLifecycle, i, i2, i3, j);
    }

    private void loadTemplate(byte[] bArr, TemplateData templateData, String str, NativeFacade.Callback callback, TimingOption timingOption) {
        loadTemplate(bArr, templateData, str, false, false, callback, timingOption);
    }

    public void scrollByListContainer(int i, float f, float f2, float f3, float f4) {
        nativeScrollByListContainer(this.mNativePtr, this.mNativeLifecycle, i, f, f2, f3, f4);
    }

    public void scrollToPosition(int i, int i2, float f, int i3, boolean z) {
        nativeScrollToPosition(this.mNativePtr, this.mNativeLifecycle, i, i2, f, i3, z);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        onTraceEventBegin("LynxTemplateRender.Layout");
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onLayout(z, i, i2, i3, i4);
        }
        onTraceEventEnd("LynxTemplateRender.Layout");
    }

    private void loadTemplate(byte[] bArr, Map<String, Object> map, String str, NativeFacade.Callback callback, TimingOption timingOption) {
        NativeFacade nativeFacade = this.mNativeFacade;
        if (nativeFacade != null && this.mNativePtr != 0) {
            if (bArr == null) {
                LLog.e("LynxTemplateRender", "Load Template with null template");
                return;
            }
            nativeFacade.setUrl(str);
            this.mNativeFacade.setCallback(callback);
            this.mNativeFacade.setSize(bArr.length);
            TemplateData templateDataFromMap = TemplateData.fromMap(map);
            templateDataFromMap.flush();
            templateDataFromMap.markConsumed();
            nativeLoadTemplate(str, bArr, 0, false, true, "", templateDataFromMap, timingOption);
            return;
        }
        LLog.e("LynxTemplateRender", "Load Template before inited");
    }

    private void loadTemplate(byte[] bArr, String str, String str2, NativeFacade.Callback callback, TimingOption timingOption) {
        NativeFacade nativeFacade = this.mNativeFacade;
        if (nativeFacade != null && this.mNativePtr != 0) {
            if (bArr == null) {
                LLog.e("LynxTemplateRender", "Load Template with null template");
                return;
            }
            nativeFacade.setUrl(str2);
            this.mNativeFacade.setCallback(callback);
            this.mNativeFacade.setSize(bArr.length);
            TemplateData templateDataFromString = TemplateData.fromString(str);
            templateDataFromString.flush();
            templateDataFromString.markConsumed();
            nativeLoadTemplate(str2, bArr, 0, false, true, "", templateDataFromString, timingOption);
            return;
        }
        LLog.e("LynxTemplateRender", "Load Template before inited");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadTemplate(byte[] r16, com.lynx.tasm.TemplateData r17, java.lang.String r18, boolean r19, boolean r20, com.lynx.tasm.NativeFacade.Callback r21, com.lynx.tasm.performance.TimingOption r22) {
        /*
            r15 = this;
            java.lang.String r5 = "LynxTemplateRender"
            r8 = r16
            if (r8 != 0) goto Lc
            java.lang.String r0 = "Load Template with null template"
            com.lynx.tasm.base.LLog.e(r5, r0)
            return
        Lc:
            r6 = r15
            com.lynx.tasm.NativeFacade r0 = r6.mNativeFacade
            if (r0 == 0) goto L60
            long r1 = r6.mNativePtr
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L60
            r13 = r17
            if (r13 == 0) goto L5d
            r13.flush()
            long r1 = r13.getNativePtr()
            java.lang.String r12 = r13.processorName()
            boolean r11 = r13.isReadOnly()
            r13.markConsumed()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L38
        L33:
            java.lang.String r0 = "Load Template with zero template data"
            com.lynx.tasm.base.LLog.e(r5, r0)
        L38:
            com.lynx.tasm.NativeFacade r0 = r6.mNativeFacade
            r7 = r18
            r0.setUrl(r7)
            com.lynx.tasm.NativeFacade r0 = r6.mNativeFacade
            r1 = r21
            r0.setCallback(r1)
            com.lynx.tasm.NativeFacade r1 = r6.mNativeFacade
            int r0 = r8.length
            r1.setSize(r0)
            com.lynx.devtoolwrapper.LynxDevtool r0 = r6.mDevTool
            if (r0 == 0) goto L53
            r0.LIZLLL(r7)
        L53:
            r14 = r22
            r10 = r20
            r9 = r19
            r6.nativeLoadTemplate(r7, r8, r9, r10, r11, r12, r13, r14)
            return
        L5d:
            r12 = 0
            r11 = 0
            goto L33
        L60:
            java.lang.String r0 = "Load Template before inited"
            com.lynx.tasm.base.LLog.e(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.LynxTemplateRender.loadTemplate(byte[], com.lynx.tasm.TemplateData, java.lang.String, boolean, boolean, com.lynx.tasm.NativeFacade$Callback, com.lynx.tasm.performance.TimingOption):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadTemplateBundle(com.lynx.tasm.TemplateBundle r21, java.lang.String r22, com.lynx.tasm.TemplateData r23, boolean r24, boolean r25, com.lynx.tasm.NativeFacade.Callback r26, com.lynx.tasm.performance.TimingOption r27) {
        /*
            r20 = this;
            r4 = r20
            com.lynx.tasm.NativeFacade r0 = r4.mNativeFacade
            java.lang.String r3 = "LynxTemplateRender"
            if (r0 == 0) goto La5
            long r5 = r4.mNativePtr
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto La5
            if (r21 == 0) goto L87
            boolean r0 = r21.isValid()
            if (r0 == 0) goto L87
            r17 = r23
            if (r17 == 0) goto L81
            r17.flush()
            long r13 = r17.getNativePtr()
            java.lang.String r16 = r17.processorName()
            boolean r15 = r17.isReadOnly()
            r17.markConsumed()
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 != 0) goto L37
        L32:
            java.lang.String r0 = "LoadTemplateBundle with zero templateData"
            com.lynx.tasm.base.LLog.e(r3, r0)
        L37:
            com.lynx.tasm.NativeFacade r0 = r4.mNativeFacade
            r9 = r22
            r0.setUrl(r9)
            com.lynx.tasm.NativeFacade r0 = r4.mNativeFacade
            r1 = r26
            r0.setCallback(r1)
            com.lynx.tasm.NativeFacade r1 = r4.mNativeFacade
            int r0 = r21.getTemplateSize()
            r1.setSize(r0)
            com.lynx.devtoolwrapper.LynxDevtool r0 = r4.mDevTool
            if (r0 == 0) goto L55
            r0.LIZLLL(r9)
        L55:
            com.lynx.tasm.PageConfig r2 = r21.getPageConfig()
            com.lynx.tasm.behavior.LynxContext r1 = r4.mLynxContext
            com.lynx.tasm.behavior.ILynxUIRenderer r0 = r4.lynxUIRenderer()
            com.lynx.tasm.PageConfig.attachPageConfig(r2, r1, r0)
            java.lang.String r3 = "ffiStart"
            long r0 = java.lang.System.currentTimeMillis()
            r2 = r27
            r2.setTiming(r3, r0)
            long r5 = r4.mNativePtr
            long r7 = r4.mNativeLifecycle
            long r10 = r21.getNativePtr()
            com.lynx.react.bridge.JavaOnlyMap r19 = r2.toJavaOnlyMap()
            r12 = r24
            r18 = r25
            nativeLoadTemplateBundleByPreParsedData(r5, r7, r9, r10, r12, r13, r15, r16, r17, r18, r19)
            return
        L81:
            r16 = 0
            r15 = 0
            r13 = 0
            goto L32
        L87:
            java.lang.String r2 = "LoadTemplateBundle with null bundle or invalid bundle"
            com.lynx.tasm.base.LLog.e(r3, r2)
            com.lynx.tasm.LynxError r1 = new com.lynx.tasm.LynxError
            r0 = 10205(0x27dd, float:1.43E-41)
            r1.<init>(r0, r2)
            if (r21 != 0) goto La0
            java.lang.String r0 = "bundle is null"
        L97:
            r1.setRootCause(r0)
            com.lynx.tasm.NativeFacade r0 = r4.mNativeFacade
            r0.reportError(r1)
            return
        La0:
            java.lang.String r0 = r21.getErrorMessage()
            goto L97
        La5:
            java.lang.String r0 = "LoadTemplateBundle before inited"
            com.lynx.tasm.base.LLog.e(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.LynxTemplateRender.loadTemplateBundle(com.lynx.tasm.TemplateBundle, java.lang.String, com.lynx.tasm.TemplateData, boolean, boolean, com.lynx.tasm.NativeFacade$Callback, com.lynx.tasm.performance.TimingOption):void");
    }

    private void initPiper(LynxModuleFactory lynxModuleFactory, LynxResourceLoader lynxResourceLoader, boolean z, boolean z2, boolean z3, String str, boolean z4, ILynxUIRenderer iLynxUIRenderer) {
        TraceEvent.beginSection("TemplateRender.initPiper");
        initPiperInternal(lynxModuleFactory, lynxResourceLoader, z, z2, z3, str, z4, iLynxUIRenderer);
        TraceEvent.endSection("TemplateRender.initPiper");
    }

    private void nativeLoadTemplate(String str, byte[] bArr, int i, boolean z, boolean z2, String str2, TemplateData templateData, TimingOption timingOption) {
        long nativePtr;
        ILynxSecurityService iLynxSecurityService = (ILynxSecurityService) LynxServiceCenter.inst().getService(ILynxSecurityService.class);
        if (iLynxSecurityService != null) {
            timingOption.setTiming("verifyTasmStart", System.currentTimeMillis());
            SecurityResult securityResultVerifyTASM = iLynxSecurityService.verifyTASM(this.mLynxView, bArr, str, ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE);
            timingOption.setTiming("verifyTasmEnd", System.currentTimeMillis());
            if (!securityResultVerifyTASM.isVerified()) {
                this.mNativeFacade.reportError(new LynxError(10701, securityResultVerifyTASM.getErrorMsg()));
                return;
            }
        }
        timingOption.setTiming("ffiStart", System.currentTimeMillis());
        if (templateData == null) {
            nativePtr = 0;
        } else {
            nativePtr = templateData.getNativePtr();
        }
        nativeLoadTemplateByPreParsedData(this.mNativePtr, this.mNativeLifecycle, str, bArr, i, z, nativePtr, z2, str2, templateData, timingOption.toJavaOnlyMap());
    }

    private void initPiperInternal(LynxModuleFactory lynxModuleFactory, LynxResourceLoader lynxResourceLoader, boolean z, boolean z2, boolean z3, String str, boolean z4, ILynxUIRenderer iLynxUIRenderer) {
        this.mNativeFacade.setModuleFactory(lynxModuleFactory);
        if (z) {
            LLog.i("LynxTemplateRender", "force use quick js engine");
        } else {
            LLog.i("LynxTemplateRender", "useQuickJSEngine is false");
        }
        nativeInitRuntime(this.mNativePtr, lynxResourceLoader, lynxModuleFactory, getGroupID(), getPreloadJSPath(), str, LynxBackgroundRuntimeOptions.calcRuntimeFlags(z2, z, z4, z3, null, null), iLynxUIRenderer.getUIDelegatePtr());
        String jSGroupThreadNameIfNeed = getJSGroupThreadNameIfNeed();
        WeakReference<LynxContext> lynxContext = this.mNativeFacade.getLynxContext();
        if (this.mNativeFacade.getEnableJSRuntime()) {
            this.mJSProxy = new JSProxy(this.mNativePtr, lynxContext, jSGroupThreadNameIfNeed);
        }
        this.mNativeFacade.setJSProxy(this.mJSProxy);
        if (lynxContext.get() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set JSGroupThreadName to lynx context: ");
            sb.append(jSGroupThreadNameIfNeed);
            LLog.i("LynxTemplateRender", StringBuilderCache.release(sb));
            lynxContext.get().setJSGroupThreadName(jSGroupThreadNameIfNeed);
        }
        this.mEngineProxy = new LynxEngineProxy(this.mNativePtr);
        this.mNativeFacade.setEngineProxy(this.mEngineProxy);
    }
}
