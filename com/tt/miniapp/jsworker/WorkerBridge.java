package com.tt.miniapp.jsworker;

import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.os.TraceCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsBridgeCallback;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.jsbridge.Jscore;
import com.tt.miniapp.jsbridge.SApiRuntime;
import com.tt.miniapp.msg.MiniAppApiInvokeParam;
import com.tt.miniapp.view.webcore.BaseWebView;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WorkerBridge implements JsBridgeCallback {
    public static final Companion Companion = new Companion();
    public final IAsyncApiHandleScheduler mAsyncApiHandleExecutor;
    public final ConcurrentHashMap<String, JsBridge> mJsBridgeMap;
    public final IApiRuntimeBase mJsCbRuntime;
    public WorkerTimerHandler mJsTimerHandler;
    public final JsWorker mJsWorker;
    public String mLastUniqueId;
    public final SApiRuntime mSApiRuntime;
    public boolean released;
    public final SparseArray<WebViewManager.IRender> vConsoleWebMap;

    public static final class Companion {
    }

    public final boolean isReleased() {
        return this.released;
    }

    public final class SendDataToJscRuntime implements IApiRuntimeBase {
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public String getType() {
            return "WORKER";
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public int getRuntimeId() {
            return IApiRuntimeBase.DefaultImpls.getRuntimeId(this);
        }

        public SendDataToJscRuntime() {
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            JsWorker jsWorker = WorkerBridge.this.mJsWorker;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#handleApiInvoke apiName[");
            sb.append(apiInvokeInfo.getApiName());
            sb.append(']');
            jsWorker.logInfo("WorkerBridge", StringBuilderCache.release(sb));
            WorkerBridge.this.mJsWorker.sendJsonDataToJsCore(apiInvokeInfo.getApiName(), apiInvokeInfo.getJsonParams().toJson()).start();
            return ApiInvokeResult.ASYNC_HANDLE;
        }
    }

    public final void release() {
        this.mJsWorker.logInfo("WorkerBridge", "#release");
        synchronized (this) {
            this.released = true;
            this.mJsWorker.getJsHandler();
            WorkerTimerHandler workerTimerHandler = this.mJsTimerHandler;
            if (workerTimerHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(workerTimerHandler, null);
            }
        }
    }

    private final WorkerTimerHandler getJsTimerHandler() {
        WorkerTimerHandler workerTimerHandler = this.mJsTimerHandler;
        if (workerTimerHandler == null) {
            synchronized (this) {
                workerTimerHandler = this.mJsTimerHandler;
                if (workerTimerHandler == null) {
                    WorkerTimerHandler workerTimerHandler2 = new WorkerTimerHandler(Looper.myLooper(), this.mJsWorker);
                    QmiHandler.setName2(workerTimerHandler2, "WorkerBridge_getJsTimerHandler");
                    workerTimerHandler = workerTimerHandler2;
                    this.mJsTimerHandler = workerTimerHandler;
                }
            }
        }
        return workerTimerHandler;
    }

    public final void addVConsoleWeb(WebViewManager.IRender vConsoleRender) {
        Intrinsics.checkNotNullParameter(vConsoleRender, "vConsoleRender");
        this.vConsoleWebMap.put(vConsoleRender.getWebViewId(), vConsoleRender);
    }

    public final void removeVConsoleWeb(WebViewManager.IRender vConsoleRender) {
        Intrinsics.checkNotNullParameter(vConsoleRender, "vConsoleRender");
        this.vConsoleWebMap.remove(vConsoleRender.getWebViewId());
    }

    public final void unRegisterJsBridge(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.mJsBridgeMap.remove(uniqueId);
    }

    public WorkerBridge(JsWorker jsWorker) {
        Intrinsics.checkNotNullParameter(jsWorker, "jsWorker");
        this.mJsWorker = jsWorker;
        this.mJsBridgeMap = new ConcurrentHashMap<>();
        this.vConsoleWebMap = new SparseArray<>();
        this.mJsCbRuntime = new SendDataToJscRuntime();
        this.mSApiRuntime = new SApiRuntime(JscType.Tma.INSTANCE);
        this.mAsyncApiHandleExecutor = new IAsyncApiHandleScheduler() { // from class: com.tt.miniapp.jsworker.WorkerBridge$mAsyncApiHandleExecutor$1
            public final GroupConfig mSingleGroup = BdpTask.Companion.produceGroup(1);
            public final ConcurrentHashMap<String, GroupConfig> mGroupMap = new ConcurrentHashMap<>();

            private final GroupConfig getGroupMap(final ApiInfoEntity apiInfoEntity) {
                GroupConfig groupConfigPutIfAbsent;
                if (!Intrinsics.areEqual(apiInfoEntity.getScheduler(), "pool") || apiInfoEntity.getPoolCount() <= 0) {
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    return this.mGroupMap.computeIfAbsent(apiInfoEntity.getApi(), new Function() { // from class: com.tt.miniapp.jsworker.WorkerBridge$mAsyncApiHandleExecutor$1$getGroupMap$1
                        @Override // java.util.function.Function
                        public final GroupConfig apply(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return BdpTask.Companion.produceGroup(apiInfoEntity.getPoolCount());
                        }
                    });
                }
                GroupConfig groupConfigProduceGroup = this.mGroupMap.get(apiInfoEntity.getApi());
                if (groupConfigProduceGroup == null && (groupConfigPutIfAbsent = this.mGroupMap.putIfAbsent(apiInfoEntity.getApi(), (groupConfigProduceGroup = BdpTask.Companion.produceGroup(apiInfoEntity.getPoolCount())))) != null) {
                    return groupConfigPutIfAbsent;
                }
                return groupConfigProduceGroup;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[ADDED_TO_REGION, REMOVE] */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity r5, java.lang.Runnable r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "apiInfoEntity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "asyncApiHandleRunnable"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder r1 = new com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder
                    r1.<init>()
                    java.lang.String r3 = r5.getScheduler()
                    int r2 = r3.hashCode()
                    r0 = -902265784(0xffffffffca388448, float:-3023122.0)
                    if (r2 == r0) goto L53
                    r0 = 3343801(0x3305b9, float:4.685663E-39)
                    if (r2 == r0) goto L47
                    r0 = 3446812(0x34981c, float:4.830012E-39)
                    if (r2 != r0) goto L61
                    java.lang.String r0 = "pool"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L61
                    com.bytedance.bdp.appbase.base.bdptask.GroupConfig r0 = r4.getGroupMap(r5)
                    r1.group(r0)
                    r1.onOWN()
                L38:
                    com.bytedance.bdp.appbase.base.bdptask.BdpTask$Priority r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.Priority.HIGH
                    r1.priority(r0)
                    r1.runnable(r6)
                    r1.nonCancel()
                    r1.start()
                    return
                L47:
                    java.lang.String r0 = "main"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L61
                    r1.onMain()
                    goto L38
                L53:
                    java.lang.String r0 = "single"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L61
                    com.bytedance.bdp.appbase.base.bdptask.GroupConfig r0 = r4.mSingleGroup
                    r1.group(r0)
                    goto L38
                L61:
                    com.bytedance.bdp.appbase.base.bdptask.GroupConfig r0 = r4.getGroupMap(r5)
                    r1.group(r0)
                    r1.onOWN()
                    goto L38
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsworker.WorkerBridge$mAsyncApiHandleExecutor$1.scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity, java.lang.Runnable):void");
            }
        };
    }

    public final class JSCoreAsyncApiCallbackExecutor implements IAsyncApiCallbackExecutor {
        public final boolean fromCall;
        public final long invokeTime;
        public final int mCallbackId;
        public final String mEventName;
        public final /* synthetic */ WorkerBridge this$0;

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
        public void executeCallback(ApiCallbackData apiCallbackData) {
            Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("WorkerBridge", "ApiService async callback:", apiCallbackData.toString());
            }
            if (this.fromCall) {
                this.this$0.mJsWorker.callbackJsonToJsc(this.mCallbackId, apiCallbackData.getCallbackDataJson()).start();
            } else {
                this.this$0.mJsWorker.callbackStringToJsc(this.mCallbackId, apiCallbackData.toString()).start();
            }
        }

        public JSCoreAsyncApiCallbackExecutor(WorkerBridge workerBridge, int i, String mEventName, long j, boolean z) {
            Intrinsics.checkNotNullParameter(mEventName, "mEventName");
            this.this$0 = workerBridge;
            this.mCallbackId = i;
            this.mEventName = mEventName;
            this.invokeTime = j;
            this.fromCall = z;
        }
    }

    @Jscore(jsfunctionname = "clearTimer")
    public final void clearTimer(String str, int i) {
        if (this.released) {
            return;
        }
        getJsTimerHandler().clearTimer(str, i);
    }

    public final void registerJsBridge(String uniqueId, JsBridge jsBridge) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.mLastUniqueId = uniqueId;
        this.mJsBridgeMap.putIfAbsent(uniqueId, jsBridge);
    }

    private final boolean handleTraceEvent(String str, Callable<JSONObject> callable) throws Exception {
        if (!Intrinsics.areEqual("traceEventSync", str)) {
            return false;
        }
        if (BdpTrace.ENABLE) {
            try {
                JSONObject jSONObjectCall = callable.call();
                Intrinsics.checkNotNullExpressionValue(jSONObjectCall, "{\n                param.call()\n            }");
                JSONObject jSONObject = jSONObjectCall;
                String trace = jSONObject.optString("event", "JS Empty Event");
                Intrinsics.checkNotNullExpressionValue(trace, "trace");
                if (StringsKt__StringsJVMKt.startsWith$default(trace, "api_invoke_", false, 2, null)) {
                    return true;
                }
                if (trace.length() > 120) {
                    trace = trace.substring(0, 120);
                    Intrinsics.checkNotNullExpressionValue(trace, "substring(...)");
                }
                String strOptString = jSONObject.optString("type", "");
                if (Intrinsics.areEqual("begin", strOptString)) {
                    TraceCompat.beginSection(trace);
                } else {
                    if (Intrinsics.areEqual("end", strOptString)) {
                        TraceCompat.endSection();
                        return true;
                    }
                    if (Intrinsics.areEqual("point", strOptString)) {
                        TraceCompat.beginSection(trace);
                        TraceCompat.endSection();
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.jsw.wor6", "htra1e", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        return true;
    }

    @Jscore(jsfunctionname = "setTimer")
    public final void setTimer(String str, int i, long j) {
        if (this.released) {
            return;
        }
        getJsTimerHandler().setTimer(str, i, j);
    }

    @Jscore(jsfunctionname = "invoke")
    public final String invoke(final String event, final String json, final int i) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(json, "json");
        final Callable<JSONObject> callable = new Callable() { // from class: com.tt.miniapp.jsworker.WorkerBridge$invoke$param$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                return new JSONObject(json);
            }
        };
        if (handleTraceEvent(event, callable)) {
            return "{\"errMsg\":\"traceEventSync:ok\"}";
        }
        if (json.length() > 120) {
            strSubstring = json.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = json;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#WorkerBridge.invoke(");
        sb.append(event);
        sb.append("),params:");
        sb.append(strSubstring);
        return (String) BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.jsworker.WorkerBridge.invoke.1
            /* JADX WARN: Not initialized variable reg: 4, insn: 0x0287: IGET (r6 I:com.tt.miniapp.jsworker.WorkerBridge) = (r4 I:com.tt.miniapp.jsworker.WorkerBridge$invoke$1) (LINE:524935) com.tt.miniapp.jsworker.WorkerBridge.invoke.1.this$0 com.tt.miniapp.jsworker.WorkerBridge, block:B:61:0x0287 */
            /* JADX WARN: Type inference failed for: r4v0, types: [com.tt.miniapp.jsworker.WorkerBridge$invoke$1] */
            @Override // java.util.concurrent.Callable
            public final String call() {
                ?? r4;
                String str;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(WorkerBridge.this.mJsCbRuntime, event, new MiniAppApiInvokeParam(callable));
                    WorkerBridge workerBridge = WorkerBridge.this;
                    builderCreate.asyncApiConfig(workerBridge.mAsyncApiHandleExecutor, new JSCoreAsyncApiCallbackExecutor(workerBridge, i, event, jElapsedRealtime, false));
                    ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
                    ApiInvokeResult apiInvokeResultHandleApiInvoke = WorkerBridge.this.mSApiRuntime.handleApiInvoke(apiInvokeInfoBuild);
                    String str2 = WorkerBridge.this.mLastUniqueId;
                    if (!apiInvokeResultHandleApiInvoke.isHandle()) {
                        if (str2 == null) {
                            BdpLogger.i("WorkerBridge", "#WorkerBridge.invoke has not register any uniqueId:", str2, " event:", event);
                            String string = ApiCallbackData.Builder.Companion.createFail(event, "has not register uniqueId for worker", 0).build().toString();
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (jElapsedRealtime2 > 10) {
                                JsWorker jsWorker = WorkerBridge.this.mJsWorker;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("#WorkerBridge.invoke 耗时过长 event=");
                                sb2.append(event);
                                sb2.append(" costMs=");
                                sb2.append(jElapsedRealtime2);
                                jsWorker.logInfo("WorkerBridge", StringBuilderCache.release(sb2));
                            }
                            return string;
                        }
                        JsBridge jsBridge = WorkerBridge.this.mJsBridgeMap.get(str2);
                        if (jsBridge == null) {
                            BdpLogger.i("WorkerBridge", "#WorkerBridge.invoke not found jsBridge uniqueId:", str2, " event:", event, "json:", json);
                            String string2 = ApiCallbackData.Builder.Companion.createFail(event, "has not register uniqueId for worker", 0).build().toString();
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (jElapsedRealtime3 > 10) {
                                JsWorker jsWorker2 = WorkerBridge.this.mJsWorker;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("#WorkerBridge.invoke 耗时过长 event=");
                                sb3.append(event);
                                sb3.append(" costMs=");
                                sb3.append(jElapsedRealtime3);
                                jsWorker2.logInfo("WorkerBridge", StringBuilderCache.release(sb3));
                            }
                            return string2;
                        }
                        IApiRuntime apiRuntime = jsBridge.getApiRuntime();
                        if (apiRuntime == null) {
                            WorkerBridge workerBridge2 = WorkerBridge.this;
                            if (workerBridge2.released) {
                                str = "js runtime is released";
                            } else {
                                str = "unbound app context";
                            }
                            JsWorker jsWorker3 = workerBridge2.mJsWorker;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("#WorkerBridge.invoke (failed: env not ready) event=");
                            sb4.append(event);
                            sb4.append(" errMsg=");
                            sb4.append(str);
                            sb4.append(" uniqueId=");
                            sb4.append(str2);
                            sb4.append(" apiRuntime=");
                            sb4.append(apiRuntime);
                            jsWorker3.logError("WorkerBridge", StringBuilderCache.release(sb4), null);
                            String string3 = ApiCallbackData.Builder.Companion.createFail(event, str, 0).build().toString();
                            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (jElapsedRealtime4 > 10) {
                                JsWorker jsWorker4 = WorkerBridge.this.mJsWorker;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("#WorkerBridge.invoke 耗时过长 event=");
                                sb5.append(event);
                                sb5.append(" costMs=");
                                sb5.append(jElapsedRealtime4);
                                jsWorker4.logInfo("WorkerBridge", StringBuilderCache.release(sb5));
                            }
                            return string3;
                        }
                        apiInvokeResultHandleApiInvoke = apiRuntime.handleApiInvoke(apiInvokeInfoBuild);
                    }
                    if (apiInvokeResultHandleApiInvoke.isHandle()) {
                        ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
                        if (syncApiCallbackData == null) {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("WorkerBridge", "#WorkerBridge.invoke handle event:", event, "uniqueId:", str2, "param:", json);
                            }
                            String strEmpty = CharacterUtils.empty();
                            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (jElapsedRealtime5 > 10) {
                                JsWorker jsWorker5 = WorkerBridge.this.mJsWorker;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("#WorkerBridge.invoke 耗时过长 event=");
                                sb6.append(event);
                                sb6.append(" costMs=");
                                sb6.append(jElapsedRealtime5);
                                jsWorker5.logInfo("WorkerBridge", StringBuilderCache.release(sb6));
                            }
                            return strEmpty;
                        }
                        String string4 = syncApiCallbackData.toString();
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("WorkerBridge", "#WorkerBridge.invoke handle event:", event, "uniqueId:", str2, "param:", json, "result:", string4);
                        }
                        long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (jElapsedRealtime6 > 10) {
                            JsWorker jsWorker6 = WorkerBridge.this.mJsWorker;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("#WorkerBridge.invoke 耗时过长 event=");
                            sb7.append(event);
                            sb7.append(" costMs=");
                            sb7.append(jElapsedRealtime6);
                            jsWorker6.logInfo("WorkerBridge", StringBuilderCache.release(sb7));
                        }
                        return string4;
                    }
                    DebugUtil.logOrThrow("WorkerBridge", "#WorkerBridge.invoke not exist api:", event, "param:", json);
                    String string5 = ApiCallbackData.Builder.Companion.createFail(event, "api is not exist", 0).build().toString();
                    long jElapsedRealtime7 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime7 > 10) {
                        JsWorker jsWorker7 = WorkerBridge.this.mJsWorker;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("#WorkerBridge.invoke 耗时过长 event=");
                        sb8.append(event);
                        sb8.append(" costMs=");
                        sb8.append(jElapsedRealtime7);
                        jsWorker7.logInfo("WorkerBridge", StringBuilderCache.release(sb8));
                    }
                    return string5;
                } catch (Throwable th) {
                    long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime8 > 10) {
                        JsWorker jsWorker8 = WorkerBridge.this.mJsWorker;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("#WorkerBridge.invoke 耗时过长 event=");
                        sb9.append(event);
                        sb9.append(" costMs=");
                        sb9.append(jElapsedRealtime8);
                        jsWorker8.logInfo("WorkerBridge", StringBuilderCache.release(sb9));
                    }
                    throw th;
                }
            }
        });
    }

    @Jscore(jsfunctionname = "publish")
    public final void publish(String event, String str, String webviewIds) {
        BaseWebView webView;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(webviewIds, "webviewIds");
        try {
            JSONArray jSONArray = new JSONArray(webviewIds);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                int i2 = JSONArrayProtectorUtils.getInt(jSONArray, i);
                WebViewManager.IRender iRender = this.vConsoleWebMap.get(i2);
                if (iRender != null && (webView = iRender.getWebView()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttJSBridge.subscribeHandler('");
                    sb.append(event);
                    sb.append("',");
                    sb.append(str);
                    sb.append(')');
                    BdpPool.runOnMain(new ALambdaS187S1100000_11(webView, StringBuilderCache.release(sb), 28));
                } else {
                    JsWorker jsWorker = this.mJsWorker;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#publish event=");
                    sb2.append(event);
                    sb2.append(" not found webId=");
                    sb2.append(i2);
                    sb2.append(" params=");
                    sb2.append(str);
                    jsWorker.logError("WorkerBridge", StringBuilderCache.release(sb2), null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.jsw.wor6", "pub", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    @Override // com.he.jsbinding.JsBridgeCallback
    public ByteBuffer onCall(String event, ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2) {
        Intrinsics.checkNotNullParameter(event, "event");
        JsWorker jsWorker = this.mJsWorker;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCall event=");
        sb.append(event);
        sb.append(" callbackId=");
        sb.append(i);
        sb.append(" not support");
        jsWorker.logError("WorkerBridge", StringBuilderCache.release(sb), null);
        return null;
    }

    @Jscore(jsfunctionname = "workerInvoke")
    public final String workerInvoke(final String uniqueId, final String event, final String json, final int i) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(json, "json");
        final JsBridge jsBridge = this.mJsBridgeMap.get(uniqueId);
        if (jsBridge == null) {
            BdpLogger.i("WorkerBridge", "#WorkerBridge.workerInvoke has not register uniqueId:", uniqueId, " event:", event);
            return ApiCallbackData.Builder.Companion.createFail(event, "has not register uniqueId for worker", 0).build().toString();
        }
        final Callable<JSONObject> callable = new Callable() { // from class: com.tt.miniapp.jsworker.WorkerBridge$workerInvoke$param$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                return new JSONObject(json);
            }
        };
        if (handleTraceEvent(event, callable)) {
            return "{\"errMsg\":\"traceEventSync:ok\"}";
        }
        if (json.length() > 120) {
            strSubstring = json.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = json;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#WorkerBridge.workerInvoke(");
        sb.append(event);
        sb.append("),params:");
        sb.append(strSubstring);
        return (String) BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.jsworker.WorkerBridge.workerInvoke.1
            /* JADX WARN: Not initialized variable reg: 4, insn: 0x01f2: IGET (r6 I:com.tt.miniapp.jsworker.WorkerBridge) = (r4 I:com.tt.miniapp.jsworker.WorkerBridge$workerInvoke$1) (LINE:524786) com.tt.miniapp.jsworker.WorkerBridge.workerInvoke.1.this$0 com.tt.miniapp.jsworker.WorkerBridge, block:B:45:0x01f2 */
            /* JADX WARN: Type inference failed for: r4v0, types: [com.tt.miniapp.jsworker.WorkerBridge$workerInvoke$1] */
            @Override // java.util.concurrent.Callable
            public final String call() {
                ?? r4;
                String str;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(WorkerBridge.this.mJsCbRuntime, event, new MiniAppApiInvokeParam(callable));
                    WorkerBridge workerBridge = WorkerBridge.this;
                    builderCreate.asyncApiConfig(workerBridge.mAsyncApiHandleExecutor, new JSCoreAsyncApiCallbackExecutor(workerBridge, i, event, jElapsedRealtime, false));
                    ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
                    ApiInvokeResult apiInvokeResultHandleApiInvoke = jsBridge.getSApiRuntime().handleApiInvoke(apiInvokeInfoBuild);
                    if (!apiInvokeResultHandleApiInvoke.isHandle()) {
                        IApiRuntime apiRuntime = jsBridge.getApiRuntime();
                        if (apiRuntime == null) {
                            WorkerBridge workerBridge2 = WorkerBridge.this;
                            if (workerBridge2.released) {
                                str = "js runtime is released";
                            } else {
                                str = "unbound app context";
                            }
                            JsWorker jsWorker = workerBridge2.mJsWorker;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#WorkerBridge.workerInvoke (failed: env not ready) event=");
                            sb2.append(event);
                            sb2.append(" errMsg=");
                            sb2.append(str);
                            sb2.append(" uniqueId=");
                            sb2.append(uniqueId);
                            sb2.append(" apiRuntime=");
                            sb2.append(apiRuntime);
                            jsWorker.logError("WorkerBridge", StringBuilderCache.release(sb2), null);
                            String string = ApiCallbackData.Builder.Companion.createFail(event, str, 0).build().toString();
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (jElapsedRealtime2 > 10) {
                                JsWorker jsWorker2 = WorkerBridge.this.mJsWorker;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("#WorkerBridge.workerInvoke 耗时过长 event=");
                                sb3.append(event);
                                sb3.append(" costMs=");
                                sb3.append(jElapsedRealtime2);
                                jsWorker2.logInfo("WorkerBridge", StringBuilderCache.release(sb3));
                            }
                            return string;
                        }
                        apiInvokeResultHandleApiInvoke = apiRuntime.handleApiInvoke(apiInvokeInfoBuild);
                    }
                    if (apiInvokeResultHandleApiInvoke.isHandle()) {
                        ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
                        if (syncApiCallbackData == null) {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("WorkerBridge", "#WorkerBridge.workerInvoke handle event:", event, "uniqueId:", uniqueId, "param:", json);
                            }
                            String strEmpty = CharacterUtils.empty();
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (jElapsedRealtime3 > 10) {
                                JsWorker jsWorker3 = WorkerBridge.this.mJsWorker;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("#WorkerBridge.workerInvoke 耗时过长 event=");
                                sb4.append(event);
                                sb4.append(" costMs=");
                                sb4.append(jElapsedRealtime3);
                                jsWorker3.logInfo("WorkerBridge", StringBuilderCache.release(sb4));
                            }
                            return strEmpty;
                        }
                        String string2 = syncApiCallbackData.toString();
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("WorkerBridge", "#WorkerBridge.workerInvoke handle event:", event, "uniqueId:", uniqueId, "param:", json, "result:", string2);
                        }
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (jElapsedRealtime4 > 10) {
                            JsWorker jsWorker4 = WorkerBridge.this.mJsWorker;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("#WorkerBridge.workerInvoke 耗时过长 event=");
                            sb5.append(event);
                            sb5.append(" costMs=");
                            sb5.append(jElapsedRealtime4);
                            jsWorker4.logInfo("WorkerBridge", StringBuilderCache.release(sb5));
                        }
                        return string2;
                    }
                    JsWorker jsWorker5 = WorkerBridge.this.mJsWorker;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("#WorkerBridge.invoke not exist api:");
                    sb6.append(event);
                    sb6.append(" params:");
                    sb6.append(json);
                    jsWorker5.logError("WorkerBridge", StringBuilderCache.release(sb6), null);
                    String string3 = ApiCallbackData.Builder.Companion.createFail(event, "api is not exist", 0).build().toString();
                    long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime5 > 10) {
                        JsWorker jsWorker6 = WorkerBridge.this.mJsWorker;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("#WorkerBridge.workerInvoke 耗时过长 event=");
                        sb7.append(event);
                        sb7.append(" costMs=");
                        sb7.append(jElapsedRealtime5);
                        jsWorker6.logInfo("WorkerBridge", StringBuilderCache.release(sb7));
                    }
                    return string3;
                } catch (Throwable th) {
                    long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime6 > 10) {
                        JsWorker jsWorker7 = WorkerBridge.this.mJsWorker;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("#WorkerBridge.workerInvoke 耗时过长 event=");
                        sb8.append(event);
                        sb8.append(" costMs=");
                        sb8.append(jElapsedRealtime6);
                        jsWorker7.logInfo("WorkerBridge", StringBuilderCache.release(sb8));
                    }
                    throw th;
                }
            }
        });
    }
}
