package com.tt.miniapp.jsworker;

import X.InterfaceC1782540wNV;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.Library;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.JsThread;
import com.tt.miniapp.jsbridge.JscLoader;
import com.tt.miniapp.jsbridge.Jscore;
import com.tt.miniapp.jsbridge.NativeBridgeAB;
import com.tt.miniapp.jsbridge.V8Serializer;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.util.PageUtil;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS199S0101000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsWorker {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger JSC_ID = new AtomicInteger(0);
    public final BaseBundleModel baseBundle;
    public final Context context;
    public final boolean enableNativBridge;
    public final AtomicBoolean isReleased;
    public final Object jsWorkerLock;
    public final JsWorker$jscCallback$1 jscCallback;
    public final JsWorker$jscLoader$1 jscLoader;
    public HashSet<PuppetValue<Throwable>> mExeJsSuspendTask;
    public long mJsCoreEndRt;
    public long mJsCoreStartRt;
    public JsEngine mJsEngine;
    public long mJsEnv;
    public JsThread mJsThread;
    public BdpHandler mJsThreadHandler;
    public final AbsentValue<Event> mJscLoadValue;
    public final ConcurrentHashMap<String, JsFileResult> mLoadJsResult;
    public final LinkedHashMap<String, PreLaunchJsStatus> mWorkerLoadPreLaunchJsStatusMap;
    public String preloadId;
    public UniApp uniApp;
    public final WorkerBridge workerBridge;
    public final int workerPortId;
    public final String workerPortIdStr;

    public static final class JsFileResult {
        public final AbsentValue<Throwable> postResult = new AbsentValue<>();
        public final AbsentValue<Throwable> exeResult = new AbsentValue<>();
    }

    public final String getJsCoreFileName() {
        return "tma-worker.js";
    }

    public final BaseBundleModel getBaseBundle() {
        return this.baseBundle;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Handler getJsHandler() {
        return this.mJsThreadHandler;
    }

    public final String getPreloadId() {
        return this.preloadId;
    }

    public final WorkerBridge getWorkerBridge() {
        return this.workerBridge;
    }

    public final boolean inJsThread() {
        if (ThreadMethodProxy.currentThread() == this.mJsThread) {
            return true;
        }
        return false;
    }

    static {
        Companion.AnonymousClass1 anonymousClass1 = Companion.AnonymousClass1.INSTANCE;
        if (anonymousClass1 != null) {
            try {
                try {
                    anonymousClass1.loadLibrary("bdp_yuvutil");
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bdp_yuvutil");
            }
        }
    }

    public final long getJsCoreLoadDuration() {
        long j = this.mJsCoreStartRt;
        if (j == -1) {
            return -1L;
        }
        long j2 = this.mJsCoreEndRt;
        if (j2 == -1) {
            return -1L;
        }
        return Math.max(-1L, j2 - j);
    }

    private final List<PreLaunchJsStatus> getPreLaunchJsFinishList() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            for (Map.Entry<String, PreLaunchJsStatus> entry : this.mWorkerLoadPreLaunchJsStatusMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().getStatus(), PreLaunchJsStatus.Status.InjectPreLaunchJs.INSTANCE)) {
                    arrayList.add(entry.getValue());
                }
            }
        }
        return arrayList;
    }

    public final void release() {
        Chain<N> map = workerReady().map(new ALambdaS948S0100000_11(this, 572));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 573);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.jsworker.JsWorker$release$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void setupThread() {
        if (this.mJsThread != null) {
            return;
        }
        synchronized (this) {
            if (this.mJsThread != null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TmaJsWorker-");
            sb.append(this.workerPortId);
            JsThread jsThread = new JsThread(StringBuilderCache.release(sb), this.jscCallback);
            ThreadMethodProxy.start(jsThread);
            this.mJsThread = jsThread;
        }
    }

    public final Chain<Event> workerReady() {
        if (this.isReleased.get()) {
            Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(205));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("workerReady lock");
        return chainCreate.joinIfAbsent(this.mJscLoadValue, new ALambdaS948S0100000_11(this, 577));
    }

    public final Chain<Integer> removePreLaunchJs() {
        if (this.mWorkerLoadPreLaunchJsStatusMap.size() <= 5) {
            return Chain.Companion.simple(0);
        }
        List<PreLaunchJsStatus> preLaunchJsFinishList = getPreLaunchJsFinishList();
        if (preLaunchJsFinishList.size() <= 5) {
            return Chain.Companion.simple(0);
        }
        return Chain.Companion.create().asList(new ALambdaS948S0100000_11(preLaunchJsFinishList.subList(0, preLaunchJsFinishList.size() - 5), (List<? extends PkgReader>) 574)).eachJoin(new ALambdaS948S0100000_11(this, 575)).map((AnonymousClass3) new Function2<Flow, List<? extends Boolean>, Integer>() { // from class: com.tt.miniapp.jsworker.JsWorker.removePreLaunchJs.3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Flow flow, List<? extends Boolean> list) {
                Flow map = flow;
                List<? extends Boolean> l = list;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(l, "l");
                int i = 0;
                if (!(l instanceof Collection) || !l.isEmpty()) {
                    Iterator<T> it = l.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                return Integer.valueOf(i);
            }
        });
    }

    public static final class Companion {

        /* renamed from: com.tt.miniapp.jsworker.JsWorker$Companion$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC1782540wNV {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // X.InterfaceC1782540wNV
            public final void loadLibrary(String str) {
                Library.load(str);
            }
        }

        public final void registerFuntions2Js(JsScopedContext ctx, JsObject ttJSCore, WorkerBridge jsBridge) throws SecurityException {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(ttJSCore, "ttJSCore");
            Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("JsWorker", "registFuntions2Js--------prepare---- ");
            }
            Method[] methods = WorkerBridge.class.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "methods");
            for (Method method : methods) {
                Jscore jscore = (Jscore) method.getAnnotation(Jscore.class);
                if (jscore != null) {
                    ctx.createFunction(jsBridge, method);
                    ttJSCore.set(method.getName());
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("JsWorker", "registFuntions2Js", "registFuntions2Js finish : method name is:", method.getName(), "&jsfunctionname = ", jscore.jsfunctionname());
                    }
                } else if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("JsWorker", "registFuntions2Js method :", method.getName(), " ignored ");
                }
            }
            ctx.createBridgeCallback(jsBridge);
            ttJSCore.set("call");
        }
    }

    public final void setPreloadId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preloadId = str;
    }

    public final PreLaunchJsStatus getPreLaunchJsStatus(String str) {
        PreLaunchJsStatus preLaunchJsStatus;
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            preLaunchJsStatus = this.mWorkerLoadPreLaunchJsStatusMap.get(str);
        }
        return preLaunchJsStatus;
    }

    public final Chain<Event> notifyWebViewReady(int i) {
        return workerReady().map(new ALambdaS199S0101000_11(this, i, 5));
    }

    public final void putPreLaunchJsStatus(PreLaunchJsStatus preLaunchJsStatus) {
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            this.mWorkerLoadPreLaunchJsStatusMap.put(preLaunchJsStatus.fileName, preLaunchJsStatus);
        }
    }

    public final boolean hasInjectPreLaunchJs(String fileName) {
        boolean z;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            if (this.mWorkerLoadPreLaunchJsStatusMap.get(fileName) == null) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public final Chain<Throwable> onAppStrategyInit(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return Chain.Companion.create().join(new ALambdaS587S0200000_11(this, appContext, 238));
    }

    public final Chain<Throwable> onStrategyLifeCycle(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Chain.Companion.create().join(new ALambdaS587S0200000_11(this, data, 239));
    }

    public final void removePreLaunchJsStatus(PreLaunchJsStatus preLaunchJsStatus) {
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            this.mWorkerLoadPreLaunchJsStatusMap.remove(preLaunchJsStatus.fileName);
        }
    }

    public final void unRegisterJsBridge(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.workerBridge.unRegisterJsBridge(uniqueId);
        releasePrefetch(uniqueId).start();
    }

    private final JsFileResult getOrCreateLoadJsResult(String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            JsFileResult jsFileResultComputeIfAbsent = this.mLoadJsResult.computeIfAbsent(str, new Function() { // from class: com.tt.miniapp.jsworker.JsWorker.getOrCreateLoadJsResult.1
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

    private final Chain<Boolean> releasePrefetch(String str) {
        PreLaunchJsStatus preLaunchJsStatusFindPreLaunchJsStatus = findPreLaunchJsStatus(str);
        if (preLaunchJsStatusFindPreLaunchJsStatus == null) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(preLaunchJsStatusFindPreLaunchJsStatus.fileName);
        Chain chainJoin = chainCreate.join(new ALambdaS180S1200000_11(this, str, preLaunchJsStatusFindPreLaunchJsStatus, 44));
        chainJoin.unlock(preLaunchJsStatusFindPreLaunchJsStatus.fileName);
        return chainJoin;
    }

    public final Chain<Throwable> injectRegulusJs(byte[] fileData) {
        Intrinsics.checkNotNullParameter(fileData, "fileData");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnOWN();
        chainCreate.trace("injectRegulusJs task");
        chainCreate.lock(this.jsWorkerLock);
        Chain<N> chainJoin = chainCreate.join(new ALambdaS587S0200000_11(this, fileData, 237));
        chainJoin.unlock(this.jsWorkerLock);
        return chainJoin.certain((AnonymousClass2) new Function3() { // from class: com.tt.miniapp.jsworker.JsWorker.injectRegulusJs.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                Flow certain = (Flow) obj;
                Object obj4 = (Void) obj2;
                Throwable th = (Throwable) obj3;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#injectRegulusJs result: ");
                sb.append(obj4);
                sb.append(", ");
                sb.append(th);
                BdpLogger.i("JsWorker", StringBuilderCache.release(sb));
                if (obj4 != null) {
                    return (Throwable) obj4;
                }
                return th;
            }
        });
    }

    public final void loadCoreJs(JsScopedContext jsScopedContext) throws Exception {
        BdpLogger.d("JsWorker", "load coreJs");
        try {
            new ALambdaS536S0200000_11(this, jsScopedContext, 124).invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.jsw.jsw4", "locorjs", "java/lang/Exception", ProfileManager.VERSION);
            logError("JsWorker", "#loadCoreJs [invoke error -> retry]", e);
            throw e;
        }
    }

    private final PreLaunchJsStatus findPreLaunchJsStatus(String str) {
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            for (Map.Entry<String, PreLaunchJsStatus> entry : this.mWorkerLoadPreLaunchJsStatusMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().getUniqueId(), str) && Intrinsics.areEqual(entry.getValue().getStatus(), PreLaunchJsStatus.Status.HandlePreLaunchJs.INSTANCE)) {
                    return entry.getValue();
                }
            }
            return null;
        }
    }

    public final boolean canReleaseWorker(boolean z) {
        int i;
        synchronized (this.mWorkerLoadPreLaunchJsStatusMap) {
            i = 0;
            for (Map.Entry<String, PreLaunchJsStatus> entry : this.mWorkerLoadPreLaunchJsStatusMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().getStatus(), PreLaunchJsStatus.Status.HandlePreLaunchJs.INSTANCE) && entry.getValue().getUniqueId() == null) {
                    i++;
                }
            }
        }
        if ((!z || (this.mWorkerLoadPreLaunchJsStatusMap.size() != 0 && !AppContextManager.getAllAppContext().isEmpty())) && i < 5) {
            return false;
        }
        return true;
    }

    public final void registerJsBridge(String str, JsBridge jsBridge) {
        this.workerBridge.registerJsBridge(str, jsBridge);
    }

    public final Chain<Throwable> callbackJsonToJsc(final int i, final JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return exeInJsc("callbackJsonToJsc: CallHandler", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker.callbackJsonToJsc.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                JSONObject jSONObject = data;
                JsWorker jsWorker = this;
                int i2 = i;
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    ByteBuffer serializedData = V8Serializer.serialize(byteBufferAlloc, jSONObject);
                    if (jsWorker.enableNativBridge) {
                        UniApp uniApp = jsWorker.uniApp;
                        Intrinsics.checkNotNull(uniApp);
                        Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                        uniApp.invokeCallback(i2, serializedData);
                    } else {
                        jsScopedContext.push(i2);
                        jsScopedContext.pushSerialized(serializedData);
                        jsScopedContext.global().getObject("ttJSBridge").callMethod("invokeHandler", 2);
                    }
                } finally {
                    BufferPool.release(byteBufferAlloc);
                }
            }
        }).certain(new ALambdaS998S0100000_11(this, 71));
    }

    public final void logInfo(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.i(tag, this.workerPortIdStr, msg);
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
                BdpPool.directRun(trace, new Callable() { // from class: com.tt.miniapp.jsworker.JsWorker.runOnJsc.1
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
        exeInJsc(trace, callback).start();
    }

    public final Chain<Throwable> sendJsonDataToJsCore(final String event, final JSONObject param) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJsonDataToJsCore:");
        sb.append(event);
        return exeInJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker.sendJsonDataToJsCore.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) {
                JsWorker jsWorker = JsWorker.this;
                Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                String str = event;
                JSONObject jSONObject = param;
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    ByteBuffer serializedData = V8Serializer.serialize(byteBufferAlloc, jSONObject);
                    if (jsWorker.enableNativBridge) {
                        UniApp uniApp = jsWorker.uniApp;
                        Intrinsics.checkNotNull(uniApp);
                        Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                        uniApp.sendToJSC(str, serializedData);
                    } else {
                        ctx.push(str);
                        ctx.pushSerialized(serializedData);
                        ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                    }
                } finally {
                    BufferPool.release(byteBufferAlloc);
                }
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(31));
    }

    public final Chain<Throwable> callbackStringToJsc(final int i, final String data) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(data, "data");
        if (BdpTrace.ENABLE && data.length() > 120) {
            strSubstring = data.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = data;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackStringToJsc:");
        sb.append(strSubstring);
        return exeInJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker.callbackStringToJsc.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                JsWorker jsWorker = JsWorker.this;
                if (jsWorker.enableNativBridge) {
                    UniApp uniApp = jsWorker.uniApp;
                    Intrinsics.checkNotNull(uniApp);
                    int i2 = i;
                    String str = data;
                    if (str == null) {
                        str = "";
                    }
                    uniApp.invokeCallback(i2, str);
                    return;
                }
                jsScopedContext.push(i);
                jsScopedContext.push(data);
                jsScopedContext.global().getObject("ttJSBridge").callMethod("invokeHandler", 2);
            }
        }).certain(new ALambdaS998S0100000_11(this, 72));
    }

    public final Chain<Throwable> exeInJsc(String trace, JsEngine.ScopeCallback callback) {
        String strRelease;
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Chain<Event> chainWorkerReady = workerReady();
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exeInJsc;send post to jsc:");
            sb.append(trace);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        chainWorkerReady.trace(strRelease);
        Chain<Throwable> chainCertain = chainWorkerReady.map(new ALambdaS180S1200000_11(this, trace, callback, 42)).certain(new ALambdaS244S1100000_11(this, trace, 5));
        chainCertain.runOnAsync();
        return chainCertain;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.tt.miniapp.jsworker.JsWorker$jscLoader$1] */
    public JsWorker(final Context context, final BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        this.context = context;
        this.baseBundle = baseBundle;
        this.preloadId = "";
        this.mWorkerLoadPreLaunchJsStatusMap = new LinkedHashMap<>(0, 0.75f, true);
        this.jsWorkerLock = new Object();
        int iIncrementAndGet = JSC_ID.incrementAndGet();
        this.workerPortId = iIncrementAndGet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("worker:");
        sb.append(iIncrementAndGet);
        this.workerPortIdStr = StringBuilderCache.release(sb);
        this.mJscLoadValue = new AbsentValue<>();
        this.isReleased = new AtomicBoolean(false);
        this.workerBridge = new WorkerBridge(this);
        this.mJsCoreStartRt = -1L;
        this.mJsCoreEndRt = -1L;
        this.enableNativBridge = NativeBridgeAB.available(baseBundle.getBaseBundleModel());
        this.mExeJsSuspendTask = new HashSet<>();
        this.jscLoader = new JscLoader(context, baseBundle) { // from class: com.tt.miniapp.jsworker.JsWorker$jscLoader$1
            @Override // com.bytedance.unisus.bridge.UniBridge
            public void onSample(ByteBuffer buf) {
                Intrinsics.checkNotNullParameter(buf, "buf");
            }

            @Override // com.bytedance.unisus.bridge.UniBridge
            public void publish(int i, String event, String data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                WorkerBridge workerBridge = this.this$0.getWorkerBridge();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(i);
                sb2.append(']');
                workerBridge.publish(event, data, StringBuilderCache.release(sb2));
            }
        };
        this.jscCallback = new JsWorker$jscCallback$1(this);
        this.mLoadJsResult = new ConcurrentHashMap<>();
    }

    public final Chain<Throwable> injectPreLaunchJs(MiniAppFileDao fileDao, String pagePath) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#injectPreLaunchJs (start) appId=");
        sb.append(fileDao.metaInfo.appId);
        BdpLogger.i("JsWorker", StringBuilderCache.release(sb));
        String filename = PreLaunchJsStatus.Companion.getFilename(fileDao);
        PreLaunchJsStatus preLaunchJsStatus = getPreLaunchJsStatus(filename);
        if (preLaunchJsStatus != null && preLaunchJsStatus.getStatus().compareTo(PreLaunchJsStatus.Status.Create.INSTANCE) > 0) {
            return Chain.Companion.create().map(new ALambdaS948S0100000_11(preLaunchJsStatus, 570));
        }
        Chain<N> map = fileDao.loadAppConfig(pagePath).map(new ALambdaS142S1000000_11(pagePath, 53));
        map.postOnOWN();
        map.trace("injectPreLaunchJs task");
        map.lock(this.jsWorkerLock);
        Chain chainJoin = map.join(new ALambdaS180S1200000_11(this, filename, fileDao, 43));
        chainJoin.unlock(this.jsWorkerLock);
        return chainJoin.certain(AFLambdaS473S0000000_11.get$arr$(30));
    }

    public final void logError(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.e(tag, this.workerPortIdStr, msg, th);
    }

    private final void sendToJSC(JsScopedContext jsScopedContext, String str, JSONObject jSONObject) {
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        try {
            ByteBuffer serializedData = V8Serializer.serialize(byteBufferAlloc, jSONObject);
            if (this.enableNativBridge) {
                UniApp uniApp = this.uniApp;
                Intrinsics.checkNotNull(uniApp);
                Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                uniApp.sendToJSC(str, serializedData);
            } else {
                jsScopedContext.push(str);
                jsScopedContext.pushSerialized(serializedData);
                jsScopedContext.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
            }
        } finally {
            InlineMarker.finallyStart(1);
            BufferPool.release(byteBufferAlloc);
            InlineMarker.finallyEnd(1);
        }
    }

    private final void sendToJSC(JsScopedContext jsScopedContext, String str, Function1<? super ObjectSerializer, Unit> function1) {
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        try {
            com.bytedance.unisus.unicorn.V8Serializer v8Serializer = new com.bytedance.unisus.unicorn.V8Serializer(byteBufferAlloc, 1);
            v8Serializer.value(function1);
            ByteBuffer byteBufferCrop = v8Serializer.crop();
            if (this.enableNativBridge) {
                UniApp uniApp = this.uniApp;
                Intrinsics.checkNotNull(uniApp);
                uniApp.sendToJSC(str, byteBufferCrop);
            } else {
                jsScopedContext.push(str);
                jsScopedContext.pushSerialized(byteBufferCrop);
                jsScopedContext.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
            }
        } finally {
            InlineMarker.finallyStart(1);
            BufferPool.release(byteBufferAlloc);
            InlineMarker.finallyEnd(1);
        }
    }

    public final Chain<Throwable> handlePrefetch(MiniAppFileDao fileDao, BdpAppContext appContext, JsBridge jsBridge, String startPage) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        String filename = PreLaunchJsStatus.Companion.getFilename(fileDao);
        String[] pathAndQuery = PageUtil.getPathAndQuery(startPage);
        Intrinsics.checkNotNullExpressionValue(pathAndQuery, "getPathAndQuery(startPage)");
        String str = pathAndQuery[0];
        Intrinsics.checkNotNullExpressionValue(str, "pq[0]");
        Chain<Throwable> chainInjectPreLaunchJs = injectPreLaunchJs(fileDao, str);
        chainInjectPreLaunchJs.lock(filename);
        Chain chainJoin = chainInjectPreLaunchJs.join(new ALambdaS48S1400000_11(this, filename, appContext, jsBridge, pathAndQuery, 6));
        chainJoin.unlock(filename);
        return chainJoin;
    }

    public final Chain<Throwable> vConsoleSendDataToJsCore(final String event, final String data, final int i, final String uniqueId) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (BdpTrace.ENABLE && data.length() > 120) {
            strSubstring = data.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = data;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vConsoleSendDataToJsCore:");
        sb.append(event);
        sb.append(", data:");
        sb.append(strSubstring);
        return exeInJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker.vConsoleSendDataToJsCore.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                String str = data;
                int i2 = i;
                String str2 = uniqueId;
                JsWorker jsWorker = this;
                String str3 = event;
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    com.bytedance.unisus.unicorn.V8Serializer v8Serializer = new com.bytedance.unisus.unicorn.V8Serializer(byteBufferAlloc, 3);
                    v8Serializer.value(str);
                    v8Serializer.value(i2);
                    v8Serializer.value(str2);
                    ByteBuffer byteBufferCrop = v8Serializer.crop();
                    if (jsWorker.enableNativBridge) {
                        UniApp uniApp = jsWorker.uniApp;
                        Intrinsics.checkNotNull(uniApp);
                        uniApp.sendToJSC(str3, byteBufferCrop);
                    } else {
                        jsScopedContext.push(str3);
                        jsScopedContext.pushSerialized(byteBufferCrop);
                        jsScopedContext.global().getObject("ttJSBridge").callMethod("subscribeHandler", 4);
                    }
                } finally {
                    BufferPool.release(byteBufferAlloc);
                }
            }
        });
    }
}
