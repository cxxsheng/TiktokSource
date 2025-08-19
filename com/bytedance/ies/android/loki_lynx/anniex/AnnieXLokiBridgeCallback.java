package com.bytedance.ies.android.loki_lynx.anniex;

import X.C1514120pOZ;
import X.C1519360pX1;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXLokiBridgeCallback {
    public final Lazy LIZ;
    public final String LIZIZ;
    public final LokiComponentContextHolder LIZJ;
    public final JSONObject LIZLLL;
    public final long LJ;

    public final void LIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            C1519360pX1.LIZLLL(this.LIZJ, this.LIZIZ, true, this.LJ, 1, null);
            if (Intrinsics.areEqual(this.LIZ.getValue(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS556S0200000_31(this, data, 25));
            } else {
                C1519360pX1.LIZ(this.LIZJ, this.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute success"), TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data))));
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
            long j = this.LJ;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
            C1519360pX1.LIZJ(lokiComponentContextHolder, j, name, this.LIZIZ, this.LIZLLL, data, METHOD_STATUS.SUCCESS);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.ann1.AnnieXLokiBridgeCallback", "ocom10", "org/json/JSONException", ProfileManager.VERSION);
            LokiLogger.LIZJ(null, e, 1);
        }
    }

    public final void LIZIZ(int i, String message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            C1519360pX1.LIZLLL(this.LIZJ, this.LIZIZ, true, this.LJ, 0, message);
            if (Intrinsics.areEqual(this.LIZ.getValue(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS207S1100000_31(this, message, 7));
            } else {
                C1519360pX1.LIZ(this.LIZJ, this.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
            long j = this.LJ;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
            String str = this.LIZIZ;
            JSONObject jSONObject = this.LIZLLL;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", i);
            jSONObject2.put("message", message);
            C1519360pX1.LIZJ(lokiComponentContextHolder, j, name, str, jSONObject, jSONObject2, METHOD_STATUS.FAIL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.ann1.AnnieXLokiBridgeCallback", "oer", "org/json/JSONException", ProfileManager.VERSION);
            LokiLogger.LIZJ(null, e, 1);
        }
    }

    public final void LIZJ(int i, String message, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            C1519360pX1.LIZLLL(this.LIZJ, this.LIZIZ, true, this.LJ, 0, message);
            if (Intrinsics.areEqual(this.LIZ.getValue(), Boolean.TRUE)) {
                C1514120pOZ.LIZ(new ALambdaS207S1100000_31(this, message, 8));
            } else {
                C1519360pX1.LIZ(this.LIZJ, this.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "lynx"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LIZJ;
            long j = this.LJ;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
            String str = this.LIZIZ;
            JSONObject jSONObject = this.LIZLLL;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", i);
            jSONObject2.put("message", message);
            jSONObject2.put("data", data);
            C1519360pX1.LIZJ(lokiComponentContextHolder, j, name, str, jSONObject, jSONObject2, METHOD_STATUS.FAIL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.ann1.AnnieXLokiBridgeCallback", "oer", "org/json/JSONException", ProfileManager.VERSION);
            LokiLogger.LIZJ(null, e, 1);
        }
    }

    public AnnieXLokiBridgeCallback(String methodName, LokiComponentContextHolder contextHolder, JSONObject params, long j) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = methodName;
        this.LIZJ = contextHolder;
        this.LIZLLL = params;
        this.LJ = j;
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(119));
    }
}
