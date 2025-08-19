package com.bytedance.vmsdk.worker;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.BuildConfig;
import com.bytedance.vmsdk.VmSdk;
import com.bytedance.vmsdk.inspector_new.InspectorClientNew;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.monitor.VmSdkMonitor;
import com.bytedance.vmsdk.net.INetCallback;
import com.bytedance.vmsdk.net.Request;
import com.bytedance.vmsdk.net.Response;
import com.bytedance.vmsdk.registry.JavaScriptFunction;
import com.bytedance.vmsdk.registry.JavaScriptModule;
import com.bytedance.vmsdk.registry.JavaScriptRegistry;
import com.bytedance.vmsdk.settings.SettingsManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class JsWorker {
    public static boolean isInitialised;
    public boolean isIcuInitialised;
    public EngineType mEngineType;
    public IWorkerExceptionDelegate mExceptionDelegate;
    public InspectorClient mInspectorClient;
    public InspectorClientNew mInspectorClientNew;
    public JavaScriptRegistry mJavaScriptModuleRegistry;
    public JSModuleManager mModuleManager;
    public AtomicLong mNativeWorkerPtr;
    public IWorkerCallback mOnErrorCallback;
    public IWorkerCallback mOnMessageCallback;
    public int mSrcID;
    public IWorkerDelegate mWorkerDelegate;

    /* loaded from: classes32.dex */
    public enum EngineType {
        QUICKJS,
        V8
    }

    private native void nativeBind(long j, int i, int i2);

    public static native long nativeCreateWorker(JsWorker jsWorker, long j, JSModuleManager jSModuleManager, String str, boolean z, String str2);

    private native void nativeEvaluateCodeCache(long j, byte[] bArr);

    public static native void nativeEvaluateJavaScript(long j, String str, String str2, boolean z);

    public static native byte[] nativeGenCodeCache(String str, long j);

    private native long nativeGetNapiEnv(long j);

    public static native void nativeInitInspector(long j, InspectorClient inspectorClient);

    public static native void nativeInitInspectorFactory(long j);

    public static native void nativeInitQJSWebAssembly(long j, long j2);

    private native Object nativeInvokeJavaScriptFunction(long j, String str, JavaOnlyArray javaOnlyArray, char c);

    private native Object nativeInvokeJavaScriptModule(long j, String str, String str2, JavaOnlyArray javaOnlyArray, char c);

    private native void nativeOnCloseInspectorSession(long j);

    private native void nativeOnInspectorMessage(long j, String str);

    private native void nativeOnJSRunner(long j, Runnable runnable);

    private native void nativeOnJSRunnerAtFront(long j, Runnable runnable);

    private native void nativeOnJSRunnerDelay(long j, Runnable runnable, long j2);

    private native void nativeOnOpenInspectorSession(long j);

    private native void nativeOnPlatformRunner(long j, Runnable runnable);

    private native void nativeOnWorkerRunner(long j, Runnable runnable);

    public static native void nativePostMessage(long j, String str);

    public static native void nativeRegisterDelegateFunction(long j);

    public static native void nativeReject(long j, String str, long j2);

    public static native void nativeResolve(long j, Response response, long j2);

    private native void nativeSetExceptionDelegate(long j, IWorkerExceptionDelegate iWorkerExceptionDelegate);

    private native void nativeSetProperties(long j, JavaOnlyMap javaOnlyMap);

    public static native void nativeTerminate(long j);

    public static native void nativeV8PipeInit(long j, long[] jArr);

    public static void v8pipeInit(long[] jArr) {
    }

    public static boolean isIsInitialised() {
        return isInitialised;
    }

    public EngineType EngineType() {
        return this.mEngineType;
    }

    public IWorkerExceptionDelegate getDelegate() {
        return this.mExceptionDelegate;
    }

    public InspectorClientNew getInspectorClient() {
        return this.mInspectorClientNew;
    }

    public JSModuleManager getModuleManager() {
        return this.mModuleManager;
    }

    public int id() {
        return this.mSrcID;
    }

    public boolean isIsIcuInitialised() {
        return this.isIcuInitialised;
    }

    public JsWorker() {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        EngineType engineType = EngineType.QUICKJS;
        this.mEngineType = engineType;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        init(null, engineType, null, false, "unknown_android", false, false, false);
    }

    public JsWorker(JSModuleManager jSModuleManager) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        EngineType engineType = EngineType.QUICKJS;
        this.mEngineType = engineType;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        init(jSModuleManager, engineType, null, false, "unknown_android", false, false, false);
    }

    private boolean workDelegateExists() {
        if (this.mWorkerDelegate != null) {
            return true;
        }
        return false;
    }

    public long getNativePtr() {
        return this.mNativeWorkerPtr.get();
    }

    public boolean isRunning() {
        if (this.mNativeWorkerPtr.get() != 0) {
            return true;
        }
        return false;
    }

    public void onCloseInspectorSession() {
        if (isRunning()) {
            nativeOnCloseInspectorSession(this.mNativeWorkerPtr.get());
        }
    }

    public void onOpenInspectorSession() {
        if (isRunning()) {
            nativeOnOpenInspectorSession(this.mNativeWorkerPtr.get());
        }
    }

    public static boolean initializeWithoutThrow() {
        String[] strArr = {"quick", "napi", "worker"};
        int i = 0;
        do {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(strArr[i]);
            i++;
        } while (i < 3);
        isInitialised = true;
        return true;
    }

    private void registerICU() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("icu");
            postOnJSRunner(new Runnable() { // from class: X.1GBY
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$registerICU$0();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.wo.jsw4", "registerICU", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static long getWasmRegisterFunctionPtr() {
        try {
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.vmsdk.wasm.RegisterWebAssembly").getMethod("registerWebAssembly", new Class[0]), null, new Object[0])).longValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.wo.jsw4", "getWasmRegisterFunctionPtr", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static boolean initDevtool() {
        boolean z = false;
        try {
            Long l = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.vmsdk.devtool.DevtoolManager").getMethod("initialize", new Class[0]), null, new Object[0]);
            if (l == null || l.longValue() == 0) {
                return false;
            }
            nativeInitInspectorFactory(l.longValue());
            z = true;
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.wo.jsw4", "initDevtool", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }

    public static boolean initialize() {
        String[] strArr = {"quick", "napi", "worker"};
        int i = 0;
        boolean z = false;
        do {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(strArr[i]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vms.wo.jsw4", "ini", "java/lang/Throwable", ProfileManager.VERSION);
                z = true;
            }
            i++;
        } while (i < 3);
        isInitialised = !z;
        return !z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerICU$0() {
        long jNativeGetNapiEnv = nativeGetNapiEnv(this.mNativeWorkerPtr.get());
        if (jNativeGetNapiEnv != 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.vmsdk.icu.RegisterICU").getMethod("nativeRegisterICUInNapiEnv", Long.TYPE), null, new Object[]{Long.valueOf(jNativeGetNapiEnv)});
                this.isIcuInitialised = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.wo.jsw4", "lambda$registerICU$0", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void terminate() {
        if (this.mOnMessageCallback != null) {
            this.mOnMessageCallback = null;
        }
        if (this.mOnErrorCallback != null) {
            this.mOnErrorCallback = null;
        }
        InspectorClient inspectorClient = this.mInspectorClient;
        if (inspectorClient != null) {
            inspectorClient.destroy();
        }
        InspectorClientNew inspectorClientNew = this.mInspectorClientNew;
        if (inspectorClientNew != null) {
            inspectorClientNew.release();
            this.mInspectorClientNew = null;
        }
        JSModuleManager jSModuleManager = this.mModuleManager;
        if (jSModuleManager != null) {
            jSModuleManager.destroy();
            this.mModuleManager = null;
        }
        if (this.mNativeWorkerPtr.get() != 0) {
            isInitialised = false;
            long andSet = this.mNativeWorkerPtr.getAndSet(0L);
            if (andSet != 0) {
                nativeTerminate(andSet);
            }
        }
    }

    public void setInspectorClient(InspectorClientNew inspectorClientNew) {
        this.mInspectorClientNew = inspectorClientNew;
    }

    public void setOnErrorCallback(IWorkerCallback iWorkerCallback) {
        this.mOnErrorCallback = iWorkerCallback;
    }

    public void setOnMessageCallback(IWorkerCallback iWorkerCallback) {
        this.mOnMessageCallback = iWorkerCallback;
    }

    private void SendInspectorResponse(String str) {
        InspectorClientNew inspectorClientNew = this.mInspectorClientNew;
        if (inspectorClientNew != null) {
            inspectorClientNew.sendResponse(str);
        }
    }

    private void onError(String str) {
        IWorkerCallback iWorkerCallback = this.mOnErrorCallback;
        if (iWorkerCallback != null) {
            iWorkerCallback.execute(str);
        }
    }

    private void onMessage(String str) {
        IWorkerCallback iWorkerCallback = this.mOnMessageCallback;
        if (iWorkerCallback != null) {
            iWorkerCallback.execute(str);
        }
    }

    public static boolean preLoadPlugin(String str) {
        return VmSdk.preloadPlugin(str);
    }

    public <T extends JavaScriptFunction> T getJavaScriptFunction(Class<T> cls) {
        return (T) this.mJavaScriptModuleRegistry.getJavaScriptFunction(this, cls);
    }

    public <T extends JavaScriptModule> T getJavaScriptModule(Class<T> cls) {
        return (T) this.mJavaScriptModuleRegistry.getJavaScriptModule(this, cls);
    }

    private String FetchJsWithUrlSync(String str) {
        IWorkerDelegate iWorkerDelegate = this.mWorkerDelegate;
        if (iWorkerDelegate != null) {
            return iWorkerDelegate.fetchWithUrlSync(str);
        }
        return "";
    }

    public void evaluateCodeCache(byte[] bArr) {
        if (isRunning()) {
            nativeEvaluateCodeCache(this.mNativeWorkerPtr.get(), bArr);
        }
    }

    public void initV8Pipe(long[] jArr) {
        if (jArr != null && jArr.length > 3) {
            nativeV8PipeInit(this.mNativeWorkerPtr.get(), jArr);
        }
    }

    public void onInspectorMessage(String str) {
        if (isRunning()) {
            nativeOnInspectorMessage(this.mNativeWorkerPtr.get(), str);
        }
    }

    public void postMessage(String str) {
        if (isRunning()) {
            nativePostMessage(this.mNativeWorkerPtr.get(), str);
        }
    }

    public void postOnJSRunner(Runnable runnable) {
        if (isRunning()) {
            nativeOnJSRunner(this.mNativeWorkerPtr.get(), runnable);
        }
    }

    public void postOnJSRunnerAtFront(Runnable runnable) {
        if (isRunning()) {
            nativeOnJSRunnerAtFront(this.mNativeWorkerPtr.get(), runnable);
        }
    }

    public void postOnWorkerRunner(Runnable runnable) {
        if (isRunning()) {
            nativeOnWorkerRunner(this.mNativeWorkerPtr.get(), runnable);
        }
    }

    public void setWorkerDelegate(IWorkerDelegate iWorkerDelegate) {
        this.mWorkerDelegate = iWorkerDelegate;
        if (iWorkerDelegate != null) {
            nativeRegisterDelegateFunction(this.mNativeWorkerPtr.get());
        }
    }

    public static String getCacheFilePath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/woker_code_cache.bin");
        return StringBuilderCache.release(sb);
    }

    public static boolean initializeWithPlugin2(String str) {
        try {
            boolean zLoadWorkerLibrary = VmSdk.loadWorkerLibrary(str);
            if (!isInitialised) {
                isInitialised = zLoadWorkerLibrary;
            }
            return zLoadWorkerLibrary;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.wo.jsw4", "initializeWithPlugin2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public void evaluateJavaScript(String str) {
        if (isRunning()) {
            nativeEvaluateJavaScript(this.mNativeWorkerPtr.get(), str, null, false);
        }
    }

    public void initInspector(InspectorClient inspectorClient) {
        InspectorClient inspectorClient2 = this.mInspectorClient;
        if (inspectorClient2 != null) {
            inspectorClient2.destroy();
        }
        this.mInspectorClient = inspectorClient;
        nativeInitInspector(this.mNativeWorkerPtr.get(), inspectorClient);
    }

    public void postOnPlatformRunner(Runnable runnable) {
        if (this.mNativeWorkerPtr.get() != 0) {
            nativeOnPlatformRunner(this.mNativeWorkerPtr.get(), runnable);
        }
    }

    public void setDelegate(IWorkerExceptionDelegate iWorkerExceptionDelegate) {
        if (iWorkerExceptionDelegate != null && this.mNativeWorkerPtr.get() != 0) {
            this.mExceptionDelegate = iWorkerExceptionDelegate;
            nativeSetExceptionDelegate(this.mNativeWorkerPtr.get(), iWorkerExceptionDelegate);
        }
    }

    public void setGlobalProperties(JavaOnlyMap javaOnlyMap) {
        if (javaOnlyMap != null && javaOnlyMap.size() > 0 && isRunning()) {
            nativeSetProperties(this.mNativeWorkerPtr.get(), javaOnlyMap);
        }
    }

    public static boolean initializeWithPlugin(String str) {
        boolean z;
        try {
            boolean zLoadQuickJsLibrary = VmSdk.loadQuickJsLibrary();
            boolean zLoadWorkerLibrary = VmSdk.loadWorkerLibrary(str);
            if (!isInitialised) {
                if (zLoadQuickJsLibrary && zLoadWorkerLibrary) {
                    z = true;
                } else {
                    z = false;
                }
                isInitialised = z;
            }
            if (!zLoadQuickJsLibrary || !zLoadWorkerLibrary) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.wo.jsw4", "initializeWithPlugin", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public JsWorker(InitParams initParams) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        this.mEngineType = EngineType.QUICKJS;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        init(initParams.jsModuleManager(), initParams.engineType(), initParams.codeCachePath(), initParams.enableMultiThread(), initParams.bizName(), initParams.enableInspector(), initParams.enableIcu(), initParams.initWasm());
    }

    public static byte[] genCodeCache(String str, EngineType engineType) {
        long j;
        if (engineType == EngineType.QUICKJS) {
            j = 0;
        } else {
            j = 1;
        }
        return nativeGenCodeCache(str, j);
    }

    public void bind(int i, int i2) {
        this.mSrcID = i;
        nativeBind(this.mNativeWorkerPtr.get(), i, i2);
    }

    public void evaluateJavaScriptWithException(String str, String str2) {
        if (isRunning()) {
            nativeEvaluateJavaScript(this.mNativeWorkerPtr.get(), str, str2, true);
        }
    }

    public void postOnJSRunnerDelay(Runnable runnable, long j) {
        if (this.mNativeWorkerPtr.get() != 0) {
            nativeOnJSRunnerDelay(this.mNativeWorkerPtr.get(), runnable, j);
        }
    }

    public void evaluateJavaScript(String str, String str2) {
        if (isRunning()) {
            nativeEvaluateJavaScript(this.mNativeWorkerPtr.get(), str, str2, false);
        }
    }

    public void initWebAssembly(final long j, EngineType engineType) {
        if (!BuildConfig.ENABLE_WASM.booleanValue()) {
            return;
        }
        try {
            if (engineType == EngineType.QUICKJS) {
                postOnJSRunner(new Runnable() { // from class: com.bytedance.vmsdk.worker.JsWorker.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        JsWorker.nativeInitQJSWebAssembly(j, JsWorker.this.mNativeWorkerPtr.get());
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.wo.jsw4", "initWebAssembly", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        this.mEngineType = EngineType.QUICKJS;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        init(jSModuleManager, engineType, null, false, "unknown_android", false, false, false);
    }

    public void registerModule(String str, Class<? extends JSModule> cls, Object obj) {
        if (this.mModuleManager != null && isRunning()) {
            this.mModuleManager.registerModule(str, cls, obj);
        }
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType, String str) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        this.mEngineType = EngineType.QUICKJS;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/woker_code_cache.bin");
        init(jSModuleManager, engineType, StringBuilderCache.release(sb), false, "unknown_android", false, false, false);
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType, boolean z) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        this.mEngineType = EngineType.QUICKJS;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        init(jSModuleManager, engineType, null, z, "unknown_android", false, false, false);
    }

    public Object invokeJavaScriptFunction(String str, JavaOnlyArray javaOnlyArray, char c, boolean z) {
        if (isRunning()) {
            return nativeInvokeJavaScriptFunction(this.mNativeWorkerPtr.get(), str, javaOnlyArray, c);
        }
        return null;
    }

    public Object invokeJavaScriptModule(String str, String str2, JavaOnlyArray javaOnlyArray, char c) {
        if (isRunning()) {
            return nativeInvokeJavaScriptModule(this.mNativeWorkerPtr.get(), str, str2, javaOnlyArray, c);
        }
        return null;
    }

    private void Fetch(String str, String str2, byte[] bArr, final long j) {
        JSONObject jSONObject;
        if (this.mWorkerDelegate != null) {
            try {
                if (str2.isEmpty()) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(str2);
                }
                this.mWorkerDelegate.loadAsync(new Request(str, jSONObject, bArr), new INetCallback<Response>() { // from class: com.bytedance.vmsdk.worker.JsWorker.2
                    @Override // com.bytedance.vmsdk.net.INetCallback
                    public void execute(Response response) {
                        if (JsWorker.this.isRunning()) {
                            JsWorker.nativeResolve(JsWorker.this.mNativeWorkerPtr.get(), response, j);
                        }
                    }
                }, new INetCallback<Throwable>() { // from class: com.bytedance.vmsdk.worker.JsWorker.3
                    @Override // com.bytedance.vmsdk.net.INetCallback
                    public void execute(Throwable th) {
                        if (JsWorker.this.isRunning()) {
                            JsWorker.nativeReject(JsWorker.this.mNativeWorkerPtr.get(), th.getMessage(), j);
                        }
                    }
                });
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.wo.jsw4", "Fetch", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType, String str, boolean z) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        this.mEngineType = EngineType.QUICKJS;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/woker_code_cache.bin");
        init(jSModuleManager, engineType, StringBuilderCache.release(sb), z, "unknown_android", false, false, false);
    }

    public JsWorker(JSModuleManager jSModuleManager, EngineType engineType, String str, boolean z, String str2) {
        this.mNativeWorkerPtr = new AtomicLong(0L);
        this.mEngineType = EngineType.QUICKJS;
        this.mSrcID = -1;
        this.isIcuInitialised = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/woker_code_cache.bin");
        init(jSModuleManager, engineType, StringBuilderCache.release(sb), z, str2, false, false, false);
    }

    private void init(JSModuleManager jSModuleManager, EngineType engineType, String str, boolean z, String str2, boolean z2, boolean z3, boolean z4) {
        long j;
        String str3 = str;
        if (!isInitialised) {
            initialize();
        }
        if (engineType == EngineType.QUICKJS) {
            j = 0;
        } else {
            j = 1;
        }
        this.mEngineType = engineType;
        if (!SettingsManager.inst().getSettingsFromCache("vmsdk_enable_codecache")) {
            str3 = null;
        }
        this.mNativeWorkerPtr.set(nativeCreateWorker(this, j, jSModuleManager, str3, z, str2));
        if (z3) {
            registerICU();
        }
        this.mJavaScriptModuleRegistry = new JavaScriptRegistry();
        this.mModuleManager = jSModuleManager;
        if (z2) {
            this.mInspectorClientNew = new InspectorClientNew(this);
        } else {
            this.mInspectorClientNew = null;
        }
        if (z4) {
            long wasmRegisterFunctionPtr = getWasmRegisterFunctionPtr();
            if (wasmRegisterFunctionPtr != 0) {
                initWebAssembly(wasmRegisterFunctionPtr, this.mEngineType);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("biz_name", str2);
            jSONObject.put("init_worker", true);
            jSONObject.put("vmsdk_android_version", VmSdk.getVmsdkAndroidVersion());
            VmSdkMonitor.monitorEvent("JsWorker", jSONObject, (JSONObject) null, (JSONObject) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.wo.jsw4", "in", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
