package com.bytedance.ies.android.loki_lynx.bridge;

import X.C1514120pOZ;
import X.C1516610pSa;
import X.C1519210pWm;
import X.C1519230pWo;
import X.C1519240pWp;
import X.C1519360pX1;
import X.InterfaceC1519450pXA;
import X.InterfaceC1565530qjU;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.Arguments;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiBridgeModule extends LynxModule {
    public static final C1519240pWp Companion = new Object() { // from class: X.0pWp
    };
    public final Lazy optBridgeInvokeMarker$delegate;

    public final Boolean getOptBridgeInvokeMarker() {
        return (Boolean) this.optBridgeInvokeMarker$delegate.getValue();
    }

    /* renamed from: com.bytedance.ies.android.loki_lynx.bridge.LokiBridgeModule$call$3, reason: invalid class name */
    public static final class AnonymousClass3 implements InterfaceC1565530qjU {
        public final /* synthetic */ Callback LIZIZ;
        public final /* synthetic */ LokiComponentContextHolder LIZJ;
        public final /* synthetic */ String LIZLLL;
        public final /* synthetic */ long LJ;
        public final /* synthetic */ ReadableMap LJFF;

        @Override // X.InterfaceC1565530qjU
        public final void onComplete(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                Callback callback = this.LIZIZ;
                C1516610pSa.LIZ.getClass();
                callback.invoke(C1516610pSa.LIZIZ(data));
                C1519360pX1.LIZLLL(this.LIZJ, this.LIZLLL, true, this.LJ, 1, null);
                if (Intrinsics.areEqual(LokiBridgeModule.this.getOptBridgeInvokeMarker(), Boolean.TRUE)) {
                    C1514120pOZ.LIZ(new ALambdaS556S0200000_31(this, data, 26));
                } else {
                    C1519360pX1.LIZ(this.LIZJ, this.LIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute success"), TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data))));
                }
                LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
                long j = this.LJ;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                C1519360pX1.LIZIZ(lokiComponentContextHolder, j, name, this.LIZLLL, this.LJFF, data, METHOD_STATUS.SUCCESS);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.br.LokiBridgeModule$call$3", "ocom10", "org/json/JSONException", ProfileManager.VERSION);
                LokiLogger.LIZJ(null, e, 1);
            }
        }

        @Override // X.InterfaceC1565530qjU
        public final void onError(int i, String message) throws JSONException {
            Intrinsics.checkNotNullParameter(message, "message");
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", i);
            writableMapCreateMap.putString("message", message);
            this.LIZIZ.invoke(writableMapCreateMap);
            C1519360pX1.LIZLLL(this.LIZJ, this.LIZLLL, true, this.LJ, 0, message);
            if (Intrinsics.areEqual(LokiBridgeModule.this.getOptBridgeInvokeMarker(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS207S1100000_31(this, message, 9));
            } else {
                C1519360pX1.LIZ(this.LIZJ, this.LIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
            long j = this.LJ;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
            String str = this.LIZLLL;
            ReadableMap readableMap = this.LJFF;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", message);
            C1519360pX1.LIZIZ(lokiComponentContextHolder, j, name, str, readableMap, jSONObject, METHOD_STATUS.FAIL);
        }

        @Override // X.InterfaceC1565530qjU
        public final void onError(int i, String message, JSONObject data) throws JSONException {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(data, "data");
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", i);
            writableMapCreateMap.putString("msg", message);
            writableMapCreateMap.putString("message", message);
            try {
                C1516610pSa.LIZ.getClass();
                writableMapCreateMap.putMap("data", C1516610pSa.LIZIZ(data));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.br.LokiBridgeModule$call$3", "oer", "org/json/JSONException", ProfileManager.VERSION);
                LokiLogger.LIZJ(null, e, 1);
            }
            this.LIZIZ.invoke(writableMapCreateMap);
            C1519360pX1.LIZLLL(this.LIZJ, this.LIZLLL, true, this.LJ, 0, message);
            if (Intrinsics.areEqual(LokiBridgeModule.this.getOptBridgeInvokeMarker(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS207S1100000_31(this, message, 10));
            } else {
                C1519360pX1.LIZ(this.LIZJ, this.LIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
            long j = this.LJ;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
            String str = this.LIZLLL;
            ReadableMap readableMap = this.LJFF;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", message);
            jSONObject.put("data", data);
            C1519360pX1.LIZIZ(lokiComponentContextHolder, j, name, str, readableMap, jSONObject, METHOD_STATUS.FAIL);
        }

        public AnonymousClass3(LokiComponentContextHolder lokiComponentContextHolder, String str, Callback callback, long j, ReadableMap readableMap) {
            this.LIZIZ = callback;
            this.LIZJ = lokiComponentContextHolder;
            this.LIZLLL = str;
            this.LJ = j;
            this.LJFF = readableMap;
        }
    }

    /* renamed from: com.bytedance.ies.android.loki_lynx.bridge.LokiBridgeModule$call$4, reason: invalid class name */
    public static final class AnonymousClass4 extends Lambda implements Function1<Throwable, Unit> {
        public final /* synthetic */ Callback $callback;
        public final /* synthetic */ LokiComponentContextHolder $contextHolder;
        public final /* synthetic */ String $func;
        public final /* synthetic */ ReadableMap $params;
        public final /* synthetic */ long $startCallTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(LokiComponentContextHolder lokiComponentContextHolder, String str, Callback callback, long j, ReadableMap readableMap) {
            super(1);
            this.$contextHolder = lokiComponentContextHolder;
            this.$func = str;
            this.$callback = callback;
            this.$startCallTime = j;
            this.$params = readableMap;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
            METHOD_STATUS method_status;
            Throwable it = th;
            Intrinsics.checkNotNullParameter(it, "it");
            Lazy lazy = LokiLogger.LIZ;
            LokiLogger.LIZIZ("LokiBridgeModule", "LokiBridge.call reject", it);
            if (Intrinsics.areEqual(LokiBridgeModule.this.getOptBridgeInvokeMarker(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS862S0100000_31(this, 144));
            } else {
                C1519360pX1.LIZ(this.$contextHolder, this.$func, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("msg", "LokiBridge.call reject")));
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", 0);
            writableMapCreateMap.putString("msg", it.getMessage());
            this.$callback.invoke(writableMapCreateMap);
            C1519360pX1.LIZLLL(this.$contextHolder, this.$func, false, this.$startCallTime, 0, it.getMessage());
            LokiComponentContextHolder lokiComponentContextHolder = this.$contextHolder;
            long j = this.$startCallTime;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
            String str = this.$func;
            ReadableMap readableMap = this.$params;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            jSONObject.put("message", it.getMessage());
            if (Intrinsics.areEqual(it.getMessage(), "cannot_find")) {
                method_status = METHOD_STATUS.NOT_FOUND;
            } else {
                method_status = METHOD_STATUS.FAIL;
            }
            C1519360pX1.LIZIZ(lokiComponentContextHolder, j, name, str, readableMap, jSONObject, method_status);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LokiBridgeModule(Context context, Object contextHolder) {
        super(context, contextHolder);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        this.optBridgeInvokeMarker$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(120));
        C1519230pWo.LIZ(28, "lynx_component_process", "LokiBridgeModule挂载成功", null, null, null);
    }

    @LynxMethod
    public final void call(String func, ReadableMap params, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/android/loki_lynx/bridge/LokiBridgeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, func, params, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(func)) {
            lynxBridgeHook.hookReturn(null);
            return;
        }
        if (!(this.mParam instanceof LokiComponentContextHolder)) {
            LokiLogger.LIZJ("initParams IS NOT LokiContextHolder", null, 2);
            lynxBridgeHook.hookReturn(null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = this.mParam;
        if (obj != null) {
            LokiComponentContextHolder lokiComponentContextHolder = (LokiComponentContextHolder) obj;
            if (Intrinsics.areEqual(getOptBridgeInvokeMarker(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS159S1200000_31(lokiComponentContextHolder, func, params, 7));
            } else {
                C1519360pX1.LIZ(lokiComponentContextHolder, func, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("params", params.toString())));
            }
            InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
            if (interfaceC1519450pXA != null) {
                C1516610pSa.LIZ.getClass();
                JSONObject jSONObjectLIZLLL = C1516610pSa.LIZLLL(params);
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = jSONObjectLIZLLL;
                }
                interfaceC1519450pXA.LIZJ(func, jSONObjectOptJSONObject, lokiComponentContextHolder, new AnonymousClass3(lokiComponentContextHolder, func, callback, jCurrentTimeMillis, params), new AnonymousClass4(lokiComponentContextHolder, func, callback, jCurrentTimeMillis, params));
            }
            lynxBridgeHook.hookReturn(null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.android.loki_base.LokiComponentContextHolder");
    }
}
