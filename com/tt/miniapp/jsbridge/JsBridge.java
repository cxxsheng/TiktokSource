package com.tt.miniapp.jsbridge;

import android.os.Build;
import android.os.Looper;
import androidx.core.os.TraceCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsBridgeCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.ApiInvokeDurMetric;
import com.tt.miniapp.event.ApiInvokeEventHelper;
import com.tt.miniapp.event.ApiInvokeInfoService;
import com.tt.miniapp.msg.MiniAppApiInvokeParam;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsBridge implements JsBridgeCallback {
    public static final Companion Companion = new Companion();
    public final Lazy TRACE_EVENT_OK$delegate;
    public IApiRuntime mApiRuntime;
    public BdpAppContext mAppContext;
    public final IAsyncApiHandleScheduler mAsyncApiHandleExecutor;
    public final IApiRuntimeBase mJsCbRuntime;
    public final JsRuntime mJsRuntime;
    public JsTimerHandler mJsTimerHandler;
    public final SApiRuntime mSApiRuntime;
    public boolean released;

    public static final class Companion {
    }

    @Jscore(jsfunctionname = "onNetworkStatusChange")
    public final void onNetworkStatusChange() {
    }

    public static final class ByteBufferParam implements Callable<JSONObject> {
        public ByteBuffer buffer;

        public final ByteBuffer getBuffer() {
            return this.buffer;
        }

        @Override // java.util.concurrent.Callable
        public synchronized JSONObject call() {
            JSONObject jSONObject;
            ByteBuffer byteBuffer = this.buffer;
            this.buffer = null;
            Object objDeserialize = V8Serializer.deserialize(byteBuffer);
            Intrinsics.checkNotNull(objDeserialize, "null cannot be cast to non-null type org.json.JSONObject");
            jSONObject = (JSONObject) objDeserialize;
            jSONObject.put("__bridge_type__", "api_buffer_array");
            return jSONObject;
        }

        public final synchronized void copyBuffer() {
            ByteBuffer byteBuffer = this.buffer;
            if (byteBuffer == null) {
                return;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
            byteBufferAllocate.put(byteBuffer);
            this.buffer = byteBufferAllocate;
        }

        public final void setBuffer(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }

        public ByteBufferParam(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }
    }

    public final IApiRuntime getApiRuntime() {
        return this.mApiRuntime;
    }

    public final BdpAppContext getBoundAppContext() {
        return this.mAppContext;
    }

    public final IApiRuntimeBase getJSCoreApiRuntime() {
        return this.mJsCbRuntime;
    }

    public final SApiRuntime getSApiRuntime() {
        return this.mSApiRuntime;
    }

    public final boolean isReleased() {
        return this.released;
    }

    public final class SendDataToJscRuntime implements IApiRuntimeBase {
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public String getType() {
            return "JSC";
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
            JsRuntime jsRuntime = JsBridge.this.mJsRuntime;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#handleApiInvoke apiName[");
            sb.append(apiInvokeInfo.getApiName());
            sb.append(']');
            jsRuntime.logInfo("JsBridge", StringBuilderCache.release(sb));
            JsBridge.this.mJsRuntime.sendJsonDataToJsCore(apiInvokeInfo.getApiName(), apiInvokeInfo.getJsonParams().toJson(), null).start();
            return ApiInvokeResult.ASYNC_HANDLE;
        }
    }

    private final ByteBuffer getTRACE_EVENT_OK() {
        return (ByteBuffer) this.TRACE_EVENT_OK$delegate.getValue();
    }

    @Jscore(jsfunctionname = "onDocumentReady")
    public final void onDocumentReady() {
        if (this.mAppContext == null) {
            return;
        }
        this.mJsRuntime.logInfo("JsBridge", "#onDocumentReady");
    }

    public final void release() {
        this.mJsRuntime.logInfo("JsBridge", "#release");
        synchronized (this) {
            this.released = true;
            JsTimerHandler jsTimerHandler = this.mJsTimerHandler;
            if (jsTimerHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(jsTimerHandler, null);
            }
            this.mAppContext = null;
            this.mApiRuntime = null;
        }
    }

    private final JsTimerHandler getJsTimerHandler() {
        JsTimerHandler jsTimerHandler = this.mJsTimerHandler;
        if (jsTimerHandler == null) {
            synchronized (this) {
                jsTimerHandler = this.mJsTimerHandler;
                if (jsTimerHandler == null) {
                    JsTimerHandler jsTimerHandler2 = new JsTimerHandler(Looper.myLooper(), this.mJsRuntime);
                    QmiHandler.setName2(jsTimerHandler2, "JsBridge_getJsTimerHandler");
                    jsTimerHandler = jsTimerHandler2;
                    this.mJsTimerHandler = jsTimerHandler;
                }
            }
        }
        return jsTimerHandler;
    }

    private final void printTracePoint(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "appservice_first_data_publish", false, 2, null)) {
            BdpPool.execute(new Runnable() { // from class: com.tt.miniapp.jsbridge.JsBridge.printTracePoint.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("printTracePoint appservice_first_data_publish:");
                    sb.append(BdpTrace.getTraceString());
                    BdpLogger.w("important_key_log", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public JsBridge(JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        this.mJsRuntime = jsRuntime;
        this.mJsCbRuntime = new SendDataToJscRuntime();
        this.mSApiRuntime = new SApiRuntime(jsRuntime.type);
        this.TRACE_EVENT_OK$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(539));
        this.mAsyncApiHandleExecutor = new IAsyncApiHandleScheduler() { // from class: com.tt.miniapp.jsbridge.JsBridge$mAsyncApiHandleExecutor$1
            public final GroupConfig mSingleGroup = BdpTask.Companion.produceGroup(1);
            public final ConcurrentHashMap<String, GroupConfig> mGroupMap = new ConcurrentHashMap<>();

            private final GroupConfig getGroupMap(final ApiInfoEntity apiInfoEntity) {
                GroupConfig groupConfigPutIfAbsent;
                if (!Intrinsics.areEqual(apiInfoEntity.getScheduler(), "pool") || apiInfoEntity.getPoolCount() <= 0) {
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    return this.mGroupMap.computeIfAbsent(apiInfoEntity.getApi(), new Function() { // from class: com.tt.miniapp.jsbridge.JsBridge$mAsyncApiHandleExecutor$1$getGroupMap$1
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
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsbridge.JsBridge$mAsyncApiHandleExecutor$1.scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity, java.lang.Runnable):void");
            }
        };
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (Intrinsics.areEqual(appContext, this.mAppContext)) {
            return;
        }
        if (this.mAppContext == null) {
            this.mAppContext = appContext;
            this.mApiRuntime = ((CpApiService) appContext.getService(CpApiService.class)).getApiRuntime();
            this.mSApiRuntime.bindAppContext(appContext);
            appContext.getService(ApiInvokeInfoService.class);
            return;
        }
        throw new Exception("has bound app context");
    }

    public final class JSCoreAsyncApiCallbackExecutor implements IAsyncApiCallbackExecutor {
        public final boolean fromCall;
        public final int mCallbackId;
        public final String mEventName;
        public final long startTs;
        public final /* synthetic */ JsBridge this$0;

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
        public void executeCallback(ApiCallbackData apiCallbackData) {
            Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("JsBridge", "ApiService async callback:", apiCallbackData.toString());
            }
            ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.this$0.mAppContext, this.mEventName, true, "jsc", this.startTs, apiCallbackData.getBackFgTs(), apiCallbackData.getCallbackDataJson());
            if (BdpApiOptAb.isHitNoCallbackOpt(apiCallbackData.getApiName())) {
                return;
            }
            if (this.fromCall) {
                this.this$0.mJsRuntime.callbackJsonToJsc(this.mCallbackId, apiCallbackData.getCallbackDataJson()).start();
            } else {
                this.this$0.mJsRuntime.callbackStringToJsc(this.mCallbackId, apiCallbackData.toString()).start();
            }
        }

        public JSCoreAsyncApiCallbackExecutor(JsBridge jsBridge, int i, String mEventName, long j, boolean z) {
            Intrinsics.checkNotNullParameter(mEventName, "mEventName");
            this.this$0 = jsBridge;
            this.mCallbackId = i;
            this.mEventName = mEventName;
            this.startTs = j;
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
                } else if (Intrinsics.areEqual("end", strOptString)) {
                    TraceCompat.endSection();
                } else if (Intrinsics.areEqual("point", strOptString)) {
                    TraceCompat.beginSection(trace);
                    TraceCompat.endSection();
                }
                printTracePoint(trace);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.j.jsb7", "htra1e", "java/lang/Exception", ProfileManager.VERSION);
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

    @Jscore(jsfunctionname = "publish")
    public final void publish(String event, String str, String webviewIds) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(webviewIds, "webviewIds");
        try {
            JSONArray jSONArray = new JSONArray(webviewIds);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                this.mJsRuntime.publish(event, str, JSONArrayProtectorUtils.getInt(jSONArray, i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.jsb7", "pub", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    @Jscore(jsfunctionname = "invoke")
    public final String invoke(final String event, final String json, final int i) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(json, "json");
        final Callable<JSONObject> callable = new Callable() { // from class: com.tt.miniapp.jsbridge.JsBridge$invoke$param$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                return new JSONObject(json).put("__bridge_type__", "api_common");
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
        sb.append("JsBridge.invoke(");
        sb.append(event);
        sb.append("),params:");
        sb.append(strSubstring);
        return (String) BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.jsbridge.JsBridge.invoke.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v2, types: [com.tt.miniapp.jsbridge.JsBridge] */
            /* JADX WARN: Type inference failed for: r11v8, types: [com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime, com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.StringBuilder] */
            @Override // java.util.concurrent.Callable
            public final String call() throws Throwable {
                long j;
                String str;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jNanoTime = System.nanoTime();
                try {
                    ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.mJsCbRuntime, event, new MiniAppApiInvokeParam(callable));
                    ?? r11 = this;
                    builderCreate.asyncApiConfig(r11.mAsyncApiHandleExecutor, new JSCoreAsyncApiCallbackExecutor(r11, i, event, jCurrentTimeMillis, false));
                    ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
                    apiInvokeInfoBuild.setStartTs(jCurrentTimeMillis);
                    long jNanoTime2 = System.nanoTime();
                    ApiInvokeResult apiInvokeResultHandleApiInvoke = this.mSApiRuntime.handleApiInvoke(apiInvokeInfoBuild);
                    j = r11;
                    if (!apiInvokeResultHandleApiInvoke.isHandle()) {
                        JsBridge jsBridge = this;
                        BdpAppContext bdpAppContext = jsBridge.mAppContext;
                        ?? r112 = jsBridge.mApiRuntime;
                        if (bdpAppContext == null || r112 == 0) {
                            if (jsBridge.released) {
                                str = "js runtime is released";
                            } else {
                                str = "unbound app context";
                            }
                            JsRuntime jsRuntime = jsBridge.mJsRuntime;
                            ?? r3 = StringBuilderCache.get();
                            r3.append("#invoke (failed: env not ready) event=");
                            r3.append(event);
                            r3.append(" errMsg=");
                            r3.append(str);
                            r3.append(" appContext=");
                            r3.append(bdpAppContext);
                            r3.append(" apiRuntime=");
                            r3.append(r112);
                            jsRuntime.logError("JsBridge", StringBuilderCache.release(r3));
                            String string = ApiCallbackData.Builder.Companion.createFail(event, str, 0).build().toString();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (jCurrentTimeMillis2 > 10) {
                                JsRuntime jsRuntime2 = this.mJsRuntime;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("#invoke 耗时过长 event=");
                                sb2.append(event);
                                sb2.append(" costMs=");
                                sb2.append(jCurrentTimeMillis2);
                                jsRuntime2.logInfo("JsBridge", StringBuilderCache.release(sb2));
                            }
                            return string;
                        }
                        apiInvokeResultHandleApiInvoke = r112.handleApiInvoke(apiInvokeInfoBuild);
                        j = r112;
                    }
                    try {
                        if (apiInvokeResultHandleApiInvoke.isHandle()) {
                            ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
                            if (syncApiCallbackData == null) {
                                BdpAppContext bdpAppContext2 = this.mAppContext;
                                if (bdpAppContext2 != null) {
                                    long jNanoTime3 = System.nanoTime();
                                    ApiInvokeDurMetric apiInvokeDurMetric = ApiInvokeDurMetric.INSTANCE;
                                    AtomicLong jscAsyncApiParseParamDur = apiInvokeDurMetric.getJscAsyncApiParseParamDur(bdpAppContext2);
                                    if (jscAsyncApiParseParamDur != null) {
                                        jscAsyncApiParseParamDur.getAndAdd(jNanoTime2 - jNanoTime);
                                    }
                                    AtomicLong jscAsyncApiHandleDur = apiInvokeDurMetric.getJscAsyncApiHandleDur(bdpAppContext2);
                                    if (jscAsyncApiHandleDur != null) {
                                        jscAsyncApiHandleDur.getAndAdd(jNanoTime3 - jNanoTime2);
                                    }
                                }
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("JsBridge", "CpApiRuntime handle asyncEvent:", event, "param:", json);
                                }
                                String strEmpty = CharacterUtils.empty();
                                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (jCurrentTimeMillis3 > 10) {
                                    JsRuntime jsRuntime3 = this.mJsRuntime;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("#invoke 耗时过长 event=");
                                    sb3.append(event);
                                    sb3.append(" costMs=");
                                    sb3.append(jCurrentTimeMillis3);
                                    jsRuntime3.logInfo("JsBridge", StringBuilderCache.release(sb3));
                                }
                                return strEmpty;
                            }
                            String string2 = syncApiCallbackData.toString();
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("JsBridge", "CpApiRuntime handle syncEvent:", event, "param:", json, "result:", string2);
                            }
                            ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.mAppContext, event, apiInvokeInfoBuild.isAsync(), "jsc", jCurrentTimeMillis, apiInvokeInfoBuild.getBackFgTs(), syncApiCallbackData.getCallbackDataJson());
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (jCurrentTimeMillis4 > 10) {
                                JsRuntime jsRuntime4 = this.mJsRuntime;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("#invoke 耗时过长 event=");
                                sb4.append(event);
                                sb4.append(" costMs=");
                                sb4.append(jCurrentTimeMillis4);
                                jsRuntime4.logInfo("JsBridge", StringBuilderCache.release(sb4));
                            }
                            return string2;
                        }
                        DebugUtil.logOrThrow("JsBridge", "invoke not exist api:", event, "param:", json);
                        String string3 = ApiCallbackData.Builder.Companion.createFail(event, "api is not exist", 0).build().toString();
                        long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (jCurrentTimeMillis5 > 10) {
                            JsRuntime jsRuntime5 = this.mJsRuntime;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("#invoke 耗时过长 event=");
                            sb5.append(event);
                            sb5.append(" costMs=");
                            sb5.append(jCurrentTimeMillis5);
                            jsRuntime5.logInfo("JsBridge", StringBuilderCache.release(sb5));
                        }
                        return string3;
                    } catch (Throwable th) {
                        th = th;
                        long jCurrentTimeMillis6 = System.currentTimeMillis() - j;
                        if (jCurrentTimeMillis6 > 10) {
                            JsRuntime jsRuntime6 = this.mJsRuntime;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("#invoke 耗时过长 event=");
                            sb6.append(event);
                            sb6.append(" costMs=");
                            sb6.append(jCurrentTimeMillis6);
                            jsRuntime6.logInfo("JsBridge", StringBuilderCache.release(sb6));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jCurrentTimeMillis;
                }
            }
        });
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0046: IGET (r2 I:com.tt.miniapp.jsbridge.JsRuntime) = (r5 I:com.tt.miniapp.jsbridge.JsBridge) (LINE:67436614) com.tt.miniapp.jsbridge.JsBridge.mJsRuntime com.tt.miniapp.jsbridge.JsRuntime, block:B:10:0x003b */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.tt.miniapp.jsbridge.JsBridge] */
    @Override // com.he.jsbinding.JsBridgeCallback
    public ByteBuffer onCall(final String event, ByteBuffer byteBuffer, final int i, final ByteBuffer byteBuffer2) {
        ?? r5;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            final ByteBufferParam byteBufferParam = new ByteBufferParam(byteBuffer);
            if (handleTraceEvent(event, byteBufferParam)) {
                return getTRACE_EVENT_OK();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsBridge.onCall(");
            sb.append(event);
            sb.append(')');
            return (ByteBuffer) BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.jsbridge.JsBridge.onCall.1
                @Override // java.util.concurrent.Callable
                public final ByteBuffer call() throws Throwable {
                    long j;
                    ApiCallbackData apiCallbackDataBuild;
                    String str;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jNanoTime = System.nanoTime();
                    try {
                        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.mJsCbRuntime, event, new MiniAppApiInvokeParam(byteBufferParam));
                        JsBridge jsBridge = this;
                        builderCreate.asyncApiConfig(jsBridge.mAsyncApiHandleExecutor, new JSCoreAsyncApiCallbackExecutor(jsBridge, i, event, jCurrentTimeMillis, true));
                        ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
                        apiInvokeInfoBuild.setStartTs(jCurrentTimeMillis);
                        long jNanoTime2 = System.nanoTime();
                        ApiInvokeResult apiInvokeResultHandleApiInvoke = this.mSApiRuntime.handleApiInvoke(apiInvokeInfoBuild);
                        if (!apiInvokeResultHandleApiInvoke.isHandle()) {
                            JsBridge jsBridge2 = this;
                            BdpAppContext bdpAppContext = jsBridge2.mAppContext;
                            IApiRuntime iApiRuntime = jsBridge2.mApiRuntime;
                            if (bdpAppContext == null || iApiRuntime == null) {
                                if (jsBridge2.released) {
                                    str = "js runtime is released";
                                } else {
                                    str = "unbound app context";
                                }
                                JsRuntime jsRuntime = jsBridge2.mJsRuntime;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("#onCall (fail) event=");
                                sb2.append(event);
                                sb2.append(" errorMsg=");
                                sb2.append(str);
                                sb2.append(" appContext=");
                                sb2.append(bdpAppContext);
                                sb2.append(" apiRuntime=");
                                sb2.append(iApiRuntime);
                                jsRuntime.logError("JsBridge", StringBuilderCache.release(sb2));
                                ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.Companion.createFail(event, str, 0).build();
                                ByteBuffer byteBufferAllocateDirect = byteBuffer2;
                                if (byteBufferAllocateDirect == null) {
                                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(2048);
                                }
                                ByteBuffer byteBufferSerialize = V8Serializer.serialize(byteBufferAllocateDirect, apiCallbackDataBuild2.getCallbackDataJson());
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (jCurrentTimeMillis2 > 10) {
                                    JsRuntime jsRuntime2 = this.mJsRuntime;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("#onCall 耗时过长 event=");
                                    sb3.append(event);
                                    sb3.append(" costMs=");
                                    sb3.append(jCurrentTimeMillis2);
                                    jsRuntime2.logInfo("JsBridge", StringBuilderCache.release(sb3));
                                }
                                return byteBufferSerialize;
                            }
                            apiInvokeResultHandleApiInvoke = iApiRuntime.handleApiInvoke(apiInvokeInfoBuild);
                        }
                        if (apiInvokeResultHandleApiInvoke.isHandle()) {
                            apiCallbackDataBuild = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
                        } else {
                            DebugUtil.logOrThrow("JsBridge", "invoke not exist api:", event);
                            apiCallbackDataBuild = ApiCallbackData.Builder.Companion.createFail(event, "api is not exist", 0).build();
                        }
                        byteBufferParam.copyBuffer();
                        if (apiCallbackDataBuild == null) {
                            BdpAppContext bdpAppContext2 = this.mAppContext;
                            if (bdpAppContext2 != null) {
                                long jNanoTime3 = System.nanoTime();
                                ApiInvokeDurMetric apiInvokeDurMetric = ApiInvokeDurMetric.INSTANCE;
                                AtomicLong jscAsyncApiParseParamDur = apiInvokeDurMetric.getJscAsyncApiParseParamDur(bdpAppContext2);
                                if (jscAsyncApiParseParamDur != null) {
                                    jscAsyncApiParseParamDur.getAndAdd(jNanoTime2 - jNanoTime);
                                }
                                AtomicLong jscAsyncApiHandleDur = apiInvokeDurMetric.getJscAsyncApiHandleDur(bdpAppContext2);
                                if (jscAsyncApiHandleDur != null) {
                                    jscAsyncApiHandleDur.getAndAdd(jNanoTime3 - jNanoTime2);
                                }
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (jCurrentTimeMillis3 > 10) {
                                JsRuntime jsRuntime3 = this.mJsRuntime;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("#onCall 耗时过长 event=");
                                sb4.append(event);
                                sb4.append(" costMs=");
                                sb4.append(jCurrentTimeMillis3);
                                jsRuntime3.logInfo("JsBridge", StringBuilderCache.release(sb4));
                                return null;
                            }
                            return null;
                        }
                        j = jCurrentTimeMillis;
                        try {
                            ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.mAppContext, event, apiInvokeInfoBuild.isAsync(), "jsc", jCurrentTimeMillis, apiInvokeInfoBuild.getBackFgTs(), apiCallbackDataBuild.getCallbackDataJson());
                            ByteBuffer byteBufferAllocateDirect2 = byteBuffer2;
                            if (byteBufferAllocateDirect2 == null) {
                                byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(2048);
                            }
                            ByteBuffer byteBufferSerialize2 = V8Serializer.serialize(byteBufferAllocateDirect2, apiCallbackDataBuild.getCallbackDataJson());
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - j;
                            if (jCurrentTimeMillis4 > 10) {
                                JsRuntime jsRuntime4 = this.mJsRuntime;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("#onCall 耗时过长 event=");
                                sb5.append(event);
                                sb5.append(" costMs=");
                                sb5.append(jCurrentTimeMillis4);
                                jsRuntime4.logInfo("JsBridge", StringBuilderCache.release(sb5));
                            }
                            return byteBufferSerialize2;
                        } catch (Throwable th) {
                            th = th;
                            long jCurrentTimeMillis5 = System.currentTimeMillis() - j;
                            if (jCurrentTimeMillis5 > 10) {
                                JsRuntime jsRuntime5 = this.mJsRuntime;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("#onCall 耗时过长 event=");
                                sb6.append(event);
                                sb6.append(" costMs=");
                                sb6.append(jCurrentTimeMillis5);
                                jsRuntime5.logInfo("JsBridge", StringBuilderCache.release(sb6));
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = jCurrentTimeMillis;
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.j.jsb7", "ocal", "java/lang/Throwable", ProfileManager.VERSION);
            r5.mJsRuntime.logError("JsBridge", "#onCall (catch error)", th);
            throw new RuntimeException(th);
        }
    }
}
