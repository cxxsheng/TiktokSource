package com.tt.miniapp.jsbridge;

import X.C0IZT;
import X.InterfaceC1782540wNV;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.StartUpPendingLog;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.LoadScriptSample;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.unicorn.Unicorn;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.Library;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.IJsRuntimeProfiler;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS197S1200000_11;
import kotlin.jvm.internal.ALambdaS199S0101000_11;
import kotlin.jvm.internal.ALambdaS22S1500000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS362S0300000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS93S1200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class JsRuntime implements JsThreadCallback {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger JSC_ID = new AtomicInteger(0);
    public final BaseBundleModel baseBundle;
    public final Context context;
    public final JscCreateInfo createInfo;
    public final boolean enableNativBridge;
    public final JscLoadFileStatistics fileStatistics;
    public final Lazy handleJsMemoryLow$delegate;
    public Boolean isHelSDk;
    public final boolean isLynxMergeRuntime;
    public final AtomicBoolean isReleased;
    public final JsBridge jsBridge;
    public final Lazy jscLoader$delegate;
    public final int jscPortId;
    public HashSet<PuppetValue<Event>> mExeJsSuspendTask;
    public String mInspectId;
    public JsEngine mJsEngine;
    public long mJsEnv;
    public Thread mJsThread;
    public BdpHandler mJsThreadHandler;
    public final AbsentValue<Event> mJscLoadValue;
    public final String mJscPortIdStr;
    public final ConcurrentHashMap<String, JsFileResult> mLoadJsResult;
    public final Lazy manualLoadJsFileEnable$delegate;
    public volatile Event rejectEvalError;
    public final JscType type;
    public UniApp uniApp;
    public AbsentValue<Boolean> waitJsQuit;

    public void exeJscRunError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public abstract BdpAppContext getAppContext();

    public abstract IJsRuntimeDebugger getDebugger();

    public abstract Function1<ObjectSerializer, Unit> getInitV8Env(BaseBundleModel baseBundleModel);

    public String getJsCoreFileName() {
        return "tma-core.js";
    }

    public abstract IJsRuntimeProfiler getProfiler();

    public abstract JSONObject getRuntimeV8Env(BdpAppContext bdpAppContext);

    public int getTimelineType() {
        return 1;
    }

    public void jscFatal(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void jscQuit() {
    }

    public void jscSetUp(JsScopedContext ctx, JsObject global) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(global, "global");
    }

    public void loadCoreJsEnd(JsScopedContext ctx, Throwable th) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public void loadCoreJsStart() {
    }

    public void logApiInvoke(String eventName, long j, JSONObject callbackDataJson) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callbackDataJson, "callbackDataJson");
    }

    public abstract void publish(String str, String str2, int i);

    public void sendJscRunError(String str, String str2, int i, int i2) {
    }

    public final JscCreateInfo getCreateInfo() {
        return this.createInfo;
    }

    public String getInspectId() {
        return this.mInspectId;
    }

    public final long getJsEnv() {
        return this.mJsEnv;
    }

    public final Handler getJsHandler() {
        return this.mJsThreadHandler;
    }

    public final JscCreateInfo getJscCreateInfo() {
        return this.createInfo;
    }

    public final HashSet<PuppetValue<Event>> getMExeJsSuspendTask() {
        return this.mExeJsSuspendTask;
    }

    public final JsEngine getMJsEngine() {
        return this.mJsEngine;
    }

    public final Thread getMJsThread() {
        return this.mJsThread;
    }

    public final BdpHandler getMJsThreadHandler() {
        return this.mJsThreadHandler;
    }

    public final AbsentValue<Event> getMJscLoadValue() {
        return this.mJscLoadValue;
    }

    public String getMJscPortIdStr() {
        return this.mJscPortIdStr;
    }

    public final UniApp getUniApp() {
        return this.uniApp;
    }

    public final Boolean isHelSDk() {
        return this.isHelSDk;
    }

    public boolean isLynxMergeRuntime() {
        return this.isLynxMergeRuntime;
    }

    public final AtomicBoolean isReleased() {
        return this.isReleased;
    }

    public final UniApp uniApp() {
        return this.uniApp;
    }

    public final boolean getHandleJsMemoryLowForTest() {
        return getHandleJsMemoryLow();
    }

    public final String getJsCoreFileNameTest() {
        return getJsCoreFileName();
    }

    public final Chain<Unit> flushCodeCache() {
        return jscReady().map(new ALambdaS948S0100000_11(this, 524));
    }

    public final boolean getHandleJsMemoryLow() {
        return ((Boolean) this.handleJsMemoryLow$delegate.getValue()).booleanValue();
    }

    public final JscLoader getJscLoader() {
        return (JscLoader) this.jscLoader$delegate.getValue();
    }

    public final boolean getManualLoadJsFileEnable() {
        return ((Boolean) this.manualLoadJsFileEnable$delegate.getValue()).booleanValue();
    }

    public boolean inJsThread() {
        if (ThreadMethodProxy.currentThread() == this.mJsThread) {
            return true;
        }
        return false;
    }

    /* renamed from: isHelSDk, reason: collision with other method in class */
    public final boolean m1059isHelSDk() {
        return Intrinsics.areEqual(this.isHelSDk, Boolean.TRUE);
    }

    public final boolean isJscReady() {
        if (getJsCoreLoadDuration() >= 0) {
            return true;
        }
        return false;
    }

    public void stopThread() {
        Looper looper;
        BdpHandler bdpHandler = this.mJsThreadHandler;
        if (bdpHandler != null && (looper = bdpHandler.getLooper()) != null) {
            ThreadMethodProxy.quit(looper);
        }
    }

    public static final class JsFileResult {
        public boolean isInPreload;
        public final JsFileExeTs jsExeTs = new JsFileExeTs();
        public String from = "client";
        public String xPluginId = "";
        public boolean isAsyncRead = true;
        public final AbsentValue<Throwable> postResult = new AbsentValue<>();
        public final AbsentValue<Throwable> exeResult = new AbsentValue<>();

        public final boolean isExeFinish() {
            if (this.exeResult.getValue() == null && this.exeResult.getError() == null) {
                return false;
            }
            return true;
        }
    }

    public JscLoader createJscLoader() {
        BdpLogger.i("JsRuntime", "create jsLoader");
        return new MiniAppJsLoader(this.context, this);
    }

    public final Event getErrorEvent() {
        AbsentValue<Event>.Value<Event> value = this.mJscLoadValue.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    public final long getVm() {
        JsEngine jsEngine = this.mJsEngine;
        if (jsEngine != null) {
            return jsEngine.vm;
        }
        logError("JsRuntime", "#getVm (error: jscontext is null)");
        return 0L;
    }

    static {
        Companion.AnonymousClass1 anonymousClass1;
        if (!((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).isMiniAppPluginFreeLaunch().booleanValue() && (anonymousClass1 = Companion.AnonymousClass1.INSTANCE) != null) {
            try {
                try {
                    anonymousClass1.loadLibrary("bdp_yuvutil");
                } catch (Exception unused) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bdp_yuvutil");
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void cleanup() {
        logInfo("JsRuntime", "#cleanup");
        this.waitJsQuit.setValueIfAbsent(Boolean.TRUE);
        UniApp uniApp = this.uniApp;
        Intrinsics.checkNotNull(uniApp);
        uniApp.destroy();
        this.uniApp = null;
        this.mJsThread = null;
        this.mJsThreadHandler = null;
        jscQuit();
        JsEngine jsEngine = this.mJsEngine;
        if (jsEngine != null) {
            jsEngine.detachNAPIEnv(this.mJsEnv);
        }
        this.mJsEngine = null;
    }

    public final long getJsCoreLoadDuration() {
        if (this.createInfo.getJsCoreStartTs() == -1 || this.createInfo.getJsCoreEndTs() == -1) {
            return -1L;
        }
        return Math.max(-1L, this.createInfo.getJsCoreEndTs() - this.createInfo.getJsCoreStartTs());
    }

    public Chain<Event> jscReady() {
        if (this.isReleased.get()) {
            Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(189));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("jscReady lock");
        return chainCreate.joinIfAbsent(this.mJscLoadValue, new ALambdaS948S0100000_11(this, 526));
    }

    public void release() {
        Chain<N> map = jscReady().map(new ALambdaS948S0100000_11(this, 527));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 528);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.jsbridge.JsRuntime$release$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public void setupThread() {
        if (this.mJsThread != null) {
            return;
        }
        synchronized (this) {
            if (this.mJsThread != null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TmaJsThread-");
            sb.append(this.jscPortId);
            JsThread jsThread = new JsThread(StringBuilderCache.release(sb), this);
            ThreadMethodProxy.start(jsThread);
            this.mJsThread = jsThread;
        }
    }

    public static final class Companion {

        /* renamed from: com.tt.miniapp.jsbridge.JsRuntime$Companion$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC1782540wNV {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // X.InterfaceC1782540wNV
            public final void loadLibrary(String str) {
                Library.load(str);
            }
        }

        public final void registerFuntions2Js(JsScopedContext ctx, JsObject ttJSCore, JsBridge jsBridge) throws SecurityException {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(ttJSCore, "ttJSCore");
            Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("JsRuntime", "registFuntions2Js--------prepare---- ");
            }
            Method[] methods = JsBridge.class.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "methods");
            for (Method method : methods) {
                Jscore jscore = (Jscore) method.getAnnotation(Jscore.class);
                if (jscore != null) {
                    ctx.createFunction(jsBridge, method);
                    ttJSCore.set(method.getName());
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("JsRuntime", "registFuntions2Js", "registFuntions2Js finish : method name is:", method.getName(), "&jsfunctionname = ", jscore.jsfunctionname());
                    }
                } else if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("JsRuntime", "registFuntions2Js method :", method.getName(), " ignored ");
                }
            }
            ctx.createBridgeCallback(jsBridge);
            ttJSCore.set("call");
        }
    }

    public final void setHelSDk(Boolean bool) {
        this.isHelSDk = bool;
    }

    public final void setMJsEngine(JsEngine jsEngine) {
        this.mJsEngine = jsEngine;
    }

    public final void setMJsThread(Thread thread) {
        this.mJsThread = thread;
    }

    public final void setMJsThreadHandler(BdpHandler bdpHandler) {
        this.mJsThreadHandler = bdpHandler;
    }

    public final void setUniApp(UniApp uniApp) {
        this.uniApp = uniApp;
    }

    public final void setJscLoadValue(Event event) {
        this.mJscLoadValue.setValueIfAbsent(event);
    }

    public final void setMExeJsSuspendTask(HashSet<PuppetValue<Event>> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.mExeJsSuspendTask = hashSet;
    }

    public final JsFileResult getLoadJsResult(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        return this.mLoadJsResult.get(src);
    }

    public final void loadCoreJsForTest(JsScopedContext ctx) throws InterruptedException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        loadCoreJs(ctx);
    }

    public final Chain<Event> notifyWebViewReady(int i) {
        return jscReady().map(new ALambdaS199S0101000_11(this, i, 1));
    }

    public void onJsLoaded(LoadScriptSample sample) {
        Intrinsics.checkNotNullParameter(sample, "sample");
        this.fileStatistics.calc(sample);
    }

    public final void postOnJsc(JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        postOnJsc("", callback);
    }

    public final void dumpJsStackIfTimeout(long j) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO(j);
        chainCreate.waitIfAbsent(this.waitJsQuit, j).certain(new ALambdaS998S0100000_11(this, 52)).start();
    }

    private final JsFileResult getOrCreateLoadJsResult(String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            JsFileResult jsFileResultComputeIfAbsent = this.mLoadJsResult.computeIfAbsent(str, new Function() { // from class: com.tt.miniapp.jsbridge.JsRuntime.getOrCreateLoadJsResult.1
                @Override // java.util.function.Function
                public final JsFileResult apply(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new JsFileResult();
                }
            });
            Intrinsics.checkNotNullExpressionValue(jsFileResultComputeIfAbsent, "{\n            mLoadJsRes…)\n            }\n        }");
            return jsFileResultComputeIfAbsent;
        }
        JsFileResult jsFileResult = this.mLoadJsResult.get(str);
        if (jsFileResult != null) {
            return jsFileResult;
        }
        JsFileResult jsFileResult2 = new JsFileResult();
        JsFileResult jsFileResultPutIfAbsent = this.mLoadJsResult.putIfAbsent(str, jsFileResult2);
        if (jsFileResultPutIfAbsent == null) {
            return jsFileResult2;
        }
        return jsFileResultPutIfAbsent;
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void createJsEngineFailed(Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        StartUpPendingLog.LIZ.LIZIZ();
        logError("JsRuntime", "#createJsEngineFailed", e);
        this.mJscLoadValue.setValueIfAbsent(new ErrorCodeEvent(ErrorCode.JSCORE.TMA_JS_ENGINE_ERROR, "createJsEngineFailed", e, null));
        uploadEngineCreateError(e);
    }

    public final boolean isJsFileExeSuc(String src) {
        AbsentValue<Throwable> absentValue;
        AbsentValue<Throwable>.Value<Throwable> value;
        Intrinsics.checkNotNullParameter(src, "src");
        JsFileResult jsFileResult = this.mLoadJsResult.get(src);
        if (jsFileResult == null || (absentValue = jsFileResult.exeResult) == null || (value = absentValue.getValue()) == null || value.getV() != null) {
            return false;
        }
        return true;
    }

    public final boolean isJsFilePostSuc(String src) {
        AbsentValue<Throwable> absentValue;
        AbsentValue<Throwable>.Value<Throwable> value;
        Intrinsics.checkNotNullParameter(src, "src");
        JsFileResult jsFileResult = this.mLoadJsResult.get(src);
        if (jsFileResult == null || (absentValue = jsFileResult.postResult) == null || (value = absentValue.getValue()) == null || value.getV() != null) {
            return false;
        }
        return true;
    }

    public Chain<Event> prepareEnv(final BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return exeJsTaskIfNot(EnumJsType.PrepareEnv.INSTANCE.toSrcString(), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.prepareEnv.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) {
                JsRuntime jsRuntime = JsRuntime.this;
                Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                jsRuntime.sendToJSC(ctx, "onAppServiceReady", JsRuntime.this.getRuntimeV8Env(appContext));
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(19));
    }

    public File transformSrcToFile(EnumJsType type) {
        String path;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof EnumJsType.JsFileType) || !StringsKt__StringsJVMKt.startsWith$default(type.name, "file:", false, 2, null) || (path = Uri.parse(type.name).getPath()) == null) {
            return null;
        }
        return new File(path);
    }

    public final void uploadEngineCreateError(Throwable t2) throws JSONException {
        Intrinsics.checkNotNullParameter(t2, "t");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", Log.getStackTraceString(t2));
            AppBrandMonitor.statusRate(getAppContext(), null, null, "mp_js_engine_create_error", 0, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.jsr1", "upengcer", "org/json/JSONException", ProfileManager.VERSION);
            logError("JsRuntime", "#uploadEngineCreateError (catch error)", e);
        }
    }

    public final void keyJsLoaded(String path) {
        Handler jsHandler;
        Intrinsics.checkNotNullParameter(path, "path");
        JsFileSourceHelper jsFileSourceHelper = JsFileSourceHelper.INSTANCE;
        JsFileFromInfo pathFrom = jsFileSourceHelper.parsePathFrom(path);
        if (jsFileSourceHelper.isFromInManual(pathFrom.from)) {
            if (Intrinsics.areEqual(pathFrom.fileName, getJsCoreFileName()) && (jsHandler = getJsHandler()) != null) {
                jsHandler.post(new Runnable() { // from class: com.tt.miniapp.jsbridge.JsRuntime.keyJsLoaded.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        JsEngine mJsEngine = JsRuntime.this.getMJsEngine();
                        if (mJsEngine != null) {
                            final JsRuntime jsRuntime = JsRuntime.this;
                            mJsEngine.run(new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.keyJsLoaded.1.1
                                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                                public final void run(JsScopedContext ctx) {
                                    JsRuntime jsRuntime2 = jsRuntime;
                                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                                    jsRuntime2.loadCoreJsDelegate(ctx);
                                }
                            });
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.mLoadJsResult.get(path) != null) {
            return;
        }
        JsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(path);
        orCreateLoadJsResult.postResult.setValueIfAbsent(null);
        orCreateLoadJsResult.exeResult.setValueIfAbsent(null);
    }

    public void loadCoreJs(JsScopedContext ctx) throws InterruptedException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load coreJs version:");
            sb.append(this.baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionInt());
            BdpLogger.d("JsRuntime", StringBuilderCache.release(sb));
        }
        ALambdaS842S0100000_11 aLambdaS842S0100000_11 = new ALambdaS842S0100000_11(this, 563);
        try {
            aLambdaS842S0100000_11.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.jsr1", "locorjs", "java/lang/Exception", ProfileManager.VERSION);
            logError("JsRuntime", "#loadCoreJs [invoke error -> retry]", e);
            Thread.sleep(500L);
            aLambdaS842S0100000_11.invoke();
        }
    }

    public final void loadCoreJsDelegate(JsScopedContext jsScopedContext) {
        ErrorCodeEvent errorCodeEvent;
        if (this.mJscLoadValue.getValue() != null) {
            return;
        }
        try {
            loadCoreJs(jsScopedContext);
            errorCodeEvent = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.j.jsr1", "loadCoreJsDelegate", "java/lang/Throwable", ProfileManager.VERSION);
            errorCodeEvent = new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CORE_EXECUTE_ERROR, "loadCoreJs Failed", th, null);
        }
        loadCoreJsEnd(jsScopedContext, errorCodeEvent);
        if (errorCodeEvent == null) {
            logInfo("JsRuntime", "#setup (loadCoreJs success)");
        } else {
            sendJscRunError(errorCodeEvent.toString(), "unCaughtScriptError", 0, 0);
            logError("JsRuntime", "##setup (loadCoreJs failed)", errorCodeEvent);
        }
        this.createInfo.setJsCoreEndTs(System.currentTimeMillis());
        this.mJscLoadValue.setValueIfAbsent(errorCodeEvent);
    }

    public final void onFatalErrorEvent(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onFatalErrorEvent (js engine fatal error) msg=");
        sb.append(msg);
        logError("JsRuntime", StringBuilderCache.release(sb));
        this.mJscLoadValue.setValueIfAbsent(new ErrorCodeEvent(ErrorCode.JSCORE.TMA_JS_ENGINE_ERROR, msg, null, null));
        this.jsBridge.release();
        UniApp uniApp = this.uniApp;
        if (uniApp != null) {
            uniApp.destroy();
            this.uniApp = null;
        }
        JsEngine jsEngine = this.mJsEngine;
        if (jsEngine != null) {
            jsEngine.detachNAPIEnv(this.mJsEnv);
            this.mJsEngine = null;
        }
        Thread thread = this.mJsThread;
        if (thread != null) {
            ThreadMethodProxy.setName(thread, "LeakedTMAJsThread");
            this.mJsThread = null;
        }
        BdpHandler bdpHandler = this.mJsThreadHandler;
        if (bdpHandler != null) {
            ThreadMethodProxy.quit(bdpHandler.getLooper());
            this.mJsThreadHandler = null;
        }
        jscFatal(msg);
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void setup(JsEngine engine) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.createInfo.setJsCoreStartTs(System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#setup jsc=");
        sb.append(this);
        logInfo("JsRuntime", StringBuilderCache.release(sb));
        BdpHandler bdpHandler = new BdpHandler();
        QmiHandler.setName2(bdpHandler, "JsRuntime_setup_handler");
        BdpHandler bdpHandler2 = bdpHandler;
        bdpHandler2.name = "JscHandler";
        this.mJsThreadHandler = bdpHandler2;
        this.mJsEngine = engine;
        Process.setThreadPriority(-20);
        JatoController.bindBigCore();
        this.mJsEnv = engine.attachNAPIEnv();
        this.uniApp = Unicorn.NewAppContext(getJscLoader(), this.mJsEnv, this.baseBundle);
        engine.setObserver(new JsEngine.Observer() { // from class: com.tt.miniapp.jsbridge.JsRuntime.setup.1
            @Override // com.he.jsbinding.JsEngine.Observer
            public void onEvent(int i, String str) {
                if (i == 1 && JsRuntime.this.getHandleJsMemoryLow()) {
                    JsRuntime jsRuntime = JsRuntime.this;
                    if (str == null) {
                        str = "unknown error";
                    }
                    jsRuntime.onFatalErrorEvent(str);
                }
            }
        });
        engine.run(new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.setup.2
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) throws SecurityException {
                JsRuntime.this.logInfo("JsRuntime", "#setup, ctx=" + jsScopedContext);
                JsObject jsObjectGlobal = jsScopedContext.global();
                JsRuntime jsRuntime = JsRuntime.this;
                Function1<ObjectSerializer, Unit> initV8Env = jsRuntime.getInitV8Env(jsRuntime.baseBundle);
                try {
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        com.bytedance.unisus.unicorn.V8Serializer v8Serializer = new com.bytedance.unisus.unicorn.V8Serializer(byteBufferAlloc, 1);
                        v8Serializer.value((Function1<? super ObjectSerializer, Unit>) initV8Env);
                        jsScopedContext.pushSerialized(v8Serializer.crop());
                        BufferPool.release(byteBufferAlloc);
                    } catch (Throwable th) {
                        BufferPool.release(byteBufferAlloc);
                        throw th;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.tt.m.j.JsRuntime$setup$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("JsRuntime", th2);
                    new JsObjectSerializer(jsScopedContext).value((Function1<? super ObjectSerializer, Unit>) initV8Env);
                }
                jsObjectGlobal.set("Env");
                JsObject ttJSCore = jsScopedContext.createObject();
                Companion companion = JsRuntime.Companion;
                Intrinsics.checkNotNullExpressionValue(ttJSCore, "ttJSCore");
                companion.registerFuntions2Js(jsScopedContext, ttJSCore, JsRuntime.this.jsBridge);
                jsObjectGlobal.set("ttJSCore", ttJSCore);
                jsObjectGlobal.set("IsAppConnected", false);
                JsRuntime.this.jscSetUp(jsScopedContext, jsObjectGlobal);
                JsRuntime.this.loadCoreJsStart();
                if (!JsRuntime.this.getManualLoadJsFileEnable()) {
                    JsRuntime.this.loadCoreJsDelegate(jsScopedContext);
                }
            }
        });
    }

    public final Chain<Throwable> exeInJsc(String trace, JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return exeInJsc(trace, callback, null, null);
    }

    public final void setLoadJsResult(String path, JsFileResult result) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(result, "result");
        this.mLoadJsResult.put(path, result);
    }

    public final void webviewEvent(int i, UniApp.WebViewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        UniApp uniApp = this.uniApp;
        if (uniApp != null) {
            uniApp.webviewEvent(i, event);
        }
    }

    public final Chain<Throwable> callbackJsonToJsc(final int i, final JSONObject jSONObject) {
        return Chain.Companion.create().join(new Function2<Flow, Object, Chain<Throwable>>() { // from class: com.tt.miniapp.jsbridge.JsRuntime.callbackJsonToJsc.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<Throwable> invoke(Flow flow, Object obj) {
                Flow join = flow;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    final ByteBuffer byteBufferSerialize = V8Serializer.serialize(byteBufferAlloc, jSONObject);
                    final JsRuntime jsRuntime = this;
                    final int i2 = i;
                    return jsRuntime.exeInJsc("callbackJsonToJsc: CallHandler", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.callbackJsonToJsc.1.1
                        @Override // com.he.jsbinding.JsEngine.ScopeCallback
                        public final void run(JsScopedContext ctx) {
                            JsRuntime jsRuntime2 = jsRuntime;
                            Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                            int i3 = i2;
                            ByteBuffer serializedData = byteBufferSerialize;
                            Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                            jsRuntime2.callbackToJSC(ctx, i3, serializedData);
                        }
                    }).certain(new ALambdaS632S0200000_11(byteBufferAlloc, this, 6));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.j.JsRuntime$callbackJsonToJsc$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    BufferPool.release(byteBufferAlloc);
                    return Chain.Companion.simple(e);
                }
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(18));
    }

    public final Chain<Throwable> exeJsTaskIfNot(String src, JsEngine.ScopeCallback jscTask) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(jscTask, "jscTask");
        return exeJsIfNot(src, null, false, null, jscTask);
    }

    public final void postOnJsc(String trace, final Function1<? super JsScopedContext, Unit> callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        postOnJsc(trace, new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.postOnJsc.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext it) {
                Function1<JsScopedContext, Unit> function1 = callback;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                function1.invoke(it);
            }
        });
    }

    public final Chain<Throwable> callbackStringToJsc(final int i, final String str) {
        String strSubstring;
        if (BdpTrace.ENABLE && str != null && str.length() > 120) {
            strSubstring = str.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackStringToJsc:");
        sb.append(strSubstring);
        return exeInJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.callbackStringToJsc.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) throws Exception {
                try {
                    JsRuntime jsRuntime = JsRuntime.this;
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    int i2 = i;
                    String str2 = str;
                    if (jsRuntime.enableNativBridge) {
                        UniApp uniApp = jsRuntime.getUniApp();
                        Intrinsics.checkNotNull(uniApp);
                        if (str2 == null) {
                            str2 = "";
                        }
                        uniApp.invokeCallback(i2, str2);
                        return;
                    }
                    ctx.push(i2);
                    ctx.push(str2);
                    ctx.global().getObject("ttJSBridge").callMethod("invokeHandler", 2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.j.JsRuntime$callbackStringToJsc$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    JsRuntime.this.logError("JsRuntime", "#callbackStringToJsc error", e);
                    JsRuntime jsRuntime2 = JsRuntime.this;
                    String stackTraceString = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
                    jsRuntime2.monitorInvokeApiFailed("callbackStringToJsc", "invokeHandler", stackTraceString, 1);
                    throw e;
                }
            }
        });
    }

    public final void logInfo(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppContext appContext = getAppContext();
        if (appContext == null) {
            BdpLogger.i(tag, getMJscPortIdStr(), msg);
        } else {
            appContext.getLog().i(tag, msg, getMJscPortIdStr());
        }
    }

    public final void notifyLoadSubPkg(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#notifyLoadSubPkg (return: skip_encrypted) path=");
            sb.append(path);
            logInfo("JsRuntime", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#notifyLoadSubPkg path=");
        sb2.append(path);
        logInfo("JsRuntime", StringBuilderCache.release(sb2));
        UniApp uniApp = this.uniApp;
        if (uniApp != null) {
            uniApp.loadPackage(path);
        }
    }

    public final Chain<Throwable> postJsFileIfNot(String src, Long l) {
        Intrinsics.checkNotNullParameter(src, "src");
        JsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(src);
        AbsentValue<Throwable>.Value<Throwable> value = orCreateLoadJsResult.postResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        return Chain.Companion.create().joinIfAbsent(orCreateLoadJsResult.postResult, new ALambdaS109S1300000_11(this, src, l, orCreateLoadJsResult, 9));
    }

    public final void postOnJsc(String trace, JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        exeInJsc(trace, callback).start();
    }

    public final void runOnJsc(String trace, final JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (inJsThread()) {
            final JsEngine jsEngine = this.mJsEngine;
            if (jsEngine != null) {
                BdpPool.directRun(trace, new Callable() { // from class: com.tt.miniapp.jsbridge.JsRuntime.runOnJsc.1
                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        call();
                        return Unit.INSTANCE;
                    }

                    @Override // java.util.concurrent.Callable
                    public final void call() {
                        jsEngine.run(callback);
                    }
                });
                return;
            }
            throw new IllegalStateException("mJsContext can not be null!");
        }
        postOnJsc(trace, callback);
    }

    public final void logError(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppContext appContext = getAppContext();
        if (appContext == null) {
            BdpLogger.e(tag, getMJscPortIdStr(), msg);
        } else {
            appContext.getLog().e(tag, msg, getMJscPortIdStr());
        }
    }

    public final Chain<Event> notifyPageReady(final int i, final ByteBuffer stat, final long j) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        return jscReady().map(new Function2<Flow, Event, Event>() { // from class: com.tt.miniapp.jsbridge.JsRuntime.notifyPageReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Event invoke(Flow flow, Event event) {
                Flow map = flow;
                Event event2 = event;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                if (event2 == null) {
                    JsRuntime jsRuntime = JsRuntime.this;
                    int i2 = i;
                    ByteBuffer byteBuffer = stat;
                    long j2 = j;
                    UniApp uniApp = jsRuntime.getUniApp();
                    if (uniApp != null) {
                        uniApp.webviewReady(i2, byteBuffer, j2);
                    }
                    return null;
                }
                return event2;
            }
        });
    }

    private final void callbackToJSC(JsScopedContext jsScopedContext, int i, String str) {
        if (this.enableNativBridge) {
            UniApp uniApp = getUniApp();
            Intrinsics.checkNotNull(uniApp);
            if (str == null) {
                str = "";
            }
            uniApp.invokeCallback(i, str);
            return;
        }
        jsScopedContext.push(i);
        jsScopedContext.push(str);
        jsScopedContext.global().getObject("ttJSBridge").callMethod("invokeHandler", 2);
    }

    private final void sendToJSC(JsScopedContext jsScopedContext, String str, ByteBuffer byteBuffer) {
        if (this.enableNativBridge) {
            UniApp uniApp = getUniApp();
            Intrinsics.checkNotNull(uniApp);
            uniApp.sendToJSC(str, byteBuffer);
        } else {
            jsScopedContext.push(str);
            jsScopedContext.pushSerialized(byteBuffer);
            jsScopedContext.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
        }
    }

    public final void logError(String tag, String msg, Throwable err) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(err, "err");
        BdpAppContext appContext = getAppContext();
        if (appContext == null) {
            BdpLogger.e(tag, getMJscPortIdStr(), msg, err);
        } else {
            appContext.getLog().e(tag, msg, err, getMJscPortIdStr());
        }
    }

    public final Chain<Throwable> sendBufferDataToJsCore(final DataBuffer data, Long l, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(data, "data");
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendBufferDataToJsCore:");
        sb.append(data.getEvent());
        return exeInJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.sendBufferDataToJsCore.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) {
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                JsRuntime jsRuntime = this;
                DataBuffer dataBuffer = data;
                synchronized (atomicBoolean2) {
                    if (atomicBoolean2.get()) {
                        BdpLogger.d("JsRuntime", "sendBufferDataToJsCore: cache is released");
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    String event = dataBuffer.getEvent();
                    ByteBuffer serializedData = dataBuffer.getSerializedData();
                    if (jsRuntime.enableNativBridge) {
                        UniApp uniApp = jsRuntime.getUniApp();
                        Intrinsics.checkNotNull(uniApp);
                        uniApp.sendToJSC(event, serializedData);
                    } else {
                        ctx.push(event);
                        ctx.pushSerialized(serializedData);
                        ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                    }
                }
            }
        }, l, function0).certain(new ALambdaS362S0300000_11(atomicBoolean, this, data, 5));
    }

    public final Chain<Throwable> sendJsonDataToJsCore(String event, JSONObject param, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(param, "param");
        return Chain.Companion.create().join(new ALambdaS109S1300000_11(event, (String) param, (JSONObject) this, (JsRuntime) function0, (Function0<Unit>) 10)).certain(AFLambdaS473S0000000_11.get$arr$(20));
    }

    public final void callbackToJSC(JsScopedContext jsScopedContext, int i, ByteBuffer byteBuffer) {
        if (this.enableNativBridge) {
            UniApp uniApp = this.uniApp;
            Intrinsics.checkNotNull(uniApp);
            uniApp.invokeCallback(i, byteBuffer);
        } else {
            jsScopedContext.push(i);
            jsScopedContext.pushSerialized(byteBuffer);
            jsScopedContext.global().getObject("ttJSBridge").callMethod("callHandler", 2);
        }
    }

    public JsRuntime(Context context, BaseBundleModel baseBundle, JscType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(type, "type");
        this.context = context;
        this.baseBundle = baseBundle;
        this.type = type;
        this.enableNativBridge = NativeBridgeAB.available(baseBundle.getBaseBundleModel());
        this.jsBridge = new JsBridge(this);
        int iIncrementAndGet = JSC_ID.incrementAndGet();
        this.jscPortId = iIncrementAndGet;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.mInspectId = string;
        this.createInfo = new JscCreateInfo();
        this.handleJsMemoryLow$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(540));
        this.mExeJsSuspendTask = new HashSet<>();
        this.jscLoader$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 562));
        this.isReleased = new AtomicBoolean(false);
        this.mJscLoadValue = new AbsentValue<>();
        this.mLoadJsResult = new ConcurrentHashMap<>();
        this.fileStatistics = new JscLoadFileStatistics();
        this.manualLoadJsFileEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(541));
        this.waitJsQuit = new AbsentValue<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsc:");
        sb.append(iIncrementAndGet);
        this.mJscPortIdStr = StringBuilderCache.release(sb);
    }

    public final void sendToJSC(JsScopedContext jsScopedContext, String event, JSONObject data) {
        Intrinsics.checkNotNullParameter(jsScopedContext, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        try {
            ByteBuffer byteBufferSerialize = V8Serializer.serialize(byteBufferAlloc, data);
            Intrinsics.checkNotNullExpressionValue(byteBufferSerialize, "serialize(buf, data)");
            if (this.enableNativBridge) {
                UniApp uniApp = getUniApp();
                Intrinsics.checkNotNull(uniApp);
                uniApp.sendToJSC(event, byteBufferSerialize);
            } else {
                jsScopedContext.push(event);
                jsScopedContext.pushSerialized(byteBufferSerialize);
                jsScopedContext.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
            }
        } finally {
            BufferPool.release(byteBufferAlloc);
        }
    }

    public final Chain<Throwable> exeJsFileIfNot(String src, Long l, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(src, "src");
        return exeJsIfNot(src, l, z, function0, null);
    }

    public final void monitorInvokeApiFailed(String str, String str2, String str3, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventName", str);
            jSONObject.put("invokeMethodName", str2);
            jSONObject.put("errorMessage", str3);
            jSONObject.put("apiVersion", i);
            AppBrandMonitor.statusRate(getAppContext(), null, null, "mp_invoke_api_failed", 7000, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.jsr1", "moinv1apifai", "java/lang/Exception", ProfileManager.VERSION);
            logError("JsRuntime", "#monitorInvokeApiFailed (catch error)", e);
        }
    }

    private final void sendToJSC(JsScopedContext jsScopedContext, String str, String str2, Integer num) {
        int i;
        int iIntValue;
        if (this.enableNativBridge) {
            UniApp uniApp = getUniApp();
            Intrinsics.checkNotNull(uniApp);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            uniApp.sendToJSC(str, str2, iIntValue);
            return;
        }
        jsScopedContext.push(str);
        jsScopedContext.push(str2);
        if (num != null) {
            jsScopedContext.push(num.intValue());
            i = 3;
        } else {
            i = 2;
        }
        jsScopedContext.global().getObject("ttJSBridge").callMethod("subscribeHandler", i);
    }

    public final Chain<Throwable> exeInJsc(String trace, JsEngine.ScopeCallback callback, Long l, Function0<Unit> function0) {
        String strRelease;
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Event> chainJscReady = jscReady();
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exeInJsc;send post to jsc:");
            sb.append(trace);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        chainJscReady.trace(strRelease);
        Chain<Throwable> chainCertain = chainJscReady.map(new ALambdaS22S1500000_11(this, (JsRuntime) trace, (String) l, (Long) objectRef, (Ref.ObjectRef<Runnable>) function0, (Function0<Unit>) callback, (JsEngine.ScopeCallback) 2)).certain(new ALambdaS197S1200000_11(objectRef, (Ref.ObjectRef<Runnable>) this, (JsRuntime) trace, (String) 2));
        chainCertain.runOnAsync();
        return chainCertain;
    }

    public static /* synthetic */ Chain exeInJsc$default(JsRuntime jsRuntime, String str, JsEngine.ScopeCallback scopeCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "";
            }
            return jsRuntime.exeInJsc(str, scopeCallback);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exeInJsc");
    }

    public final Chain<Throwable> sendStringDataToJsCore(final String event, final String str, final Integer num, Long l, Function0<Unit> function0) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        if (BdpTrace.ENABLE && str != null && str.length() > 120) {
            strSubstring = str.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendStringDataToJsCore:");
        sb.append(event);
        sb.append(", data:");
        sb.append(strSubstring);
        return exeInJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.sendStringDataToJsCore.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) {
                int i;
                int iIntValue;
                JsRuntime jsRuntime = JsRuntime.this;
                Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                String str2 = event;
                String str3 = str;
                Integer num2 = num;
                if (jsRuntime.enableNativBridge) {
                    UniApp uniApp = jsRuntime.getUniApp();
                    Intrinsics.checkNotNull(uniApp);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    uniApp.sendToJSC(str2, str3, iIntValue);
                    return;
                }
                ctx.push(str2);
                ctx.push(str3);
                if (num2 != null) {
                    ctx.push(num2.intValue());
                    i = 3;
                } else {
                    i = 2;
                }
                ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", i);
            }
        }, l, function0).map(new ALambdaS85S2100000_11(this, event, str, 16));
    }

    private final Chain<Throwable> exeJsIfNot(final String str, final Long l, final boolean z, final Function0<Unit> function0, JsEngine.ScopeCallback scopeCallback) {
        final Function1 aLambdaS895S0100000_11;
        String absolutePath;
        final JsFileResult orCreateLoadJsResult = getOrCreateLoadJsResult(str);
        AbsentValue<Throwable>.Value<Throwable> value = orCreateLoadJsResult.exeResult.getValue();
        if (value != null) {
            return Chain.Companion.create(new ALambdaS93S1200000_11(str, (String) orCreateLoadJsResult, (JsFileResult) value, (AbsentValue<Throwable>.Value<Throwable>) 1));
        }
        final EnumJsType enumJsTypeFrom = EnumJsType.Companion.from(str);
        if (Intrinsics.areEqual(enumJsTypeFrom.prefix, "enum_js_file")) {
            File fileTransformSrcToFile = transformSrcToFile(enumJsTypeFrom);
            if (fileTransformSrcToFile != null && fileTransformSrcToFile.exists()) {
                aLambdaS895S0100000_11 = new ALambdaS234S0300000_11(enumJsTypeFrom, fileTransformSrcToFile, this, 18);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exeJsIfNot file not exist:");
                String absolutePath2 = null;
                if (fileTransformSrcToFile != null) {
                    absolutePath = fileTransformSrcToFile.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                sb.append(absolutePath);
                logInfo("JsRuntime", StringBuilderCache.release(sb));
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exeJsIfNot file:");
                if (fileTransformSrcToFile != null) {
                    absolutePath2 = fileTransformSrcToFile.getAbsolutePath();
                }
                sb2.append(absolutePath2);
                return companion.simple(new FileNotFoundException(StringBuilderCache.release(sb2)));
            }
        } else if (Intrinsics.areEqual(enumJsTypeFrom.prefix, "enum_js_task")) {
            aLambdaS895S0100000_11 = new ALambdaS234S0300000_11(scopeCallback, enumJsTypeFrom, this, 19);
        } else {
            aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(enumJsTypeFrom, 112);
        }
        if (function0 != null) {
            Chain.Companion.create().waitIfAbsent(orCreateLoadJsResult.postResult).map(new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.jsbridge.JsRuntime.exeJsIfNot.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                    Flow map = flow;
                    Throwable th2 = th;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    if (th2 == null) {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }
            }).start();
        }
        return Chain.Companion.create().joinIfAbsent(orCreateLoadJsResult.exeResult, new Function2<Flow, Object, Chain<Throwable>>() { // from class: com.tt.miniapp.jsbridge.JsRuntime.exeJsIfNot.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<Throwable> invoke(Flow flow, Object obj) {
                boolean zBooleanValue;
                Flow joinIfAbsent = flow;
                Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
                orCreateLoadJsResult.jsExeTs.startTs = System.currentTimeMillis();
                JsFileResult jsFileResult = orCreateLoadJsResult;
                Boolean bool = (Boolean) joinIfAbsent.get("__isInPreload_");
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                jsFileResult.isInPreload = zBooleanValue;
                ALambdaS140S1200000_11 aLambdaS140S1200000_11 = new ALambdaS140S1200000_11(orCreateLoadJsResult, this, str, 21);
                JsRuntime jsRuntime = this;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("exeJsIfNot:");
                sb3.append(str);
                String strRelease = StringBuilderCache.release(sb3);
                final JsFileResult jsFileResult2 = orCreateLoadJsResult;
                final EnumJsType enumJsType = enumJsTypeFrom;
                final boolean z2 = z;
                final JsRuntime jsRuntime2 = this;
                final Function1<JsScopedContext, Unit> function1 = aLambdaS895S0100000_11;
                return jsRuntime.exeInJsc(strRelease, new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntime.exeJsIfNot.3.1
                    @Override // com.he.jsbinding.JsEngine.ScopeCallback
                    public final void run(final JsScopedContext jsScopedContext) {
                        try {
                            jsFileResult2.jsExeTs.runTs = System.currentTimeMillis();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("exe_script_path:");
                            sb4.append(enumJsType.toSrcString());
                            String strRelease2 = StringBuilderCache.release(sb4);
                            final Function1<JsScopedContext, Unit> function12 = function1;
                            BdpPool.directRun(strRelease2, new Callable() { // from class: com.tt.miniapp.jsbridge.JsRuntime.exeJsIfNot.3.1.1
                                @Override // java.util.concurrent.Callable
                                public /* bridge */ /* synthetic */ Object call() {
                                    call();
                                    return Unit.INSTANCE;
                                }

                                @Override // java.util.concurrent.Callable
                                public final void call() {
                                    Function1<JsScopedContext, Unit> function13 = function12;
                                    JsScopedContext ctx = jsScopedContext;
                                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                                    function13.invoke(ctx);
                                }
                            });
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.tt.m.j.JsRuntime$exeJsIfNot$3$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                if (z2) {
                                    JsRuntime jsRuntime3 = jsRuntime2;
                                    C0IZT EXT_AFTER_RELEASE = C0IZT.h;
                                    Intrinsics.checkNotNullExpressionValue(EXT_AFTER_RELEASE, "EXT_AFTER_RELEASE");
                                    jsRuntime3.rejectEvalError = new ErrorCodeEvent(EXT_AFTER_RELEASE, "Reject eval js, has error", th, null);
                                    JsRuntime jsRuntime4 = jsRuntime2;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("#exeJsFileIfNot failToReject src:");
                                    sb5.append(enumJsType.toSrcString());
                                    jsRuntime4.logError("JsRuntime", StringBuilderCache.release(sb5), th);
                                }
                                throw th;
                            } finally {
                                jsFileResult2.jsExeTs.finishTs = System.currentTimeMillis();
                            }
                        }
                    }
                }, l, aLambdaS140S1200000_11).certain(new ALambdaS197S1200000_11(orCreateLoadJsResult, this, str, 3));
            }
        }).map(new ALambdaS230S1100000_11(str, orCreateLoadJsResult, 95));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Chain sendBufferDataToJsCore$default(JsRuntime jsRuntime, DataBuffer dataBuffer, Long l, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                l = null;
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            return jsRuntime.sendBufferDataToJsCore(dataBuffer, l, function0);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendBufferDataToJsCore");
    }

    public final void initAppInfo(String mpId, String version, long j, String versionType, String techType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(techType, "techType");
        UniApp uniApp = this.uniApp;
        if (uniApp != null) {
            uniApp.initAppInfo(mpId, version, j, versionType, techType, z, z2);
        }
    }
}
